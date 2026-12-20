package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5325v0 extends IOException {
    public static final long OooOOoo = 1;

    public C5325v0(String str) {
        super(str);
    }

    public C5325v0(String str, Throwable th) {
        super(str);
        initCause(th);
    }

    public C5325v0(Throwable th) {
        initCause(th);
    }
}
