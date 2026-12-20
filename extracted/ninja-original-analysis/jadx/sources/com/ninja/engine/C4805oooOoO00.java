package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oooOoO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4805oooOoO00 implements Iterator<AbstractC4789oooOOOoo> {
    public final C4797oooOOoo OooOOoo;
    public final Object OooOo00;

    public C4805oooOoO00(Reader reader) {
        C4797oooOOoo c4797oooOOoo = new C4797oooOOoo(reader);
        this.OooOOoo = c4797oooOOoo;
        c4797oooOOoo.oo000o(true);
        this.OooOo00 = new Object();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public AbstractC4789oooOOOoo next() throws C4794oooOOoO {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        try {
            return Jv.OooO00o(this.OooOOoo);
        } catch (C4794oooOOoO e) {
            if (e.getCause() instanceof EOFException) {
                throw new NoSuchElementException();
            }
            throw e;
        } catch (OutOfMemoryError e2) {
            throw new C4794oooOOoO("Failed parsing JSON source to Json", e2);
        } catch (StackOverflowError e3) {
            throw new C4794oooOOoO("Failed parsing JSON source to Json", e3);
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        boolean z;
        synchronized (this.OooOo00) {
            try {
                try {
                    try {
                        z = this.OooOOoo.OooooOo() != EnumC4806oooOoO0O.END_DOCUMENT;
                    } catch (IOException e) {
                        throw new C4791oooOOo0(e);
                    }
                } catch (C5325v0 e2) {
                    throw new C4804oooOoO0(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    public C4805oooOoO00(String str) {
        this(new StringReader(str));
    }
}
