package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class Jv {

    public static final class OooO00o extends Writer {
        public final Appendable OooOOoo;
        public final C0069OooO00o OooOo00 = new C0069OooO00o();

        /* JADX INFO: renamed from: com.ninja.engine.Jv$OooO00o$OooO00o, reason: collision with other inner class name */
        public static class C0069OooO00o implements CharSequence {
            public char[] OooOOoo;

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.OooOOoo[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.OooOOoo.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.OooOOoo, i, i2 - i);
            }
        }

        public OooO00o(Appendable appendable) {
            this.OooOOoo = appendable;
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.OooOOoo.append((char) i);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            C0069OooO00o c0069OooO00o = this.OooOo00;
            c0069OooO00o.OooOOoo = cArr;
            this.OooOOoo.append(c0069OooO00o, i, i2 + i);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }

    public Jv() {
        throw new UnsupportedOperationException();
    }

    public static AbstractC4789oooOOOoo OooO00o(C4797oooOOoo c4797oooOOoo) throws C4794oooOOoO {
        boolean z;
        try {
            try {
                c4797oooOOoo.OooooOo();
                z = false;
                try {
                    return SB.OoooOOo.OooO0o0(c4797oooOOoo);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return C4793oooOOo0o.OooOOoo;
                    }
                    throw new C4804oooOoO0(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (C5325v0 e3) {
            throw new C4804oooOoO0(e3);
        } catch (IOException e4) {
            throw new C4791oooOOo0(e4);
        } catch (NumberFormatException e5) {
            throw new C4804oooOoO0(e5);
        }
    }

    public static void OooO0O0(AbstractC4789oooOOOoo abstractC4789oooOOOoo, C4811oooOoOOo c4811oooOoOOo) throws IOException {
        SB.OoooOOo.OooO(c4811oooOoOOo, abstractC4789oooOOOoo);
    }

    public static Writer OooO0OO(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new OooO00o(appendable);
    }
}
