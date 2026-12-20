package com.ninja.engine;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public abstract class Yx {
    public abstract void OooO00o(@InterfaceC1485da Runnable runnable);

    public void OooO0O0(@InterfaceC1485da Runnable runnable) {
        if (OooO0OO()) {
            runnable.run();
        } else {
            OooO0Oo(runnable);
        }
    }

    public abstract boolean OooO0OO();

    public abstract void OooO0Oo(@InterfaceC1485da Runnable runnable);
}
