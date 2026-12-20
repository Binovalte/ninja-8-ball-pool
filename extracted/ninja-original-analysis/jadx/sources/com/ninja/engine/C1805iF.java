package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.iF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1805iF {
    public static OooO00o OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.iF$OooO00o */
    public interface OooO00o {
        void OooO00o(String str);
    }

    public static void OooO(String str) {
        try {
            OutputStream outputStream = new Socket("127.0.0.1", 5327).getOutputStream();
            outputStream.write(str.getBytes());
            outputStream.close();
        } catch (IOException e) {
            System.err.println(e.toString() + ShellUtils.COMMAND_LINE_END + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
    }

    public static int OooO00o(int i) {
        int i2 = (i & (~(i >> 31))) - 255;
        return (i2 & (i2 >> 31)) + 255;
    }

    public static void OooO0OO(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String strSubstring = (stackTraceElement.getMethodName() + "                  ").substring(0, 17);
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + C5333v7.OooO0Oo + "    ".substring(Integer.toString(stackTraceElement.getLineNumber()).length()) + strSubstring;
        System.out.println(str2 + " " + str);
        OooO00o oooO00o = OooO00o;
        if (oooO00o != null) {
            oooO00o.OooO00o(str2 + " " + str);
        }
    }

    public static void OooO0Oo(String str, String str2) {
        System.out.println(str + " : " + str2);
    }

    public static void OooO0o(String str, String str2) {
        System.err.println(str + " : " + str2);
    }

    public static void OooO0o0(String str, int i) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i, stackTrace.length - 1);
        String str2 = " ";
        for (int i2 = 1; i2 <= iMin; i2++) {
            StackTraceElement stackTraceElement = stackTrace[i2];
            String str3 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName();
            str2 = str2 + " ";
            System.out.println(str + str2 + str3 + str2);
        }
    }

    public static int OooO0oO(float f, float f2, float f3, float f4) {
        int iOooO00o = OooO00o((int) (f * 255.0f));
        int iOooO00o2 = OooO00o((int) (f2 * 255.0f));
        return (iOooO00o << 16) | (OooO00o((int) (f4 * 255.0f)) << 24) | (iOooO00o2 << 8) | OooO00o((int) (f3 * 255.0f));
    }

    public static void OooO0oo(OooO00o oooO00o) {
        OooO00o = oooO00o;
    }

    public int OooO0O0(float[] fArr) {
        return (OooO00o((int) (fArr[3] * 255.0f)) << 24) | (OooO00o((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (OooO00o((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | OooO00o((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f));
    }
}
