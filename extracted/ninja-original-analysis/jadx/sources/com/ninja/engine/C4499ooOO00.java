package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.ooOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4499ooOO00 extends C2928o0o0OOOo {

    /* JADX INFO: renamed from: com.ninja.engine.ooOO00$OooO00o */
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

    public C4499ooOO00(C1510dv c1510dv) {
        super(c1510dv, C1510dv.EnumC1511OooO0Oo.HORIZONTAL_CHAIN);
    }

    @Override // com.ninja.engine.C4445ooO0OO0o, com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        C3350oO0OooOo c3350oO0OooOoOooOoo;
        C3350oO0OooOo c3350oO0OooOoOooooOO;
        int i;
        C3350oO0OooOo c3350oO0OooOoOooOoo2;
        C3350oO0OooOo c3350oO0OooOoO000OOo;
        C3350oO0OooOo c3350oO0OooOoOooooOO2;
        int i2;
        C3350oO0OooOo c3350oO0OooOoO000OOo2;
        Iterator<Object> it = this.o00Ooo.iterator();
        while (it.hasNext()) {
            this.o00O0O.OooO0o(it.next()).OooOo();
        }
        C3350oO0OooOo c3350oO0OooOo = null;
        C3350oO0OooOo c3350oO0OooOo2 = null;
        for (Object obj : this.o00Ooo) {
            C3350oO0OooOo c3350oO0OooOoOooO0o = this.o00O0O.OooO0o(obj);
            if (c3350oO0OooOo2 == null) {
                Object obj2 = this.Oooo0oo;
                if (obj2 != null) {
                    c3350oO0OooOoO000OOo2 = c3350oO0OooOoOooO0o.o000000(obj2);
                } else {
                    Object obj3 = this.Oooo;
                    if (obj3 != null) {
                        c3350oO0OooOoO000OOo2 = c3350oO0OooOoOooO0o.o000OOo(obj3);
                    } else {
                        Object obj4 = this.Oooo0OO;
                        if (obj4 != null) {
                            c3350oO0OooOoO000OOo = c3350oO0OooOoOooO0o.o000000(obj4);
                        } else {
                            Object obj5 = this.Oooo0o0;
                            if (obj5 != null) {
                                c3350oO0OooOoO000OOo = c3350oO0OooOoOooO0o.o000OOo(obj5);
                            } else {
                                String string = c3350oO0OooOoOooO0o.getKey().toString();
                                c3350oO0OooOoOooO0o.o000000(C1510dv.OooOOOO).OooooOo(Float.valueOf(o0000Oo0(string))).Oooooo(Float.valueOf(o0000OOo(string)));
                            }
                        }
                        c3350oO0OooOoOooooOO2 = c3350oO0OooOoO000OOo.OooooOO(this.OooOO0O);
                        i2 = this.OooOOo0;
                        c3350oO0OooOoOooooOO2.Oooooo0(i2);
                    }
                    c3350oO0OooOo2 = c3350oO0OooOoOooO0o;
                }
                c3350oO0OooOoOooooOO2 = c3350oO0OooOoO000OOo2.OooooOO(this.OooOOO0);
                i2 = this.OooOOoo;
                c3350oO0OooOoOooooOO2.Oooooo0(i2);
                c3350oO0OooOo2 = c3350oO0OooOoOooO0o;
            }
            if (c3350oO0OooOo != null) {
                String string2 = c3350oO0OooOo.getKey().toString();
                String string3 = c3350oO0OooOoOooO0o.getKey().toString();
                c3350oO0OooOo.OooOooO(c3350oO0OooOoOooO0o.getKey()).OooooOo(Float.valueOf(o0000OOO(string2))).Oooooo(Float.valueOf(o0000OO(string2)));
                c3350oO0OooOoOooO0o.o000OOo(c3350oO0OooOo.getKey()).OooooOo(Float.valueOf(o0000Oo0(string3))).Oooooo(Float.valueOf(o0000OOo(string3)));
            }
            float fO0000OoO = o0000OoO(obj.toString());
            if (fO0000OoO != -1.0f) {
                c3350oO0OooOoOooO0o.o0ooOOo(fO0000OoO);
            }
            c3350oO0OooOo = c3350oO0OooOoOooO0o;
        }
        if (c3350oO0OooOo != null) {
            Object obj6 = this.OoooO00;
            if (obj6 != null) {
                c3350oO0OooOoOooOoo2 = c3350oO0OooOo.OooOooO(obj6);
            } else {
                Object obj7 = this.OoooO0;
                if (obj7 != null) {
                    c3350oO0OooOoOooOoo2 = c3350oO0OooOo.OooOoo(obj7);
                } else {
                    Object obj8 = this.Oooo0o;
                    if (obj8 != null) {
                        c3350oO0OooOoOooOoo = c3350oO0OooOo.OooOooO(obj8);
                    } else {
                        Object obj9 = this.Oooo0oO;
                        if (obj9 != null) {
                            c3350oO0OooOoOooOoo = c3350oO0OooOo.OooOoo(obj9);
                        } else {
                            String string4 = c3350oO0OooOo.getKey().toString();
                            c3350oO0OooOo.OooOoo(C1510dv.OooOOOO).OooooOo(Float.valueOf(o0000OOO(string4))).Oooooo(Float.valueOf(o0000OO(string4)));
                        }
                    }
                    c3350oO0OooOoOooooOO = c3350oO0OooOoOooOoo.OooooOO(this.OooOO0o);
                    i = this.OooOOo;
                    c3350oO0OooOoOooooOO.Oooooo0(i);
                }
            }
            c3350oO0OooOoOooooOO = c3350oO0OooOoOooOoo2.OooooOO(this.OooOOO);
            i = this.OooOo00;
            c3350oO0OooOoOooooOO.Oooooo0(i);
        }
        if (c3350oO0OooOo2 == null) {
            return;
        }
        float f = this.o00ooo;
        if (f != 0.5f) {
            c3350oO0OooOo2.OoooOoo(f);
        }
        int i3 = OooO00o.OooO00o[this.o0ooOoO.ordinal()];
        if (i3 == 1) {
            c3350oO0OooOo2.o0ooOO0(0);
        } else if (i3 == 2) {
            c3350oO0OooOo2.o0ooOO0(1);
        } else {
            if (i3 != 3) {
                return;
            }
            c3350oO0OooOo2.o0ooOO0(2);
        }
    }
}
