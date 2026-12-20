package com.ninja.engine;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CA {
    public final List<OooO00o<?, ?>> OooO00o = new ArrayList();

    public static final class OooO00o<Z, R> {
        public final Class<Z> OooO00o;
        public final Class<R> OooO0O0;
        public final InterfaceC0699Jm<Z, R> OooO0OO;

        public OooO00o(@InterfaceC1485da Class<Z> cls, @InterfaceC1485da Class<R> cls2, @InterfaceC1485da InterfaceC0699Jm<Z, R> interfaceC0699Jm) {
            this.OooO00o = cls;
            this.OooO0O0 = cls2;
            this.OooO0OO = interfaceC0699Jm;
        }

        public boolean OooO00o(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2) {
            return this.OooO00o.isAssignableFrom(cls) && cls2.isAssignableFrom(this.OooO0O0);
        }
    }

    @InterfaceC1485da
    public synchronized <Z, R> InterfaceC0699Jm<Z, R> OooO00o(@InterfaceC1485da Class<Z> cls, @InterfaceC1485da Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C2040lE.OooO0O0();
        }
        for (OooO00o<?, ?> oooO00o : this.OooO00o) {
            if (oooO00o.OooO00o(cls, cls2)) {
                return (InterfaceC0699Jm<Z, R>) oooO00o.OooO0OO;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @InterfaceC1485da
    public synchronized <Z, R> List<Class<R>> OooO0O0(@InterfaceC1485da Class<Z> cls, @InterfaceC1485da Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (OooO00o<?, ?> oooO00o : this.OooO00o) {
            if (oooO00o.OooO00o(cls, cls2) && !arrayList.contains(oooO00o.OooO0O0)) {
                arrayList.add(oooO00o.OooO0O0);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void OooO0OO(@InterfaceC1485da Class<Z> cls, @InterfaceC1485da Class<R> cls2, @InterfaceC1485da InterfaceC0699Jm<Z, R> interfaceC0699Jm) {
        this.OooO00o.add(new OooO00o<>(cls, cls2, interfaceC0699Jm));
    }
}
