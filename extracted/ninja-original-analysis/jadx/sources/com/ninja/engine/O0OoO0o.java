package com.ninja.engine;

import androidx.lifecycle.LiveData;

/* JADX INFO: loaded from: classes.dex */
public final class O0OoO0o {

    @InterfaceC1585eu({"SMAP\nLiveData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveData.kt\nandroidx/lifecycle/LiveDataKt$observe$wrappedObserver$1\n*L\n1#1,55:1\n*E\n"})
    public static final class OooO00o<T> implements InterfaceC5480xb {
        public final /* synthetic */ InterfaceC4234oo0OO00<T, C1736hE> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC5480xb
        public final void OooO0O0(T t) {
            this.OooO00o.OooOoO(t);
        }
    }

    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "This extension method is not required when using Kotlin 1.4. You should remove \"import androidx.lifecycle.observe\"")
    @InterfaceC5202t0
    public static final <T> InterfaceC5480xb<T> OooO00o(@InterfaceC1993ka LiveData<T> liveData, @InterfaceC1993ka O0O000O o0o000o, @InterfaceC1993ka InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(liveData, "<this>");
        C4897ooooo0.OooOOOo(o0o000o, "owner");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "onChanged");
        OooO00o oooO00o = new OooO00o(interfaceC4234oo0OO00);
        liveData.OooOO0O(o0o000o, oooO00o);
        return oooO00o;
    }
}
