package com.ninja.engine;

import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oooOoO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4807oooOoO0o extends C4797oooOOoo {
    public static final Reader o00Oo0 = new OooO00o();
    public static final Object o00Ooo = new Object();
    public Object[] Ooooooo;
    public int[] o00O0O;
    public int o0OoOo0;
    public String[] ooOO;

    /* JADX INFO: renamed from: com.ninja.engine.oooOoO0o$OooO00o */
    public static class OooO00o extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    }

    public C4807oooOoO0o(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        super(o00Oo0);
        this.Ooooooo = new Object[32];
        this.o0OoOo0 = 0;
        this.ooOO = new String[32];
        this.o00O0O = new int[32];
        o0000OOo(abstractC4789oooOOOoo);
    }

    private String OooOoO0() {
        return " at path " + OooOO0o();
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public void OooO00o() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.BEGIN_ARRAY);
        o0000OOo(((C4785oooOOOOo) o00000oo()).iterator());
        this.o00O0O[this.o0OoOo0 - 1] = 0;
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public void OooO0O0() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.BEGIN_OBJECT);
        o0000OOo(((C4790oooOOo) o00000oo()).OooOooO().iterator());
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public void OooO0oo() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.END_ARRAY);
        o0000();
        o0000();
        int i = this.o0OoOo0;
        if (i > 0) {
            int[] iArr = this.o00O0O;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public void OooOO0() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.END_OBJECT);
        o0000();
        o0000();
        int i = this.o0OoOo0;
        if (i > 0) {
            int[] iArr = this.o00O0O;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public String OooOO0o() {
        StringBuilder sb = new StringBuilder();
        sb.append(KC.OooO0OO);
        int i = 0;
        while (i < this.o0OoOo0) {
            Object[] objArr = this.Ooooooo;
            Object obj = objArr[i];
            if (obj instanceof C4785oooOOOOo) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.o00O0O[i]);
                    sb.append(']');
                }
            } else if (obj instanceof C4790oooOOo) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String str = this.ooOO[i];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public boolean OooOOO0() throws IOException {
        EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = OooooOo();
        return (enumC4806oooOoO0OOooooOo == EnumC4806oooOoO0O.END_OBJECT || enumC4806oooOoO0OOooooOo == EnumC4806oooOoO0O.END_ARRAY) ? false : true;
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public boolean OooOoOO() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.BOOLEAN);
        boolean zOooO0Oo = ((C4796oooOOoOo) o0000()).OooO0Oo();
        int i = this.o0OoOo0;
        if (i > 0) {
            int[] iArr = this.o00O0O;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zOooO0Oo;
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public double OooOoo0() throws IOException {
        EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = OooooOo();
        EnumC4806oooOoO0O enumC4806oooOoO0O = EnumC4806oooOoO0O.NUMBER;
        if (enumC4806oooOoO0OOooooOo != enumC4806oooOoO0O && enumC4806oooOoO0OOooooOo != EnumC4806oooOoO0O.STRING) {
            throw new IllegalStateException("Expected " + enumC4806oooOoO0O + " but was " + enumC4806oooOoO0OOooooOo + OooOoO0());
        }
        double dOooO0oo = ((C4796oooOOoOo) o00000oo()).OooO0oo();
        if (!OooOOo() && (Double.isNaN(dOooO0oo) || Double.isInfinite(dOooO0oo))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dOooO0oo);
        }
        o0000();
        int i = this.o0OoOo0;
        if (i > 0) {
            int[] iArr = this.o00O0O;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dOooO0oo;
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public int Oooo0O0() throws IOException {
        EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = OooooOo();
        EnumC4806oooOoO0O enumC4806oooOoO0O = EnumC4806oooOoO0O.NUMBER;
        if (enumC4806oooOoO0OOooooOo != enumC4806oooOoO0O && enumC4806oooOoO0OOooooOo != EnumC4806oooOoO0O.STRING) {
            throw new IllegalStateException("Expected " + enumC4806oooOoO0O + " but was " + enumC4806oooOoO0OOooooOo + OooOoO0());
        }
        int iOooOO0 = ((C4796oooOOoOo) o00000oo()).OooOO0();
        o0000();
        int i = this.o0OoOo0;
        if (i > 0) {
            int[] iArr = this.o00O0O;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iOooOO0;
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public long Oooo0OO() throws IOException {
        EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = OooooOo();
        EnumC4806oooOoO0O enumC4806oooOoO0O = EnumC4806oooOoO0O.NUMBER;
        if (enumC4806oooOoO0OOooooOo != enumC4806oooOoO0O && enumC4806oooOoO0OOooooOo != EnumC4806oooOoO0O.STRING) {
            throw new IllegalStateException("Expected " + enumC4806oooOoO0O + " but was " + enumC4806oooOoO0OOooooOo + OooOoO0());
        }
        long jOooOOOO = ((C4796oooOOoOo) o00000oo()).OooOOOO();
        o0000();
        int i = this.o0OoOo0;
        if (i > 0) {
            int[] iArr = this.o00O0O;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jOooOOOO;
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public String OoooO0O() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) o00000oo()).next();
        String str = (String) entry.getKey();
        this.ooOO[this.o0OoOo0 - 1] = str;
        o0000OOo(entry.getValue());
        return str;
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public String OoooOo0() throws IOException {
        EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = OooooOo();
        EnumC4806oooOoO0O enumC4806oooOoO0O = EnumC4806oooOoO0O.STRING;
        if (enumC4806oooOoO0OOooooOo == enumC4806oooOoO0O || enumC4806oooOoO0OOooooOo == EnumC4806oooOoO0O.NUMBER) {
            String strOooOOo = ((C4796oooOOoOo) o0000()).OooOOo();
            int i = this.o0OoOo0;
            if (i > 0) {
                int[] iArr = this.o00O0O;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return strOooOOo;
        }
        throw new IllegalStateException("Expected " + enumC4806oooOoO0O + " but was " + enumC4806oooOoO0OOooooOo + OooOoO0());
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public EnumC4806oooOoO0O OooooOo() throws IOException {
        if (this.o0OoOo0 == 0) {
            return EnumC4806oooOoO0O.END_DOCUMENT;
        }
        Object objO00000oo = o00000oo();
        if (objO00000oo instanceof Iterator) {
            boolean z = this.Ooooooo[this.o0OoOo0 - 2] instanceof C4790oooOOo;
            Iterator it = (Iterator) objO00000oo;
            if (!it.hasNext()) {
                return z ? EnumC4806oooOoO0O.END_OBJECT : EnumC4806oooOoO0O.END_ARRAY;
            }
            if (z) {
                return EnumC4806oooOoO0O.NAME;
            }
            o0000OOo(it.next());
            return OooooOo();
        }
        if (objO00000oo instanceof C4790oooOOo) {
            return EnumC4806oooOoO0O.BEGIN_OBJECT;
        }
        if (objO00000oo instanceof C4785oooOOOOo) {
            return EnumC4806oooOoO0O.BEGIN_ARRAY;
        }
        if (!(objO00000oo instanceof C4796oooOOoOo)) {
            if (objO00000oo instanceof C4793oooOOo0o) {
                return EnumC4806oooOoO0O.NULL;
            }
            if (objO00000oo == o00Ooo) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        C4796oooOOoOo c4796oooOOoOo = (C4796oooOOoOo) objO00000oo;
        if (c4796oooOOoOo.OooOoo0()) {
            return EnumC4806oooOoO0O.STRING;
        }
        if (c4796oooOOoOo.OooOo()) {
            return EnumC4806oooOoO0O.BOOLEAN;
        }
        if (c4796oooOOoOo.OooOoO()) {
            return EnumC4806oooOoO0O.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // com.ninja.engine.C4797oooOOoo, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.Ooooooo = new Object[]{o00Ooo};
        this.o0OoOo0 = 1;
    }

    public final Object o0000() {
        Object[] objArr = this.Ooooooo;
        int i = this.o0OoOo0 - 1;
        this.o0OoOo0 = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final Object o00000oo() {
        return this.Ooooooo[this.o0OoOo0 - 1];
    }

    public void o0000O() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) o00000oo()).next();
        o0000OOo(entry.getValue());
        o0000OOo(new C4796oooOOoOo((String) entry.getKey()));
    }

    public final void o0000OOo(Object obj) {
        int i = this.o0OoOo0;
        Object[] objArr = this.Ooooooo;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.o00O0O, 0, iArr, 0, this.o0OoOo0);
            System.arraycopy(this.ooOO, 0, strArr, 0, this.o0OoOo0);
            this.Ooooooo = objArr2;
            this.o00O0O = iArr;
            this.ooOO = strArr;
        }
        Object[] objArr3 = this.Ooooooo;
        int i2 = this.o0OoOo0;
        this.o0OoOo0 = i2 + 1;
        objArr3[i2] = obj;
    }

    public final void o0000Ooo(EnumC4806oooOoO0O enumC4806oooOoO0O) throws IOException {
        if (OooooOo() == enumC4806oooOoO0O) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC4806oooOoO0O + " but was " + OooooOo() + OooOoO0());
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public void o000oOoO() throws IOException {
        o0000Ooo(EnumC4806oooOoO0O.NULL);
        o0000();
        int i = this.o0OoOo0;
        if (i > 0) {
            int[] iArr = this.o00O0O;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public void oo0o0Oo() throws IOException {
        if (OooooOo() == EnumC4806oooOoO0O.NAME) {
            OoooO0O();
            this.ooOO[this.o0OoOo0 - 2] = "null";
        } else {
            o0000();
            int i = this.o0OoOo0;
            if (i > 0) {
                this.ooOO[i - 1] = "null";
            }
        }
        int i2 = this.o0OoOo0;
        if (i2 > 0) {
            int[] iArr = this.o00O0O;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.ninja.engine.C4797oooOOoo
    public String toString() {
        return C4807oooOoO0o.class.getSimpleName();
    }
}
