package com.ninja.engine;

import androidx.lifecycle.C0274OooOo0O;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nInitializerViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryBuilder\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,115:1\n37#2,2:116\n*S KotlinDebug\n*F\n+ 1 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryBuilder\n*L\n54#1:116,2\n*E\n"})
@AG
public final class C4625ooOo0oo {

    @InterfaceC1993ka
    public final List<BG<?>> OooO00o = new ArrayList();

    public final <T extends AbstractC5596zG> void OooO00o(@InterfaceC1993ka InterfaceC4849oooo0Oo0<T> interfaceC4849oooo0Oo0, @InterfaceC1993ka InterfaceC4234oo0OO00<? super AbstractC3378oO0o0o0, ? extends T> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4849oooo0Oo0, "clazz");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "initializer");
        this.OooO00o.add(new BG<>(C4812oooOoOo.OooO0Oo(interfaceC4849oooo0Oo0), interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public final C0274OooOo0O.OooO0O0 OooO0O0() {
        BG[] bgArr = (BG[]) this.OooO00o.toArray(new BG[0]);
        return new C4626ooOo0oo0((BG[]) Arrays.copyOf(bgArr, bgArr.length));
    }
}
