package com.ninja.engine;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ninja.engine.oOOooOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3751oOOooOo0 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@InterfaceC1993ka Activity activity, @InterfaceC0687Ja Bundle bundle) {
        C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@InterfaceC1993ka Activity activity) {
        C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@InterfaceC1993ka Activity activity) {
        C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@InterfaceC1993ka Activity activity) {
        C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@InterfaceC1993ka Activity activity, @InterfaceC1993ka Bundle bundle) {
        C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
        C4897ooooo0.OooOOOo(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@InterfaceC1993ka Activity activity) {
        C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@InterfaceC1993ka Activity activity) {
        C4897ooooo0.OooOOOo(activity, androidx.appcompat.widget.OooO0O0.OooOOo);
    }
}
