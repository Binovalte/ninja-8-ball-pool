package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o000oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2344o000oo extends C4445ooO0OO0o {
    public float o00ooo;

    public C2344o000oo(C1510dv c1510dv) {
        super(c1510dv, C1510dv.EnumC1511OooO0Oo.ALIGN_VERTICALLY);
        this.o00ooo = 0.5f;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o, com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        Iterator<Object> it = this.o00Ooo.iterator();
        while (it.hasNext()) {
            C3350oO0OooOo c3350oO0OooOoOooO0o = this.o00O0O.OooO0o(it.next());
            c3350oO0OooOoOooO0o.OooOoO0();
            Object obj = this.OoooO0O;
            if (obj == null) {
                Object obj2 = this.OoooO;
                if (obj2 != null) {
                    c3350oO0OooOoOooO0o.o00000(obj2);
                } else {
                    obj = C1510dv.OooOOOO;
                    c3350oO0OooOoOooO0o.o00000O0(obj);
                }
            } else {
                c3350oO0OooOoOooO0o.o00000O0(obj);
            }
            Object obj3 = this.o000oOoO;
            if (obj3 != null) {
                c3350oO0OooOoOooO0o.OooOOo(obj3);
            } else {
                Object obj4 = this.OoooOOO;
                if (obj4 == null) {
                    obj4 = C1510dv.OooOOOO;
                }
                c3350oO0OooOoOooO0o.OooOOo0(obj4);
            }
            float f = this.o00ooo;
            if (f != 0.5f) {
                c3350oO0OooOoOooO0o.o0000Ooo(f);
            }
        }
    }
}
