package com.ninja.engine;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.qQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2643o0O0OoO0("dalvik.system.VMRuntime")
public interface InterfaceC5024qQ {
    @InterfaceC2654o0O0o00o
    Method _check_getCurrentInstructionSet();

    @InterfaceC2654o0O0o00o
    Method _check_getRuntime();

    @InterfaceC2654o0O0o00o
    Method _check_is64BitAbi(String str);

    String getCurrentInstructionSet();

    Object getRuntime();

    Boolean is64BitAbi(String str);
}
