package com.ninja.engine;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.ninja.engine.Gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nOnBackPressedCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1855#2,2:116\n*S KotlinDebug\n*F\n+ 1 OnBackPressedCallback.kt\nandroidx/activity/OnBackPressedCallback\n*L\n67#1:116,2\n*E\n"})
public abstract class AbstractC0588Gb {
    public boolean OooO00o;

    @InterfaceC1993ka
    public final CopyOnWriteArrayList<InterfaceC2895o0o00Ooo> OooO0O0 = new CopyOnWriteArrayList<>();

    @InterfaceC0687Ja
    public InterfaceC4236oo0OO00o<C1736hE> OooO0OO;

    public AbstractC0588Gb(boolean z) {
        this.OooO00o = z;
    }

    @InterfaceC4821oooOooO0(name = "removeCancellable")
    public final void OooO(@InterfaceC1993ka InterfaceC2895o0o00Ooo interfaceC2895o0o00Ooo) {
        C4897ooooo0.OooOOOo(interfaceC2895o0o00Ooo, "cancellable");
        this.OooO0O0.remove(interfaceC2895o0o00Ooo);
    }

    @InterfaceC4821oooOooO0(name = "addCancellable")
    public final void OooO00o(@InterfaceC1993ka InterfaceC2895o0o00Ooo interfaceC2895o0o00Ooo) {
        C4897ooooo0.OooOOOo(interfaceC2895o0o00Ooo, "cancellable");
        this.OooO0O0.add(interfaceC2895o0o00Ooo);
    }

    @InterfaceC0687Ja
    public final InterfaceC4236oo0OO00o<C1736hE> OooO0O0() {
        return this.OooO0OO;
    }

    @InterfaceC5202t0
    public abstract void OooO0Oo();

    @InterfaceC5202t0
    public void OooO0o(@InterfaceC1993ka C2667o0O0oOO0 c2667o0O0oOO0) {
        C4897ooooo0.OooOOOo(c2667o0O0oOO0, "backEvent");
    }

    @InterfaceC5202t0
    public void OooO0o0(@InterfaceC1993ka C2667o0O0oOO0 c2667o0O0oOO0) {
        C4897ooooo0.OooOOOo(c2667o0O0oOO0, "backEvent");
    }

    @InterfaceC5202t0
    public final boolean OooO0oO() {
        return this.OooO00o;
    }

    @InterfaceC5202t0
    public final void OooO0oo() {
        Iterator<T> it = this.OooO0O0.iterator();
        while (it.hasNext()) {
            ((InterfaceC2895o0o00Ooo) it.next()).cancel();
        }
    }

    @InterfaceC5202t0
    public final void OooOO0(boolean z) {
        this.OooO00o = z;
        InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o = this.OooO0OO;
        if (interfaceC4236oo0OO00o != null) {
            interfaceC4236oo0OO00o.OooOO0O();
        }
    }

    public final void OooOO0O(@InterfaceC0687Ja InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        this.OooO0OO = interfaceC4236oo0OO00o;
    }

    @InterfaceC5202t0
    public void OooO0OO() {
    }
}
