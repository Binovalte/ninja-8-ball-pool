package com.ninja.engine;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;

/* JADX INFO: renamed from: com.ninja.engine.oooO000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4716oooO000 {
    public View OooO00o;
    public C1851j5 OooO0O0;
    public ScrollView OooO0OO;
    public final int[] OooO0Oo = new int[2];
    public final int[] OooO0o0 = new int[2];
    public final ViewTreeObserver.OnScrollChangedListener OooO0o = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.oooO000$OooO00o */
    public class OooO00o implements ViewTreeObserver.OnScrollChangedListener {
        public OooO00o() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            C4716oooO000.this.OooO0o0();
        }
    }

    public C4716oooO000(View view, C1851j5 c1851j5, ScrollView scrollView) {
        this.OooO00o = view;
        this.OooO0O0 = c1851j5;
        this.OooO0OO = scrollView;
    }

    public void OooO00o(ScrollView scrollView) {
        this.OooO0OO = scrollView;
    }

    public void OooO0O0(C1851j5 c1851j5) {
        this.OooO0O0 = c1851j5;
    }

    public void OooO0OO(@InterfaceC1485da ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.OooO0o);
    }

    public void OooO0Oo(@InterfaceC1485da ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.OooO0o);
    }

    public void OooO0o0() {
        C1851j5 c1851j5;
        float f;
        ScrollView scrollView = this.OooO0OO;
        if (scrollView == null) {
            return;
        }
        if (scrollView.getChildCount() == 0) {
            throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
        }
        this.OooO0OO.getLocationInWindow(this.OooO0Oo);
        this.OooO0OO.getChildAt(0).getLocationInWindow(this.OooO0o0);
        int top = (this.OooO00o.getTop() - this.OooO0Oo[1]) + this.OooO0o0[1];
        int height = this.OooO00o.getHeight();
        int height2 = this.OooO0OO.getHeight();
        if (top >= 0) {
            int i = top + height;
            if (i > height2) {
                int i2 = i - height2;
                c1851j5 = this.OooO0O0;
                f = 1.0f - (i2 / height);
            } else if (this.OooO0O0.OooOoOO() == 1.0f) {
                return;
            } else {
                this.OooO0O0.o00ooo(1.0f);
            }
            this.OooO00o.invalidate();
        }
        c1851j5 = this.OooO0O0;
        f = (top / height) + 1.0f;
        c1851j5.o00ooo(Math.max(0.0f, Math.min(1.0f, f)));
        this.OooO00o.invalidate();
    }
}
