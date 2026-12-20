package com.ninja.engine;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class J6 {
    public final AtomicReference<C5587z7> OooO00o = new AtomicReference<>();
    public final C2569o00ooo0o<C5587z7, List<Class<?>>> OooO0O0 = new C2569o00ooo0o<>();

    public void OooO00o() {
        synchronized (this.OooO0O0) {
            this.OooO0O0.clear();
        }
    }

    @InterfaceC0711Ka
    public List<Class<?>> OooO0O0(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2, @InterfaceC1485da Class<?> cls3) {
        List<Class<?>> list;
        C5587z7 andSet = this.OooO00o.getAndSet(null);
        if (andSet == null) {
            andSet = new C5587z7(cls, cls2, cls3);
        } else {
            andSet.OooO0O0(cls, cls2, cls3);
        }
        synchronized (this.OooO0O0) {
            list = this.OooO0O0.get(andSet);
        }
        this.OooO00o.set(andSet);
        return list;
    }

    public void OooO0OO(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2, @InterfaceC1485da Class<?> cls3, @InterfaceC1485da List<Class<?>> list) {
        synchronized (this.OooO0O0) {
            this.OooO0O0.put(new C5587z7(cls, cls2, cls3), list);
        }
    }
}
