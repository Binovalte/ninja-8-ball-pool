package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: renamed from: com.ninja.engine.ooOOOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4559ooOOOoO0 extends ProgressBar {
    public static final int OooOoO = 500;
    public static final int OooOoO0 = 500;
    public long OooOOoo;
    public final Runnable OooOo;
    public boolean OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;
    public final Runnable OooOo0o;

    public C4559ooOOOoO0(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public final void OooO() {
        removeCallbacks(this.OooOo0o);
        removeCallbacks(this.OooOo);
    }

    @XD
    public final void OooO0o() {
        this.OooOo0O = true;
        removeCallbacks(this.OooOo);
        this.OooOo0 = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.OooOOoo;
        long j2 = jCurrentTimeMillis - j;
        if (j2 >= 500 || j == -1) {
            setVisibility(8);
        } else {
            if (this.OooOo00) {
                return;
            }
            postDelayed(this.OooOo0o, 500 - j2);
            this.OooOo00 = true;
        }
    }

    public void OooO0o0() {
        post(new Runnable() { // from class: com.ninja.engine.oO0O0O0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0o();
            }
        });
    }

    public final /* synthetic */ void OooO0oO() {
        this.OooOo00 = false;
        this.OooOOoo = -1L;
        setVisibility(8);
    }

    public final /* synthetic */ void OooO0oo() {
        this.OooOo0 = false;
        if (this.OooOo0O) {
            return;
        }
        this.OooOOoo = System.currentTimeMillis();
        setVisibility(0);
    }

    public void OooOO0() {
        post(new Runnable() { // from class: com.ninja.engine.oO0O0O00
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooOO0O();
            }
        });
    }

    @XD
    public final void OooOO0O() {
        this.OooOOoo = -1L;
        this.OooOo0O = false;
        removeCallbacks(this.OooOo0o);
        this.OooOo00 = false;
        if (this.OooOo0) {
            return;
        }
        postDelayed(this.OooOo, 500L);
        this.OooOo0 = true;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooO();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        OooO();
    }

    public C4559ooOOOoO0(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.OooOOoo = -1L;
        this.OooOo00 = false;
        this.OooOo0 = false;
        this.OooOo0O = false;
        this.OooOo0o = new Runnable() { // from class: com.ninja.engine.oOoo0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0oO();
            }
        };
        this.OooOo = new Runnable() { // from class: com.ninja.engine.oO0O0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0oo();
            }
        };
    }
}
