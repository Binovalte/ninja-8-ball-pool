package com.ninja.engine;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class o0O0OOOO implements InterfaceC1367bq<String> {

    @InterfaceC1993ka
    public final BufferedReader OooO00o;

    public static final class OooO00o implements Iterator<String>, InterfaceC4855oooo0o0o {

        @InterfaceC0687Ja
        public String OooOOoo;
        public boolean OooOo00;

        public OooO00o() {
        }

        @Override // java.util.Iterator
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.OooOOoo;
            this.OooOOoo = null;
            C4897ooooo0.OooOOO0(str);
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.OooOOoo == null && !this.OooOo00) {
                String line = o0O0OOOO.this.OooO00o.readLine();
                this.OooOOoo = line;
                if (line == null) {
                    this.OooOo00 = true;
                }
            }
            return this.OooOOoo != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public o0O0OOOO(@InterfaceC1993ka BufferedReader bufferedReader) {
        C4897ooooo0.OooOOOo(bufferedReader, "reader");
        this.OooO00o = bufferedReader;
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<String> iterator() {
        return new OooO00o();
    }
}
