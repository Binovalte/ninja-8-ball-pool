package com.ninja.engine;

import android.app.Application;

/* JADX INFO: renamed from: com.ninja.engine.o000oooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2354o000oooO extends AbstractC5596zG {

    @InterfaceC1993ka
    public final Application OooO0Oo;

    public C2354o000oooO(@InterfaceC1993ka Application application) {
        C4897ooooo0.OooOOOo(application, "application");
        this.OooO0Oo = application;
    }

    @InterfaceC1993ka
    public <T extends Application> T OooO0oO() {
        T t = (T) this.OooO0Oo;
        C4897ooooo0.OooOOO(t, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return t;
    }
}
