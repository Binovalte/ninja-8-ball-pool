package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Lh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "ProcessKt")
public final class C0747Lh {
    @InterfaceC4629ooOoO0
    public static final Void OooO00o(int i) {
        System.exit(i);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
