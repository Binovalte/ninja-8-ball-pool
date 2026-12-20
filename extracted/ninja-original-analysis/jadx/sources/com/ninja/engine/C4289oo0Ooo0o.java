package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: renamed from: com.ninja.engine.oo0Ooo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C4289oo0Ooo0o {
    public final GestureDetector OooO00o;

    public C4289oo0Ooo0o(@InterfaceC1485da Context context, @InterfaceC1485da GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public boolean OooO00o() {
        return this.OooO00o.isLongpressEnabled();
    }

    public boolean OooO0O0(@InterfaceC1485da MotionEvent motionEvent) {
        return this.OooO00o.onTouchEvent(motionEvent);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void OooO0OO(boolean z) {
        this.OooO00o.setIsLongpressEnabled(z);
    }

    public void OooO0Oo(@InterfaceC0711Ka GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.OooO00o.setOnDoubleTapListener(onDoubleTapListener);
    }

    public C4289oo0Ooo0o(@InterfaceC1485da Context context, @InterfaceC1485da GestureDetector.OnGestureListener onGestureListener, @InterfaceC0711Ka Handler handler) {
        this.OooO00o = new GestureDetector(context, onGestureListener, handler);
    }
}
