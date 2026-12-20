package com.ninja.engine;

import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ninja.engine.ooOoO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class ViewOnTouchListenerC4641ooOoO0oo implements View.OnTouchListener {

    @InterfaceC1485da
    public final Dialog OooOOoo;
    public final int OooOo0;
    public final int OooOo00;
    public final int OooOo0O;

    public ViewOnTouchListenerC4641ooOoO0oo(@InterfaceC1485da Dialog dialog, @InterfaceC1485da Rect rect) {
        this.OooOOoo = dialog;
        this.OooOo00 = rect.left;
        this.OooOo0 = rect.top;
        this.OooOo0O = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@InterfaceC1485da View view, @InterfaceC1485da MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(android.R.id.content);
        int left = this.OooOo00 + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.OooOo0 + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i = this.OooOo0O;
            motionEventObtain.setLocation((-i) - 1, (-i) - 1);
        }
        view.performClick();
        return this.OooOOoo.onTouchEvent(motionEventObtain);
    }
}
