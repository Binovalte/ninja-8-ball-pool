package com.ninja.engine;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: renamed from: com.ninja.engine.bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogC1370bt extends AbstractDialogC5570yr<AbstractC1307at> {
    public static final int Oooo00o = C1293ak.OooO0OO.oOo00Oo0;
    public static final int Oooo0 = C1293ak.OooOOO.o0o0O00;

    public DialogC1370bt(@InterfaceC1485da Context context) {
        this(context, 0);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    public void OooOOo0(InterfaceC5310ur<AbstractC1307at> interfaceC5310ur) {
        interfaceC5310ur.OooO0O0(new OooO00o());
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    @InterfaceC1485da
    public InterfaceC5310ur<AbstractC1307at> OooOo00(@InterfaceC1485da FrameLayout frameLayout) {
        return SideSheetBehavior.Ooooooo(frameLayout);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    @InterfaceC4558ooOOOoO
    public int OooOo0O() {
        return C1293ak.C1297OooO0oo.o00O000;
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    @O00O00OO
    public int OooOo0o() {
        return C1293ak.OooOO0O.OoooOo0;
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    public int OooOoO() {
        return 3;
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    public /* bridge */ /* synthetic */ boolean OooOoo0() {
        return super.OooOoo0();
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    public /* bridge */ /* synthetic */ void OooOooo(boolean z) {
        super.OooOooo(z);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    public /* bridge */ /* synthetic */ void Oooo000(@InterfaceC4361oo0oo int i) {
        super.Oooo000(i);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0OO, reason: merged with bridge method [inline-methods] */
    public SideSheetBehavior<? extends View> OooOOoo() {
        InterfaceC5310ur interfaceC5310urOooOOoo = super.OooOOoo();
        if (interfaceC5310urOooOOoo instanceof SideSheetBehavior) {
            return (SideSheetBehavior) interfaceC5310urOooOOoo;
        }
        throw new IllegalStateException("The view is not associated with SideSheetBehavior");
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, android.app.Dialog, android.content.DialogInterface
    public /* bridge */ /* synthetic */ void cancel() {
        super.cancel();
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, android.app.Dialog, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, android.app.Dialog, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCancelable(boolean z) {
        super.setCancelable(z);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@O00O00OO int i) {
        super.setContentView(i);
    }

    public DialogC1370bt(@InterfaceC1485da Context context, @InterfaceC5439ww int i) {
        super(context, i, Oooo00o, Oooo0);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@InterfaceC0711Ka View view) {
        super.setContentView(view);
    }

    @Override // com.ninja.engine.AbstractDialogC5570yr, com.ninja.engine.DialogC2474o00OoooO, com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@InterfaceC0711Ka View view, @InterfaceC0711Ka ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    /* JADX INFO: renamed from: com.ninja.engine.bt$OooO00o */
    public class OooO00o extends AbstractC1307at {
        public OooO00o() {
        }

        @Override // com.ninja.engine.AbstractC1307at, com.ninja.engine.InterfaceC5376vr
        public void OooO00o(@InterfaceC1485da View view, int i) {
            if (i == 5) {
                DialogC1370bt.this.cancel();
            }
        }

        @Override // com.ninja.engine.AbstractC1307at, com.ninja.engine.InterfaceC5376vr
        public void OooO0O0(@InterfaceC1485da View view, float f) {
        }
    }
}
