package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class OooOOO0 {
    public static final int OooO0OO = -1;
    public SparseIntArray OooO00o = new SparseIntArray();
    public HashMap<Integer, HashSet<WeakReference<OooO00o>>> OooO0O0 = new HashMap<>();

    public interface OooO00o {
        void OooO00o(int i, int i2, int i3);
    }

    public void OooO00o(int i, OooO00o oooO00o) {
        HashSet<WeakReference<OooO00o>> hashSet = this.OooO0O0.get(Integer.valueOf(i));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.OooO0O0.put(Integer.valueOf(i), hashSet);
        }
        hashSet.add(new WeakReference<>(oooO00o));
    }

    public void OooO0O0() {
        this.OooO0O0.clear();
    }

    public void OooO0OO(int i, int i2) {
        int i3 = this.OooO00o.get(i, -1);
        if (i3 == i2) {
            return;
        }
        this.OooO00o.put(i, i2);
        HashSet<WeakReference<OooO00o>> hashSet = this.OooO0O0.get(Integer.valueOf(i));
        if (hashSet == null) {
            return;
        }
        Iterator<WeakReference<OooO00o>> it = hashSet.iterator();
        boolean z = false;
        while (it.hasNext()) {
            OooO00o oooO00o = it.next().get();
            if (oooO00o != null) {
                oooO00o.OooO00o(i, i2, i3);
            } else {
                z = true;
            }
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (WeakReference<OooO00o> weakReference : hashSet) {
                if (weakReference.get() == null) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
    }

    public int OooO0Oo(int i) {
        return this.OooO00o.get(i, -1);
    }

    public void OooO0o(OooO00o oooO00o) {
        Iterator<Integer> it = this.OooO0O0.keySet().iterator();
        while (it.hasNext()) {
            OooO0o0(it.next().intValue(), oooO00o);
        }
    }

    public void OooO0o0(int i, OooO00o oooO00o) {
        HashSet<WeakReference<OooO00o>> hashSet = this.OooO0O0.get(Integer.valueOf(i));
        if (hashSet == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference<OooO00o> weakReference : hashSet) {
            OooO00o oooO00o2 = weakReference.get();
            if (oooO00o2 == null || oooO00o2 == oooO00o) {
                arrayList.add(weakReference);
            }
        }
        hashSet.removeAll(arrayList);
    }
}
