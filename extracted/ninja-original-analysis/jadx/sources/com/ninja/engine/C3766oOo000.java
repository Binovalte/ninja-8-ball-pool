package com.ninja.engine;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3766oOo000 {
    public final List<OooO00o<?>> OooO00o = new ArrayList();

    /* JADX INFO: renamed from: com.ninja.engine.oOo000$OooO00o */
    public static final class OooO00o<T> {
        public final Class<T> OooO00o;
        public final InterfaceC3767oOo0000<T> OooO0O0;

        public OooO00o(@InterfaceC1485da Class<T> cls, @InterfaceC1485da InterfaceC3767oOo0000<T> interfaceC3767oOo0000) {
            this.OooO00o = cls;
            this.OooO0O0 = interfaceC3767oOo0000;
        }

        public boolean OooO00o(@InterfaceC1485da Class<?> cls) {
            return this.OooO00o.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void OooO00o(@InterfaceC1485da Class<T> cls, @InterfaceC1485da InterfaceC3767oOo0000<T> interfaceC3767oOo0000) {
        this.OooO00o.add(new OooO00o<>(cls, interfaceC3767oOo0000));
    }

    @InterfaceC0711Ka
    public synchronized <T> InterfaceC3767oOo0000<T> OooO0O0(@InterfaceC1485da Class<T> cls) {
        for (OooO00o<?> oooO00o : this.OooO00o) {
            if (oooO00o.OooO00o(cls)) {
                return (InterfaceC3767oOo0000<T>) oooO00o.OooO0O0;
            }
        }
        return null;
    }

    public synchronized <T> void OooO0OO(@InterfaceC1485da Class<T> cls, @InterfaceC1485da InterfaceC3767oOo0000<T> interfaceC3767oOo0000) {
        this.OooO00o.add(0, new OooO00o<>(cls, interfaceC3767oOo0000));
    }
}
