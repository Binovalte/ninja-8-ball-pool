package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.Cu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0511Cu {
    public final ArrayList<Object> OooO00o;

    public C0511Cu(int i) {
        this.OooO00o = new ArrayList<>(i);
    }

    public void OooO00o(Object obj) {
        this.OooO00o.add(obj);
    }

    public void OooO0O0(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.OooO00o;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.OooO00o, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.OooO00o.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.OooO00o.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.OooO00o.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int OooO0OO() {
        return this.OooO00o.size();
    }

    public Object[] OooO0Oo(Object[] objArr) {
        return this.OooO00o.toArray(objArr);
    }
}
