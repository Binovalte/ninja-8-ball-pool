package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o000oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2348o000oo0o extends C4445ooO0OO0o {
    public float o00ooo;

    public C2348o000oo0o(C1510dv c1510dv) {
        super(c1510dv, C1510dv.EnumC1511OooO0Oo.ALIGN_VERTICALLY);
        this.o00ooo = 0.5f;
    }

    @Override // com.ninja.engine.C4445ooO0OO0o, com.ninja.engine.C3350oO0OooOo, com.ninja.engine.InterfaceC1831il, com.ninja.engine.InterfaceC3903oOoo000
    public void apply() {
        Iterator<Object> it = this.o00Ooo.iterator();
        while (it.hasNext()) {
            C3350oO0OooOo c3350oO0OooOoOooO0o = this.o00O0O.OooO0o(it.next());
            c3350oO0OooOoOooO0o.OooOo();
            Object obj = this.Oooo0oo;
            if (obj == null) {
                Object obj2 = this.Oooo;
                if (obj2 != null) {
                    c3350oO0OooOoOooO0o.o000OOo(obj2);
                } else {
                    obj = C1510dv.OooOOOO;
                    c3350oO0OooOoOooO0o.o000000(obj);
                }
            } else {
                c3350oO0OooOoOooO0o.o000000(obj);
            }
            Object obj3 = this.OoooO00;
            if (obj3 != null) {
                c3350oO0OooOoOooO0o.OooOooO(obj3);
            } else {
                Object obj4 = this.OoooO0;
                if (obj4 == null) {
                    obj4 = C1510dv.OooOOOO;
                }
                c3350oO0OooOoOooO0o.OooOoo(obj4);
            }
            float f = this.o00ooo;
            if (f != 0.5f) {
                c3350oO0OooOoOooO0o.OoooOoo(f);
            }
        }
    }
}
