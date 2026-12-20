package com.ninja.engine;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0578Fm {
    public final List<OooO00o<?>> OooO00o = new ArrayList();

    /* JADX INFO: renamed from: com.ninja.engine.Fm$OooO00o */
    public static final class OooO00o<T> {
        public final Class<T> OooO00o;
        public final InterfaceC0557Em<T> OooO0O0;

        public OooO00o(@InterfaceC1485da Class<T> cls, @InterfaceC1485da InterfaceC0557Em<T> interfaceC0557Em) {
            this.OooO00o = cls;
            this.OooO0O0 = interfaceC0557Em;
        }

        public boolean OooO00o(@InterfaceC1485da Class<?> cls) {
            return this.OooO00o.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void OooO00o(@InterfaceC1485da Class<Z> cls, @InterfaceC1485da InterfaceC0557Em<Z> interfaceC0557Em) {
        this.OooO00o.add(new OooO00o<>(cls, interfaceC0557Em));
    }

    @InterfaceC0711Ka
    public synchronized <Z> InterfaceC0557Em<Z> OooO0O0(@InterfaceC1485da Class<Z> cls) {
        int size = this.OooO00o.size();
        for (int i = 0; i < size; i++) {
            OooO00o<?> oooO00o = this.OooO00o.get(i);
            if (oooO00o.OooO00o(cls)) {
                return (InterfaceC0557Em<Z>) oooO00o.OooO0O0;
            }
        }
        return null;
    }

    public synchronized <Z> void OooO0OO(@InterfaceC1485da Class<Z> cls, @InterfaceC1485da InterfaceC0557Em<Z> interfaceC0557Em) {
        this.OooO00o.add(0, new OooO00o<>(cls, interfaceC0557Em));
    }
}
