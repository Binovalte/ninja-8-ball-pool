package com.bumptech.glide.load.data;

import com.ninja.engine.C1760hh;
import com.ninja.engine.InterfaceC1485da;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class OooO0O0 {
    public static final com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<?> OooO0O0 = new OooO00o();
    public final Map<Class<?>, com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<?>> OooO00o = new HashMap();

    public class OooO00o implements com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<Object> {
        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        public Class<Object> OooO00o() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        public com.bumptech.glide.load.data.OooO00o<Object> OooO0O0(@InterfaceC1485da Object obj) {
            return new C0043OooO0O0(obj);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public static final class C0043OooO0O0 implements com.bumptech.glide.load.data.OooO00o<Object> {
        public final Object OooO00o;

        public C0043OooO0O0(@InterfaceC1485da Object obj) {
            this.OooO00o = obj;
        }

        @Override // com.bumptech.glide.load.data.OooO00o
        public void OooO0O0() {
        }

        @Override // com.bumptech.glide.load.data.OooO00o
        @InterfaceC1485da
        public Object OooO0OO() {
            return this.OooO00o;
        }
    }

    @InterfaceC1485da
    public synchronized <T> com.bumptech.glide.load.data.OooO00o<T> OooO00o(@InterfaceC1485da T t) {
        com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<?> interfaceC0042OooO00o;
        try {
            C1760hh.OooO0o0(t);
            interfaceC0042OooO00o = this.OooO00o.get(t.getClass());
            if (interfaceC0042OooO00o == null) {
                for (com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<?> interfaceC0042OooO00o2 : this.OooO00o.values()) {
                    if (interfaceC0042OooO00o2.OooO00o().isAssignableFrom(t.getClass())) {
                        interfaceC0042OooO00o = interfaceC0042OooO00o2;
                        break;
                    }
                }
            }
            if (interfaceC0042OooO00o == null) {
                interfaceC0042OooO00o = OooO0O0;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (com.bumptech.glide.load.data.OooO00o<T>) interfaceC0042OooO00o.OooO0O0(t);
    }

    public synchronized void OooO0O0(@InterfaceC1485da com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<?> interfaceC0042OooO00o) {
        this.OooO00o.put(interfaceC0042OooO00o.OooO00o(), interfaceC0042OooO00o);
    }
}
