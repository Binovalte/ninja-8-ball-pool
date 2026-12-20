package com.ninja.engine;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.zG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5596zG {

    @InterfaceC0711Ka
    public final Map<String, Object> OooO00o;

    @InterfaceC0711Ka
    public final Set<Closeable> OooO0O0;
    public volatile boolean OooO0OO;

    public AbstractC5596zG() {
        this.OooO00o = new HashMap();
        this.OooO0O0 = new LinkedHashSet();
        this.OooO0OO = false;
    }

    public static void OooO0OO(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void OooO00o(@InterfaceC1485da Closeable closeable) {
        Set<Closeable> set = this.OooO0O0;
        if (set != null) {
            synchronized (set) {
                this.OooO0O0.add(closeable);
            }
        }
    }

    @InterfaceC5202t0
    public final void OooO0O0() {
        this.OooO0OO = true;
        Map<String, Object> map = this.OooO00o;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator<Object> it = this.OooO00o.values().iterator();
                    while (it.hasNext()) {
                        OooO0OO(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set<Closeable> set = this.OooO0O0;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator<Closeable> it2 = this.OooO0O0.iterator();
                    while (it2.hasNext()) {
                        OooO0OO(it2.next());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        OooO0o0();
    }

    public <T> T OooO0Oo(String str) {
        T t;
        Map<String, Object> map = this.OooO00o;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t = (T) this.OooO00o.get(str);
        }
        return t;
    }

    public <T> T OooO0o(String str, T t) {
        Object obj;
        synchronized (this.OooO00o) {
            try {
                obj = this.OooO00o.get(str);
                if (obj == null) {
                    this.OooO00o.put(str, t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            t = (T) obj;
        }
        if (this.OooO0OO) {
            OooO0OO(t);
        }
        return t;
    }

    public AbstractC5596zG(@InterfaceC1485da Closeable... closeableArr) {
        this.OooO00o = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.OooO0O0 = linkedHashSet;
        this.OooO0OO = false;
        linkedHashSet.addAll(Arrays.asList(closeableArr));
    }

    public void OooO0o0() {
    }
}
