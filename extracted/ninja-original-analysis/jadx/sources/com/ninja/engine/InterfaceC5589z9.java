package com.ninja.engine;

import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.z9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5589z9 {
    int getNestedScrollAxes();

    boolean onNestedFling(@InterfaceC1485da View view, float f, float f2, boolean z);

    boolean onNestedPreFling(@InterfaceC1485da View view, float f, float f2);

    void onNestedPreScroll(@InterfaceC1485da View view, int i, int i2, @InterfaceC1485da int[] iArr);

    void onNestedScroll(@InterfaceC1485da View view, int i, int i2, int i3, int i4);

    void onNestedScrollAccepted(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i);

    boolean onStartNestedScroll(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i);

    void onStopNestedScroll(@InterfaceC1485da View view);
}
