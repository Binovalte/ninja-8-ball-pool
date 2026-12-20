package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oO0OoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nLockExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockExt.kt\nandroidx/collection/internal/LockExtKt\n+ 2 Lock.jvm.kt\nandroidx/collection/internal/Lock\n*L\n1#1,27:1\n26#2:28\n*S KotlinDebug\n*F\n+ 1 LockExt.kt\nandroidx/collection/internal/LockExtKt\n*L\n25#1:28\n*E\n"})
public final class C3340oO0OoOOo {
    public static final <T> T OooO00o(@InterfaceC1993ka C3352oO0Oooo0 c3352oO0Oooo0, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        T tOooOO0O;
        C4897ooooo0.OooOOOo(c3352oO0Oooo0, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "block");
        synchronized (c3352oO0Oooo0) {
            try {
                tOooOO0O = interfaceC4236oo0OO00o.OooOO0O();
                C4631ooOoO000.OooO0Oo(1);
            } finally {
                C4631ooOoO000.OooO0Oo(1);
                C4631ooOoO000.OooO0OO(1);
            }
        }
        return tOooOO0O;
    }
}
