package com.ninja.engine;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.ninja.engine.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1687gc implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View OooOOoo;
    public final Runnable OooOo0;
    public ViewTreeObserver OooOo00;

    public ViewTreeObserverOnPreDrawListenerC1687gc(View view, Runnable runnable) {
        this.OooOOoo = view;
        this.OooOo00 = view.getViewTreeObserver();
        this.OooOo0 = runnable;
    }

    @InterfaceC1485da
    public static ViewTreeObserverOnPreDrawListenerC1687gc OooO00o(@InterfaceC1485da View view, @InterfaceC1485da Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC1687gc viewTreeObserverOnPreDrawListenerC1687gc = new ViewTreeObserverOnPreDrawListenerC1687gc(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1687gc);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1687gc);
        return viewTreeObserverOnPreDrawListenerC1687gc;
    }

    public void OooO0O0() {
        (this.OooOo00.isAlive() ? this.OooOo00 : this.OooOOoo.getViewTreeObserver()).removeOnPreDrawListener(this);
        this.OooOOoo.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        OooO0O0();
        this.OooOo0.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@InterfaceC1485da View view) {
        this.OooOo00 = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@InterfaceC1485da View view) {
        OooO0O0();
    }
}
