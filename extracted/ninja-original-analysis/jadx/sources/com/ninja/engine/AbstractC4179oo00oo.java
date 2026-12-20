package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oo00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4179oo00oo implements InterfaceC5498xt {
    public final InterfaceC5498xt OooOOoo;

    public AbstractC4179oo00oo(InterfaceC5498xt interfaceC5498xt) {
        if (interfaceC5498xt == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.OooOOoo = interfaceC5498xt;
    }

    public final InterfaceC5498xt OooO00o() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public Iz OooO0oO() {
        return this.OooOOoo.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC5498xt
    public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        this.OooOOoo.OooOOO(c2794o0Oo0Oo, j);
    }

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOOoo.close();
    }

    @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
    public void flush() throws IOException {
        this.OooOOoo.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + C5333v7.OooO0OO + this.OooOOoo.toString() + C5333v7.OooO0Oo;
    }
}
