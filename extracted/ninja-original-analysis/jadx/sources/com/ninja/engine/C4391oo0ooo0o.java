package com.ninja.engine;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4391oo0ooo0o {
    public String OooO0oo;
    public C3843oOoOOOO OooO00o = C3843oOoOOOO.OooOoO;
    public EnumC4538ooOOO0OO OooO0O0 = EnumC4538ooOOO0OO.OooOOoo;
    public InterfaceC3897oOoo OooO0OO = EnumC3937oOoo0ooo.OooOOoo;
    public final Map<Type, InterfaceC4649ooOoOOOo<?>> OooO0Oo = new HashMap();
    public final List<QB> OooO0o0 = new ArrayList();
    public final List<QB> OooO0o = new ArrayList();
    public boolean OooO0oO = false;
    public int OooO = 2;
    public int OooOO0 = 2;
    public boolean OooOO0O = false;
    public boolean OooOO0o = false;
    public boolean OooOOO0 = true;
    public boolean OooOOO = false;
    public boolean OooOOOO = false;
    public boolean OooOOOo = false;

    public C4391oo0ooo0o OooO() {
        this.OooO00o = this.OooO00o.OooO();
        return this;
    }

    public C4391oo0ooo0o OooO00o(InterfaceC3846oOoOOOOo interfaceC3846oOoOOOOo) {
        this.OooO00o = this.OooO00o.OooOo00(interfaceC3846oOoOOOOo, false, true);
        return this;
    }

    public C4391oo0ooo0o OooO0O0(InterfaceC3846oOoOOOOo interfaceC3846oOoOOOOo) {
        this.OooO00o = this.OooO00o.OooOo00(interfaceC3846oOoOOOOo, true, false);
        return this;
    }

    public final void OooO0OO(String str, int i, int i2, List<QB> list) {
        C3471oOO00O0o c3471oOO00O0o;
        C3471oOO00O0o c3471oOO00O0o2;
        C3471oOO00O0o c3471oOO00O0o3;
        if (str != null && !"".equals(str.trim())) {
            c3471oOO00O0o = new C3471oOO00O0o((Class<? extends Date>) Date.class, str);
            c3471oOO00O0o2 = new C3471oOO00O0o((Class<? extends Date>) Timestamp.class, str);
            c3471oOO00O0o3 = new C3471oOO00O0o((Class<? extends Date>) java.sql.Date.class, str);
        } else {
            if (i == 2 || i2 == 2) {
                return;
            }
            C3471oOO00O0o c3471oOO00O0o4 = new C3471oOO00O0o((Class<? extends Date>) Date.class, i, i2);
            C3471oOO00O0o c3471oOO00O0o5 = new C3471oOO00O0o((Class<? extends Date>) Timestamp.class, i, i2);
            C3471oOO00O0o c3471oOO00O0o6 = new C3471oOO00O0o((Class<? extends Date>) java.sql.Date.class, i, i2);
            c3471oOO00O0o = c3471oOO00O0o4;
            c3471oOO00O0o2 = c3471oOO00O0o5;
            c3471oOO00O0o3 = c3471oOO00O0o6;
        }
        list.add(SB.OooO0O0(Date.class, c3471oOO00O0o));
        list.add(SB.OooO0O0(Timestamp.class, c3471oOO00O0o2));
        list.add(SB.OooO0O0(java.sql.Date.class, c3471oOO00O0o3));
    }

    public C4386oo0ooo0 OooO0Oo() {
        ArrayList arrayList = new ArrayList(this.OooO0o0.size() + this.OooO0o.size() + 3);
        arrayList.addAll(this.OooO0o0);
        Collections.reverse(arrayList);
        Collections.reverse(this.OooO0o);
        arrayList.addAll(this.OooO0o);
        OooO0OO(this.OooO0oo, this.OooO, this.OooOO0, arrayList);
        return new C4386oo0ooo0(this.OooO00o, this.OooO0OO, this.OooO0Oo, this.OooO0oO, this.OooOO0O, this.OooOOOO, this.OooOOO0, this.OooOOO, this.OooOOOo, this.OooOO0o, this.OooO0O0, arrayList);
    }

    public C4391oo0ooo0o OooO0o() {
        this.OooO00o = this.OooO00o.OooO0o0();
        return this;
    }

    public C4391oo0ooo0o OooO0o0() {
        this.OooOOO0 = false;
        return this;
    }

    public C4391oo0ooo0o OooO0oO() {
        this.OooOO0O = true;
        return this;
    }

    public C4391oo0ooo0o OooO0oo(int... iArr) {
        this.OooO00o = this.OooO00o.OooOo0(iArr);
        return this;
    }

    public C4391oo0ooo0o OooOO0() {
        this.OooOOOO = true;
        return this;
    }

    public C4391oo0ooo0o OooOO0O(Type type, Object obj) {
        boolean z = obj instanceof InterfaceC4801oooOo;
        OooO00o.OooO00o(z || (obj instanceof InterfaceC4788oooOOOoO) || (obj instanceof InterfaceC4649ooOoOOOo) || (obj instanceof PB));
        if (obj instanceof InterfaceC4649ooOoOOOo) {
            this.OooO0Oo.put(type, (InterfaceC4649ooOoOOOo) obj);
        }
        if (z || (obj instanceof InterfaceC4788oooOOOoO)) {
            this.OooO0o0.add(IB.OooOO0o(C1391cC.OooO0OO(type), obj));
        }
        if (obj instanceof PB) {
            this.OooO0o0.add(SB.OooO00o(C1391cC.OooO0OO(type), (PB) obj));
        }
        return this;
    }

    public C4391oo0ooo0o OooOO0o(QB qb) {
        this.OooO0o0.add(qb);
        return this;
    }

    public C4391oo0ooo0o OooOOO() {
        this.OooO0oO = true;
        return this;
    }

    public C4391oo0ooo0o OooOOO0(Class<?> cls, Object obj) {
        boolean z = obj instanceof InterfaceC4801oooOo;
        OooO00o.OooO00o(z || (obj instanceof InterfaceC4788oooOOOoO) || (obj instanceof PB));
        if ((obj instanceof InterfaceC4788oooOOOoO) || z) {
            this.OooO0o.add(IB.OooOOO0(cls, obj));
        }
        if (obj instanceof PB) {
            this.OooO0o0.add(SB.OooO0o0(cls, (PB) obj));
        }
        return this;
    }

    public C4391oo0ooo0o OooOOOO() {
        this.OooOO0o = true;
        return this;
    }

    public C4391oo0ooo0o OooOOOo(int i) {
        this.OooO = i;
        this.OooO0oo = null;
        return this;
    }

    public C4391oo0ooo0o OooOOo(String str) {
        this.OooO0oo = str;
        return this;
    }

    public C4391oo0ooo0o OooOOo0(int i, int i2) {
        this.OooO = i;
        this.OooOO0 = i2;
        this.OooO0oo = null;
        return this;
    }

    public C4391oo0ooo0o OooOOoo(InterfaceC3846oOoOOOOo... interfaceC3846oOoOOOOoArr) {
        for (InterfaceC3846oOoOOOOo interfaceC3846oOoOOOOo : interfaceC3846oOoOOOOoArr) {
            this.OooO00o = this.OooO00o.OooOo00(interfaceC3846oOoOOOOo, true, true);
        }
        return this;
    }

    public C4391oo0ooo0o OooOo() {
        this.OooOOO = true;
        return this;
    }

    public C4391oo0ooo0o OooOo0(InterfaceC3897oOoo interfaceC3897oOoo) {
        this.OooO0OO = interfaceC3897oOoo;
        return this;
    }

    public C4391oo0ooo0o OooOo00(EnumC3937oOoo0ooo enumC3937oOoo0ooo) {
        this.OooO0OO = enumC3937oOoo0ooo;
        return this;
    }

    public C4391oo0ooo0o OooOo0O() {
        this.OooOOOo = true;
        return this;
    }

    public C4391oo0ooo0o OooOo0o(EnumC4538ooOOO0OO enumC4538ooOOO0OO) {
        this.OooO0O0 = enumC4538ooOOO0OO;
        return this;
    }

    public C4391oo0ooo0o OooOoO0(double d) {
        this.OooO00o = this.OooO00o.OooOo0O(d);
        return this;
    }
}
