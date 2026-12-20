package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C3718oOOoOo;
import com.ninja.engine.C4995q1;
import com.ninja.engine.C5013qH;
import com.ninja.engine.DialogC2474o00OoooO;
import com.ninja.engine.H1;
import com.ninja.engine.HI;
import com.ninja.engine.InterfaceC0567Fb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.O00O00OO;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o extends DialogC2474o00OoooO {
    public BottomSheetBehavior<FrameLayout> OooOo;
    public CoordinatorLayout OooOoO;
    public FrameLayout OooOoO0;
    public FrameLayout OooOoOO;
    public boolean OooOoo;
    public boolean OooOoo0;
    public boolean OooOooO;
    public boolean OooOooo;

    @InterfaceC1485da
    public BottomSheetBehavior.AbstractC0371OooO0oO Oooo0;
    public OooO0o Oooo000;
    public boolean Oooo00O;

    @InterfaceC0711Ka
    public C4995q1 Oooo00o;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0047OooO00o implements InterfaceC0567Fb {
        public C0047OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
            if (OooO00o.this.Oooo000 != null) {
                OooO00o.this.OooOo.o0000OO(OooO00o.this.Oooo000);
            }
            if (c2109mJ != null) {
                OooO00o oooO00o = OooO00o.this;
                oooO00o.Oooo000 = new OooO0o(oooO00o.OooOoOO, c2109mJ, null);
                OooO00o.this.Oooo000.OooO0o0(OooO00o.this.getWindow());
                OooO00o.this.OooOo.Oooooo(OooO00o.this.Oooo000);
            }
            return c2109mJ;
        }
    }

    public class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OooO00o oooO00o = OooO00o.this;
            if (oooO00o.OooOoo && oooO00o.isShowing() && OooO00o.this.OooOoo0()) {
                OooO00o.this.cancel();
            }
        }
    }

    public class OooO0OO extends C0918OoooOOo {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            boolean z;
            super.OooO0oO(view, c2247o0000OOO);
            if (OooO00o.this.OooOoo) {
                c2247o0000OOO.OooO00o(1048576);
                z = true;
            } else {
                z = false;
            }
            c2247o0000OOO.o000Ooo(z);
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public boolean OooOO0(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                OooO00o oooO00o = OooO00o.this;
                if (oooO00o.OooOoo) {
                    oooO00o.cancel();
                    return true;
                }
            }
            return super.OooOO0(view, i, bundle);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public class ViewOnTouchListenerC0374OooO0Oo implements View.OnTouchListener {
        public ViewOnTouchListenerC0374OooO0Oo() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public static class OooO0o extends BottomSheetBehavior.AbstractC0371OooO0oO {

        @InterfaceC0711Ka
        public final Boolean OooO00o;

        @InterfaceC1485da
        public final C2109mJ OooO0O0;

        @InterfaceC0711Ka
        public Window OooO0OO;
        public boolean OooO0Oo;

        public OooO0o(@InterfaceC1485da View view, @InterfaceC1485da C2109mJ c2109mJ) {
            Boolean boolValueOf;
            int iIntValue;
            this.OooO0O0 = c2109mJ;
            C1851j5 c1851j5O000000O = BottomSheetBehavior.o0OOO0o(view).o000000O();
            ColorStateList colorStateListOooOoO = c1851j5O000000O != null ? c1851j5O000000O.OooOoO() : C1864jG.Oooo0oo(view);
            if (colorStateListOooOoO == null) {
                Integer numOooOO0 = C5013qH.OooOO0(view);
                if (numOooOO0 != null) {
                    iIntValue = numOooOO0.intValue();
                } else {
                    boolValueOf = null;
                }
                this.OooO00o = boolValueOf;
            }
            iIntValue = colorStateListOooOoO.getDefaultColor();
            boolValueOf = Boolean.valueOf(H1.OooOOo0(iIntValue));
            this.OooO00o = boolValueOf;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO00o(@InterfaceC1485da View view) {
            OooO0Oo(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0O0(@InterfaceC1485da View view, float f) {
            OooO0Oo(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0OO(@InterfaceC1485da View view, int i) {
            OooO0Oo(view);
        }

        public final void OooO0Oo(View view) {
            if (view.getTop() < this.OooO0O0.OooOOo()) {
                Window window = this.OooO0OO;
                if (window != null) {
                    Boolean bool = this.OooO00o;
                    C3718oOOoOo.OooO0oO(window, bool == null ? this.OooO0Oo : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.OooO0O0.OooOOo() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.OooO0OO;
                if (window2 != null) {
                    C3718oOOoOo.OooO0oO(window2, this.OooO0Oo);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        public void OooO0o0(@InterfaceC0711Ka Window window) {
            if (this.OooO0OO == window) {
                return;
            }
            this.OooO0OO = window;
            if (window != null) {
                this.OooO0Oo = HI.OooO00o(window, window.getDecorView()).OooO0o();
            }
        }

        public /* synthetic */ OooO0o(View view, C2109mJ c2109mJ, C0047OooO00o c0047OooO00o) {
            this(view, c2109mJ);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.OooO00o$OooO0o0, reason: case insensitive filesystem */
    public class C0375OooO0o0 extends BottomSheetBehavior.AbstractC0371OooO0oO {
        public C0375OooO0o0() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0O0(@InterfaceC1485da View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC0371OooO0oO
        public void OooO0OO(@InterfaceC1485da View view, int i) {
            if (i == 5) {
                OooO00o.this.cancel();
            }
        }
    }

    public OooO00o(@InterfaceC1485da Context context) {
        this(context, 0);
        this.Oooo00O = getContext().getTheme().obtainStyledAttributes(new int[]{C1293ak.OooO0OO.o0O00O0}).getBoolean(0, false);
    }

    public static int OooOO0(@InterfaceC1485da Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(C1293ak.OooO0OO.o0000oo0, typedValue, true) ? typedValue.resourceId : C1293ak.OooOOO.o0o000O;
    }

    @Deprecated
    public static void OooOoOO(@InterfaceC1485da View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            int systemUiVisibility = view.getSystemUiVisibility();
            view.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        }
    }

    @InterfaceC1485da
    public BottomSheetBehavior<FrameLayout> OooOo0() {
        if (this.OooOo == null) {
            OooOo00();
        }
        return this.OooOo;
    }

    public final FrameLayout OooOo00() {
        if (this.OooOoO0 == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C1293ak.OooOO0O.OooOooo, null);
            this.OooOoO0 = frameLayout;
            this.OooOoO = (CoordinatorLayout) frameLayout.findViewById(C1293ak.C1297OooO0oo.o0000oo);
            FrameLayout frameLayout2 = (FrameLayout) this.OooOoO0.findViewById(C1293ak.C1297OooO0oo.o0000o0);
            this.OooOoOO = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorO0OOO0o = BottomSheetBehavior.o0OOO0o(frameLayout2);
            this.OooOo = bottomSheetBehaviorO0OOO0o;
            bottomSheetBehaviorO0OOO0o.Oooooo(this.Oooo0);
            this.OooOo.o0000oo0(this.OooOoo);
            this.Oooo00o = new C4995q1(this.OooOo, this.OooOoOO);
        }
        return this.OooOoO0;
    }

    public boolean OooOo0O() {
        return this.OooOoo0;
    }

    public boolean OooOo0o() {
        return this.Oooo00O;
    }

    public void OooOoO(boolean z) {
        this.OooOoo0 = z;
    }

    public void OooOoO0() {
        this.OooOo.o0000OO(this.Oooo0);
    }

    public final void OooOoo() {
        C4995q1 c4995q1 = this.Oooo00o;
        if (c4995q1 == null) {
            return;
        }
        if (this.OooOoo) {
            c4995q1.OooO0OO();
        } else {
            c4995q1.OooO0o();
        }
    }

    public boolean OooOoo0() {
        if (!this.OooOooo) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.OooOooO = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.OooOooo = true;
        }
        return this.OooOooO;
    }

    public final View OooOooO(int i, @InterfaceC0711Ka View view, @InterfaceC0711Ka ViewGroup.LayoutParams layoutParams) {
        OooOo00();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.OooOoO0.findViewById(C1293ak.C1297OooO0oo.o0000oo);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.Oooo00O) {
            C1864jG.o000oo0o(this.OooOoOO, new C0047OooO00o());
        }
        this.OooOoOO.removeAllViews();
        FrameLayout frameLayout = this.OooOoOO;
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C1293ak.C1297OooO0oo.o00ooooo).setOnClickListener(new OooO0O0());
        C1864jG.o000OOO(this.OooOoOO, new OooO0OO());
        this.OooOoOO.setOnTouchListener(new ViewOnTouchListenerC0374OooO0Oo());
        return this.OooOoO0;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorOooOo0 = OooOo0();
        if (!this.OooOoo0 || bottomSheetBehaviorOooOo0.getState() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorOooOo0.OooO00o(5);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.Oooo00O && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.OooOoO0;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.OooOoO;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            HI.OooO0OO(window, !z);
            OooO0o oooO0o = this.Oooo000;
            if (oooO0o != null) {
                oooO0o.OooO0o0(window);
            }
        }
        OooOoo();
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        OooO0o oooO0o = this.Oooo000;
        if (oooO0o != null) {
            oooO0o.OooO0o0(null);
        }
        C4995q1 c4995q1 = this.Oooo00o;
        if (c4995q1 != null) {
            c4995q1.OooO0o();
        }
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.OooOo;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 5) {
            return;
        }
        this.OooOo.OooO00o(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.OooOoo != z) {
            this.OooOoo = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.OooOo;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.o0000oo0(z);
            }
            if (getWindow() != null) {
                OooOoo();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.OooOoo) {
            this.OooOoo = true;
        }
        this.OooOooO = z;
        this.OooOooo = true;
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(@O00O00OO int i) {
        super.setContentView(OooOooO(i, null, null));
    }

    public OooO00o(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        super(context, OooOO0(context, i));
        this.OooOoo = true;
        this.OooOooO = true;
        this.Oooo0 = new C0375OooO0o0();
        OooOOO(1);
        this.Oooo00O = getContext().getTheme().obtainStyledAttributes(new int[]{C1293ak.OooO0OO.o0O00O0}).getBoolean(0, false);
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(OooOooO(0, view, null));
    }

    public OooO00o(@InterfaceC1485da Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.OooOoo = true;
        this.OooOooO = true;
        this.Oooo0 = new C0375OooO0o0();
        OooOOO(1);
        this.OooOoo = z;
        this.Oooo00O = getContext().getTheme().obtainStyledAttributes(new int[]{C1293ak.OooO0OO.o0O00O0}).getBoolean(0, false);
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(OooOooO(0, view, layoutParams));
    }
}
