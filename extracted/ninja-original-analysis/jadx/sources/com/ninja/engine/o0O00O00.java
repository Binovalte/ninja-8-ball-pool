package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class o0O00O00 {
    public static final void OooO00o(int i) {
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i).toString());
    }
}
