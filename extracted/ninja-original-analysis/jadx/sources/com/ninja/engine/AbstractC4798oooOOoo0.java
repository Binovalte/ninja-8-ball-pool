package com.ninja.engine;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oooOOoo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4798oooOOoo0 implements Closeable {
    public static final String[] OooOoO0 = new String[128];
    public int OooOOoo;
    public boolean OooOo;
    public boolean OooOo0o;
    public int[] OooOo00 = new int[32];
    public String[] OooOo0 = new String[32];
    public int[] OooOo0O = new int[32];

    /* JADX INFO: renamed from: com.ninja.engine.oooOOoo0$OooO00o */
    public static final class OooO00o {
        public final String[] OooO00o;
        public final C0443Ac OooO0O0;

        public OooO00o(String[] strArr, C0443Ac c0443Ac) {
            this.OooO00o = strArr;
            this.OooO0O0 = c0443Ac;
        }

        public static OooO00o OooO00o(String... strArr) {
            try {
                C2848o0Ooo00O[] c2848o0Ooo00OArr = new C2848o0Ooo00O[strArr.length];
                C2794o0Oo0Oo c2794o0Oo0Oo = new C2794o0Oo0Oo();
                for (int i = 0; i < strArr.length; i++) {
                    AbstractC4798oooOOoo0.OoooOO0(c2794o0Oo0Oo, strArr[i]);
                    c2794o0Oo0Oo.readByte();
                    c2848o0Ooo00OArr[i] = c2794o0Oo0Oo.ooOO();
                }
                return new OooO00o((String[]) strArr.clone(), C0443Ac.OooO0Oo(c2848o0Ooo00OArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooOOoo0$OooO0O0 */
    public enum OooO0O0 {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i = 0; i <= 31; i++) {
            OooOoO0[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = OooOoO0;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static AbstractC4798oooOOoo0 OooOoO0(InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0O) {
        return new C4809oooOoOO0(interfaceC2799o0Oo0o0O);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void OoooOO0(InterfaceC2798o0Oo0o00 interfaceC2798o0Oo0o00, String str) throws IOException {
        String str2;
        String[] strArr = OooOoO0;
        interfaceC2798o0Oo0o00.Oooo00o(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        interfaceC2798o0Oo0o00.Ooooooo(str, i, i2);
                    }
                    interfaceC2798o0Oo0o00.OoooOoo(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    interfaceC2798o0Oo0o00.Ooooooo(str, i, i2);
                }
                interfaceC2798o0Oo0o00.OoooOoo(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            interfaceC2798o0Oo0o00.Ooooooo(str, i, length);
        }
        interfaceC2798o0Oo0o00.Oooo00o(34);
    }

    public abstract void OooO0O0() throws IOException;

    public abstract void OooO0OO() throws IOException;

    public abstract void OooO0Oo() throws IOException;

    public abstract void OooO0o0() throws IOException;

    public final String OooO0oo() {
        return C4803oooOo000.OooO00o(this.OooOOoo, this.OooOo00, this.OooOo0, this.OooOo0O);
    }

    public abstract boolean OooOO0() throws IOException;

    public abstract boolean OooOO0O() throws IOException;

    public abstract double OooOO0o() throws IOException;

    public abstract int OooOOO0() throws IOException;

    public abstract String OooOOo() throws IOException;

    public abstract String OooOOoo() throws IOException;

    public abstract OooO0O0 OooOoOO() throws IOException;

    public final void OooOoo0(int i) {
        int i2 = this.OooOOoo;
        int[] iArr = this.OooOo00;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new C4787oooOOOo0("Nesting too deep at " + OooO0oo());
            }
            this.OooOo00 = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.OooOo0;
            this.OooOo0 = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.OooOo0O;
            this.OooOo0O = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.OooOo00;
        int i3 = this.OooOOoo;
        this.OooOOoo = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int Oooo0O0(OooO00o oooO00o) throws IOException;

    public abstract void Oooo0OO() throws IOException;

    public abstract void OoooO0O() throws IOException;

    public final C4792oooOOo00 o000oOoO(String str) throws C4792oooOOo00 {
        throw new C4792oooOOo00(str + " at path " + OooO0oo());
    }
}
