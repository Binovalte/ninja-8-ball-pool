package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public final class C3528oOO0oOO<T> {
    public final C0447Ag.OooO00o<ArrayList<T>> OooO00o = new C0447Ag.OooO0O0(10);
    public final C1714gt<T, ArrayList<T>> OooO0O0 = new C1714gt<>();
    public final ArrayList<T> OooO0OO = new ArrayList<>();
    public final HashSet<T> OooO0Oo = new HashSet<>();

    @InterfaceC1485da
    public ArrayList<T> OooO() {
        this.OooO0OO.clear();
        this.OooO0Oo.clear();
        int size = this.OooO0O0.size();
        for (int i = 0; i < size; i++) {
            OooO0o0(this.OooO0O0.OooO(i), this.OooO0OO, this.OooO0Oo);
        }
        return this.OooO0OO;
    }

    public void OooO00o(@InterfaceC1485da T t, @InterfaceC1485da T t2) {
        if (!this.OooO0O0.containsKey(t) || !this.OooO0O0.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListOooO0o = this.OooO0O0.get(t);
        if (arrayListOooO0o == null) {
            arrayListOooO0o = OooO0o();
            this.OooO0O0.put(t, arrayListOooO0o);
        }
        arrayListOooO0o.add(t2);
    }

    public void OooO0O0(@InterfaceC1485da T t) {
        if (this.OooO0O0.containsKey(t)) {
            return;
        }
        this.OooO0O0.put(t, null);
    }

    public void OooO0OO() {
        int size = this.OooO0O0.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListOooOOO0 = this.OooO0O0.OooOOO0(i);
            if (arrayListOooOOO0 != null) {
                OooOO0O(arrayListOooOOO0);
            }
        }
        this.OooO0O0.clear();
    }

    public boolean OooO0Oo(@InterfaceC1485da T t) {
        return this.OooO0O0.containsKey(t);
    }

    @InterfaceC1485da
    public final ArrayList<T> OooO0o() {
        ArrayList<T> arrayListOooO0O0 = this.OooO00o.OooO0O0();
        return arrayListOooO0O0 == null ? new ArrayList<>() : arrayListOooO0O0;
    }

    public final void OooO0o0(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> arrayList2 = this.OooO0O0.get(t);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                OooO0o0(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    @InterfaceC0711Ka
    public List OooO0oO(@InterfaceC1485da T t) {
        return this.OooO0O0.get(t);
    }

    @InterfaceC0711Ka
    public List<T> OooO0oo(@InterfaceC1485da T t) {
        int size = this.OooO0O0.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListOooOOO0 = this.OooO0O0.OooOOO0(i);
            if (arrayListOooOOO0 != null && arrayListOooOOO0.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.OooO0O0.OooO(i));
            }
        }
        return arrayList;
    }

    public boolean OooOO0(@InterfaceC1485da T t) {
        int size = this.OooO0O0.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListOooOOO0 = this.OooO0O0.OooOOO0(i);
            if (arrayListOooOOO0 != null && arrayListOooOOO0.contains(t)) {
                return true;
            }
        }
        return false;
    }

    public final void OooOO0O(@InterfaceC1485da ArrayList<T> arrayList) {
        arrayList.clear();
        this.OooO00o.OooO00o(arrayList);
    }

    public int OooOO0o() {
        return this.OooO0O0.size();
    }
}
