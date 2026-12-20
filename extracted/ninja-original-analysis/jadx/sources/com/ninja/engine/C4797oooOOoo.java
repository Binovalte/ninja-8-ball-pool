package com.ninja.engine;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: renamed from: com.ninja.engine.oooOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4797oooOOoo implements Closeable {
    public static final int Oooo = 6;
    public static final long Oooo0 = -922337203685477580L;
    public static final char[] Oooo00o = C4386oo0ooo0.OooOo0.toCharArray();
    public static final int Oooo0O0 = 0;
    public static final int Oooo0OO = 1;
    public static final int Oooo0o = 3;
    public static final int Oooo0o0 = 2;
    public static final int Oooo0oO = 4;
    public static final int Oooo0oo = 5;
    public static final int OoooO = 10;
    public static final int OoooO0 = 8;
    public static final int OoooO00 = 7;
    public static final int OoooO0O = 9;
    public static final int OoooOO0 = 11;
    public static final int OoooOOO = 13;
    public static final int OoooOOo = 14;
    public static final int OoooOo0 = 15;
    public static final int OoooOoO = 16;
    public static final int OoooOoo = 17;
    public static final int Ooooo00 = 0;
    public static final int Ooooo0o = 1;
    public static final int OooooO0 = 2;
    public static final int OooooOO = 3;
    public static final int OooooOo = 4;
    public static final int Oooooo = 6;
    public static final int Oooooo0 = 5;
    public static final int OoooooO = 7;
    public static final int o000oOoO = 12;
    public final Reader OooOOoo;
    public long OooOoOO;
    public String OooOoo;
    public int OooOoo0;
    public int[] OooOooO;
    public String[] Oooo000;
    public int[] Oooo00O;
    public boolean OooOo00 = false;
    public final char[] OooOo0 = new char[1024];
    public int OooOo0O = 0;
    public int OooOo0o = 0;
    public int OooOo = 0;
    public int OooOoO0 = 0;
    public int OooOoO = 0;
    public int OooOooo = 1;

    /* JADX INFO: renamed from: com.ninja.engine.oooOOoo$OooO00o */
    public static class OooO00o extends AbstractC4799oooOOooO {
        @Override // com.ninja.engine.AbstractC4799oooOOooO
        public void OooO00o(C4797oooOOoo c4797oooOOoo) throws IOException {
            int i;
            if (c4797oooOOoo instanceof C4807oooOoO0o) {
                ((C4807oooOoO0o) c4797oooOOoo).o0000O();
                return;
            }
            int iOooO0o0 = c4797oooOOoo.OooOoO;
            if (iOooO0o0 == 0) {
                iOooO0o0 = c4797oooOOoo.OooO0o0();
            }
            if (iOooO0o0 == 13) {
                i = 9;
            } else if (iOooO0o0 == 12) {
                i = 8;
            } else {
                if (iOooO0o0 != 14) {
                    throw new IllegalStateException("Expected a name but was " + c4797oooOOoo.OooooOo() + c4797oooOOoo.OooOoO0());
                }
                i = 10;
            }
            c4797oooOOoo.OooOoO = i;
        }
    }

    static {
        AbstractC4799oooOOooO.OooO00o = new OooO00o();
    }

    public C4797oooOOoo(Reader reader) {
        int[] iArr = new int[32];
        this.OooOooO = iArr;
        iArr[0] = 6;
        this.Oooo000 = new String[32];
        this.Oooo00O = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.OooOOoo = reader;
    }

    public void OooO00o() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 3) {
            o00o0O(1);
            this.Oooo00O[this.OooOooo - 1] = 0;
            this.OooOoO = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + OooooOo() + OooOoO0());
        }
    }

    public void OooO0O0() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 1) {
            o00o0O(3);
            this.OooOoO = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + OooooOo() + OooOoO0());
        }
    }

    public final void OooO0OO() throws IOException {
        if (!this.OooOo00) {
            throw o00000O("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    public final void OooO0Oo() throws IOException {
        OoooOO0(true);
        int i = this.OooOo0O - 1;
        this.OooOo0O = i;
        char[] cArr = Oooo00o;
        if (i + cArr.length > this.OooOo0o && !OooOO0O(cArr.length)) {
            return;
        }
        int i2 = 0;
        while (true) {
            char[] cArr2 = Oooo00o;
            if (i2 >= cArr2.length) {
                this.OooOo0O += cArr2.length;
                return;
            } else if (this.OooOo0[this.OooOo0O + i2] != cArr2[i2]) {
                return;
            } else {
                i2++;
            }
        }
    }

    public int OooO0o0() throws IOException {
        int i;
        int iOoooOO0;
        int[] iArr = this.OooOooO;
        int i2 = this.OooOooo;
        int i3 = iArr[i2 - 1];
        if (i3 == 1) {
            iArr[i2 - 1] = 2;
        } else {
            if (i3 != 2) {
                if (i3 == 3 || i3 == 5) {
                    iArr[i2 - 1] = 4;
                    if (i3 == 5 && (iOoooOO0 = OoooOO0(true)) != 44) {
                        if (iOoooOO0 != 59) {
                            if (iOoooOO0 != 125) {
                                throw o00000O("Unterminated object");
                            }
                            this.OooOoO = 2;
                            return 2;
                        }
                        OooO0OO();
                    }
                    int iOoooOO1 = OoooOO0(true);
                    if (iOoooOO1 == 34) {
                        i = 13;
                    } else if (iOoooOO1 == 39) {
                        OooO0OO();
                        i = 12;
                    } else {
                        if (iOoooOO1 == 125) {
                            if (i3 == 5) {
                                throw o00000O("Expected name");
                            }
                            this.OooOoO = 2;
                            return 2;
                        }
                        OooO0OO();
                        this.OooOo0O--;
                        if (!OooOOoo((char) iOoooOO1)) {
                            throw o00000O("Expected name");
                        }
                        i = 14;
                    }
                } else if (i3 == 4) {
                    iArr[i2 - 1] = 5;
                    int iOoooOO2 = OoooOO0(true);
                    if (iOoooOO2 != 58) {
                        if (iOoooOO2 != 61) {
                            throw o00000O("Expected ':'");
                        }
                        OooO0OO();
                        if (this.OooOo0O < this.OooOo0o || OooOO0O(1)) {
                            char[] cArr = this.OooOo0;
                            int i4 = this.OooOo0O;
                            if (cArr[i4] == '>') {
                                this.OooOo0O = i4 + 1;
                            }
                        }
                    }
                } else if (i3 == 6) {
                    if (this.OooOo00) {
                        OooO0Oo();
                    }
                    this.OooOooO[this.OooOooo - 1] = 7;
                } else if (i3 == 7) {
                    if (OoooOO0(false) == -1) {
                        i = 17;
                    } else {
                        OooO0OO();
                        this.OooOo0O--;
                    }
                } else if (i3 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                this.OooOoO = i;
                return i;
            }
            int iOoooOO3 = OoooOO0(true);
            if (iOoooOO3 != 44) {
                if (iOoooOO3 != 59) {
                    if (iOoooOO3 != 93) {
                        throw o00000O("Unterminated array");
                    }
                    this.OooOoO = 4;
                    return 4;
                }
                OooO0OO();
            }
        }
        int iOoooOO4 = OoooOO0(true);
        if (iOoooOO4 != 34) {
            if (iOoooOO4 == 39) {
                OooO0OO();
                this.OooOoO = 8;
                return 8;
            }
            if (iOoooOO4 != 44 && iOoooOO4 != 59) {
                if (iOoooOO4 == 91) {
                    this.OooOoO = 3;
                    return 3;
                }
                if (iOoooOO4 != 93) {
                    if (iOoooOO4 == 123) {
                        this.OooOoO = 1;
                        return 1;
                    }
                    this.OooOo0O--;
                    int iOooooo = Oooooo();
                    if (iOooooo != 0) {
                        return iOooooo;
                    }
                    int iO00Oo0 = o00Oo0();
                    if (iO00Oo0 != 0) {
                        return iO00Oo0;
                    }
                    if (!OooOOoo(this.OooOo0[this.OooOo0O])) {
                        throw o00000O("Expected value");
                    }
                    OooO0OO();
                    i = 10;
                } else if (i3 == 1) {
                    this.OooOoO = 4;
                    return 4;
                }
            }
            if (i3 != 1 && i3 != 2) {
                throw o00000O("Unexpected value");
            }
            OooO0OO();
            this.OooOo0O--;
            this.OooOoO = 7;
            return 7;
        }
        i = 9;
        this.OooOoO = i;
        return i;
    }

    public void OooO0oo() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + OooooOo() + OooOoO0());
        }
        int i = this.OooOooo;
        this.OooOooo = i - 1;
        int[] iArr = this.Oooo00O;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.OooOoO = 0;
    }

    public void OooOO0() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + OooooOo() + OooOoO0());
        }
        int i = this.OooOooo;
        int i2 = i - 1;
        this.OooOooo = i2;
        this.Oooo000[i2] = null;
        int[] iArr = this.Oooo00O;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.OooOoO = 0;
    }

    public final boolean OooOO0O(int i) throws IOException {
        int i2;
        int i3;
        char[] cArr = this.OooOo0;
        int i4 = this.OooOoO0;
        int i5 = this.OooOo0O;
        this.OooOoO0 = i4 - i5;
        int i6 = this.OooOo0o;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.OooOo0o = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.OooOo0o = 0;
        }
        this.OooOo0O = 0;
        do {
            Reader reader = this.OooOOoo;
            int i8 = this.OooOo0o;
            int i9 = reader.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.OooOo0o + i9;
            this.OooOo0o = i2;
            if (this.OooOo == 0 && (i3 = this.OooOoO0) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.OooOo0O++;
                this.OooOoO0 = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public String OooOO0o() {
        StringBuilder sb = new StringBuilder();
        sb.append(KC.OooO0OO);
        int i = this.OooOooo;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.OooOooO[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.Oooo00O[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.Oooo000[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public boolean OooOOO0() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        return (iOooO0o0 == 2 || iOooO0o0 == 4) ? false : true;
    }

    public final boolean OooOOo() {
        return this.OooOo00;
    }

    public final boolean OooOOoo(char c) throws IOException {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case androidx.constraintlayout.widget.OooO0o.o000Oo /* 93 */:
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        OooO0OO();
        return false;
    }

    public String OooOoO0() {
        return " at line " + (this.OooOo + 1) + " column " + ((this.OooOo0O - this.OooOoO0) + 1) + " path " + OooOO0o();
    }

    public boolean OooOoOO() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 5) {
            this.OooOoO = 0;
            int[] iArr = this.Oooo00O;
            int i = this.OooOooo - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iOooO0o0 == 6) {
            this.OooOoO = 0;
            int[] iArr2 = this.Oooo00O;
            int i2 = this.OooOooo - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + OooooOo() + OooOoO0());
    }

    public double OooOoo0() throws IOException {
        String strOoooOOO;
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 15) {
            this.OooOoO = 0;
            int[] iArr = this.Oooo00O;
            int i = this.OooOooo - 1;
            iArr[i] = iArr[i] + 1;
            return this.OooOoOO;
        }
        if (iOooO0o0 == 16) {
            this.OooOoo = new String(this.OooOo0, this.OooOo0O, this.OooOoo0);
            this.OooOo0O += this.OooOoo0;
        } else {
            if (iOooO0o0 == 8 || iOooO0o0 == 9) {
                strOoooOOO = OoooOOO(iOooO0o0 == 8 ? '\'' : KC.OooO0O0);
            } else if (iOooO0o0 == 10) {
                strOoooOOO = Ooooo0o();
            } else if (iOooO0o0 != 11) {
                throw new IllegalStateException("Expected a double but was " + OooooOo() + OooOoO0());
            }
            this.OooOoo = strOoooOOO;
        }
        this.OooOoO = 11;
        double d = Double.parseDouble(this.OooOoo);
        if (!this.OooOo00 && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new C5325v0("JSON forbids NaN and infinities: " + d + OooOoO0());
        }
        this.OooOoo = null;
        this.OooOoO = 0;
        int[] iArr2 = this.Oooo00O;
        int i2 = this.OooOooo - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public int Oooo0O0() throws IOException {
        String strOoooOOO;
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 15) {
            long j = this.OooOoOO;
            int i = (int) j;
            if (j == i) {
                this.OooOoO = 0;
                int[] iArr = this.Oooo00O;
                int i2 = this.OooOooo - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + this.OooOoOO + OooOoO0());
        }
        if (iOooO0o0 == 16) {
            this.OooOoo = new String(this.OooOo0, this.OooOo0O, this.OooOoo0);
            this.OooOo0O += this.OooOoo0;
        } else {
            if (iOooO0o0 != 8 && iOooO0o0 != 9 && iOooO0o0 != 10) {
                throw new IllegalStateException("Expected an int but was " + OooooOo() + OooOoO0());
            }
            if (iOooO0o0 == 10) {
                strOoooOOO = Ooooo0o();
            } else {
                strOoooOOO = OoooOOO(iOooO0o0 == 8 ? '\'' : KC.OooO0O0);
            }
            this.OooOoo = strOoooOOO;
            try {
                int i3 = Integer.parseInt(this.OooOoo);
                this.OooOoO = 0;
                int[] iArr2 = this.Oooo00O;
                int i4 = this.OooOooo - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.OooOoO = 11;
        double d = Double.parseDouble(this.OooOoo);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.OooOoo + OooOoO0());
        }
        this.OooOoo = null;
        this.OooOoO = 0;
        int[] iArr3 = this.Oooo00O;
        int i6 = this.OooOooo - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long Oooo0OO() throws IOException {
        String strOoooOOO;
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 15) {
            this.OooOoO = 0;
            int[] iArr = this.Oooo00O;
            int i = this.OooOooo - 1;
            iArr[i] = iArr[i] + 1;
            return this.OooOoOO;
        }
        if (iOooO0o0 == 16) {
            this.OooOoo = new String(this.OooOo0, this.OooOo0O, this.OooOoo0);
            this.OooOo0O += this.OooOoo0;
        } else {
            if (iOooO0o0 != 8 && iOooO0o0 != 9 && iOooO0o0 != 10) {
                throw new IllegalStateException("Expected a long but was " + OooooOo() + OooOoO0());
            }
            if (iOooO0o0 == 10) {
                strOoooOOO = Ooooo0o();
            } else {
                strOoooOOO = OoooOOO(iOooO0o0 == 8 ? '\'' : KC.OooO0O0);
            }
            this.OooOoo = strOoooOOO;
            try {
                long j = Long.parseLong(this.OooOoo);
                this.OooOoO = 0;
                int[] iArr2 = this.Oooo00O;
                int i2 = this.OooOooo - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.OooOoO = 11;
        double d = Double.parseDouble(this.OooOoo);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.OooOoo + OooOoO0());
        }
        this.OooOoo = null;
        this.OooOoO = 0;
        int[] iArr3 = this.Oooo00O;
        int i3 = this.OooOooo - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String OoooO0O() throws IOException {
        char c;
        String strOoooOOO;
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 14) {
            strOoooOOO = Ooooo0o();
        } else {
            if (iOooO0o0 == 12) {
                c = '\'';
            } else {
                if (iOooO0o0 != 13) {
                    throw new IllegalStateException("Expected a name but was " + OooooOo() + OooOoO0());
                }
                c = KC.OooO0O0;
            }
            strOoooOOO = OoooOOO(c);
        }
        this.OooOoO = 0;
        this.Oooo000[this.OooOooo - 1] = strOoooOOO;
        return strOoooOOO;
    }

    public final int OoooOO0(boolean z) throws IOException {
        int i;
        char c;
        char[] cArr = this.OooOo0;
        while (true) {
            int i2 = this.OooOo0O;
            while (true) {
                int i3 = this.OooOo0o;
                while (true) {
                    if (i2 == i3) {
                        this.OooOo0O = i2;
                        if (!OooOO0O(1)) {
                            if (!z) {
                                return -1;
                            }
                            throw new EOFException("End of input" + OooOoO0());
                        }
                        i2 = this.OooOo0O;
                        i3 = this.OooOo0o;
                    }
                    i = i2 + 1;
                    c = cArr[i2];
                    if (c == '\n') {
                        this.OooOo++;
                        this.OooOoO0 = i;
                    } else if (c == ' ' || c == '\r' || c == '\t') {
                    }
                    i2 = i;
                }
                if (c != '/') {
                    this.OooOo0O = i;
                    if (c != '#') {
                        return c;
                    }
                    OooO0OO();
                    break;
                }
                this.OooOo0O = i;
                if (i == i3) {
                    this.OooOo0O = i2;
                    boolean zOooOO0O = OooOO0O(2);
                    this.OooOo0O++;
                    if (!zOooOO0O) {
                        return c;
                    }
                }
                OooO0OO();
                int i4 = this.OooOo0O;
                char c2 = cArr[i4];
                if (c2 != '*') {
                    if (c2 == '/') {
                        this.OooOo0O = i4 + 1;
                        break;
                    }
                    return c;
                }
                this.OooOo0O = i4 + 1;
                if (!o00oO0O("*/")) {
                    throw o00000O("Unterminated comment");
                }
                i2 = this.OooOo0O + 2;
            }
            o0Oo0oo();
        }
    }

    public final String OoooOOO(char c) throws IOException {
        char[] cArr = this.OooOo0;
        StringBuilder sb = null;
        while (true) {
            int i = this.OooOo0O;
            int i2 = this.OooOo0o;
            while (true) {
                if (i >= i2) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max((i - i) * 2, 16));
                    }
                    sb.append(cArr, i, i - i);
                    this.OooOo0O = i;
                    if (OooOO0O(1)) {
                        break;
                    }
                    throw o00000O("Unterminated string");
                }
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.OooOo0O = i3;
                    int i4 = (i3 - i) - 1;
                    if (sb == null) {
                        return new String(cArr, i, i4);
                    }
                    sb.append(cArr, i, i4);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    this.OooOo0O = i3;
                    int i5 = i3 - i;
                    int i6 = i5 - 1;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i5 * 2, 16));
                    }
                    sb.append(cArr, i, i6);
                    sb.append(o00ooo());
                    break;
                }
                if (c2 == '\n') {
                    this.OooOo++;
                    this.OooOoO0 = i3;
                }
                i = i3;
            }
        }
    }

    public String OoooOo0() throws IOException {
        String str;
        char c;
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 10) {
            str = Ooooo0o();
        } else {
            if (iOooO0o0 == 8) {
                c = '\'';
            } else if (iOooO0o0 == 9) {
                c = KC.OooO0O0;
            } else if (iOooO0o0 == 11) {
                str = this.OooOoo;
                this.OooOoo = null;
            } else if (iOooO0o0 == 15) {
                str = Long.toString(this.OooOoOO);
            } else {
                if (iOooO0o0 != 16) {
                    throw new IllegalStateException("Expected a string but was " + OooooOo() + OooOoO0());
                }
                str = new String(this.OooOo0, this.OooOo0O, this.OooOoo0);
                this.OooOo0O += this.OooOoo0;
            }
            str = OoooOOO(c);
        }
        this.OooOoO = 0;
        int[] iArr = this.Oooo00O;
        int i = this.OooOooo - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String Ooooo0o() throws IOException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.OooOo0O;
                if (i3 + i2 < this.OooOo0o) {
                    char c = this.OooOo0[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case androidx.constraintlayout.widget.OooO0o.o000Oo /* 93 */:
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        OooO0OO();
                    }
                    i = i2;
                } else if (i2 >= this.OooOo0.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.OooOo0, this.OooOo0O, i2);
                    this.OooOo0O += i2;
                    if (!OooOO0O(1)) {
                    }
                } else if (!OooOO0O(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(this.OooOo0, this.OooOo0O, i);
                } else {
                    sb.append(this.OooOo0, this.OooOo0O, i);
                    string = sb.toString();
                }
                this.OooOo0O += i;
                return string;
            }
        }
    }

    public EnumC4806oooOoO0O OooooOo() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        switch (iOooO0o0) {
            case 1:
                return EnumC4806oooOoO0O.BEGIN_OBJECT;
            case 2:
                return EnumC4806oooOoO0O.END_OBJECT;
            case 3:
                return EnumC4806oooOoO0O.BEGIN_ARRAY;
            case 4:
                return EnumC4806oooOoO0O.END_ARRAY;
            case 5:
            case 6:
                return EnumC4806oooOoO0O.BOOLEAN;
            case 7:
                return EnumC4806oooOoO0O.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return EnumC4806oooOoO0O.STRING;
            case 12:
            case 13:
            case 14:
                return EnumC4806oooOoO0O.NAME;
            case 15:
            case 16:
                return EnumC4806oooOoO0O.NUMBER;
            case 17:
                return EnumC4806oooOoO0O.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final int Oooooo() throws IOException {
        String str;
        String str2;
        int i;
        char c = this.OooOo0[this.OooOo0O];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.OooOo0O + i2 >= this.OooOo0o && !OooOO0O(i2 + 1)) {
                return 0;
            }
            char c2 = this.OooOo0[this.OooOo0O + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.OooOo0O + length < this.OooOo0o || OooOO0O(length + 1)) && OooOOoo(this.OooOo0[this.OooOo0O + length])) {
            return 0;
        }
        this.OooOo0O += length;
        this.OooOoO = i;
        return i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOoO = 0;
        this.OooOooO[0] = 8;
        this.OooOooo = 1;
        this.OooOOoo.close();
    }

    public final IOException o00000O(String str) throws IOException {
        throw new C5325v0(str + OooOoO0());
    }

    public void o000oOoO() throws IOException {
        int iOooO0o0 = this.OooOoO;
        if (iOooO0o0 == 0) {
            iOooO0o0 = OooO0o0();
        }
        if (iOooO0o0 == 7) {
            this.OooOoO = 0;
            int[] iArr = this.Oooo00O;
            int i = this.OooOooo - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + OooooOo() + OooOoO0());
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:92:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:97:0x00ed  */
    public final int o00Oo0() throws IOException {
        char c;
        int i;
        char[] cArr = this.OooOo0;
        int i2 = this.OooOo0O;
        int i3 = this.OooOo0o;
        int i4 = 0;
        int i5 = 0;
        char c2 = 0;
        boolean z = true;
        long j = 0;
        boolean z2 = false;
        while (true) {
            if (i2 + i5 != i3) {
                c = cArr[i2 + i5];
                if (c != '+') {
                    if (c != 'E' || c == 'e') {
                        i4 = 0;
                        if (c2 == 2 && c2 != 4) {
                            return 0;
                        }
                        c2 = 5;
                    } else if (c == '-') {
                        i4 = 0;
                        if (c2 == 0) {
                            c2 = 1;
                            z2 = true;
                        } else if (c2 != 5) {
                            return 0;
                        }
                    } else if (c == '.') {
                        i4 = 0;
                        if (c2 != 2) {
                            return 0;
                        }
                        c2 = 3;
                    } else {
                        if (c < '0' || c > '9') {
                            if (!OooOOoo(c)) {
                                break;
                            }
                            return 0;
                        }
                        if (c2 == 1 || c2 == 0) {
                            j = -(c - '0');
                            i4 = 0;
                            c2 = 2;
                        } else {
                            if (c2 == 2) {
                                if (j == 0) {
                                    return 0;
                                }
                                long j2 = (10 * j) - ((long) (c - '0'));
                                z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                j = j2;
                            } else if (c2 == 3) {
                                i4 = 0;
                                c2 = 4;
                            } else if (c2 == 5 || c2 == 6) {
                                i4 = 0;
                                c2 = 7;
                            }
                            i4 = 0;
                        }
                    }
                    i5++;
                } else {
                    i4 = 0;
                    if (c2 != 5) {
                        return 0;
                    }
                }
                c2 = 6;
                i5++;
            } else {
                if (i5 == cArr.length) {
                    return i4;
                }
                if (!OooOO0O(i5 + 1)) {
                    break;
                }
                i2 = this.OooOo0O;
                i3 = this.OooOo0o;
                c = cArr[i2 + i5];
                if (c != '+') {
                    if (c != 'E') {
                        i4 = 0;
                        if (c2 == 2) {
                        }
                        c2 = 5;
                    } else {
                        i4 = 0;
                        if (c2 == 2) {
                        }
                        c2 = 5;
                    }
                    i5++;
                } else {
                    i4 = 0;
                    if (c2 != 5) {
                        return 0;
                    }
                }
                c2 = 6;
                i5++;
            }
        }
        if (c2 == 2 && z && ((j != Long.MIN_VALUE || z2) && (j != 0 || !z2))) {
            if (!z2) {
                j = -j;
            }
            this.OooOoOO = j;
            this.OooOo0O += i5;
            i = 15;
        } else {
            if (c2 != 2 && c2 != 4 && c2 != 7) {
                return 0;
            }
            this.OooOoo0 = i5;
            i = 16;
        }
        this.OooOoO = i;
        return i;
    }

    public final void o00o0O(int i) {
        int i2 = this.OooOooo;
        int[] iArr = this.OooOooO;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.Oooo00O, 0, iArr3, 0, this.OooOooo);
            System.arraycopy(this.Oooo000, 0, strArr, 0, this.OooOooo);
            this.OooOooO = iArr2;
            this.Oooo00O = iArr3;
            this.Oooo000 = strArr;
        }
        int[] iArr4 = this.OooOooO;
        int i3 = this.OooOooo;
        this.OooOooo = i3 + 1;
        iArr4[i3] = i;
    }

    public final boolean o00oO0O(String str) throws IOException {
        int length = str.length();
        while (true) {
            if (this.OooOo0O + length > this.OooOo0o && !OooOO0O(length)) {
                return false;
            }
            char[] cArr = this.OooOo0;
            int i = this.OooOo0O;
            if (cArr[i] != '\n') {
                for (int i2 = 0; i2 < length; i2++) {
                    if (this.OooOo0[this.OooOo0O + i2] == str.charAt(i2)) {
                    }
                }
                return true;
            }
            this.OooOo++;
            this.OooOoO0 = i + 1;
            this.OooOo0O++;
        }
    }

    public final void o00oO0o(char c) throws IOException {
        char[] cArr = this.OooOo0;
        while (true) {
            int i = this.OooOo0O;
            int i2 = this.OooOo0o;
            while (true) {
                if (i >= i2) {
                    this.OooOo0O = i;
                    if (!OooOO0O(1)) {
                        throw o00000O("Unterminated string");
                    }
                    break;
                }
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.OooOo0O = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.OooOo0O = i3;
                    o00ooo();
                    break;
                } else {
                    if (c2 == '\n') {
                        this.OooOo++;
                        this.OooOoO0 = i3;
                    }
                    i = i3;
                }
            }
        }
    }

    public final char o00ooo() throws IOException {
        int i;
        if (this.OooOo0O == this.OooOo0o && !OooOO0O(1)) {
            throw o00000O("Unterminated escape sequence");
        }
        char[] cArr = this.OooOo0;
        int i2 = this.OooOo0O;
        int i3 = i2 + 1;
        this.OooOo0O = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.OooOo++;
            this.OooOoO0 = i3;
        } else if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
            if (c == 'b') {
                return '\b';
            }
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c != 'u') {
                throw o00000O("Invalid escape sequence");
            }
            if (i2 + 5 > this.OooOo0o && !OooOO0O(4)) {
                throw o00000O("Unterminated escape sequence");
            }
            int i4 = this.OooOo0O;
            int i5 = i4 + 4;
            char c2 = 0;
            while (i4 < i5) {
                char c3 = this.OooOo0[i4];
                char c4 = (char) (c2 << 4);
                if (c3 >= '0' && c3 <= '9') {
                    i = c3 - '0';
                } else if (c3 >= 'a' && c3 <= 'f') {
                    i = c3 - 'W';
                } else {
                    if (c3 < 'A' || c3 > 'F') {
                        throw new NumberFormatException("\\u" + new String(this.OooOo0, this.OooOo0O, 4));
                    }
                    i = c3 - '7';
                }
                c2 = (char) (c4 + i);
                i4++;
            }
            this.OooOo0O += 4;
            return c2;
        }
        return c;
    }

    public final void o0OO00O() throws IOException {
        do {
            int i = 0;
            while (true) {
                int i2 = this.OooOo0O;
                if (i2 + i < this.OooOo0o) {
                    char c = this.OooOo0[i2 + i];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case androidx.constraintlayout.widget.OooO0o.o000Oo /* 93 */:
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        OooO0OO();
                    }
                    this.OooOo0O += i;
                    return;
                }
                this.OooOo0O = i2 + i;
            }
        } while (OooOO0O(1));
    }

    public final void o0Oo0oo() throws IOException {
        char c;
        do {
            if (this.OooOo0O >= this.OooOo0o && !OooOO0O(1)) {
                return;
            }
            char[] cArr = this.OooOo0;
            int i = this.OooOo0O;
            int i2 = i + 1;
            this.OooOo0O = i2;
            c = cArr[i];
            if (c == '\n') {
                this.OooOo++;
                this.OooOoO0 = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void oo000o(boolean z) {
        this.OooOo00 = z;
    }

    public void oo0o0Oo() throws IOException {
        char c;
        int i = 0;
        do {
            int iOooO0o0 = this.OooOoO;
            if (iOooO0o0 == 0) {
                iOooO0o0 = OooO0o0();
            }
            if (iOooO0o0 == 3) {
                o00o0O(1);
            } else {
                if (iOooO0o0 == 1) {
                    o00o0O(3);
                } else if (iOooO0o0 == 4 || iOooO0o0 == 2) {
                    this.OooOooo--;
                    i--;
                } else if (iOooO0o0 == 14 || iOooO0o0 == 10) {
                    o0OO00O();
                } else {
                    if (iOooO0o0 == 8 || iOooO0o0 == 12) {
                        c = '\'';
                    } else if (iOooO0o0 == 9 || iOooO0o0 == 13) {
                        c = KC.OooO0O0;
                    } else if (iOooO0o0 == 16) {
                        this.OooOo0O += this.OooOoo0;
                    }
                    o00oO0o(c);
                }
                this.OooOoO = 0;
            }
            i++;
            this.OooOoO = 0;
        } while (i != 0);
        int[] iArr = this.Oooo00O;
        int i2 = this.OooOooo;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.Oooo000[i2 - 1] = "null";
    }

    public String toString() {
        return getClass().getSimpleName() + OooOoO0();
    }
}
