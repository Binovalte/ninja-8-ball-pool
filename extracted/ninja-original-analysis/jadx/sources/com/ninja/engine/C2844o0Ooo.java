package com.ninja.engine;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.o0Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2844o0Ooo extends C2861o0Oooo0 {
    public ArrayList<C2861o0Oooo0> OooOoO;

    public C2844o0Ooo(char[] cArr) {
        super(cArr);
        this.OooOoO = new ArrayList<>();
    }

    public static C2861o0Oooo0 OooOooo(char[] cArr) {
        return new C2844o0Ooo(cArr);
    }

    public void OooOooO(C2861o0Oooo0 c2861o0Oooo0) {
        this.OooOoO.add(c2861o0Oooo0);
        if (C2865o0OoooOO.OooO0Oo) {
            System.out.println("added element " + c2861o0Oooo0 + " to " + this);
        }
    }

    public float Oooo(String str) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00o = Oooo00o(str);
        if (c2861o0Oooo0Oooo00o != null) {
            return c2861o0Oooo0Oooo00o.OooOO0();
        }
        throw new C2866o0OoooOo("no float found for key <" + str + ">, found [" + c2861o0Oooo0Oooo00o.OooOOo0() + "] : " + c2861o0Oooo0Oooo00o, this);
    }

    public C2856o0Ooo0oo Oooo0(int i) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = Oooo00O(i);
        if (c2861o0Oooo0Oooo00O instanceof C2856o0Ooo0oo) {
            return (C2856o0Ooo0oo) c2861o0Oooo0Oooo00O;
        }
        throw new C2866o0OoooOo("no array at index " + i, this);
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo000, reason: merged with bridge method [inline-methods] */
    public C2844o0Ooo clone() {
        C2844o0Ooo c2844o0Ooo = (C2844o0Ooo) super.clone();
        ArrayList<C2861o0Oooo0> arrayList = new ArrayList<>(this.OooOoO.size());
        Iterator<C2861o0Oooo0> it = this.OooOoO.iterator();
        while (it.hasNext()) {
            C2861o0Oooo0 c2861o0Oooo0Clone = it.next().clone();
            c2861o0Oooo0Clone.OooOo0o(c2844o0Ooo);
            arrayList.add(c2861o0Oooo0Clone);
        }
        c2844o0Ooo.OooOoO = arrayList;
        return c2844o0Ooo;
    }

    public C2861o0Oooo0 Oooo00O(int i) throws C2866o0OoooOo {
        if (i >= 0 && i < this.OooOoO.size()) {
            return this.OooOoO.get(i);
        }
        throw new C2866o0OoooOo("no element at index " + i, this);
    }

    public C2861o0Oooo0 Oooo00o(String str) throws C2866o0OoooOo {
        Iterator<C2861o0Oooo0> it = this.OooOoO.iterator();
        while (it.hasNext()) {
            C2862o0Oooo0o c2862o0Oooo0o = (C2862o0Oooo0o) it.next();
            if (c2862o0Oooo0o.OooO0o0().equals(str)) {
                return c2862o0Oooo0o.o0OoOo0();
            }
        }
        throw new C2866o0OoooOo("no element for key <" + str + ">", this);
    }

    public C2856o0Ooo0oo Oooo0O0(String str) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00o = Oooo00o(str);
        if (c2861o0Oooo0Oooo00o instanceof C2856o0Ooo0oo) {
            return (C2856o0Ooo0oo) c2861o0Oooo0Oooo00o;
        }
        throw new C2866o0OoooOo("no array found for key <" + str + ">, found [" + c2861o0Oooo0Oooo00o.OooOOo0() + "] : " + c2861o0Oooo0Oooo00o, this);
    }

    public C2856o0Ooo0oo Oooo0OO(String str) {
        C2856o0Ooo0oo c2856o0Ooo0ooOooo0o0 = Oooo0o0(str);
        if (c2856o0Ooo0ooOooo0o0 != null) {
            return c2856o0Ooo0ooOooo0o0;
        }
        C2856o0Ooo0oo c2856o0Ooo0oo = new C2856o0Ooo0oo(new char[0]);
        OooooOO(str, c2856o0Ooo0oo);
        return c2856o0Ooo0oo;
    }

    public boolean Oooo0o(int i) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = Oooo00O(i);
        if (c2861o0Oooo0Oooo00O instanceof C2867o0Ooooo) {
            return ((C2867o0Ooooo) c2861o0Oooo0Oooo00O).OooOooo();
        }
        throw new C2866o0OoooOo("no boolean at index " + i, this);
    }

    public C2856o0Ooo0oo Oooo0o0(String str) {
        C2861o0Oooo0 c2861o0Oooo0OoooOOo = OoooOOo(str);
        if (c2861o0Oooo0OoooOOo instanceof C2856o0Ooo0oo) {
            return (C2856o0Ooo0oo) c2861o0Oooo0OoooOOo;
        }
        return null;
    }

    public boolean Oooo0oO(String str) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00o = Oooo00o(str);
        if (c2861o0Oooo0Oooo00o instanceof C2867o0Ooooo) {
            return ((C2867o0Ooooo) c2861o0Oooo0Oooo00o).OooOooo();
        }
        throw new C2866o0OoooOo("no boolean found for key <" + str + ">, found [" + c2861o0Oooo0Oooo00o.OooOOo0() + "] : " + c2861o0Oooo0Oooo00o, this);
    }

    public float Oooo0oo(int i) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = Oooo00O(i);
        if (c2861o0Oooo0Oooo00O != null) {
            return c2861o0Oooo0Oooo00O.OooOO0();
        }
        throw new C2866o0OoooOo("no float at index " + i, this);
    }

    public C2863o0OoooO OoooO(int i) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = Oooo00O(i);
        if (c2861o0Oooo0Oooo00O instanceof C2863o0OoooO) {
            return (C2863o0OoooO) c2861o0Oooo0Oooo00O;
        }
        throw new C2866o0OoooOo("no object at index " + i, this);
    }

    public int OoooO0(int i) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = Oooo00O(i);
        if (c2861o0Oooo0Oooo00O != null) {
            return c2861o0Oooo0Oooo00O.OooOOO();
        }
        throw new C2866o0OoooOo("no int at index " + i, this);
    }

    public float OoooO00(String str) {
        C2861o0Oooo0 c2861o0Oooo0OoooOOo = OoooOOo(str);
        if (c2861o0Oooo0OoooOOo instanceof C2860o0Oooo) {
            return c2861o0Oooo0OoooOOo.OooOO0();
        }
        return Float.NaN;
    }

    public int OoooO0O(String str) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00o = Oooo00o(str);
        if (c2861o0Oooo0Oooo00o != null) {
            return c2861o0Oooo0Oooo00o.OooOOO();
        }
        throw new C2866o0OoooOo("no int found for key <" + str + ">, found [" + c2861o0Oooo0Oooo00o.OooOOo0() + "] : " + c2861o0Oooo0Oooo00o, this);
    }

    public C2863o0OoooO OoooOO0(String str) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00o = Oooo00o(str);
        if (c2861o0Oooo0Oooo00o instanceof C2863o0OoooO) {
            return (C2863o0OoooO) c2861o0Oooo0Oooo00o;
        }
        throw new C2866o0OoooOo("no object found for key <" + str + ">, found [" + c2861o0Oooo0Oooo00o.OooOOo0() + "] : " + c2861o0Oooo0Oooo00o, this);
    }

    public C2861o0Oooo0 OoooOOO(int i) {
        if (i < 0 || i >= this.OooOoO.size()) {
            return null;
        }
        return this.OooOoO.get(i);
    }

    public C2861o0Oooo0 OoooOOo(String str) {
        Iterator<C2861o0Oooo0> it = this.OooOoO.iterator();
        while (it.hasNext()) {
            C2862o0Oooo0o c2862o0Oooo0o = (C2862o0Oooo0o) it.next();
            if (c2862o0Oooo0o.OooO0o0().equals(str)) {
                return c2862o0Oooo0o.o0OoOo0();
            }
        }
        return null;
    }

    public String OoooOo0(int i) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00O = Oooo00O(i);
        if (c2861o0Oooo0Oooo00O instanceof C2868o0Ooooo0) {
            return c2861o0Oooo0Oooo00O.OooO0o0();
        }
        throw new C2866o0OoooOo("no string at index " + i, this);
    }

    public String OoooOoO(String str) throws C2866o0OoooOo {
        C2861o0Oooo0 c2861o0Oooo0Oooo00o = Oooo00o(str);
        if (c2861o0Oooo0Oooo00o instanceof C2868o0Ooooo0) {
            return c2861o0Oooo0Oooo00o.OooO0o0();
        }
        throw new C2866o0OoooOo("no string found for key <" + str + ">, found [" + (c2861o0Oooo0Oooo00o != null ? c2861o0Oooo0Oooo00o.OooOOo0() : null) + "] : " + c2861o0Oooo0Oooo00o, this);
    }

    public String OoooOoo(int i) {
        C2861o0Oooo0 c2861o0Oooo0OoooOOO = OoooOOO(i);
        if (c2861o0Oooo0OoooOOO instanceof C2868o0Ooooo0) {
            return c2861o0Oooo0OoooOOO.OooO0o0();
        }
        return null;
    }

    public String Ooooo00(String str) {
        C2861o0Oooo0 c2861o0Oooo0OoooOOo = OoooOOo(str);
        if (c2861o0Oooo0OoooOOo instanceof C2868o0Ooooo0) {
            return c2861o0Oooo0OoooOOo.OooO0o0();
        }
        return null;
    }

    public boolean Ooooo0o(String str) {
        for (C2861o0Oooo0 c2861o0Oooo0 : this.OooOoO) {
            if ((c2861o0Oooo0 instanceof C2862o0Oooo0o) && ((C2862o0Oooo0o) c2861o0Oooo0).OooO0o0().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<String> OooooO0() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (C2861o0Oooo0 c2861o0Oooo0 : this.OooOoO) {
            if (c2861o0Oooo0 instanceof C2862o0Oooo0o) {
                arrayList.add(((C2862o0Oooo0o) c2861o0Oooo0).OooO0o0());
            }
        }
        return arrayList;
    }

    public void OooooOO(String str, C2861o0Oooo0 c2861o0Oooo0) {
        Iterator<C2861o0Oooo0> it = this.OooOoO.iterator();
        while (it.hasNext()) {
            C2862o0Oooo0o c2862o0Oooo0o = (C2862o0Oooo0o) it.next();
            if (c2862o0Oooo0o.OooO0o0().equals(str)) {
                c2862o0Oooo0o.ooOO(c2861o0Oooo0);
                return;
            }
        }
        this.OooOoO.add((C2862o0Oooo0o) C2862o0Oooo0o.OoooooO(str, c2861o0Oooo0));
    }

    public void OooooOo(String str, float f) {
        OooooOO(str, new C2860o0Oooo(f));
    }

    public void Oooooo(String str) {
        ArrayList arrayList = new ArrayList();
        for (C2861o0Oooo0 c2861o0Oooo0 : this.OooOoO) {
            if (((C2862o0Oooo0o) c2861o0Oooo0).OooO0o0().equals(str)) {
                arrayList.add(c2861o0Oooo0);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.OooOoO.remove((C2861o0Oooo0) it.next());
        }
    }

    public void Oooooo0(String str, String str2) {
        C2868o0Ooooo0 c2868o0Ooooo0 = new C2868o0Ooooo0(str2.toCharArray());
        c2868o0Ooooo0.OooOoOO(0L);
        c2868o0Ooooo0.OooOo(str2.length() - 1);
        OooooOO(str, c2868o0Ooooo0);
    }

    public void clear() {
        this.OooOoO.clear();
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2844o0Ooo) {
            return this.OooOoO.equals(((C2844o0Ooo) obj).OooOoO);
        }
        return false;
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public int hashCode() {
        return Objects.hash(this.OooOoO, Integer.valueOf(super.hashCode()));
    }

    public C2863o0OoooO o000oOoO(String str) {
        C2861o0Oooo0 c2861o0Oooo0OoooOOo = OoooOOo(str);
        if (c2861o0Oooo0OoooOOo instanceof C2863o0OoooO) {
            return (C2863o0OoooO) c2861o0Oooo0OoooOOo;
        }
        return null;
    }

    public int size() {
        return this.OooOoO.size();
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (C2861o0Oooo0 c2861o0Oooo0 : this.OooOoO) {
            if (sb.length() > 0) {
                sb.append("; ");
            }
            sb.append(c2861o0Oooo0);
        }
        return super.toString() + " = <" + ((Object) sb) + " >";
    }
}
