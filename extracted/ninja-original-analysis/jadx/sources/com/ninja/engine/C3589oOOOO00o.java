package com.ninja.engine;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.oOOOO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3589oOOOO00o {
    public static C3589oOOOO00o OooO0OO;
    public final Map<Integer, C3636oOOOoo00> OooO00o = new ConcurrentHashMap();
    public final AtomicInteger OooO0O0 = new AtomicInteger();

    public static C3589oOOOO00o OooO0oO() {
        if (OooO0OO == null) {
            synchronized (C3589oOOOO00o.class) {
                try {
                    if (OooO0OO == null) {
                        OooO0OO = new C3589oOOOO00o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0OO;
    }

    public static void OooOO0() {
        OooO0oO();
    }

    public EnumC5317uv OooO(int i) {
        C3636oOOOoo00 c3636oOOOoo00 = this.OooO00o.get(Integer.valueOf(i));
        return c3636oOOOoo00 != null ? c3636oOOOoo00.OooOoo0() : EnumC5317uv.UNKNOWN;
    }

    public void OooO00o(C3636oOOOoo00 c3636oOOOoo00) {
        this.OooO00o.put(Integer.valueOf(c3636oOOOoo00.OooOOo()), c3636oOOOoo00);
        c3636oOOOoo00.OoooO(EnumC5317uv.QUEUED);
        c3636oOOOoo00.OoooO0O(OooO0oo());
        c3636oOOOoo00.Oooo0o0(C3324oO0Oo00.OooO0O0().OooO00o().OooO0O0().submit(new oOOOO0O0(c3636oOOOoo00)));
    }

    public void OooO0O0(int i) {
        OooO0o0(this.OooO00o.get(Integer.valueOf(i)));
    }

    public void OooO0OO(Object obj) {
        Iterator<Map.Entry<Integer, C3636oOOOoo00>> it = this.OooO00o.entrySet().iterator();
        while (it.hasNext()) {
            C3636oOOOoo00 value = it.next().getValue();
            if ((value.OooOoo() instanceof String) && (obj instanceof String)) {
                if (((String) value.OooOoo()).equals((String) obj)) {
                    OooO0o0(value);
                }
            } else if (value.OooOoo().equals(obj)) {
                OooO0o0(value);
            }
        }
    }

    public void OooO0Oo() {
        Iterator<Map.Entry<Integer, C3636oOOOoo00>> it = this.OooO00o.entrySet().iterator();
        while (it.hasNext()) {
            OooO0o0(it.next().getValue());
        }
    }

    public void OooO0o(C3636oOOOoo00 c3636oOOOoo00) {
        this.OooO00o.remove(Integer.valueOf(c3636oOOOoo00.OooOOo()));
    }

    public final void OooO0o0(C3636oOOOoo00 c3636oOOOoo00) {
        if (c3636oOOOoo00 != null) {
            c3636oOOOoo00.OooO0o();
            this.OooO00o.remove(Integer.valueOf(c3636oOOOoo00.OooOOo()));
        }
    }

    public final int OooO0oo() {
        return this.OooO0O0.incrementAndGet();
    }

    public void OooOO0O(int i) {
        C3636oOOOoo00 c3636oOOOoo00 = this.OooO00o.get(Integer.valueOf(i));
        if (c3636oOOOoo00 != null) {
            c3636oOOOoo00.OoooO(EnumC5317uv.PAUSED);
        }
    }

    public void OooOO0o(int i) {
        C3636oOOOoo00 c3636oOOOoo00 = this.OooO00o.get(Integer.valueOf(i));
        if (c3636oOOOoo00 != null) {
            c3636oOOOoo00.OoooO(EnumC5317uv.QUEUED);
            c3636oOOOoo00.Oooo0o0(C3324oO0Oo00.OooO0O0().OooO00o().OooO0O0().submit(new oOOOO0O0(c3636oOOOoo00)));
        }
    }
}
