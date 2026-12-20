package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class YF extends C2928o0o0OOOo {

    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C1510dv.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[C1510dv.OooO00o.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C1510dv.OooO00o.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C1510dv.OooO00o.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public YF(C1510dv c1510dv) {
        super(c1510dv, C1510dv.EnumC1511OooO0Oo.VERTICAL_CHAIN);
    }

    @Override // com.ninja.engine.C4445ooO0OO0o, com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        C3350oO0OooOo c3350oO0OooOoOooOOo0;
        C3350oO0OooOo c3350oO0OooOoO00000;
        Iterator<Object> it = this.o00Ooo.iterator();
        while (it.hasNext()) {
            this.o00O0O.OooO0o(it.next()).OooOoO0();
        }
        C3350oO0OooOo c3350oO0OooOo = null;
        C3350oO0OooOo c3350oO0OooOo2 = null;
        for (Object obj : this.o00Ooo) {
            C3350oO0OooOo c3350oO0OooOoOooO0o = this.o00O0O.OooO0o(obj);
            if (c3350oO0OooOo2 == null) {
                Object obj2 = this.OoooO0O;
                if (obj2 != null) {
                    c3350oO0OooOoO00000 = c3350oO0OooOoOooO0o.o00000O0(obj2);
                } else {
                    Object obj3 = this.OoooO;
                    if (obj3 != null) {
                        c3350oO0OooOoO00000 = c3350oO0OooOoOooO0o.o00000(obj3);
                    } else {
                        String string = c3350oO0OooOoOooO0o.getKey().toString();
                        c3350oO0OooOoOooO0o.o00000O0(C1510dv.OooOOOO).OooooOo(Float.valueOf(o0000Oo0(string))).Oooooo(Float.valueOf(o0000OOo(string)));
                    }
                    c3350oO0OooOo2 = c3350oO0OooOoOooO0o;
                }
                c3350oO0OooOoO00000.OooooOO(this.OooOOOO).Oooooo0(this.OooOo0);
                c3350oO0OooOo2 = c3350oO0OooOoOooO0o;
            }
            if (c3350oO0OooOo != null) {
                String string2 = c3350oO0OooOo.getKey().toString();
                String string3 = c3350oO0OooOoOooO0o.getKey().toString();
                c3350oO0OooOo.OooOOo(c3350oO0OooOoOooO0o.getKey()).OooooOo(Float.valueOf(o0000OOO(string2))).Oooooo(Float.valueOf(o0000OO(string2)));
                c3350oO0OooOoOooO0o.o00000(c3350oO0OooOo.getKey()).OooooOo(Float.valueOf(o0000Oo0(string3))).Oooooo(Float.valueOf(o0000OOo(string3)));
            }
            float fO0000OoO = o0000OoO(obj.toString());
            if (fO0000OoO != -1.0f) {
                c3350oO0OooOoOooO0o.o0Oo0oo(fO0000OoO);
            }
            c3350oO0OooOo = c3350oO0OooOoOooO0o;
        }
        if (c3350oO0OooOo != null) {
            Object obj4 = this.o000oOoO;
            if (obj4 != null) {
                c3350oO0OooOoOooOOo0 = c3350oO0OooOo.OooOOo(obj4);
            } else {
                Object obj5 = this.OoooOOO;
                if (obj5 != null) {
                    c3350oO0OooOoOooOOo0 = c3350oO0OooOo.OooOOo0(obj5);
                } else {
                    String string4 = c3350oO0OooOo.getKey().toString();
                    c3350oO0OooOo.OooOOo0(C1510dv.OooOOOO).OooooOo(Float.valueOf(o0000OOO(string4))).Oooooo(Float.valueOf(o0000OO(string4)));
                }
            }
            c3350oO0OooOoOooOOo0.OooooOO(this.OooOOOo).Oooooo0(this.OooOo0O);
        }
        if (c3350oO0OooOo2 == null) {
            return;
        }
        float f = this.o00ooo;
        if (f != 0.5f) {
            c3350oO0OooOo2.o0000Ooo(f);
        }
        int i = OooO00o.OooO00o[this.o0ooOoO.ordinal()];
        if (i == 1) {
            c3350oO0OooOo2.o0OOO0o(0);
        } else if (i == 2) {
            c3350oO0OooOo2.o0OOO0o(1);
        } else {
            if (i != 3) {
                return;
            }
            c3350oO0OooOo2.o0OOO0o(2);
        }
    }
}
