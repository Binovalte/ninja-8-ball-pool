package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.ooOO00o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4506ooOO00o0 extends IOException {
    public static final int OooOo0 = -1;
    public static final long OooOo00 = 1;
    public final int OooOOoo;

    public C4506ooOO00o0(int i) {
        this("Http request failed", i);
    }

    public int OooO00o() {
        return this.OooOOoo;
    }

    @Deprecated
    public C4506ooOO00o0(String str) {
        this(str, -1);
    }

    public C4506ooOO00o0(String str, int i) {
        this(str, i, null);
    }

    public C4506ooOO00o0(String str, int i, @InterfaceC0711Ka Throwable th) {
        super(str + ", status code: " + i, th);
        this.OooOOoo = i;
    }
}
