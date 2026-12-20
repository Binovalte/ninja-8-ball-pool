package com.ninja.engine;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.oOoOO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C3828oOoOO0O extends InputStream {
    public static final Queue<C3828oOoOO0O> OooOo0 = C1465dF.OooO0oO(0);
    public InputStream OooOOoo;
    public IOException OooOo00;

    public static void OooO00o() {
        while (true) {
            Queue<C3828oOoOO0O> queue = OooOo0;
            if (queue.isEmpty()) {
                return;
            } else {
                queue.remove();
            }
        }
    }

    @InterfaceC1485da
    public static C3828oOoOO0O OooO0OO(@InterfaceC1485da InputStream inputStream) {
        C3828oOoOO0O c3828oOoOO0OPoll;
        Queue<C3828oOoOO0O> queue = OooOo0;
        synchronized (queue) {
            c3828oOoOO0OPoll = queue.poll();
        }
        if (c3828oOoOO0OPoll == null) {
            c3828oOoOO0OPoll = new C3828oOoOO0O();
        }
        c3828oOoOO0OPoll.OooO0o0(inputStream);
        return c3828oOoOO0OPoll;
    }

    @InterfaceC0711Ka
    public IOException OooO0O0() {
        return this.OooOo00;
    }

    public void OooO0Oo() {
        this.OooOo00 = null;
        this.OooOOoo = null;
        Queue<C3828oOoOO0O> queue = OooOo0;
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
    public int read() {
        try {
            return this.OooOOoo.read();
        } catch (IOException e) {
            this.OooOo00 = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.OooOOoo.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            return this.OooOOoo.skip(j);
        } catch (IOException e) {
            this.OooOo00 = e;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.OooOOoo.read(bArr);
        } catch (IOException e) {
            this.OooOo00 = e;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return this.OooOOoo.read(bArr, i, i2);
        } catch (IOException e) {
            this.OooOo00 = e;
            return -1;
        }
    }
}
