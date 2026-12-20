package com.ninja.engine;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public abstract class PB<T> {

    public class OooO00o extends PB<T> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.PB
        public void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException {
            if (t == null) {
                c4811oooOoOOo.OooOoOO();
            } else {
                PB.this.OooO(c4811oooOoOOo, t);
            }
        }

        @Override // com.ninja.engine.PB
        public T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return (T) PB.this.OooO0o0(c4797oooOOoo);
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }
    }

    public abstract void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException;

    public final T OooO00o(Reader reader) throws IOException {
        return OooO0o0(new C4797oooOOoo(reader));
    }

    public final T OooO0O0(String str) throws IOException {
        return OooO00o(new StringReader(str));
    }

    public final T OooO0OO(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        try {
            return OooO0o0(new C4807oooOoO0o(abstractC4789oooOOOoo));
        } catch (IOException e) {
            throw new C4791oooOOo0(e);
        }
    }

    public final PB<T> OooO0Oo() {
        return new OooO00o();
    }

    public final String OooO0o(T t) {
        StringWriter stringWriter = new StringWriter();
        try {
            OooO0oO(stringWriter, t);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public abstract T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException;

    public final void OooO0oO(Writer writer, T t) throws IOException {
        OooO(new C4811oooOoOOo(writer), t);
    }

    public final AbstractC4789oooOOOoo OooO0oo(T t) {
        try {
            C4810oooOoOOO c4810oooOoOOO = new C4810oooOoOOO();
            OooO(c4810oooOoOOO, t);
            return c4810oooOoOOO.o00oO0O();
        } catch (IOException e) {
            throw new C4791oooOOo0(e);
        }
    }
}
