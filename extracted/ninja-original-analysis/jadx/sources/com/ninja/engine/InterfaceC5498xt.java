package com.ninja.engine;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.xt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5498xt extends Closeable, Flushable {
    Iz OooO0oO();

    void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;
}
