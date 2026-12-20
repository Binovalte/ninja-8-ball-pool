// Export a function inventory and Ghidra decompiler pseudocode for a loaded program.
// Usage (script args): <output_dir> <selection> [regex]
// selection: "none" (inventory only), "all" (all non-external functions), or "regex"
// regex is matched against the function name and all symbols at its entry point.
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileOptions;
import ghidra.app.decompiler.DecompileResults;
import ghidra.app.script.GhidraScript;
import ghidra.program.model.listing.Function;
import ghidra.program.model.listing.FunctionIterator;
import ghidra.program.model.symbol.Symbol;

public class ExportGhidraDecompilation extends GhidraScript {
    private boolean matches(Function f, Pattern pat) {
        if (pat == null) {
            return true;
        }
        if (pat.matcher(f.getName()).find()) {
            return true;
        }
        for (Symbol s : currentProgram.getSymbolTable().getSymbols(f.getEntryPoint())) {
            if (pat.matcher(s.getName()).find() || pat.matcher(s.getName(true)).find()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void run() throws Exception {
        String[] args = getScriptArgs();
        if (args.length < 1) {
            printerr("Usage: ExportGhidraDecompilation.java <output_dir> <none|all|regex> [regex]");
            return;
        }
        File outDir = new File(args[0]);
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new RuntimeException("Cannot create output directory: " + outDir);
        }
        String selection = args.length > 1 ? args[1] : "none";
        Pattern pat = null;
        if ("regex".equals(selection)) {
            if (args.length < 3) {
                throw new RuntimeException("regex selection requires a pattern");
            }
            pat = Pattern.compile(args[2]);
        } else if (!"none".equals(selection) && !"all".equals(selection)) {
            throw new RuntimeException("Unknown selection: " + selection);
        }

        File invFile = new File(outDir, "functions.tsv");
        PrintWriter inv = new PrintWriter(invFile, StandardCharsets.UTF_8.name());
        inv.println("entry\tname\tnamespace\tsize_bytes\texternal\tthunk\tparameter_count\treturn_type\tsymbols");

        DecompInterface ifc = new DecompInterface();
        DecompileOptions opts = new DecompileOptions();
        ifc.setOptions(opts);
        ifc.toggleCCode(true);
        ifc.toggleSyntaxTree(true);
        ifc.openProgram(currentProgram);

        PrintWriter cOut = null;
        PrintWriter meta = null;
        boolean doDecompile = !"none".equals(selection);
        if (doDecompile) {
            cOut = new PrintWriter(new File(outDir, "decompiled.c"), StandardCharsets.UTF_8.name());
            meta = new PrintWriter(new File(outDir, "decompilation_metadata.tsv"), StandardCharsets.UTF_8.name());
            meta.println("entry\tname\tsize_bytes\tstatus\terror");
            cOut.println("/* Ghidra " + getGhidraVersion() + " decompilation");
            cOut.println(" * Program: " + currentProgram.getName());
            cOut.println(" * Executable SHA-256: " + currentProgram.getExecutableSHA256());
            cOut.println(" * Language: " + currentProgram.getLanguageID());
            cOut.println(" * Selection: " + selection + (pat == null ? "" : " / " + pat.pattern()));
            cOut.println(" */");
            cOut.println();
        }

        int total = 0;
        int selected = 0;
        int ok = 0;
        int failed = 0;
        FunctionIterator funcs = currentProgram.getFunctionManager().getFunctions(true);
        while (funcs.hasNext()) {
            Function f = funcs.next();
            total++;
            StringBuilder syms = new StringBuilder();
            boolean first = true;
            for (Symbol s : currentProgram.getSymbolTable().getSymbols(f.getEntryPoint())) {
                if (!first) {
                    syms.append("|");
                }
                first = false;
                syms.append(s.getName());
            }
            long size = f.getBody() == null ? 0 : f.getBody().getNumAddresses();
            inv.println(
                f.getEntryPoint() + "\t" +
                f.getName() + "\t" +
                f.getParentNamespace().getName(true) + "\t" +
                size + "\t" +
                f.isExternal() + "\t" +
                f.isThunk() + "\t" +
                f.getParameterCount() + "\t" +
                f.getReturnType().getName() + "\t" +
                syms.toString()
            );

            if (!doDecompile || f.isExternal() || f.isThunk()) {
                continue;
            }
            if (pat != null && !matches(f, pat)) {
                continue;
            }
            selected++;
            if (monitor.isCancelled()) {
                break;
            }
            String status = "ok";
            String err = "";
            DecompileResults res = null;
            try {
                res = ifc.decompileFunction(f, 120, monitor);
                if (res == null) {
                    status = "null_result";
                } else if (!res.decompileCompleted()) {
                    status = "incomplete";
                    err = res.getErrorMessage() == null ? "" : res.getErrorMessage();
                } else if (res.getDecompiledFunction() == null) {
                    status = "no_cfunc";
                } else {
                    String c = res.getDecompiledFunction().getC();
                    if (c == null || c.trim().isEmpty()) {
                        status = "empty";
                    } else {
                        cOut.println("/* ------------------------------------------------------------");
                        cOut.println(" * " + f.getEntryPoint() + "  " + f.getName());
                        cOut.println(" * " + f.getPrototypeString(false, false));
                        cOut.println(" * ------------------------------------------------------------ */");
                        cOut.println(c);
                        cOut.println();
                        ok++;
                    }
                }
            } catch (Exception e) {
                status = "exception";
                err = e.toString();
            }
            if (!"ok".equals(status)) {
                failed++;
            }
            meta.println(
                f.getEntryPoint() + "\t" +
                f.getName() + "\t" +
                size + "\t" +
                status + "\t" +
                err.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ')
            );
        }

        inv.close();
        if (ifc != null) {
            ifc.dispose();
        }
        if (cOut != null) {
            cOut.close();
        }
        if (meta != null) {
            meta.close();
        }
        println("ExportGhidraDecompilation: total=" + total + " selected=" + selected + " ok=" + ok + " failed=" + failed + " out=" + outDir);
    }
}
