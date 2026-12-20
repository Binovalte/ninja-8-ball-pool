package com.ninja.engine;

import java.nio.CharBuffer;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.uy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5320uy {
    public static final int OooO = 2;
    public static final InterfaceC5257ty OooO00o = new C5322OooO0o0(null, false);
    public static final InterfaceC5257ty OooO0O0 = new C5322OooO0o0(null, true);
    public static final InterfaceC5257ty OooO0OO;
    public static final InterfaceC5257ty OooO0Oo;
    public static final InterfaceC5257ty OooO0o;
    public static final InterfaceC5257ty OooO0o0;
    public static final int OooO0oO = 0;
    public static final int OooO0oo = 1;

    /* JADX INFO: renamed from: com.ninja.engine.uy$OooO00o */
    public static class OooO00o implements OooO0OO {
        public static final OooO00o OooO0O0 = new OooO00o(true);
        public final boolean OooO00o;

        public OooO00o(boolean z) {
            this.OooO00o = z;
        }

        @Override // com.ninja.engine.C5320uy.OooO0OO
        public int OooO00o(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int iOooO00o = C5320uy.OooO00o(Character.getDirectionality(charSequence.charAt(i)));
                if (iOooO00o != 0) {
                    if (iOooO00o != 1) {
                        continue;
                    } else if (!this.OooO00o) {
                        return 1;
                    }
                    i++;
                } else if (this.OooO00o) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.OooO00o ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.uy$OooO0O0 */
    public static class OooO0O0 implements OooO0OO {
        public static final OooO0O0 OooO00o = new OooO0O0();

        @Override // com.ninja.engine.C5320uy.OooO0OO
        public int OooO00o(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int iOooO0O0 = 2;
            while (i < i3 && iOooO0O0 == 2) {
                iOooO0O0 = C5320uy.OooO0O0(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return iOooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.uy$OooO0OO */
    public interface OooO0OO {
        int OooO00o(CharSequence charSequence, int i, int i2);
    }

    /* JADX INFO: renamed from: com.ninja.engine.uy$OooO0Oo, reason: case insensitive filesystem */
    public static abstract class AbstractC5321OooO0Oo implements InterfaceC5257ty {
        public final OooO0OO OooO00o;

        public AbstractC5321OooO0Oo(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
        }

        @Override // com.ninja.engine.InterfaceC5257ty
        public boolean OooO00o(char[] cArr, int i, int i2) {
            return OooO0O0(CharBuffer.wrap(cArr), i, i2);
        }

        @Override // com.ninja.engine.InterfaceC5257ty
        public boolean OooO0O0(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            return this.OooO00o == null ? OooO0OO() : OooO0Oo(charSequence, i, i2);
        }

        public abstract boolean OooO0OO();

        public final boolean OooO0Oo(CharSequence charSequence, int i, int i2) {
            int iOooO00o = this.OooO00o.OooO00o(charSequence, i, i2);
            if (iOooO00o == 0) {
                return true;
            }
            if (iOooO00o != 1) {
                return OooO0OO();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.uy$OooO0o */
    public static class OooO0o extends AbstractC5321OooO0Oo {
        public static final OooO0o OooO0O0 = new OooO0o();

        public OooO0o() {
            super(null);
        }

        @Override // com.ninja.engine.C5320uy.AbstractC5321OooO0Oo
        public boolean OooO0OO() {
            return Ly.OooO00o(Locale.getDefault()) == 1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.uy$OooO0o0, reason: case insensitive filesystem */
    public static class C5322OooO0o0 extends AbstractC5321OooO0Oo {
        public final boolean OooO0O0;

        public C5322OooO0o0(OooO0OO oooO0OO, boolean z) {
            super(oooO0OO);
            this.OooO0O0 = z;
        }

        @Override // com.ninja.engine.C5320uy.AbstractC5321OooO0Oo
        public boolean OooO0OO() {
            return this.OooO0O0;
        }
    }

    static {
        OooO0O0 oooO0O0 = OooO0O0.OooO00o;
        OooO0OO = new C5322OooO0o0(oooO0O0, false);
        OooO0Oo = new C5322OooO0o0(oooO0O0, true);
        OooO0o0 = new C5322OooO0o0(OooO00o.OooO0O0, false);
        OooO0o = OooO0o.OooO0O0;
    }

    public static int OooO00o(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    public static int OooO0O0(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
