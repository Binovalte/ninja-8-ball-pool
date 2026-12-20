package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import com.ninja.engine.F1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.o0oOoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
@XD
public class C3025o0oOoooO<T extends F1<T>> {
    public final Map<Integer, T> OooO00o = new HashMap();
    public final Set<Integer> OooO0O0 = new HashSet();
    public OooO0O0 OooO0OO;
    public boolean OooO0Oo;
    public boolean OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o0oOoooO$OooO00o */
    public class OooO00o implements F1.OooO00o<T> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.F1.OooO00o
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void OooO00o(T t, boolean z) {
            if (!z) {
                C3025o0oOoooO c3025o0oOoooO = C3025o0oOoooO.this;
                if (!c3025o0oOoooO.OooOo00(t, c3025o0oOoooO.OooO0o0)) {
                    return;
                }
            } else if (!C3025o0oOoooO.this.OooO0oO(t)) {
                return;
            }
            C3025o0oOoooO.this.OooOOO();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0oOoooO$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(@InterfaceC1485da Set<Integer> set);
    }

    @InterfaceC1485da
    public Set<Integer> OooO() {
        return new HashSet(this.OooO0O0);
    }

    public void OooO0o(@InterfaceC4558ooOOOoO int i) {
        T t = this.OooO00o.get(Integer.valueOf(i));
        if (t != null && OooO0oO(t)) {
            OooOOO();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void OooO0o0(T t) {
        this.OooO00o.put(Integer.valueOf(t.getId()), t);
        if (t.isChecked()) {
            OooO0oO(t);
        }
        t.setInternalOnCheckedChangeListener(new OooO00o());
    }

    public final boolean OooO0oO(@InterfaceC1485da F1<T> f1) {
        int id = f1.getId();
        if (this.OooO0O0.contains(Integer.valueOf(id))) {
            return false;
        }
        T t = this.OooO00o.get(Integer.valueOf(OooOO0O()));
        if (t != null) {
            OooOo00(t, false);
        }
        boolean zAdd = this.OooO0O0.add(Integer.valueOf(id));
        if (!f1.isChecked()) {
            f1.setChecked(true);
        }
        return zAdd;
    }

    public void OooO0oo() {
        boolean z = !this.OooO0O0.isEmpty();
        Iterator<T> it = this.OooO00o.values().iterator();
        while (it.hasNext()) {
            OooOo00(it.next(), false);
        }
        if (z) {
            OooOOO();
        }
    }

    @InterfaceC1485da
    public List<Integer> OooOO0(@InterfaceC1485da ViewGroup viewGroup) {
        Set<Integer> setOooO = OooO();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof F1) && setOooO.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    @InterfaceC4558ooOOOoO
    public int OooOO0O() {
        if (!this.OooO0Oo || this.OooO0O0.isEmpty()) {
            return -1;
        }
        return this.OooO0O0.iterator().next().intValue();
    }

    public boolean OooOO0o() {
        return this.OooO0o0;
    }

    public final void OooOOO() {
        OooO0O0 oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null) {
            oooO0O0.OooO00o(OooO());
        }
    }

    public boolean OooOOO0() {
        return this.OooO0Oo;
    }

    public void OooOOOO(T t) {
        t.setInternalOnCheckedChangeListener(null);
        this.OooO00o.remove(Integer.valueOf(t.getId()));
        this.OooO0O0.remove(Integer.valueOf(t.getId()));
    }

    public void OooOOOo(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        this.OooO0OO = oooO0O0;
    }

    public void OooOOo(boolean z) {
        if (this.OooO0Oo != z) {
            this.OooO0Oo = z;
            OooO0oo();
        }
    }

    public void OooOOo0(boolean z) {
        this.OooO0o0 = z;
    }

    public void OooOOoo(@InterfaceC4558ooOOOoO int i) {
        T t = this.OooO00o.get(Integer.valueOf(i));
        if (t != null && OooOo00(t, this.OooO0o0)) {
            OooOOO();
        }
    }

    public final boolean OooOo00(@InterfaceC1485da F1<T> f1, boolean z) {
        int id = f1.getId();
        if (!this.OooO0O0.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z && this.OooO0O0.size() == 1 && this.OooO0O0.contains(Integer.valueOf(id))) {
            f1.setChecked(true);
            return false;
        }
        boolean zRemove = this.OooO0O0.remove(Integer.valueOf(id));
        if (f1.isChecked()) {
            f1.setChecked(false);
        }
        return zRemove;
    }
}
