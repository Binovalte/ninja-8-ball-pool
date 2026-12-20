package com.ninja.engine;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class J<T, Y> {
    public final Map<T, OooO00o<Y>> OooO00o = new LinkedHashMap(100, 0.75f, true);
    public final long OooO0O0;
    public long OooO0OO;
    public long OooO0Oo;

    public static final class OooO00o<Y> {
        public final Y OooO00o;
        public final int OooO0O0;

        public OooO00o(Y y, int i) {
            this.OooO00o = y;
            this.OooO0O0 = i;
        }
    }

    public J(long j) {
        this.OooO0O0 = j;
        this.OooO0OO = j;
    }

    public synchronized boolean OooO(@InterfaceC1485da T t) {
        return this.OooO00o.containsKey(t);
    }

    public void OooO0O0() {
        OooOOo0(0L);
    }

    public synchronized void OooO0OO(float f) {
        try {
            if (f < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.OooO0OO = Math.round(this.OooO0O0 * f);
            OooOO0();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long OooO0Oo() {
        return this.OooO0Oo;
    }

    public synchronized long OooO0o0() {
        return this.OooO0OO;
    }

    public final void OooOO0() {
        OooOOo0(this.OooO0OO);
    }

    @InterfaceC0711Ka
    public synchronized Y OooOO0O(@InterfaceC1485da T t) {
        OooO00o<Y> oooO00o;
        oooO00o = this.OooO00o.get(t);
        return oooO00o != null ? oooO00o.OooO00o : null;
    }

    public synchronized int OooOO0o() {
        return this.OooO00o.size();
    }

    public int OooOOO0(@InterfaceC0711Ka Y y) {
        return 1;
    }

    @InterfaceC0711Ka
    public synchronized Y OooOOOO(@InterfaceC1485da T t, @InterfaceC0711Ka Y y) {
        int iOooOOO0 = OooOOO0(y);
        long j = iOooOOO0;
        if (j >= this.OooO0OO) {
            OooOOO(t, y);
            return null;
        }
        if (y != null) {
            this.OooO0Oo += j;
        }
        OooO00o<Y> oooO00oPut = this.OooO00o.put(t, y == null ? null : new OooO00o<>(y, iOooOOO0));
        if (oooO00oPut != null) {
            this.OooO0Oo -= (long) oooO00oPut.OooO0O0;
            if (!oooO00oPut.OooO00o.equals(y)) {
                OooOOO(t, oooO00oPut.OooO00o);
            }
        }
        OooOO0();
        return oooO00oPut != null ? oooO00oPut.OooO00o : null;
    }

    @InterfaceC0711Ka
    public synchronized Y OooOOOo(@InterfaceC1485da T t) {
        OooO00o<Y> oooO00oRemove = this.OooO00o.remove(t);
        if (oooO00oRemove == null) {
            return null;
        }
        this.OooO0Oo -= (long) oooO00oRemove.OooO0O0;
        return oooO00oRemove.OooO00o;
    }

    public synchronized void OooOOo0(long j) {
        while (this.OooO0Oo > j) {
            Iterator<Map.Entry<T, OooO00o<Y>>> it = this.OooO00o.entrySet().iterator();
            Map.Entry<T, OooO00o<Y>> next = it.next();
            OooO00o<Y> value = next.getValue();
            this.OooO0Oo -= (long) value.OooO0O0;
            T key = next.getKey();
            it.remove();
            OooOOO(key, value.OooO00o);
        }
    }

    public void OooOOO(@InterfaceC1485da T t, @InterfaceC0711Ka Y y) {
    }
}
