package com.ninja.engine;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3853oOoOOo0O extends InputStream {

    @InterfaceC4385oo0ooo("POOL")
    public static final Queue<C3853oOoOOo0O> OooOo0 = C1465dF.OooO0oO(0);
    public InputStream OooOOoo;
    public IOException OooOo00;

    public static void OooO00o() {
        synchronized (OooOo0) {
            while (true) {
                try {
                    Queue<C3853oOoOOo0O> queue = OooOo0;
                    if (!queue.isEmpty()) {
                        queue.remove();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @InterfaceC1485da
    public static C3853oOoOOo0O OooO0OO(@InterfaceC1485da InputStream inputStream) {
        C3853oOoOOo0O c3853oOoOOo0OPoll;
        Queue<C3853oOoOOo0O> queue = OooOo0;
        synchronized (queue) {
            c3853oOoOOo0OPoll = queue.poll();
        }
        if (c3853oOoOOo0OPoll == null) {
            c3853oOoOOo0OPoll = new C3853oOoOOo0O();
        }
        c3853oOoOOo0OPoll.OooO0o0(inputStream);
        return c3853oOoOOo0OPoll;
    }

    @InterfaceC0711Ka
    public IOException OooO0O0() {
        return this.OooOo00;
    }

    public void OooO0Oo() {
        this.OooOo00 = null;
        this.OooOOoo = null;
        Queue<C3853oOoOOo0O> queue = OooOo0;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    public void OooO0o0(@InterfaceC1485da InputStream inputStream) {
        this.OooOOoo = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.OooOOoo.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOOoo.close();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.OooOOoo.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.OooOOoo.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.OooOOoo.read();
        } catch (IOException e) {
            this.OooOo00 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.OooOOoo.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return this.OooOOoo.skip(j);
        } catch (IOException e) {
            this.OooOo00 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.OooOOoo.read(bArr);
        } catch (IOException e) {
            this.OooOo00 = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.OooOOoo.read(bArr, i, i2);
        } catch (IOException e) {
            this.OooOo00 = e;
            throw e;
        }
    }
}
