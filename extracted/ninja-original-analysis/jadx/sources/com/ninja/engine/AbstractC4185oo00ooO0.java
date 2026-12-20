package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oo00ooO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4185oo00ooO0 implements InterfaceC1509du {
    public final InterfaceC1509du OooOOoo;

    public AbstractC4185oo00ooO0(InterfaceC1509du interfaceC1509du) {
        if (interfaceC1509du == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.OooOOoo = interfaceC1509du;
    }

    public final InterfaceC1509du OooO00o() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public Iz OooO0oO() {
        return this.OooOOoo.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC1509du
    public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
        return this.OooOOoo.Oooo0(c2794o0Oo0Oo, j);
    }

    @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOOoo.close();
    }

    public String toString() {
        return getClass().getSimpleName() + C5333v7.OooO0OO + this.OooOOoo.toString() + C5333v7.OooO0Oo;
    }
}
