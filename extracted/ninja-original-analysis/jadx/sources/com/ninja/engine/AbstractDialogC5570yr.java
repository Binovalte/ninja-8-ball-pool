package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.InterfaceC5376vr;

/* JADX INFO: renamed from: com.ninja.engine.yr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogC5570yr<C extends InterfaceC5376vr> extends DialogC2474o00OoooO {
    public static final int Oooo000 = C1293ak.C1297OooO0oo.o0000oo;
    public static final int Oooo00O = C1293ak.C1297OooO0oo.o00ooooo;

    @InterfaceC0711Ka
    public InterfaceC5310ur<C> OooOo;

    @InterfaceC0711Ka
    public FrameLayout OooOoO;

    @InterfaceC0711Ka
    public FrameLayout OooOoO0;
    public boolean OooOoOO;
    public boolean OooOoo;
    public boolean OooOoo0;
    public boolean OooOooO;

    @InterfaceC0711Ka
    public C4995q1 OooOooo;

    /* JADX INFO: renamed from: com.ninja.engine.yr$OooO00o */
    public class OooO00o extends C0918OoooOOo {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            boolean z;
            super.OooO0oO(view, c2247o0000OOO);
            if (AbstractDialogC5570yr.this.OooOoo0) {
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
                AbstractDialogC5570yr abstractDialogC5570yr = AbstractDialogC5570yr.this;
                if (abstractDialogC5570yr.OooOoo0) {
                    abstractDialogC5570yr.cancel();
                    return true;
                }
            }
            return super.OooOO0(view, i, bundle);
        }
    }

    public AbstractDialogC5570yr(@InterfaceC1485da Context context, @InterfaceC5439ww int i, @InterfaceC2615o0O00Ooo int i2, @InterfaceC5439ww int i3) {
        super(context, OooOoOO(context, i, i2, i3));
        this.OooOoo0 = true;
        this.OooOoo = true;
        OooOOO(1);
    }

    public static int OooOoOO(@InterfaceC1485da Context context, @InterfaceC5439ww int i, @InterfaceC2615o0O00Ooo int i2, @InterfaceC5439ww int i3) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i2, typedValue, true) ? typedValue.resourceId : i3;
    }

    private boolean Oooo00O() {
        if (!this.OooOooO) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
            this.OooOoo = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.OooOooO = true;
        }
        return this.OooOoo;
    }

    private void Oooo00o() {
        C4995q1 c4995q1 = this.OooOooo;
        if (c4995q1 == null) {
            return;
        }
        if (this.OooOoo0) {
            c4995q1.OooO0OO();
        } else {
            c4995q1.OooO0o();
        }
    }

    public final void OooOOo() {
        if (this.OooOoO0 == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), OooOo0o(), null);
            this.OooOoO0 = frameLayout;
            FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(OooOo0O());
            this.OooOoO = frameLayout2;
            InterfaceC5310ur<C> interfaceC5310urOooOo00 = OooOo00(frameLayout2);
            this.OooOo = interfaceC5310urOooOo00;
            OooOOo0(interfaceC5310urOooOo00);
            this.OooOooo = new C4995q1(this.OooOo, this.OooOoO);
        }
    }

    public abstract void OooOOo0(InterfaceC5310ur<C> interfaceC5310ur);

    @InterfaceC1485da
    public InterfaceC5310ur<C> OooOOoo() {
        if (this.OooOo == null) {
            OooOOo();
        }
        return this.OooOo;
    }

    @InterfaceC1485da
    public final FrameLayout OooOo0() {
        if (this.OooOoO0 == null) {
            OooOOo();
        }
        return this.OooOoO0;
    }

    @InterfaceC1485da
    public abstract InterfaceC5310ur<C> OooOo00(@InterfaceC1485da FrameLayout frameLayout);

    @InterfaceC4558ooOOOoO
    public abstract int OooOo0O();

    @O00O00OO
    public abstract int OooOo0o();

    public abstract int OooOoO();

    @InterfaceC1485da
    public final FrameLayout OooOoO0() {
        if (this.OooOoO == null) {
            OooOOo();
        }
        return this.OooOoO;
    }

    public final /* synthetic */ void OooOoo(View view) {
        if (this.OooOoo0 && isShowing() && Oooo00O()) {
            cancel();
        }
    }

    public boolean OooOoo0() {
        return this.OooOoOO;
    }

    public final void OooOooO() {
        FrameLayout frameLayout;
        Window window = getWindow();
        if (window == null || (frameLayout = this.OooOoO) == null || !(frameLayout.getLayoutParams() instanceof CoordinatorLayout.C0223OooO0oO)) {
            return;
        }
        window.setWindowAnimations(C4373oo0oo0oo.OooO0Oo(((CoordinatorLayout.C0223OooO0oO) this.OooOoO.getLayoutParams()).OooO0OO, C1864jG.Ooooo0o(this.OooOoO)) == 3 ? C1293ak.OooOOO.OooO : C1293ak.OooOOO.OooOO0);
    }

    public void OooOooo(boolean z) {
        this.OooOoOO = z;
    }

    public void Oooo000(@InterfaceC4361oo0oo int i) {
        FrameLayout frameLayout = this.OooOoO;
        if (frameLayout == null) {
            throw new IllegalStateException("Sheet view reference is null; sheet edge cannot be changed if the sheet view is null.");
        }
        if (C1864jG.o0000OO(frameLayout)) {
            throw new IllegalStateException("Sheet view has been laid out; sheet edge cannot be changed once the sheet has been laid out.");
        }
        ViewGroup.LayoutParams layoutParams = this.OooOoO.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0223OooO0oO) {
            ((CoordinatorLayout.C0223OooO0oO) layoutParams).OooO0OO = i;
            OooOooO();
        }
    }

    public final View Oooo0O0(int i, @InterfaceC0711Ka View view, @InterfaceC0711Ka ViewGroup.LayoutParams layoutParams) {
        OooOOo();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) OooOo0().findViewById(Oooo000);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout frameLayoutOooOoO0 = OooOoO0();
        frameLayoutOooOoO0.removeAllViews();
        if (layoutParams == null) {
            frameLayoutOooOoO0.addView(view);
        } else {
            frameLayoutOooOoO0.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(Oooo00O).setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.xr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.OooOOoo.OooOoo(view2);
            }
        });
        C1864jG.o000OOO(OooOoO0(), new OooO00o());
        return this.OooOoO0;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        InterfaceC5310ur<C> interfaceC5310urOooOOoo = OooOOoo();
        if (!this.OooOoOO || interfaceC5310urOooOOoo.getState() == 5) {
            super.cancel();
        } else {
            interfaceC5310urOooOOoo.OooO00o(5);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OooOooO();
        Oooo00o();
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void onCreate(@InterfaceC0711Ka Bundle bundle) {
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
        super.onDetachedFromWindow();
        C4995q1 c4995q1 = this.OooOooo;
        if (c4995q1 != null) {
            c4995q1.OooO0o();
        }
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void onStart() {
        super.onStart();
        InterfaceC5310ur<C> interfaceC5310ur = this.OooOo;
        if (interfaceC5310ur == null || interfaceC5310ur.getState() != 5) {
            return;
        }
        this.OooOo.OooO00o(OooOoO());
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.OooOoo0 != z) {
            this.OooOoo0 = z;
        }
        if (getWindow() != null) {
            Oooo00o();
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.OooOoo0) {
            this.OooOoo0 = true;
        }
        this.OooOoo = z;
        this.OooOooO = true;
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(@O00O00OO int i) {
        super.setContentView(Oooo0O0(i, null, null));
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(@InterfaceC0711Ka View view) {
        super.setContentView(Oooo0O0(0, view, null));
    }

    @Override // com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(@InterfaceC0711Ka View view, @InterfaceC0711Ka ViewGroup.LayoutParams layoutParams) {
        super.setContentView(Oooo0O0(0, view, layoutParams));
    }
}
