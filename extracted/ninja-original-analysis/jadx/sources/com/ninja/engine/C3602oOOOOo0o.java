package com.ninja.engine;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3602oOOOOo0o {
    public final View OooO00o;
    public final OooO00o OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public boolean OooO0o0;
    public final View.OnLongClickListener OooO0o = new View.OnLongClickListener() { // from class: com.ninja.engine.oOOOOo0
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return this.OooOOoo.OooO0Oo(view);
        }
    };
    public final View.OnTouchListener OooO0oO = new View.OnTouchListener() { // from class: com.ninja.engine.oOOOOo0O
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.OooOOoo.OooO0o0(view, motionEvent);
        }
    };

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOo0o$OooO00o */
    public interface OooO00o {
        boolean OooO00o(@InterfaceC1485da View view, @InterfaceC1485da C3602oOOOOo0o c3602oOOOOo0o);
    }

    public C3602oOOOOo0o(@InterfaceC1485da View view, @InterfaceC1485da OooO00o oooO00o) {
        this.OooO00o = view;
        this.OooO0O0 = oooO00o;
    }

    public void OooO00o() {
        this.OooO00o.setOnLongClickListener(this.OooO0o);
        this.OooO00o.setOnTouchListener(this.OooO0oO);
    }

    public void OooO0O0() {
        this.OooO00o.setOnLongClickListener(null);
        this.OooO00o.setOnTouchListener(null);
    }

    public void OooO0OO(@InterfaceC1485da Point point) {
        point.set(this.OooO0OO, this.OooO0Oo);
    }

    public boolean OooO0Oo(@InterfaceC1485da View view) {
        if (this.OooO0o0) {
            return true;
        }
        boolean zOooO00o = this.OooO0O0.OooO00o(view, this);
        this.OooO0o0 = zOooO00o;
        return zOooO00o;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    public boolean OooO0o0(@InterfaceC1485da View view, @InterfaceC1485da MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.OooO0OO = x;
            this.OooO0Oo = y;
        } else if (action == 1) {
            this.OooO0o0 = false;
        } else if (action != 2) {
            if (action == 3) {
                this.OooO0o0 = false;
            }
        } else if (C1322b7.OooOO0o(motionEvent, 8194) && (motionEvent.getButtonState() & 1) != 0 && !this.OooO0o0 && (this.OooO0OO != x || this.OooO0Oo != y)) {
            this.OooO0OO = x;
            this.OooO0Oo = y;
            boolean zOooO00o = this.OooO0O0.OooO00o(view, this);
            this.OooO0o0 = zOooO00o;
            return zOooO00o;
        }
        return false;
    }
}
