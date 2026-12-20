package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("dalvik.system.VMRuntime")
public interface EP {
    @InterfaceC2665o0O0oO0o
    String getCurrentInstructionSet();

    @InterfaceC2665o0O0oO0o
    Object getRuntime();

    @InterfaceC2653o0O0o00O
    Boolean is64Bit();

    @InterfaceC2665o0O0oO0o
    Boolean is64BitAbi(String str);

    @InterfaceC2653o0O0o00O
    Boolean isJavaDebuggable();

    @InterfaceC2653o0O0o00O
    void setTargetSdkVersion(int i);
}
