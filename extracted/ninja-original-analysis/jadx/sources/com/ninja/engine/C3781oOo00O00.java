package com.ninja.engine;

import java.io.Writer;

/* JADX INFO: renamed from: com.ninja.engine.oOo00O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3781oOo00O00 extends Writer {
    public final String OooOOoo;
    public StringBuilder OooOo00 = new StringBuilder(128);

    public C3781oOo00O00(String str) {
        this.OooOOoo = str;
    }

    public final void OooO00o() {
        if (this.OooOo00.length() > 0) {
            this.OooOo00.toString();
            StringBuilder sb = this.OooOo00;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OooO00o();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        OooO00o();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                OooO00o();
            } else {
                this.OooOo00.append(c);
            }
        }
    }
}
