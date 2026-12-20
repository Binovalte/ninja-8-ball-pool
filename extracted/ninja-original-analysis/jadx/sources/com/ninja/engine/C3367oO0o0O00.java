package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3367oO0o0O00 {
    @InterfaceC4821oooOooO0(name = "isSchedulerWorker")
    public static final boolean OooO00o(@InterfaceC1993ka Thread thread) {
        return thread instanceof ExecutorC3363oO0o000o.OooO0OO;
    }

    @InterfaceC4821oooOooO0(name = "mayNotBlock")
    public static final boolean OooO0O0(@InterfaceC1993ka Thread thread) {
        return (thread instanceof ExecutorC3363oO0o000o.OooO0OO) && ((ExecutorC3363oO0o000o.OooO0OO) thread).OooOo00 == ExecutorC3363oO0o000o.EnumC3364OooO0Oo.CPU_ACQUIRED;
    }
}
