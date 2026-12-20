package com.ninja.engine;

import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4222oo0O0o00 {
    public static final AbstractC4223oo0O0o0O OooO00o = new C4219oo0O0o0();
    public static final AbstractC4223oo0O0o0O OooO0O0 = OooO0OO();

    public static void OooO00o(Fragment fragment, Fragment fragment2, boolean z, C2569o00ooo0o<String, View> c2569o00ooo0o, boolean z2) {
        AbstractC1928jr abstractC1928jrOooOo0o = z ? fragment2.OooOo0o() : fragment.OooOo0o();
        if (abstractC1928jrOooOo0o != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = c2569o00ooo0o == null ? 0 : c2569o00ooo0o.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(c2569o00ooo0o.OooO(i));
                arrayList.add(c2569o00ooo0o.OooOOO0(i));
            }
            if (z2) {
                abstractC1928jrOooOo0o.OooO0oO(arrayList2, arrayList, null);
            } else {
                abstractC1928jrOooOo0o.OooO0o(arrayList2, arrayList, null);
            }
        }
    }

    public static String OooO0O0(C2569o00ooo0o<String, String> c2569o00ooo0o, String str) {
        int size = c2569o00ooo0o.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(c2569o00ooo0o.OooOOO0(i))) {
                return c2569o00ooo0o.OooO(i);
            }
        }
        return null;
    }

    public static AbstractC4223oo0O0o0O OooO0OO() {
        try {
            return (AbstractC4223oo0O0o0O) C4216oo0O0o.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void OooO0Oo(@InterfaceC1485da C2569o00ooo0o<String, String> c2569o00ooo0o, @InterfaceC1485da C2569o00ooo0o<String, View> c2569o00ooo0o2) {
        for (int size = c2569o00ooo0o.size() - 1; size >= 0; size--) {
            if (!c2569o00ooo0o2.containsKey(c2569o00ooo0o.OooOOO0(size))) {
                c2569o00ooo0o.OooOO0O(size);
            }
        }
    }

    public static boolean OooO0o() {
        return (OooO00o == null && OooO0O0 == null) ? false : true;
    }

    public static void OooO0o0(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }
}
