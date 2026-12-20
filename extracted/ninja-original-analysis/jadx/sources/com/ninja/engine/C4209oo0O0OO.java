package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0259OooO0oo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4209oo0O0OO {
    public static final String OooO0o0 = "FragmentManager";
    public final ArrayList<Fragment> OooO00o = new ArrayList<>();
    public final HashMap<String, C0259OooO0oo> OooO0O0 = new HashMap<>();
    public final HashMap<String, C4210oo0O0OO0> OooO0OO = new HashMap<>();
    public C4204oo0O00oo OooO0Oo;

    @InterfaceC0711Ka
    public Fragment OooO(@InterfaceC1485da String str) {
        Fragment fragmentOooO;
        for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.values()) {
            if (c0259OooO0oo != null && (fragmentOooO = c0259OooO0oo.OooOO0O().OooO(str)) != null) {
                return fragmentOooO;
            }
        }
        return null;
    }

    public void OooO00o(@InterfaceC1485da Fragment fragment) {
        if (this.OooO00o.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.OooO00o) {
            this.OooO00o.add(fragment);
        }
        fragment.OooOooO = true;
    }

    public void OooO0O0() {
        this.OooO0O0.values().removeAll(Collections.singleton(null));
    }

    public boolean OooO0OO(@InterfaceC1485da String str) {
        return this.OooO0O0.get(str) != null;
    }

    public void OooO0Oo(int i) {
        for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.values()) {
            if (c0259OooO0oo != null) {
                c0259OooO0oo.OooOo0(i);
            }
        }
    }

    @InterfaceC0711Ka
    public Fragment OooO0o(@InterfaceC1485da String str) {
        C0259OooO0oo c0259OooO0oo = this.OooO0O0.get(str);
        if (c0259OooO0oo != null) {
            return c0259OooO0oo.OooOO0O();
        }
        return null;
    }

    public void OooO0o0(@InterfaceC1485da String str, @InterfaceC0711Ka FileDescriptor fileDescriptor, @InterfaceC1485da PrintWriter printWriter, @InterfaceC0711Ka String[] strArr) {
        String str2 = str + "    ";
        if (!this.OooO0O0.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.values()) {
                printWriter.print(str);
                if (c0259OooO0oo != null) {
                    Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
                    printWriter.println(fragmentOooOO0O);
                    fragmentOooOO0O.OooO0oO(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.OooO00o.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = this.OooO00o.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    @InterfaceC0711Ka
    public Fragment OooO0oO(@InterfaceC4558ooOOOoO int i) {
        for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
            Fragment fragment = this.OooO00o.get(size);
            if (fragment != null && fragment.Oooo == i) {
                return fragment;
            }
        }
        for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.values()) {
            if (c0259OooO0oo != null) {
                Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
                if (fragmentOooOO0O.Oooo == i) {
                    return fragmentOooOO0O;
                }
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public Fragment OooO0oo(@InterfaceC0711Ka String str) {
        if (str != null) {
            for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
                Fragment fragment = this.OooO00o.get(size);
                if (fragment != null && str.equals(fragment.OoooO0)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.values()) {
            if (c0259OooO0oo != null) {
                Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
                if (str.equals(fragmentOooOO0O.OoooO0)) {
                    return fragmentOooOO0O;
                }
            }
        }
        return null;
    }

    public int OooOO0(@InterfaceC1485da Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.OoooOoO;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.OooO00o.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = this.OooO00o.get(i);
            if (fragment2.OoooOoO == viewGroup && (view2 = fragment2.OoooOoo) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.OooO00o.size()) {
                return -1;
            }
            Fragment fragment3 = this.OooO00o.get(iIndexOf);
            if (fragment3.OoooOoO == viewGroup && (view = fragment3.OoooOoo) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    public int OooOO0O() {
        return this.OooO0O0.size();
    }

    @InterfaceC1485da
    public List<C0259OooO0oo> OooOO0o() {
        ArrayList arrayList = new ArrayList();
        for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.values()) {
            if (c0259OooO0oo != null) {
                arrayList.add(c0259OooO0oo);
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public ArrayList<C4210oo0O0OO0> OooOOO() {
        return new ArrayList<>(this.OooO0OO.values());
    }

    @InterfaceC1485da
    public List<Fragment> OooOOO0() {
        ArrayList arrayList = new ArrayList();
        Iterator<C0259OooO0oo> it = this.OooO0O0.values().iterator();
        while (it.hasNext()) {
            C0259OooO0oo next = it.next();
            arrayList.add(next != null ? next.OooOO0O() : null);
        }
        return arrayList;
    }

    @InterfaceC0711Ka
    public C0259OooO0oo OooOOOO(@InterfaceC1485da String str) {
        return this.OooO0O0.get(str);
    }

    @InterfaceC1485da
    public List<Fragment> OooOOOo() {
        ArrayList arrayList;
        if (this.OooO00o.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.OooO00o) {
            arrayList = new ArrayList(this.OooO00o);
        }
        return arrayList;
    }

    @InterfaceC0711Ka
    public C4210oo0O0OO0 OooOOo(@InterfaceC1485da String str) {
        return this.OooO0OO.get(str);
    }

    public C4204oo0O00oo OooOOo0() {
        return this.OooO0Oo;
    }

    public void OooOOoo(@InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
        if (OooO0OO(fragmentOooOO0O.OooOo)) {
            return;
        }
        this.OooO0O0.put(fragmentOooOO0O.OooOo, c0259OooO0oo);
        if (fragmentOooOO0O.o000oOoO) {
            if (fragmentOooOO0O.OoooOO0) {
                this.OooO0Oo.OooO0oO(fragmentOooOO0O);
            } else {
                this.OooO0Oo.OooOOo(fragmentOooOO0O);
            }
            fragmentOooOO0O.o000oOoO = false;
        }
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Added fragment to active set ");
            sb.append(fragmentOooOO0O);
        }
    }

    public void OooOo(@InterfaceC0711Ka List<String> list) {
        this.OooO00o.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentOooO0o = OooO0o(str);
                if (fragmentOooO0o == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + C5333v7.OooO0Oo);
                }
                if (FragmentManager.o0000O(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("restoreSaveState: added (");
                    sb.append(str);
                    sb.append("): ");
                    sb.append(fragmentOooO0o);
                }
                OooO00o(fragmentOooO0o);
            }
        }
    }

    public void OooOo0() {
        Iterator<Fragment> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            C0259OooO0oo c0259OooO0oo = this.OooO0O0.get(it.next().OooOo);
            if (c0259OooO0oo != null) {
                c0259OooO0oo.OooOOO0();
            }
        }
        for (C0259OooO0oo c0259OooO0oo2 : this.OooO0O0.values()) {
            if (c0259OooO0oo2 != null) {
                c0259OooO0oo2.OooOOO0();
                Fragment fragmentOooOO0O = c0259OooO0oo2.OooOO0O();
                if (fragmentOooOO0O.OooOooo && !fragmentOooOO0O.o00oO0o()) {
                    if (fragmentOooOO0O.Oooo000 && !this.OooO0OO.containsKey(fragmentOooOO0O.OooOo)) {
                        c0259OooO0oo2.OooOOoo();
                    }
                    OooOo00(c0259OooO0oo2);
                }
            }
        }
    }

    public void OooOo00(@InterfaceC1485da C0259OooO0oo c0259OooO0oo) {
        Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
        if (fragmentOooOO0O.OoooOO0) {
            this.OooO0Oo.OooOOo(fragmentOooOO0O);
        }
        if (this.OooO0O0.put(fragmentOooOO0O.OooOo, null) != null && FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Removed fragment from active set ");
            sb.append(fragmentOooOO0O);
        }
    }

    public void OooOo0O(@InterfaceC1485da Fragment fragment) {
        synchronized (this.OooO00o) {
            this.OooO00o.remove(fragment);
        }
        fragment.OooOooO = false;
    }

    public void OooOo0o() {
        this.OooO0O0.clear();
    }

    @InterfaceC1485da
    public ArrayList<String> OooOoO() {
        ArrayList<String> arrayList = new ArrayList<>(this.OooO0O0.size());
        for (C0259OooO0oo c0259OooO0oo : this.OooO0O0.values()) {
            if (c0259OooO0oo != null) {
                Fragment fragmentOooOO0O = c0259OooO0oo.OooOO0O();
                c0259OooO0oo.OooOOoo();
                arrayList.add(fragmentOooOO0O.OooOo);
                if (FragmentManager.o0000O(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Saved state of ");
                    sb.append(fragmentOooOO0O);
                    sb.append(": ");
                    sb.append(fragmentOooOO0O.OooOo00);
                }
            }
        }
        return arrayList;
    }

    public void OooOoO0(@InterfaceC1485da ArrayList<C4210oo0O0OO0> arrayList) {
        this.OooO0OO.clear();
        for (C4210oo0O0OO0 c4210oo0O0OO0 : arrayList) {
            this.OooO0OO.put(c4210oo0O0OO0.OooOo00, c4210oo0O0OO0);
        }
    }

    @InterfaceC0711Ka
    public ArrayList<String> OooOoOO() {
        synchronized (this.OooO00o) {
            try {
                if (this.OooO00o.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.OooO00o.size());
                for (Fragment fragment : this.OooO00o) {
                    arrayList.add(fragment.OooOo);
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("saveAllState: adding fragment (");
                        sb.append(fragment.OooOo);
                        sb.append("): ");
                        sb.append(fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public C4210oo0O0OO0 OooOoo(@InterfaceC1485da String str, @InterfaceC0711Ka C4210oo0O0OO0 c4210oo0O0OO0) {
        return c4210oo0O0OO0 != null ? this.OooO0OO.put(str, c4210oo0O0OO0) : this.OooO0OO.remove(str);
    }

    public void OooOoo0(@InterfaceC1485da C4204oo0O00oo c4204oo0O00oo) {
        this.OooO0Oo = c4204oo0O00oo;
    }
}
