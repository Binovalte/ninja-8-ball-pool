package com.ninja.engine;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3844oOoOOOO0 {
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC1993ka
    public static final String OooO(@InterfaceC1993ka Throwable th) {
        C4897ooooo0.OooOOOo(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC5048qt(version = "1.1")
    @InterfaceC4467ooO0o000
    public static void OooO00o(@InterfaceC1993ka Throwable th, @InterfaceC1993ka Throwable th2) {
        C4897ooooo0.OooOOOo(th, "<this>");
        C4897ooooo0.OooOOOo(th2, "exception");
        if (th != th2) {
            C1759hg.OooO00o.OooO00o(th, th2);
        }
    }

    @InterfaceC1993ka
    public static final StackTraceElement[] OooO0O0(@InterfaceC1993ka Throwable th) {
        C4897ooooo0.OooOOOo(th, "<this>");
        StackTraceElement[] stackTrace = th.getStackTrace();
        C4897ooooo0.OooOOO0(stackTrace);
        return stackTrace;
    }

    @InterfaceC1993ka
    public static final List<Throwable> OooO0Oo(@InterfaceC1993ka Throwable th) {
        C4897ooooo0.OooOOOo(th, "<this>");
        return C1759hg.OooO00o.OooO0Oo(th);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0o(Throwable th) {
        C4897ooooo0.OooOOOo(th, "<this>");
        th.printStackTrace();
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0oO(Throwable th, PrintStream printStream) {
        C4897ooooo0.OooOOOo(th, "<this>");
        C4897ooooo0.OooOOOo(printStream, "stream");
        th.printStackTrace(printStream);
    }

    @InterfaceC4629ooOoO0
    public static final void OooO0oo(Throwable th, PrintWriter printWriter) {
        C4897ooooo0.OooOOOo(th, "<this>");
        C4897ooooo0.OooOOOo(printWriter, "writer");
        th.printStackTrace(printWriter);
    }

    public static /* synthetic */ void OooO0OO(Throwable th) {
    }

    @InterfaceC5048qt(version = "1.4")
    public static /* synthetic */ void OooO0o0(Throwable th) {
    }
}
