package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class T8 {
    public static final String OooO00o = "NativeShell";

    public static void OooO00o(String str) {
        try {
            Process processExec = Runtime.getRuntime().exec(new String[]{ShellUtils.COMMAND_SH, "-c", str});
            while (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null) {
            }
            processExec.waitFor();
            int iExitValue = processExec.exitValue();
            if (iExitValue == 0) {
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getErrorStream()));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Shell exited with code ");
                    sb2.append(iExitValue);
                    sb2.append(": ");
                    sb2.append((Object) sb);
                    return;
                }
                sb.append(line);
                sb.append(ShellUtils.COMMAND_LINE_END);
            }
        } catch (Exception e) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("ExecuteShell failed: ");
            sb3.append(e.getMessage());
        }
    }
}
