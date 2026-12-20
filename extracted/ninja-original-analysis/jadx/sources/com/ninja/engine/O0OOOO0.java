package com.ninja.engine;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class O0OOOO0 {
    public static final O0oOOO<?, ?, ?> OooO0OO = new O0oOOO<>(Object.class, Object.class, Object.class, Collections.singletonList(new oOO0000O(Object.class, Object.class, Object.class, Collections.emptyList(), new C2040lE(), null)), null);
    public final C2569o00ooo0o<C5587z7, O0oOOO<?, ?, ?>> OooO00o = new C2569o00ooo0o<>();
    public final AtomicReference<C5587z7> OooO0O0 = new AtomicReference<>();

    @InterfaceC0711Ka
    public <Data, TResource, Transcode> O0oOOO<Data, TResource, Transcode> OooO00o(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        O0oOOO<Data, TResource, Transcode> o0oOOO;
        C5587z7 c5587z7OooO0O0 = OooO0O0(cls, cls2, cls3);
        synchronized (this.OooO00o) {
            o0oOOO = (O0oOOO) this.OooO00o.get(c5587z7OooO0O0);
        }
        this.OooO0O0.set(c5587z7OooO0O0);
        return o0oOOO;
    }

    public final C5587z7 OooO0O0(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        C5587z7 andSet = this.OooO0O0.getAndSet(null);
        if (andSet == null) {
            andSet = new C5587z7();
        }
        andSet.OooO0O0(cls, cls2, cls3);
        return andSet;
    }

    public boolean OooO0OO(@InterfaceC0711Ka O0oOOO<?, ?, ?> o0oOOO) {
        return OooO0OO.equals(o0oOOO);
    }

    public void OooO0Oo(Class<?> cls, Class<?> cls2, Class<?> cls3, @InterfaceC0711Ka O0oOOO<?, ?, ?> o0oOOO) {
        synchronized (this.OooO00o) {
            C2569o00ooo0o<C5587z7, O0oOOO<?, ?, ?>> c2569o00ooo0o = this.OooO00o;
            C5587z7 c5587z7 = new C5587z7(cls, cls2, cls3);
            if (o0oOOO == null) {
                o0oOOO = OooO0OO;
            }
            c2569o00ooo0o.put(c5587z7, o0oOOO);
        }
    }
}
