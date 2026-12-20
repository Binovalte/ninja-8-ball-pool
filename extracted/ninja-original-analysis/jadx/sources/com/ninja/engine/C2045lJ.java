package com.ninja.engine;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: renamed from: com.ninja.engine.lJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2045lJ implements InterfaceC0567Fb {
    public static boolean OooO0OO(@InterfaceC1485da ViewPager2 viewPager2) {
        ApplicationInfo applicationInfo = viewPager2.getContext().getApplicationInfo();
        if (Build.VERSION.SDK_INT >= 30 && applicationInfo.targetSdkVersion >= 30) {
            return false;
        }
        C1864jG.o000oo0o(viewPager2, new C2045lJ());
        return true;
    }

    @Override // com.ninja.engine.InterfaceC0567Fb
    @InterfaceC1485da
    public C2109mJ OooO00o(@InterfaceC1485da View view, @InterfaceC1485da C2109mJ c2109mJ) {
        ViewPager2 viewPager2 = (ViewPager2) view;
        C2109mJ c2109mJO0000oOo = C1864jG.o0000oOo(viewPager2, c2109mJ);
        if (c2109mJO0000oOo.OooOoOO()) {
            return c2109mJO0000oOo;
        }
        RecyclerView recyclerView = viewPager2.OooOoo0;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            C1864jG.OooOOOo(recyclerView.getChildAt(i), new C2109mJ(c2109mJO0000oOo));
        }
        return OooO0O0(c2109mJO0000oOo);
    }

    public final C2109mJ OooO0O0(@InterfaceC1485da C2109mJ c2109mJ) {
        C2109mJ c2109mJ2 = C2109mJ.OooO0OO;
        return c2109mJ2.Oooo0O0() != null ? c2109mJ2 : c2109mJ.OooO0OO().OooO0O0();
    }
}
