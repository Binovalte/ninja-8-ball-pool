package com.ninja.engine;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;

/* JADX INFO: renamed from: com.ninja.engine.oOOoOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nEdgeToEdge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
@InterfaceC4821oooOooO0(name = "EdgeToEdge")
public final class C3712oOOoOOOO {
    public static final int OooO00o = Color.argb(230, 255, 255, 255);
    public static final int OooO0O0 = Color.argb(128, 27, 27, 27);

    @InterfaceC0687Ja
    public static InterfaceC3721oOOoOo0o OooO0OO;

    @InterfaceC4821oooOooO0(name = "enable")
    @InterfaceC4823oooOooOo
    public static final void OooO00o(@InterfaceC1993ka ComponentActivity componentActivity) {
        C4897ooooo0.OooOOOo(componentActivity, "<this>");
        OooO0Oo(componentActivity, null, null, 3, null);
    }

    @InterfaceC4821oooOooO0(name = "enable")
    @InterfaceC4823oooOooOo
    public static final void OooO0O0(@InterfaceC1993ka ComponentActivity componentActivity, @InterfaceC1993ka C1934jx c1934jx) {
        C4897ooooo0.OooOOOo(componentActivity, "<this>");
        C4897ooooo0.OooOOOo(c1934jx, "statusBarStyle");
        OooO0Oo(componentActivity, c1934jx, null, 2, null);
    }

    @InterfaceC4821oooOooO0(name = "enable")
    @InterfaceC4823oooOooOo
    public static final void OooO0OO(@InterfaceC1993ka ComponentActivity componentActivity, @InterfaceC1993ka C1934jx c1934jx, @InterfaceC1993ka C1934jx c1934jx2) {
        C4897ooooo0.OooOOOo(componentActivity, "<this>");
        C4897ooooo0.OooOOOo(c1934jx, "statusBarStyle");
        C4897ooooo0.OooOOOo(c1934jx2, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        C4897ooooo0.OooOOOO(decorView, "window.decorView");
        InterfaceC4234oo0OO00<Resources, Boolean> interfaceC4234oo0OO00OooO0o0 = c1934jx.OooO0o0();
        Resources resources = decorView.getResources();
        C4897ooooo0.OooOOOO(resources, "view.resources");
        boolean zBooleanValue = interfaceC4234oo0OO00OooO0o0.OooOoO(resources).booleanValue();
        InterfaceC4234oo0OO00<Resources, Boolean> interfaceC4234oo0OO00OooO0o1 = c1934jx2.OooO0o0();
        Resources resources2 = decorView.getResources();
        C4897ooooo0.OooOOOO(resources2, "view.resources");
        boolean zBooleanValue2 = interfaceC4234oo0OO00OooO0o1.OooOoO(resources2).booleanValue();
        InterfaceC3721oOOoOo0o c3713oOOoOOOo = OooO0OO;
        if (c3713oOOoOOOo == null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                c3713oOOoOOOo = new C3719oOOoOo00();
            } else if (i >= 26) {
                c3713oOOoOOOo = new C3714oOOoOOo();
            } else if (i >= 23) {
                c3713oOOoOOOo = new C3715oOOoOOo0();
            } else {
                c3713oOOoOOOo = new C3713oOOoOOOo();
                OooO0OO = c3713oOOoOOOo;
            }
        }
        InterfaceC3721oOOoOo0o interfaceC3721oOOoOo0o = c3713oOOoOOOo;
        Window window = componentActivity.getWindow();
        C4897ooooo0.OooOOOO(window, "window");
        interfaceC3721oOOoOo0o.OooO00o(c1934jx, c1934jx2, window, decorView, zBooleanValue, zBooleanValue2);
    }

    public static /* synthetic */ void OooO0Oo(ComponentActivity componentActivity, C1934jx c1934jx, C1934jx c1934jx2, int i, Object obj) {
        if ((i & 1) != 0) {
            c1934jx = C1934jx.OooO00o.OooO0OO(C1934jx.OooO0o0, 0, 0, null, 4, null);
        }
        if ((i & 2) != 0) {
            c1934jx2 = C1934jx.OooO00o.OooO0OO(C1934jx.OooO0o0, OooO00o, OooO0O0, null, 4, null);
        }
        OooO0OO(componentActivity, c1934jx, c1934jx2);
    }

    public static final int OooO0o0() {
        return OooO0O0;
    }

    public static final int OooO0oO() {
        return OooO00o;
    }

    @PH
    public static /* synthetic */ void OooO0o() {
    }

    @PH
    public static /* synthetic */ void OooO0oo() {
    }
}
