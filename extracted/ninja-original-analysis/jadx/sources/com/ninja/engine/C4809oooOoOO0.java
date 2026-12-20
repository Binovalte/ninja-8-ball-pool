package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oooOoOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4809oooOoOO0 extends AbstractC4798oooOOoo0 {
    public static final int Oooo = 4;
    public static final long Oooo000 = -922337203685477580L;
    public static final int Oooo0o = 1;
    public static final int Oooo0o0 = 0;
    public static final int Oooo0oO = 2;
    public static final int Oooo0oo = 3;
    public static final int OoooO = 8;
    public static final int OoooO0 = 6;
    public static final int OoooO00 = 5;
    public static final int OoooO0O = 7;
    public static final int OoooOO0 = 9;
    public static final int OoooOOO = 11;
    public static final int OoooOOo = 12;
    public static final int OoooOo0 = 13;
    public static final int OoooOoO = 14;
    public static final int OoooOoo = 15;
    public static final int Ooooo00 = 16;
    public static final int Ooooo0o = 17;
    public static final int OooooO0 = 18;
    public static final int OooooOO = 0;
    public static final int OooooOo = 1;
    public static final int Oooooo = 3;
    public static final int Oooooo0 = 2;
    public static final int OoooooO = 4;
    public static final int Ooooooo = 5;
    public static final int o000oOoO = 10;
    public static final int o0OoOo0 = 6;
    public static final int ooOO = 7;
    public final InterfaceC2799o0Oo0o0O OooOoO;
    public final C2794o0Oo0Oo OooOoOO;
    public long OooOoo;
    public int OooOoo0 = 0;
    public int OooOooO;

    @InterfaceC0711Ka
    public String OooOooo;
    public static final C2848o0Ooo00O Oooo00O = C2848o0Ooo00O.OooOOOO("'\\");
    public static final C2848o0Ooo00O Oooo00o = C2848o0Ooo00O.OooOOOO("\"\\");
    public static final C2848o0Ooo00O Oooo0 = C2848o0Ooo00O.OooOOOO("{}[]:, \n\t\r\f/\\;#=");
    public static final C2848o0Ooo00O Oooo0O0 = C2848o0Ooo00O.OooOOOO("\n\r");
    public static final C2848o0Ooo00O Oooo0OO = C2848o0Ooo00O.OooOOOO("*/");

    public C4809oooOoOO0(InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0O) {
        if (interfaceC2799o0Oo0o0O == null) {
            throw new NullPointerException("source == null");
        }
        this.OooOoO = interfaceC2799o0Oo0o0O;
        this.OooOoOO = interfaceC2799o0Oo0o0O.OooO0o();
        OooOoo0(6);
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public void OooO0O0() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 3) {
            OooOoo0(1);
            this.OooOo0O[this.OooOOoo - 1] = 0;
            this.OooOoo0 = 0;
        } else {
            throw new C4787oooOOOo0("Expected BEGIN_ARRAY but was " + OooOoOO() + " at path " + OooO0oo());
        }
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public void OooO0OO() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 1) {
            OooOoo0(3);
            this.OooOoo0 = 0;
            return;
        }
        throw new C4787oooOOOo0("Expected BEGIN_OBJECT but was " + OooOoOO() + " at path " + OooO0oo());
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public void OooO0Oo() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 != 4) {
            throw new C4787oooOOOo0("Expected END_ARRAY but was " + OooOoOO() + " at path " + OooO0oo());
        }
        int i = this.OooOOoo;
        this.OooOOoo = i - 1;
        int[] iArr = this.OooOo0O;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.OooOoo0 = 0;
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public void OooO0o0() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 != 2) {
            throw new C4787oooOOOo0("Expected END_OBJECT but was " + OooOoOO() + " at path " + OooO0oo());
        }
        int i = this.OooOOoo;
        int i2 = i - 1;
        this.OooOOoo = i2;
        this.OooOo0[i2] = null;
        int[] iArr = this.OooOo0O;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.OooOoo0 = 0;
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public boolean OooOO0() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        return (iOoooOo0 == 2 || iOoooOo0 == 4 || iOoooOo0 == 18) ? false : true;
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public boolean OooOO0O() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 5) {
            this.OooOoo0 = 0;
            int[] iArr = this.OooOo0O;
            int i = this.OooOOoo - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iOoooOo0 == 6) {
            this.OooOoo0 = 0;
            int[] iArr2 = this.OooOo0O;
            int i2 = this.OooOOoo - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new C4787oooOOOo0("Expected a boolean but was " + OooOoOO() + " at path " + OooO0oo());
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public double OooOO0o() throws IOException {
        String strO00ooo;
        C2848o0Ooo00O c2848o0Ooo00O;
        double d;
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 16) {
            this.OooOoo0 = 0;
            int[] iArr = this.OooOo0O;
            int i = this.OooOOoo - 1;
            iArr[i] = iArr[i] + 1;
            return this.OooOoo;
        }
        try {
            if (iOoooOo0 == 17) {
                strO00ooo = this.OooOoOO.OooOOo0(this.OooOooO);
            } else {
                if (iOoooOo0 != 9) {
                    if (iOoooOo0 == 8) {
                        c2848o0Ooo00O = Oooo00O;
                    } else if (iOoooOo0 == 10) {
                        strO00ooo = o00ooo();
                    } else if (iOoooOo0 != 11) {
                        throw new C4787oooOOOo0("Expected a double but was " + OooOoOO() + " at path " + OooO0oo());
                    }
                    this.OooOoo0 = 11;
                    d = Double.parseDouble(this.OooOooo);
                    if (this.OooOo0o && (Double.isNaN(d) || Double.isInfinite(d))) {
                        throw new C4792oooOOo00("JSON forbids NaN and infinities: " + d + " at path " + OooO0oo());
                    }
                    this.OooOooo = null;
                    this.OooOoo0 = 0;
                    int[] iArr2 = this.OooOo0O;
                    int i2 = this.OooOOoo - 1;
                    iArr2[i2] = iArr2[i2] + 1;
                    return d;
                }
                c2848o0Ooo00O = Oooo00o;
                strO00ooo = o00o0O(c2848o0Ooo00O);
            }
            d = Double.parseDouble(this.OooOooo);
            if (this.OooOo0o) {
            }
            this.OooOooo = null;
            this.OooOoo0 = 0;
            int[] iArr3 = this.OooOo0O;
            int i3 = this.OooOOoo - 1;
            iArr3[i3] = iArr3[i3] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new C4787oooOOOo0("Expected a double but was " + this.OooOooo + " at path " + OooO0oo());
        }
        this.OooOooo = strO00ooo;
        this.OooOoo0 = 11;
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public int OooOOO0() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 16) {
            long j = this.OooOoo;
            int i = (int) j;
            if (j == i) {
                this.OooOoo0 = 0;
                int[] iArr = this.OooOo0O;
                int i2 = this.OooOOoo - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new C4787oooOOOo0("Expected an int but was " + this.OooOoo + " at path " + OooO0oo());
        }
        if (iOoooOo0 == 17) {
            this.OooOooo = this.OooOoOO.OooOOo0(this.OooOooO);
        } else if (iOoooOo0 == 9 || iOoooOo0 == 8) {
            String strO00o0O = o00o0O(iOoooOo0 == 9 ? Oooo00o : Oooo00O);
            this.OooOooo = strO00o0O;
            try {
                int i3 = Integer.parseInt(strO00o0O);
                this.OooOoo0 = 0;
                int[] iArr2 = this.OooOo0O;
                int i4 = this.OooOOoo - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iOoooOo0 != 11) {
            throw new C4787oooOOOo0("Expected an int but was " + OooOoOO() + " at path " + OooO0oo());
        }
        this.OooOoo0 = 11;
        try {
            double d = Double.parseDouble(this.OooOooo);
            int i5 = (int) d;
            if (i5 == d) {
                this.OooOooo = null;
                this.OooOoo0 = 0;
                int[] iArr3 = this.OooOo0O;
                int i6 = this.OooOOoo - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new C4787oooOOOo0("Expected an int but was " + this.OooOooo + " at path " + OooO0oo());
        } catch (NumberFormatException unused2) {
            throw new C4787oooOOOo0("Expected an int but was " + this.OooOooo + " at path " + OooO0oo());
        }
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public String OooOOo() throws IOException {
        String strO00o0O;
        C2848o0Ooo00O c2848o0Ooo00O;
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 14) {
            strO00o0O = o00ooo();
        } else {
            if (iOoooOo0 == 13) {
                c2848o0Ooo00O = Oooo00o;
            } else if (iOoooOo0 == 12) {
                c2848o0Ooo00O = Oooo00O;
            } else {
                if (iOoooOo0 != 15) {
                    throw new C4787oooOOOo0("Expected a name but was " + OooOoOO() + " at path " + OooO0oo());
                }
                strO00o0O = this.OooOooo;
            }
            strO00o0O = o00o0O(c2848o0Ooo00O);
        }
        this.OooOoo0 = 0;
        this.OooOo0[this.OooOOoo - 1] = strO00o0O;
        return strO00o0O;
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public String OooOOoo() throws IOException {
        String strOooOOo0;
        C2848o0Ooo00O c2848o0Ooo00O;
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 10) {
            strOooOOo0 = o00ooo();
        } else {
            if (iOoooOo0 == 9) {
                c2848o0Ooo00O = Oooo00o;
            } else if (iOoooOo0 == 8) {
                c2848o0Ooo00O = Oooo00O;
            } else if (iOoooOo0 == 11) {
                strOooOOo0 = this.OooOooo;
                this.OooOooo = null;
            } else if (iOoooOo0 == 16) {
                strOooOOo0 = Long.toString(this.OooOoo);
            } else {
                if (iOoooOo0 != 17) {
                    throw new C4787oooOOOo0("Expected a string but was " + OooOoOO() + " at path " + OooO0oo());
                }
                strOooOOo0 = this.OooOoOO.OooOOo0(this.OooOooO);
            }
            strOooOOo0 = o00o0O(c2848o0Ooo00O);
        }
        this.OooOoo0 = 0;
        int[] iArr = this.OooOo0O;
        int i = this.OooOOoo - 1;
        iArr[i] = iArr[i] + 1;
        return strOooOOo0;
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public AbstractC4798oooOOoo0.OooO0O0 OooOoOO() throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        switch (iOoooOo0) {
            case 1:
                return AbstractC4798oooOOoo0.OooO0O0.BEGIN_OBJECT;
            case 2:
                return AbstractC4798oooOOoo0.OooO0O0.END_OBJECT;
            case 3:
                return AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY;
            case 4:
                return AbstractC4798oooOOoo0.OooO0O0.END_ARRAY;
            case 5:
            case 6:
                return AbstractC4798oooOOoo0.OooO0O0.BOOLEAN;
            case 7:
                return AbstractC4798oooOOoo0.OooO0O0.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return AbstractC4798oooOOoo0.OooO0O0.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return AbstractC4798oooOOoo0.OooO0O0.NAME;
            case 16:
            case 17:
                return AbstractC4798oooOOoo0.OooO0O0.NUMBER;
            case 18:
                return AbstractC4798oooOOoo0.OooO0O0.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public int Oooo0O0(AbstractC4798oooOOoo0.OooO00o oooO00o) throws IOException {
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 < 12 || iOoooOo0 > 15) {
            return -1;
        }
        if (iOoooOo0 == 15) {
            return Ooooo0o(this.OooOooo, oooO00o);
        }
        int iO0ooOoO = this.OooOoO.o0ooOoO(oooO00o.OooO0O0);
        if (iO0ooOoO != -1) {
            this.OooOoo0 = 0;
            this.OooOo0[this.OooOOoo - 1] = oooO00o.OooO00o[iO0ooOoO];
            return iO0ooOoO;
        }
        String str = this.OooOo0[this.OooOOoo - 1];
        String strOooOOo = OooOOo();
        int iOoooo0o = Ooooo0o(strOooOOo, oooO00o);
        if (iOoooo0o == -1) {
            this.OooOoo0 = 15;
            this.OooOooo = strOooOOo;
            this.OooOo0[this.OooOOoo - 1] = str;
        }
        return iOoooo0o;
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public void Oooo0OO() throws IOException {
        C2848o0Ooo00O c2848o0Ooo00O;
        if (this.OooOo) {
            throw new C4787oooOOOo0("Cannot skip unexpected " + OooOoOO() + " at " + OooO0oo());
        }
        int iOoooOo0 = this.OooOoo0;
        if (iOoooOo0 == 0) {
            iOoooOo0 = OoooOo0();
        }
        if (iOoooOo0 == 14) {
            o00000O();
        } else {
            if (iOoooOo0 == 13) {
                c2848o0Ooo00O = Oooo00o;
            } else if (iOoooOo0 == 12) {
                c2848o0Ooo00O = Oooo00O;
            } else if (iOoooOo0 != 15) {
                throw new C4787oooOOOo0("Expected a name but was " + OooOoOO() + " at path " + OooO0oo());
            }
            o0Oo0oo(c2848o0Ooo00O);
        }
        this.OooOoo0 = 0;
        this.OooOo0[this.OooOOoo - 1] = "null";
    }

    @Override // com.ninja.engine.AbstractC4798oooOOoo0
    public void OoooO0O() throws IOException {
        C2848o0Ooo00O c2848o0Ooo00O;
        if (this.OooOo) {
            throw new C4787oooOOOo0("Cannot skip unexpected " + OooOoOO() + " at " + OooO0oo());
        }
        int i = 0;
        do {
            int iOoooOo0 = this.OooOoo0;
            if (iOoooOo0 == 0) {
                iOoooOo0 = OoooOo0();
            }
            if (iOoooOo0 == 3) {
                OooOoo0(1);
            } else {
                if (iOoooOo0 == 1) {
                    OooOoo0(3);
                } else {
                    if (iOoooOo0 == 4) {
                        i--;
                        if (i < 0) {
                            throw new C4787oooOOOo0("Expected a value but was " + OooOoOO() + " at path " + OooO0oo());
                        }
                    } else if (iOoooOo0 == 2) {
                        i--;
                        if (i < 0) {
                            throw new C4787oooOOOo0("Expected a value but was " + OooOoOO() + " at path " + OooO0oo());
                        }
                    } else if (iOoooOo0 == 14 || iOoooOo0 == 10) {
                        o00000O();
                    } else {
                        if (iOoooOo0 == 9 || iOoooOo0 == 13) {
                            c2848o0Ooo00O = Oooo00o;
                        } else if (iOoooOo0 == 8 || iOoooOo0 == 12) {
                            c2848o0Ooo00O = Oooo00O;
                        } else if (iOoooOo0 == 17) {
                            this.OooOoOO.skip(this.OooOooO);
                        } else if (iOoooOo0 == 18) {
                            throw new C4787oooOOOo0("Expected a value but was " + OooOoOO() + " at path " + OooO0oo());
                        }
                        o0Oo0oo(c2848o0Ooo00O);
                    }
                    this.OooOOoo--;
                }
                this.OooOoo0 = 0;
            }
            i++;
            this.OooOoo0 = 0;
        } while (i != 0);
        int[] iArr = this.OooOo0O;
        int i2 = this.OooOOoo;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.OooOo0[i2 - 1] = "null";
    }

    public final void OoooOOO() throws IOException {
        if (!this.OooOo0o) {
            throw o000oOoO("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0161  */
    /* JADX WARN: Code duplicated, block: B:103:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0168  */
    /* JADX WARN: Code duplicated, block: B:105:0x016e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0173  */
    /* JADX WARN: Code duplicated, block: B:108:0x017f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0145  */
    /* JADX WARN: Code duplicated, block: B:94:0x014b  */
    /* JADX WARN: Code duplicated, block: B:96:0x014f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0153  */
    public final int OoooOo0() throws IOException {
        int iO00Oo0;
        int i;
        int[] iArr = this.OooOo00;
        int i2 = this.OooOOoo;
        int i3 = iArr[i2 - 1];
        if (i3 != 1) {
            if (i3 == 2) {
                int iO00Oo1 = o00Oo0(true);
                this.OooOoOO.readByte();
                if (iO00Oo1 != 44) {
                    if (iO00Oo1 != 59) {
                        if (iO00Oo1 != 93) {
                            throw o000oOoO("Unterminated array");
                        }
                        this.OooOoo0 = 4;
                        return 4;
                    }
                    OoooOOO();
                }
            } else if (i3 == 3 || i3 == 5) {
                iArr[i2 - 1] = 4;
                if (i3 == 5) {
                    int iO00Oo2 = o00Oo0(true);
                    this.OooOoOO.readByte();
                    if (iO00Oo2 == 44) {
                        iO00Oo0 = o00Oo0(true);
                        if (iO00Oo0 == 34) {
                            this.OooOoOO.readByte();
                            i = 13;
                        } else if (iO00Oo0 == 39) {
                            this.OooOoOO.readByte();
                            OoooOOO();
                            i = 12;
                        } else if (iO00Oo0 != 125) {
                            OoooOOO();
                            if (!Oooooo((char) iO00Oo0)) {
                                throw o000oOoO("Expected name");
                            }
                            i = 14;
                        } else {
                            if (i3 == 5) {
                                throw o000oOoO("Expected name");
                            }
                            this.OooOoOO.readByte();
                            i = 2;
                        }
                    } else {
                        if (iO00Oo2 == 59) {
                            OoooOOO();
                            iO00Oo0 = o00Oo0(true);
                            if (iO00Oo0 == 34) {
                                this.OooOoOO.readByte();
                                i = 13;
                            } else if (iO00Oo0 == 39) {
                                this.OooOoOO.readByte();
                                OoooOOO();
                                i = 12;
                            } else if (iO00Oo0 != 125) {
                                OoooOOO();
                                if (!Oooooo((char) iO00Oo0)) {
                                    throw o000oOoO("Expected name");
                                }
                                i = 14;
                            } else {
                                if (i3 == 5) {
                                    throw o000oOoO("Expected name");
                                }
                                this.OooOoOO.readByte();
                            }
                        } else if (iO00Oo2 != 125) {
                            throw o000oOoO("Unterminated object");
                        }
                        i = 2;
                    }
                } else {
                    iO00Oo0 = o00Oo0(true);
                    if (iO00Oo0 == 34) {
                        this.OooOoOO.readByte();
                        i = 13;
                    } else if (iO00Oo0 == 39) {
                        this.OooOoOO.readByte();
                        OoooOOO();
                        i = 12;
                    } else if (iO00Oo0 != 125) {
                        OoooOOO();
                        if (!Oooooo((char) iO00Oo0)) {
                            throw o000oOoO("Expected name");
                        }
                        i = 14;
                    } else {
                        if (i3 == 5) {
                            throw o000oOoO("Expected name");
                        }
                        this.OooOoOO.readByte();
                        i = 2;
                    }
                }
            } else if (i3 == 4) {
                iArr[i2 - 1] = 5;
                int iO00Oo3 = o00Oo0(true);
                this.OooOoOO.readByte();
                if (iO00Oo3 != 58) {
                    if (iO00Oo3 != 61) {
                        throw o000oOoO("Expected ':'");
                    }
                    OoooOOO();
                    if (this.OooOoO.o00Ooo(1L) && this.OooOoOO.Oooo0OO(0L) == 62) {
                        this.OooOoOO.readByte();
                    }
                }
            } else if (i3 == 6) {
                iArr[i2 - 1] = 7;
            } else if (i3 == 7) {
                if (o00Oo0(false) == -1) {
                    i = 18;
                } else {
                    OoooOOO();
                }
            } else if (i3 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
            this.OooOoo0 = i;
            return i;
        }
        iArr[i2 - 1] = 2;
        int iO00Oo4 = o00Oo0(true);
        if (iO00Oo4 != 34) {
            if (iO00Oo4 == 39) {
                OoooOOO();
                this.OooOoOO.readByte();
                this.OooOoo0 = 8;
                return 8;
            }
            if (iO00Oo4 != 44 && iO00Oo4 != 59) {
                if (iO00Oo4 == 91) {
                    this.OooOoOO.readByte();
                    this.OooOoo0 = 3;
                    return 3;
                }
                if (iO00Oo4 != 93) {
                    if (iO00Oo4 == 123) {
                        this.OooOoOO.readByte();
                        this.OooOoo0 = 1;
                        return 1;
                    }
                    int iOo000o = oo000o();
                    if (iOo000o != 0) {
                        return iOo000o;
                    }
                    int iO00oO0o = o00oO0o();
                    if (iO00oO0o != 0) {
                        return iO00oO0o;
                    }
                    if (!Oooooo(this.OooOoOO.Oooo0OO(0L))) {
                        throw o000oOoO("Expected value");
                    }
                    OoooOOO();
                    i = 10;
                } else if (i3 == 1) {
                    this.OooOoOO.readByte();
                    i = 4;
                }
            }
            if (i3 != 1 && i3 != 2) {
                throw o000oOoO("Unexpected value");
            }
            OoooOOO();
            this.OooOoo0 = 7;
            return 7;
        }
        this.OooOoOO.readByte();
        i = 9;
        this.OooOoo0 = i;
        return i;
    }

    public final int Ooooo0o(String str, AbstractC4798oooOOoo0.OooO00o oooO00o) {
        int length = oooO00o.OooO00o.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(oooO00o.OooO00o[i])) {
                this.OooOoo0 = 0;
                this.OooOo0[this.OooOOoo - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final int OooooOo(String str, AbstractC4798oooOOoo0.OooO00o oooO00o) {
        int length = oooO00o.OooO00o.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(oooO00o.OooO00o[i])) {
                this.OooOoo0 = 0;
                int[] iArr = this.OooOo0O;
                int i2 = this.OooOOoo - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
        }
        return -1;
    }

    public final boolean Oooooo(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case androidx.constraintlayout.widget.OooO0o.o000Oo /* 93 */:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        OoooOOO();
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOoo0 = 0;
        this.OooOo00[0] = 8;
        this.OooOOoo = 1;
        this.OooOoOO.OooO0OO();
        this.OooOoO.close();
    }

    public final void o00000O() throws IOException {
        long jO00000oO = this.OooOoO.o00000oO(Oooo0);
        C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOoOO;
        if (jO00000oO == -1) {
            jO00000oO = c2794o0Oo0Oo.o00000oo();
        }
        c2794o0Oo0Oo.skip(jO00000oO);
    }

    public final int o00Oo0(boolean z) throws IOException {
        int i;
        byte bOooo0OO;
        while (true) {
            while (true) {
                int i2 = i + 1;
                if (!this.OooOoO.o00Ooo(i2)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bOooo0OO = this.OooOoOO.Oooo0OO(i);
                i = (bOooo0OO == 10 || bOooo0OO == 32 || bOooo0OO == 13 || bOooo0OO == 9) ? i2 : 0;
            }
            this.OooOoOO.skip(i);
            if (bOooo0OO == 47) {
                if (!this.OooOoO.o00Ooo(2L)) {
                    return bOooo0OO;
                }
                OoooOOO();
                byte bOooo0OO2 = this.OooOoOO.Oooo0OO(1L);
                if (bOooo0OO2 == 42) {
                    this.OooOoOO.readByte();
                    this.OooOoOO.readByte();
                    if (!o0OO00O()) {
                        throw o000oOoO("Unterminated comment");
                    }
                } else {
                    if (bOooo0OO2 != 47) {
                        return bOooo0OO;
                    }
                    this.OooOoOO.readByte();
                    this.OooOoOO.readByte();
                }
            } else {
                if (bOooo0OO != 35) {
                    return bOooo0OO;
                }
                OoooOOO();
            }
            oo0o0Oo();
        }
    }

    public final String o00o0O(C2848o0Ooo00O c2848o0Ooo00O) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jO00000oO = this.OooOoO.o00000oO(c2848o0Ooo00O);
            if (jO00000oO == -1) {
                throw o000oOoO("Unterminated string");
            }
            if (this.OooOoOO.Oooo0OO(jO00000oO) != 92) {
                String strOooOOo0 = this.OooOoOO.OooOOo0(jO00000oO);
                if (sb == null) {
                    this.OooOoOO.readByte();
                    return strOooOOo0;
                }
                sb.append(strOooOOo0);
                this.OooOoOO.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.OooOoOO.OooOOo0(jO00000oO));
            this.OooOoOO.readByte();
            sb.append(o00oO0O());
        }
    }

    public final char o00oO0O() throws IOException {
        int i;
        if (!this.OooOoO.o00Ooo(1L)) {
            throw o000oOoO("Unterminated escape sequence");
        }
        byte b = this.OooOoOO.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.OooOo0o) {
                return (char) b;
            }
            throw o000oOoO("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.OooOoO.o00Ooo(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + OooO0oo());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bOooo0OO = this.OooOoOO.Oooo0OO(i2);
            char c2 = (char) (c << 4);
            if (bOooo0OO >= 48 && bOooo0OO <= 57) {
                i = bOooo0OO - 48;
            } else if (bOooo0OO >= 97 && bOooo0OO <= 102) {
                i = bOooo0OO - 87;
            } else {
                if (bOooo0OO < 65 || bOooo0OO > 70) {
                    throw o000oOoO("\\u" + this.OooOoOO.OooOOo0(4L));
                }
                i = bOooo0OO + C3854oOoOOo0o.o0O0o00;
            }
            c = (char) (c2 + i);
        }
        this.OooOoOO.skip(4L);
        return c;
    }

    public final int o00oO0o() throws IOException {
        int i;
        boolean z = true;
        long j = 0;
        int i2 = 0;
        char c = 0;
        boolean z2 = true;
        boolean z3 = false;
        while (true) {
            int i3 = i2 + 1;
            if (!this.OooOoO.o00Ooo(i3)) {
                break;
            }
            byte bOooo0OO = this.OooOoOO.Oooo0OO(i2);
            if (bOooo0OO != 43) {
                if (bOooo0OO == 69 || bOooo0OO == 101) {
                    if (c != 2 && c != 4) {
                        return 0;
                    }
                    c = 5;
                } else if (bOooo0OO != 45) {
                    if (bOooo0OO != 46) {
                        if (bOooo0OO < 48 || bOooo0OO > 57) {
                            if (!Oooooo(bOooo0OO)) {
                                break;
                            }
                            return 0;
                        }
                        if (c == z || c == 0) {
                            j = -(bOooo0OO - 48);
                            c = 2;
                        } else if (c == 2) {
                            if (j == 0) {
                                return 0;
                            }
                            long j2 = (10 * j) - ((long) (bOooo0OO - 48));
                            z2 &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                            j = j2;
                        } else if (c == 3) {
                            c = 4;
                        } else if (c == 5 || c == 6) {
                            c = 7;
                        }
                    } else {
                        if (c != 2) {
                            return 0;
                        }
                        c = 3;
                    }
                } else if (c == 0) {
                    c = 1;
                    z3 = true;
                } else if (c != 5) {
                    return 0;
                }
                i2 = i3;
                z = true;
            } else if (c != 5) {
                return 0;
            }
            c = 6;
            i2 = i3;
            z = true;
        }
        if (c == 2 && z2 && ((j != Long.MIN_VALUE || z3) && (j != 0 || !z3))) {
            if (!z3) {
                j = -j;
            }
            this.OooOoo = j;
            this.OooOoOO.skip(i2);
            i = 16;
        } else {
            if (c != 2 && c != 4 && c != 7) {
                return 0;
            }
            this.OooOooO = i2;
            i = 17;
        }
        this.OooOoo0 = i;
        return i;
    }

    public final String o00ooo() throws IOException {
        long jO00000oO = this.OooOoO.o00000oO(Oooo0);
        return jO00000oO != -1 ? this.OooOoOO.OooOOo0(jO00000oO) : this.OooOoOO.o000000();
    }

    public final boolean o0OO00O() throws IOException {
        InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0O = this.OooOoO;
        C2848o0Ooo00O c2848o0Ooo00O = Oooo0OO;
        long jO000000O = interfaceC2799o0Oo0o0O.o000000O(c2848o0Ooo00O);
        boolean z = jO000000O != -1;
        C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOoOO;
        c2794o0Oo0Oo.skip(z ? jO000000O + ((long) c2848o0Ooo00O.OoooO0()) : c2794o0Oo0Oo.o00000oo());
        return z;
    }

    public final void o0Oo0oo(C2848o0Ooo00O c2848o0Ooo00O) throws IOException {
        while (true) {
            long jO00000oO = this.OooOoO.o00000oO(c2848o0Ooo00O);
            if (jO00000oO == -1) {
                throw o000oOoO("Unterminated string");
            }
            if (this.OooOoOO.Oooo0OO(jO00000oO) != 92) {
                this.OooOoOO.skip(jO00000oO + 1);
                return;
            } else {
                this.OooOoOO.skip(jO00000oO + 1);
                o00oO0O();
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int oo000o() throws IOException {
        String str;
        String str2;
        int i;
        byte bOooo0OO = this.OooOoOO.Oooo0OO(0L);
        if (bOooo0OO == 116 || bOooo0OO == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (bOooo0OO == 102 || bOooo0OO == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (bOooo0OO != 110 && bOooo0OO != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.OooOoO.o00Ooo(i3)) {
                return 0;
            }
            byte bOooo0OO2 = this.OooOoOO.Oooo0OO(i2);
            if (bOooo0OO2 != str.charAt(i2) && bOooo0OO2 != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.OooOoO.o00Ooo(length + 1) && Oooooo(this.OooOoOO.Oooo0OO(length))) {
            return 0;
        }
        this.OooOoOO.skip(length);
        this.OooOoo0 = i;
        return i;
    }

    public final void oo0o0Oo() throws IOException {
        long jO00000oO = this.OooOoO.o00000oO(Oooo0O0);
        C2794o0Oo0Oo c2794o0Oo0Oo = this.OooOoOO;
        c2794o0Oo0Oo.skip(jO00000oO != -1 ? jO00000oO + 1 : c2794o0Oo0Oo.o00000oo());
    }

    public String toString() {
        return "JsonReader(" + this.OooOoO + C5333v7.OooO0Oo;
    }
}
