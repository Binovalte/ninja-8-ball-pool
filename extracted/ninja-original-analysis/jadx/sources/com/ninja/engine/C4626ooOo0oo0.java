package com.ninja.engine;

import androidx.lifecycle.C0274OooOo0O;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nInitializerViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactory\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,115:1\n13579#2,2:116\n*S KotlinDebug\n*F\n+ 1 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactory\n*L\n105#1:116,2\n*E\n"})
public final class C4626ooOo0oo0 implements C0274OooOo0O.OooO0O0 {

    @InterfaceC1993ka
    public final BG<?>[] OooO0O0;

    public C4626ooOo0oo0(@InterfaceC1993ka BG<?>... bgArr) {
        C4897ooooo0.OooOOOo(bgArr, "initializers");
        this.OooO0O0 = bgArr;
    }

    @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
    public /* synthetic */ AbstractC5596zG OooO00o(Class cls) {
        return DG.OooO00o(this, cls);
    }

    @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
    @InterfaceC1993ka
    public <T extends AbstractC5596zG> T OooO0O0(@InterfaceC1993ka Class<T> cls, @InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "extras");
        T t = null;
        for (BG<?> bg : this.OooO0O0) {
            if (C4897ooooo0.OooO0oO(bg.OooO00o(), cls)) {
                T tOooOoO = bg.OooO0O0().OooOoO(abstractC3378oO0o0o0);
                t = tOooOoO instanceof AbstractC5596zG ? tOooOoO : null;
            }
        }
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("No initializer set for given class " + cls.getName());
    }
}
