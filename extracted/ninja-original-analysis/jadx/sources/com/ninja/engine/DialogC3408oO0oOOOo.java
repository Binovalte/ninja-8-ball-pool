package com.ninja.engine;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.C0266OooOO0o;

/* JADX INFO: renamed from: com.ninja.engine.oO0oOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogC3408oO0oOOOo extends Dialog implements O0O000O, InterfaceC0688Jb, InterfaceC1909jo {

    @InterfaceC0687Ja
    public C0266OooOO0o OooOOoo;

    @InterfaceC1993ka
    public final OnBackPressedDispatcher OooOo0;

    @InterfaceC1993ka
    public final C1834io OooOo00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC4823oooOooOo
    public DialogC3408oO0oOOOo(@InterfaceC1993ka Context context) {
        this(context, 0, 2, null);
        C4897ooooo0.OooOOOo(context, "context");
    }

    public static final void OooO0oO(DialogC3408oO0oOOOo dialogC3408oO0oOOOo) {
        C4897ooooo0.OooOOOo(dialogC3408oO0oOOOo, "this$0");
        super.onBackPressed();
    }

    @Override // com.ninja.engine.O0O000O
    @InterfaceC1993ka
    public AbstractC0265OooO0oo OooO00o() {
        return OooO0OO();
    }

    public final C0266OooOO0o OooO0OO() {
        C0266OooOO0o c0266OooOO0o = this.OooOOoo;
        if (c0266OooOO0o != null) {
            return c0266OooOO0o;
        }
        C0266OooOO0o c0266OooOO0o2 = new C0266OooOO0o(this);
        this.OooOOoo = c0266OooOO0o2;
        return c0266OooOO0o2;
    }

    @InterfaceC2877o0o000O0
    public void OooO0o() {
        Window window = getWindow();
        C4897ooooo0.OooOOO0(window);
        View decorView = window.getDecorView();
        C4897ooooo0.OooOOOO(decorView, "window!!.decorView");
        C1976kH.OooO0O0(decorView, this);
        Window window2 = getWindow();
        C4897ooooo0.OooOOO0(window2);
        View decorView2 = window2.getDecorView();
        C4897ooooo0.OooOOOO(decorView2, "window!!.decorView");
        C2043lH.OooO0O0(decorView2, this);
        Window window3 = getWindow();
        C4897ooooo0.OooOOO0(window3);
        View decorView3 = window3.getDecorView();
        C4897ooooo0.OooOOOO(decorView3, "window!!.decorView");
        C2107mH.OooO0O0(decorView3, this);
    }

    @Override // com.ninja.engine.InterfaceC0688Jb
    @InterfaceC1993ka
    public final OnBackPressedDispatcher OooO0o0() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC1909jo
    @InterfaceC1993ka
    public androidx.savedstate.OooO00o OooOo() {
        return this.OooOo00.OooO0O0();
    }

    @Override // android.app.Dialog
    public void addContentView(@InterfaceC1993ka View view, @InterfaceC0687Ja ViewGroup.LayoutParams layoutParams) {
        C4897ooooo0.OooOOOo(view, "view");
        OooO0o();
        super.addContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    @InterfaceC2877o0o000O0
    public void onBackPressed() {
        this.OooOo0.OooOOOo();
    }

    @Override // android.app.Dialog
    @InterfaceC2877o0o000O0
    public void onCreate(@InterfaceC0687Ja Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.OooOo0;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            C4897ooooo0.OooOOOO(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            onBackPressedDispatcher.OooOOoo(onBackInvokedDispatcher);
        }
        this.OooOo00.OooO0Oo(bundle);
        OooO0OO().OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_CREATE);
    }

    @Override // android.app.Dialog
    @InterfaceC1993ka
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        C4897ooooo0.OooOOOO(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.OooOo00.OooO0o0(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    @InterfaceC2877o0o000O0
    public void onStart() {
        super.onStart();
        OooO0OO().OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_RESUME);
    }

    @Override // android.app.Dialog
    @InterfaceC2877o0o000O0
    public void onStop() {
        OooO0OO().OooOO0o(AbstractC0265OooO0oo.OooO00o.ON_DESTROY);
        this.OooOOoo = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        OooO0o();
        super.setContentView(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @InterfaceC4823oooOooOo
    public DialogC3408oO0oOOOo(@InterfaceC1993ka Context context, @InterfaceC5439ww int i) {
        super(context, i);
        C4897ooooo0.OooOOOo(context, "context");
        this.OooOo00 = C1834io.OooO0Oo.OooO00o(this);
        this.OooOo0 = new OnBackPressedDispatcher(new Runnable() { // from class: com.ninja.engine.oO00OoOO
            @Override // java.lang.Runnable
            public final void run() {
                DialogC3408oO0oOOOo.OooO0oO(this.OooOOoo);
            }
        });
    }

    @Override // android.app.Dialog
    public void setContentView(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "view");
        OooO0o();
        super.setContentView(view);
    }

    public /* synthetic */ DialogC3408oO0oOOOo(Context context, int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this(context, (i2 & 2) != 0 ? 0 : i);
    }

    @Override // android.app.Dialog
    public void setContentView(@InterfaceC1993ka View view, @InterfaceC0687Ja ViewGroup.LayoutParams layoutParams) {
        C4897ooooo0.OooOOOo(view, "view");
        OooO0o();
        super.setContentView(view, layoutParams);
    }

    public static /* synthetic */ void OooO0Oo() {
    }
}
