// Pre-analysis script: disable slow, non-essential analyzers for this
// resource-constrained reverse-engineering environment while keeping
// disassembly, symbol/function creation, demangling, and stack analysis.
import ghidra.app.script.GhidraScript;

public class DisableSlowAnalyzers extends GhidraScript {
    @Override
    public void run() throws Exception {
        String[] slowAnalyzers = new String[] {
            "ASCII Strings",
            "Apply Data Archives",
            "Basic Constant Reference Analyzer",
            "Decompiler Switch Analysis",
            "Reference",
            "Variadic Function Signature Override",
            "GCC Exception Handlers",
            "Create Address Tables",
            "Create Address Tables - One Time"
        };
        for (String name : slowAnalyzers) {
            try {
                setAnalysisOption(currentProgram, name, "false");
                println("DisableSlowAnalyzers: disabled " + name);
            } catch (Exception e) {
                println("DisableSlowAnalyzers: could not disable " + name + ": " + e);
            }
        }
    }
}
