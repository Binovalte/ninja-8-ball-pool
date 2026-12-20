package com.ninja.engine;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oooOoOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4810oooOoOOO extends C4811oooOoOOo {
    public static final Writer Oooo00O = new OooO00o();
    public static final C4796oooOOoOo Oooo00o = new C4796oooOOoOo("closed");
    public final List<AbstractC4789oooOOOoo> OooOooO;
    public String OooOooo;
    public AbstractC4789oooOOOoo Oooo000;

    /* JADX INFO: renamed from: com.ninja.engine.oooOoOOO$OooO00o */
    public static class OooO00o extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public C4810oooOoOOO() {
        super(Oooo00O);
        this.OooOooO = new ArrayList();
        this.Oooo000 = C4793oooOOo0o.OooOOoo;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo OooO0OO() throws IOException {
        C4785oooOOOOo c4785oooOOOOo = new C4785oooOOOOo();
        o0OO00O(c4785oooOOOOo);
        this.OooOooO.add(c4785oooOOOOo);
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo OooO0Oo() throws IOException {
        C4790oooOOo c4790oooOOo = new C4790oooOOo();
        o0OO00O(c4790oooOOo);
        this.OooOooO.add(c4790oooOOo);
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo OooO0oo() throws IOException {
        if (this.OooOooO.isEmpty() || this.OooOooo != null) {
            throw new IllegalStateException();
        }
        if (!(o0Oo0oo() instanceof C4785oooOOOOo)) {
            throw new IllegalStateException();
        }
        List<AbstractC4789oooOOOoo> list = this.OooOooO;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo OooOO0() throws IOException {
        if (this.OooOooO.isEmpty() || this.OooOooo != null) {
            throw new IllegalStateException();
        }
        if (!(o0Oo0oo() instanceof C4790oooOOo)) {
            throw new IllegalStateException();
        }
        List<AbstractC4789oooOOOoo> list = this.OooOooO;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo OooOOoo(String str) throws IOException {
        if (this.OooOooO.isEmpty() || this.OooOooo != null) {
            throw new IllegalStateException();
        }
        if (!(o0Oo0oo() instanceof C4790oooOOo)) {
            throw new IllegalStateException();
        }
        this.OooOooo = str;
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo OooOoOO() throws IOException {
        o0OO00O(C4793oooOOo0o.OooOOoo);
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo OooooOo(double d) throws IOException {
        if (OooOOO0() || !(Double.isNaN(d) || Double.isInfinite(d))) {
            o0OO00O(new C4796oooOOoOo((Number) Double.valueOf(d)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d);
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo Oooooo(long j) throws IOException {
        o0OO00O(new C4796oooOOoOo((Number) Long.valueOf(j)));
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.OooOooO.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.OooOooO.add(Oooo00o);
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo o00Oo0(Boolean bool) throws IOException {
        if (bool == null) {
            return OooOoOO();
        }
        o0OO00O(new C4796oooOOoOo(bool));
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo o00o0O(Number number) throws IOException {
        if (number == null) {
            return OooOoOO();
        }
        if (!OooOOO0()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        o0OO00O(new C4796oooOOoOo(number));
        return this;
    }

    public AbstractC4789oooOOOoo o00oO0O() {
        if (this.OooOooO.isEmpty()) {
            return this.Oooo000;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.OooOooO);
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo o00ooo(String str) throws IOException {
        if (str == null) {
            return OooOoOO();
        }
        o0OO00O(new C4796oooOOoOo(str));
        return this;
    }

    public final void o0OO00O(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        if (this.OooOooo != null) {
            if (!abstractC4789oooOOOoo.OooOo00() || OooOO0O()) {
                ((C4790oooOOo) o0Oo0oo()).OooOo0o(this.OooOooo, abstractC4789oooOOOoo);
            }
            this.OooOooo = null;
            return;
        }
        if (this.OooOooO.isEmpty()) {
            this.Oooo000 = abstractC4789oooOOOoo;
            return;
        }
        AbstractC4789oooOOOoo abstractC4789oooOOOooO0Oo0oo = o0Oo0oo();
        if (!(abstractC4789oooOOOooO0Oo0oo instanceof C4785oooOOOOo)) {
            throw new IllegalStateException();
        }
        ((C4785oooOOOOo) abstractC4789oooOOOooO0Oo0oo).OooOo0o(abstractC4789oooOOOoo);
    }

    public final AbstractC4789oooOOOoo o0Oo0oo() {
        List<AbstractC4789oooOOOoo> list = this.OooOooO;
        return list.get(list.size() - 1);
    }

    @Override // com.ninja.engine.C4811oooOoOOo
    public C4811oooOoOOo oo000o(boolean z) throws IOException {
        o0OO00O(new C4796oooOOoOo(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.ninja.engine.C4811oooOoOOo, java.io.Flushable
    public void flush() throws IOException {
    }
}
