package com.ninja.engine;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: renamed from: com.ninja.engine.o00o0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2504o00o0o0o extends SeekBar {
    public final C2501o00o0o OooOOoo;

    public C2504o00o0o0o(@InterfaceC1485da Context context) {
        this(context, null);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.OooOOoo.OooO0oo();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.OooOOoo.OooOO0o();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.OooOOoo.OooO0oO(canvas);
    }

    public C2504o00o0o0o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.oo0o0O0);
    }

    public C2504o00o0o0o(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Ty.OooO00o(this, getContext());
        C2501o00o0o c2501o00o0o = new C2501o00o0o(this);
        this.OooOOoo = c2501o00o0o;
        c2501o00o0o.OooO0OO(attributeSet, i);
    }
}
