package com.ninja.engine;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.ninja.engine.oOoooOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3996oOoooOO0 {
    public static final int OooO = 8;
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 3;
    public static final int OooO0o = 5;
    public static final int OooO0o0 = 4;
    public static final int OooO0oO = 6;
    public static final int OooO0oo = 7;
    public static final int OooOO0 = 9;
    public static final int OooOO0O = 10;
    public static final int OooOO0o = 11;
    public static final int OooOOO = 13;
    public static final int OooOOO0 = 12;
    public static final int OooOOOO = 14;
    public static final int OooOOOo = 15;
    public static final int OooOOo = 17;
    public static final int OooOOo0 = 16;
    public static final int OooOOoo = 18;
    public static final int OooOo = 23;
    public static final int OooOo0 = 20;
    public static final int OooOo00 = 19;
    public static final int OooOo0O = 21;
    public static final int OooOo0o = 22;
    public static final int OooOoO = 25;
    public static final int OooOoO0 = 24;
    public static final int OooOoOO = 26;
    public static final InterfaceC0782Mk OooOoo = new C2576o00oooo0(new byte[]{0}, 1);
    public static final int OooOoo0 = 36;
    public static final /* synthetic */ boolean OooOooO = false;

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO */
    public static class OooO extends OooOO0O {
        public static final OooO OooO0oO = new OooO(C3996oOoooOO0.OooOoo, 1, 1, 1);
        public final int OooO0o;

        public OooO(InterfaceC0782Mk interfaceC0782Mk, int i, int i2, int i3) {
            super(interfaceC0782Mk, i, i2);
            this.OooO0o = i3;
        }

        public static OooO OooO0o() {
            return OooO0oO;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooOO0O
        public C3999OooO0oO OooO0Oo(int i) {
            if (i >= OooO0O0()) {
                return C3999OooO0oO.OooO0o;
            }
            return new C3999OooO0oO(this.OooO00o, this.OooO0O0 + (i * this.OooO0OO), this.OooO0OO, 1, this.OooO0o);
        }

        public int OooO0oO() {
            return this.OooO0o;
        }

        public boolean OooO0oo() {
            return this == OooO0oO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO00o */
    public static class OooO00o extends AbstractC4000OooO0oo {
        public static final /* synthetic */ boolean OooO0o = false;
        public static final OooO00o OooO0o0 = new OooO00o(C3996oOoooOO0.OooOoo, 1, 1);

        public OooO00o(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
            super(interfaceC0782Mk, i, i2);
        }

        public static OooO00o OooO0Oo() {
            return OooO0o0;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooO0o
        public StringBuilder OooO00o(StringBuilder sb) {
            sb.append(KC.OooO0O0);
            sb.append(this.OooO00o.OooOO0O(this.OooO0O0, OooO0O0()));
            sb.append(KC.OooO0O0);
            return sb;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.AbstractC4000OooO0oo
        public /* bridge */ /* synthetic */ int OooO0O0() {
            return super.OooO0O0();
        }

        public ByteBuffer OooO0OO() {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.OooO00o.OooOO0());
            byteBufferWrap.position(this.OooO0O0);
            byteBufferWrap.limit(this.OooO0O0 + OooO0O0());
            return byteBufferWrap.asReadOnlyBuffer().slice();
        }

        public byte[] OooO0o() {
            int iOooO0O0 = OooO0O0();
            byte[] bArr = new byte[iOooO0O0];
            for (int i = 0; i < iOooO0O0; i++) {
                bArr[i] = this.OooO00o.get(this.OooO0O0 + i);
            }
            return bArr;
        }

        public byte OooO0o0(int i) {
            return this.OooO00o.get(this.OooO0O0 + i);
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooO0o
        public String toString() {
            return this.OooO00o.OooOO0O(this.OooO0O0, OooO0O0());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO0O0 */
    public static class OooO0O0 extends RuntimeException {
        public OooO0O0(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO0OO */
    public static class OooO0OO extends OooO0o {
        public static final OooO0OO OooO0Oo = new OooO0OO(C3996oOoooOO0.OooOoo, 0, 0);

        public OooO0OO(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
            super(interfaceC0782Mk, i, i2);
        }

        public static OooO0OO OooO0Oo() {
            return OooO0Oo;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooO0o
        public StringBuilder OooO00o(StringBuilder sb) {
            sb.append(toString());
            return sb;
        }

        public int OooO0OO(byte[] bArr) {
            byte b;
            byte b2;
            int i = this.OooO0O0;
            int i2 = 0;
            do {
                b = this.OooO00o.get(i);
                b2 = bArr[i2];
                if (b == 0) {
                    return b - b2;
                }
                i++;
                i2++;
                if (i2 == bArr.length) {
                    return b - b2;
                }
            } while (b == b2);
            return b - b2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof OooO0OO)) {
                return false;
            }
            OooO0OO oooO0OO = (OooO0OO) obj;
            return oooO0OO.OooO0O0 == this.OooO0O0 && oooO0OO.OooO0OO == this.OooO0OO;
        }

        public int hashCode() {
            return this.OooO0O0 ^ this.OooO0OO;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooO0o
        public String toString() {
            int i = this.OooO0O0;
            while (this.OooO00o.get(i) != 0) {
                i++;
            }
            int i2 = this.OooO0O0;
            return this.OooO00o.OooOO0O(i2, i - i2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO0Oo, reason: case insensitive filesystem */
    public static class C3997OooO0Oo {
        public final OooO OooO00o;

        public C3997OooO0Oo(OooO oooO) {
            this.OooO00o = oooO;
        }

        public OooO0OO OooO00o(int i) {
            if (i >= OooO0O0()) {
                return OooO0OO.OooO0Oo;
            }
            OooO oooO = this.OooO00o;
            int i2 = oooO.OooO0O0 + (i * oooO.OooO0OO);
            OooO oooO2 = this.OooO00o;
            InterfaceC0782Mk interfaceC0782Mk = oooO2.OooO00o;
            return new OooO0OO(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, i2, oooO2.OooO0OO), 1);
        }

        public int OooO0O0() {
            return this.OooO00o.OooO0O0();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 0; i < this.OooO00o.OooO0O0(); i++) {
                this.OooO00o.OooO0Oo(i).OooOoO(sb);
                if (i != this.OooO00o.OooO0O0() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO0o */
    public static abstract class OooO0o {
        public InterfaceC0782Mk OooO00o;
        public int OooO0O0;
        public int OooO0OO;

        public OooO0o(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
            this.OooO00o = interfaceC0782Mk;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
        }

        public abstract StringBuilder OooO00o(StringBuilder sb);

        public String toString() {
            return OooO00o(new StringBuilder(128)).toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO0o0, reason: case insensitive filesystem */
    public static class C3998OooO0o0 extends OooOO0O {
        public static final C3998OooO0o0 OooO0o = new C3998OooO0o0(C3996oOoooOO0.OooOoo, 1, 1);

        public C3998OooO0o0(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
            super(interfaceC0782Mk, i, i2);
        }

        public static C3998OooO0o0 OooO0oO() {
            return OooO0o;
        }

        public C3999OooO0oO OooO(byte[] bArr) {
            C3997OooO0Oo c3997OooO0OoOooOO0 = OooOO0();
            int iOooO0O0 = c3997OooO0OoOooOO0.OooO0O0();
            int iOooO0o = OooO0o(c3997OooO0OoOooOO0, bArr);
            return (iOooO0o < 0 || iOooO0o >= iOooO0O0) ? C3999OooO0oO.OooO0o : OooO0Oo(iOooO0o);
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooOO0O, com.ninja.engine.C3996oOoooOO0.OooO0o
        public StringBuilder OooO00o(StringBuilder sb) {
            sb.append("{ ");
            C3997OooO0Oo c3997OooO0OoOooOO0 = OooOO0();
            int iOooO0O0 = OooO0O0();
            OooOO0O OooOO0O = OooOO0O();
            for (int i = 0; i < iOooO0O0; i++) {
                sb.append(KC.OooO0O0);
                sb.append(c3997OooO0OoOooOO0.OooO00o(i).toString());
                sb.append("\" : ");
                sb.append(OooOO0O.OooO0Oo(i).toString());
                if (i != iOooO0O0 - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" }");
            return sb;
        }

        public final int OooO0o(C3997OooO0Oo c3997OooO0Oo, byte[] bArr) {
            int iOooO0O0 = c3997OooO0Oo.OooO0O0() - 1;
            int i = 0;
            while (i <= iOooO0O0) {
                int i2 = (i + iOooO0O0) >>> 1;
                int iOooO0OO = c3997OooO0Oo.OooO00o(i2).OooO0OO(bArr);
                if (iOooO0OO < 0) {
                    i = i2 + 1;
                } else {
                    if (iOooO0OO <= 0) {
                        return i2;
                    }
                    iOooO0O0 = i2 - 1;
                }
            }
            return -(i + 1);
        }

        public C3999OooO0oO OooO0oo(String str) {
            return OooO(str.getBytes(StandardCharsets.UTF_8));
        }

        public C3997OooO0Oo OooOO0() {
            int i = this.OooO0O0 - (this.OooO0OO * 3);
            InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
            int iOooO = C3996oOoooOO0.OooO(interfaceC0782Mk, i, this.OooO0OO);
            InterfaceC0782Mk interfaceC0782Mk2 = this.OooO00o;
            int i2 = this.OooO0OO;
            return new C3997OooO0Oo(new OooO(interfaceC0782Mk, iOooO, C3996oOoooOO0.OooOOO(interfaceC0782Mk2, i + i2, i2), 4));
        }

        public OooOO0O OooOO0O() {
            return new OooOO0O(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO0oO, reason: case insensitive filesystem */
    public static class C3999OooO0oO {
        public static final C3999OooO0oO OooO0o = new C3999OooO0oO(C3996oOoooOO0.OooOoo, 0, 1, 0);
        public InterfaceC0782Mk OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o0;

        public C3999OooO0oO(InterfaceC0782Mk interfaceC0782Mk, int i, int i2, int i3) {
            this(interfaceC0782Mk, i, i2, 1 << (i3 & 3), i3 >> 2);
        }

        public String OooO() {
            if (OooOo0O()) {
                int iOooO = C3996oOoooOO0.OooO(this.OooO00o, this.OooO0O0, this.OooO0OO);
                InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
                int i = this.OooO0Oo;
                return this.OooO00o.OooOO0O(iOooO, (int) C3996oOoooOO0.OooOOOo(interfaceC0782Mk, iOooO - i, i));
            }
            if (!OooOOo()) {
                return "";
            }
            int iOooO2 = C3996oOoooOO0.OooO(this.OooO00o, this.OooO0O0, this.OooO0Oo);
            int i2 = iOooO2;
            while (this.OooO00o.get(i2) != 0) {
                i2++;
            }
            return this.OooO00o.OooOO0O(iOooO2, i2 - iOooO2);
        }

        public OooO00o OooO0O0() {
            if (!OooOOO0() && !OooOo0O()) {
                return OooO00o.OooO0Oo();
            }
            InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
            return new OooO00o(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
        }

        public boolean OooO0OO() {
            if (OooOOO()) {
                return this.OooO00o.get(this.OooO0O0) != 0;
            }
            return OooOO0() != 0;
        }

        public double OooO0Oo() {
            int i = this.OooO0o0;
            if (i == 3) {
                return C3996oOoooOO0.OooOOO0(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 1) {
                return C3996oOoooOO0.OooOOO(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i != 2) {
                if (i == 5) {
                    return Double.parseDouble(OooO());
                }
                if (i == 6) {
                    InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
                    return C3996oOoooOO0.OooOOO(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
                }
                if (i == 7) {
                    InterfaceC0782Mk interfaceC0782Mk2 = this.OooO00o;
                    return C3996oOoooOO0.OooOOOo(interfaceC0782Mk2, C3996oOoooOO0.OooO(interfaceC0782Mk2, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
                }
                if (i == 8) {
                    InterfaceC0782Mk interfaceC0782Mk3 = this.OooO00o;
                    return C3996oOoooOO0.OooOOO0(interfaceC0782Mk3, C3996oOoooOO0.OooO(interfaceC0782Mk3, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
                }
                if (i == 10) {
                    return OooOO0O().OooO0O0();
                }
                if (i != 26) {
                    return 0.0d;
                }
            }
            return C3996oOoooOO0.OooOOOo(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }

        public OooO0OO OooO0o() {
            if (!OooOOo()) {
                return OooO0OO.OooO0Oo();
            }
            InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
            return new OooO0OO(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
        }

        public int OooO0o0() {
            InterfaceC0782Mk interfaceC0782Mk;
            int iOooO;
            int i = this.OooO0o0;
            if (i == 1) {
                return C3996oOoooOO0.OooOOO(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 2) {
                interfaceC0782Mk = this.OooO00o;
                iOooO = this.OooO0O0;
            } else {
                if (i == 3) {
                    return (int) C3996oOoooOO0.OooOOO0(this.OooO00o, this.OooO0O0, this.OooO0OO);
                }
                if (i == 5) {
                    return Integer.parseInt(OooO());
                }
                if (i == 6) {
                    InterfaceC0782Mk interfaceC0782Mk2 = this.OooO00o;
                    return C3996oOoooOO0.OooOOO(interfaceC0782Mk2, C3996oOoooOO0.OooO(interfaceC0782Mk2, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
                }
                if (i != 7) {
                    if (i == 8) {
                        InterfaceC0782Mk interfaceC0782Mk3 = this.OooO00o;
                        return (int) C3996oOoooOO0.OooOOO0(interfaceC0782Mk3, C3996oOoooOO0.OooO(interfaceC0782Mk3, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
                    }
                    if (i == 10) {
                        return OooOO0O().OooO0O0();
                    }
                    if (i != 26) {
                        return 0;
                    }
                    return C3996oOoooOO0.OooOOO(this.OooO00o, this.OooO0O0, this.OooO0OO);
                }
                interfaceC0782Mk = this.OooO00o;
                iOooO = C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO);
            }
            return (int) C3996oOoooOO0.OooOOOo(interfaceC0782Mk, iOooO, this.OooO0OO);
        }

        public long OooO0oO() {
            int i = this.OooO0o0;
            if (i == 1) {
                return C3996oOoooOO0.OooOOOO(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 2) {
                return C3996oOoooOO0.OooOOOo(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 3) {
                return (long) C3996oOoooOO0.OooOOO0(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 5) {
                try {
                    return Long.parseLong(OooO());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i == 6) {
                InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
                return C3996oOoooOO0.OooOOOO(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
            }
            if (i == 7) {
                InterfaceC0782Mk interfaceC0782Mk2 = this.OooO00o;
                return C3996oOoooOO0.OooOOOo(interfaceC0782Mk2, C3996oOoooOO0.OooO(interfaceC0782Mk2, this.OooO0O0, this.OooO0OO), this.OooO0OO);
            }
            if (i == 8) {
                InterfaceC0782Mk interfaceC0782Mk3 = this.OooO00o;
                return (long) C3996oOoooOO0.OooOOO0(interfaceC0782Mk3, C3996oOoooOO0.OooO(interfaceC0782Mk3, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
            }
            if (i == 10) {
                return OooOO0O().OooO0O0();
            }
            if (i != 26) {
                return 0L;
            }
            return C3996oOoooOO0.OooOOO(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }

        public C3998OooO0o0 OooO0oo() {
            if (!OooOOoo()) {
                return C3998OooO0o0.OooO0oO();
            }
            InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
            return new C3998OooO0o0(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
        }

        public long OooOO0() {
            int i = this.OooO0o0;
            if (i == 2) {
                return C3996oOoooOO0.OooOOOo(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 1) {
                return C3996oOoooOO0.OooOOOO(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 3) {
                return (long) C3996oOoooOO0.OooOOO0(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 10) {
                return OooOO0O().OooO0O0();
            }
            if (i == 26) {
                return C3996oOoooOO0.OooOOO(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }
            if (i == 5) {
                return Long.parseLong(OooO());
            }
            if (i == 6) {
                InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
                return C3996oOoooOO0.OooOOOO(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
            }
            if (i == 7) {
                InterfaceC0782Mk interfaceC0782Mk2 = this.OooO00o;
                return C3996oOoooOO0.OooOOOo(interfaceC0782Mk2, C3996oOoooOO0.OooO(interfaceC0782Mk2, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
            }
            if (i != 8) {
                return 0L;
            }
            InterfaceC0782Mk interfaceC0782Mk3 = this.OooO00o;
            return (long) C3996oOoooOO0.OooOOO0(interfaceC0782Mk3, C3996oOoooOO0.OooO(interfaceC0782Mk3, this.OooO0O0, this.OooO0OO), this.OooO0OO);
        }

        public OooOO0O OooOO0O() {
            if (OooOoO0()) {
                InterfaceC0782Mk interfaceC0782Mk = this.OooO00o;
                return new OooOO0O(interfaceC0782Mk, C3996oOoooOO0.OooO(interfaceC0782Mk, this.OooO0O0, this.OooO0OO), this.OooO0Oo);
            }
            int i = this.OooO0o0;
            if (i == 15) {
                InterfaceC0782Mk interfaceC0782Mk2 = this.OooO00o;
                return new OooO(interfaceC0782Mk2, C3996oOoooOO0.OooO(interfaceC0782Mk2, this.OooO0O0, this.OooO0OO), this.OooO0Oo, 4);
            }
            if (!C3996oOoooOO0.OooOO0O(i)) {
                return OooOO0O.OooO0OO();
            }
            InterfaceC0782Mk interfaceC0782Mk3 = this.OooO00o;
            return new OooO(interfaceC0782Mk3, C3996oOoooOO0.OooO(interfaceC0782Mk3, this.OooO0O0, this.OooO0OO), this.OooO0Oo, C3996oOoooOO0.OooOOo(this.OooO0o0));
        }

        public int OooOO0o() {
            return this.OooO0o0;
        }

        public boolean OooOOO() {
            return this.OooO0o0 == 26;
        }

        public boolean OooOOO0() {
            return this.OooO0o0 == 25;
        }

        public boolean OooOOOO() {
            int i = this.OooO0o0;
            return i == 3 || i == 8;
        }

        public boolean OooOOOo() {
            int i = this.OooO0o0;
            return i == 1 || i == 6;
        }

        public boolean OooOOo() {
            return this.OooO0o0 == 4;
        }

        public boolean OooOOo0() {
            return OooOOOo() || OooOo();
        }

        public boolean OooOOoo() {
            return this.OooO0o0 == 9;
        }

        public boolean OooOo() {
            int i = this.OooO0o0;
            return i == 2 || i == 7;
        }

        public boolean OooOo0() {
            return OooOOo0() || OooOOOO();
        }

        public boolean OooOo00() {
            return this.OooO0o0 == 0;
        }

        public boolean OooOo0O() {
            return this.OooO0o0 == 5;
        }

        public boolean OooOo0o() {
            return C3996oOoooOO0.OooOO0O(this.OooO0o0);
        }

        public StringBuilder OooOoO(StringBuilder sb) {
            int i = this.OooO0o0;
            if (i != 36) {
                switch (i) {
                    case 0:
                        sb.append("null");
                        return sb;
                    case 1:
                    case 6:
                        sb.append(OooO0oO());
                        return sb;
                    case 2:
                    case 7:
                        sb.append(OooOO0());
                        return sb;
                    case 3:
                    case 8:
                        sb.append(OooO0Oo());
                        return sb;
                    case 4:
                        OooO0OO oooO0OOOooO0o = OooO0o();
                        sb.append(KC.OooO0O0);
                        StringBuilder sbOooO00o = oooO0OOOooO0o.OooO00o(sb);
                        sbOooO00o.append(KC.OooO0O0);
                        return sbOooO00o;
                    case 5:
                        sb.append(KC.OooO0O0);
                        sb.append(OooO());
                        sb.append(KC.OooO0O0);
                        return sb;
                    case 9:
                        return OooO0oo().OooO00o(sb);
                    case 10:
                        return OooOO0O().OooO00o(sb);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new OooO0O0("not_implemented:" + this.OooO0o0);
                    case 25:
                        return OooO0O0().OooO00o(sb);
                    case 26:
                        sb.append(OooO0OO());
                        return sb;
                    default:
                        return sb;
                }
            }
            sb.append(OooOO0O());
            return sb;
        }

        public boolean OooOoO0() {
            int i = this.OooO0o0;
            return i == 10 || i == 9;
        }

        public String toString() {
            return OooOoO(new StringBuilder(128)).toString();
        }

        public C3999OooO0oO(InterfaceC0782Mk interfaceC0782Mk, int i, int i2, int i3, int i4) {
            this.OooO00o = interfaceC0782Mk;
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i3;
            this.OooO0o0 = i4;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooO0oo, reason: case insensitive filesystem */
    public static abstract class AbstractC4000OooO0oo extends OooO0o {
        public final int OooO0Oo;

        public AbstractC4000OooO0oo(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
            super(interfaceC0782Mk, i, i2);
            this.OooO0Oo = C3996oOoooOO0.OooOOO(this.OooO00o, i - i2, i2);
        }

        public int OooO0O0() {
            return this.OooO0Oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooOO0 */
    public static class OooOO0 {
        public static int OooO00o(byte b) {
            return b & 255;
        }

        public static long OooO0O0(int i) {
            return ((long) i) & 4294967295L;
        }

        public static int OooO0OO(short s) {
            return s & MD.OooOo0O;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoooOO0$OooOO0O */
    public static class OooOO0O extends AbstractC4000OooO0oo {
        public static final OooOO0O OooO0o0 = new OooOO0O(C3996oOoooOO0.OooOoo, 1, 1);

        public OooOO0O(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
            super(interfaceC0782Mk, i, i2);
        }

        public static OooOO0O OooO0OO() {
            return OooO0o0;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooO0o
        public StringBuilder OooO00o(StringBuilder sb) {
            sb.append("[ ");
            int iOooO0O0 = OooO0O0();
            for (int i = 0; i < iOooO0O0; i++) {
                OooO0Oo(i).OooOoO(sb);
                if (i != iOooO0O0 - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" ]");
            return sb;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.AbstractC4000OooO0oo
        public /* bridge */ /* synthetic */ int OooO0O0() {
            return super.OooO0O0();
        }

        public C3999OooO0oO OooO0Oo(int i) {
            long jOooO0O0 = OooO0O0();
            long j = i;
            if (j >= jOooO0O0) {
                return C3999OooO0oO.OooO0o;
            }
            return new C3999OooO0oO(this.OooO00o, this.OooO0O0 + (i * this.OooO0OO), this.OooO0OO, OooOO0.OooO00o(this.OooO00o.get((int) (((long) this.OooO0O0) + (jOooO0O0 * ((long) this.OooO0OO)) + j))));
        }

        public boolean OooO0o0() {
            return this == OooO0o0;
        }

        @Override // com.ninja.engine.C3996oOoooOO0.OooO0o
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    public static int OooO(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
        return (int) (((long) i) - OooOOOo(interfaceC0782Mk, i, i2));
    }

    public static C3999OooO0oO OooO0oO(InterfaceC0782Mk interfaceC0782Mk) {
        int iOooO00o = interfaceC0782Mk.OooO00o();
        byte b = interfaceC0782Mk.get(iOooO00o - 1);
        int i = iOooO00o - 2;
        return new C3999OooO0oO(interfaceC0782Mk, i - b, b, OooOO0.OooO00o(interfaceC0782Mk.get(i)));
    }

    @Deprecated
    public static C3999OooO0oO OooO0oo(ByteBuffer byteBuffer) {
        return OooO0oO(byteBuffer.hasArray() ? new C2576o00oooo0(byteBuffer.array(), byteBuffer.limit()) : new C3088o0ooOOoo(byteBuffer));
    }

    public static boolean OooOO0(int i) {
        return i <= 3 || i == 26;
    }

    public static boolean OooOO0O(int i) {
        return (i >= 11 && i <= 15) || i == 36;
    }

    public static boolean OooOO0o(int i) {
        return (i >= 1 && i <= 4) || i == 26;
    }

    public static int OooOOO(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
        return (int) OooOOOO(interfaceC0782Mk, i, i2);
    }

    public static double OooOOO0(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
        if (i2 == 4) {
            return interfaceC0782Mk.OooOo0(i);
        }
        if (i2 != 8) {
            return -1.0d;
        }
        return interfaceC0782Mk.OooOOOo(i);
    }

    public static long OooOOOO(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
        int iOooOoO;
        if (i2 == 1) {
            iOooOoO = interfaceC0782Mk.get(i);
        } else if (i2 == 2) {
            iOooOoO = interfaceC0782Mk.OooOoO(i);
        } else {
            if (i2 != 4) {
                if (i2 != 8) {
                    return -1L;
                }
                return interfaceC0782Mk.OooO0o(i);
            }
            iOooOoO = interfaceC0782Mk.OooOOo(i);
        }
        return iOooOoO;
    }

    public static long OooOOOo(InterfaceC0782Mk interfaceC0782Mk, int i, int i2) {
        if (i2 == 1) {
            return OooOO0.OooO00o(interfaceC0782Mk.get(i));
        }
        if (i2 == 2) {
            return OooOO0.OooO0OO(interfaceC0782Mk.OooOoO(i));
        }
        if (i2 == 4) {
            return OooOO0.OooO0O0(interfaceC0782Mk.OooOOo(i));
        }
        if (i2 != 8) {
            return -1L;
        }
        return interfaceC0782Mk.OooO0o(i);
    }

    public static int OooOOo(int i) {
        return i - 10;
    }

    public static int OooOOo0(int i, int i2) {
        if (i2 == 0) {
            return i + 10;
        }
        if (i2 == 2) {
            return i + 15;
        }
        if (i2 == 3) {
            return i + 18;
        }
        if (i2 != 4) {
            return 0;
        }
        return i + 21;
    }
}
