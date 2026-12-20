package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: renamed from: com.ninja.engine.oOO0o0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC3515oOO0o0OO extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public static final int o0000O = 3;
    public static final int o0000O0 = 0;
    public static final int o0000O0O = 1;
    public static final String o0000OO = "android:style";
    public static final String o0000OO0 = "android:savedDialogState";
    public static final String o0000OOO = "android:theme";
    public static final String o0000OOo = "android:cancelable";
    public static final String o0000Oo = "android:backStackId";
    public static final String o0000Oo0 = "android:showsDialog";
    public static final String o0000OoO = "android:dialogShowing";
    public static final int o000OO = 2;
    public boolean o0000;
    public DialogInterface.OnDismissListener o00000;
    public Handler o000000;
    public Runnable o000000O;
    public DialogInterface.OnCancelListener o000000o;
    public int o00000O;
    public int o00000O0;
    public boolean o00000OO;
    public boolean o00000Oo;
    public int o00000o0;
    public InterfaceC5480xb<O0O000O> o00000oO;

    @InterfaceC0711Ka
    public Dialog o00000oo;
    public boolean o0000O00;
    public boolean o0000Ooo;
    public boolean o0000oO;
    public boolean o0000oo;

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0OO$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000.onDismiss(DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0OO$OooO0O0 */
    public class OooO0O0 implements DialogInterface.OnCancelListener {
        public OooO0O0() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(@InterfaceC0711Ka DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000oo != null) {
                DialogInterfaceOnCancelListenerC3515oOO0o0OO dialogInterfaceOnCancelListenerC3515oOO0o0OO = DialogInterfaceOnCancelListenerC3515oOO0o0OO.this;
                dialogInterfaceOnCancelListenerC3515oOO0o0OO.onCancel(dialogInterfaceOnCancelListenerC3515oOO0o0OO.o00000oo);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0OO$OooO0OO */
    public class OooO0OO implements DialogInterface.OnDismissListener {
        public OooO0OO() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(@InterfaceC0711Ka DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000oo != null) {
                DialogInterfaceOnCancelListenerC3515oOO0o0OO dialogInterfaceOnCancelListenerC3515oOO0o0OO = DialogInterfaceOnCancelListenerC3515oOO0o0OO.this;
                dialogInterfaceOnCancelListenerC3515oOO0o0OO.onDismiss(dialogInterfaceOnCancelListenerC3515oOO0o0OO.o00000oo);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0OO$OooO0Oo, reason: case insensitive filesystem */
    public class C3516OooO0Oo implements InterfaceC5480xb<O0O000O> {
        public C3516OooO0Oo() {
        }

        @Override // com.ninja.engine.InterfaceC5480xb
        @SuppressLint({"SyntheticAccessor"})
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(O0O000O o0o000o) {
            if (o0o000o == null || !DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000Oo) {
                return;
            }
            View viewO000Oooo = DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o000Oooo();
            if (viewO000Oooo.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000oo != null) {
                if (FragmentManager.o0000O(3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("DialogFragment ");
                    sb.append(this);
                    sb.append(" setting the content view on ");
                    sb.append(DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000oo);
                }
                DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00000oo.setContentView(viewO000Oooo);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0o0OO$OooO0o0, reason: case insensitive filesystem */
    public class C3517OooO0o0 extends AbstractC4193oo0O000 {
        public final /* synthetic */ AbstractC4193oo0O000 OooOOoo;

        public C3517OooO0o0(AbstractC4193oo0O000 abstractC4193oo0O000) {
            this.OooOOoo = abstractC4193oo0O000;
        }

        @Override // com.ninja.engine.AbstractC4193oo0O000
        @InterfaceC0711Ka
        public View OooO(int i) {
            return this.OooOOoo.OooOO0O() ? this.OooOOoo.OooO(i) : DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.o00O0OO0(i);
        }

        @Override // com.ninja.engine.AbstractC4193oo0O000
        public boolean OooOO0O() {
            return this.OooOOoo.OooOO0O() || DialogInterfaceOnCancelListenerC3515oOO0o0OO.this.oo0o0O0();
        }
    }

    public DialogInterfaceOnCancelListenerC3515oOO0o0OO() {
        this.o000000O = new OooO00o();
        this.o000000o = new OooO0O0();
        this.o00000 = new OooO0OO();
        this.o00000O0 = 0;
        this.o00000O = 0;
        this.o00000OO = true;
        this.o00000Oo = true;
        this.o00000o0 = -1;
        this.o00000oO = new C3516OooO0Oo();
        this.o0000oO = false;
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC1485da
    public AbstractC4193oo0O000 OooO0Oo() {
        return new C3517OooO0o0(super.OooO0Oo());
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o0000() {
        super.o0000();
        if (!this.o0000oo && !this.o0000O00) {
            this.o0000O00 = true;
        }
        Ooooooo().OooOOOo(this.o00000oO);
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o000000O(@InterfaceC1485da Context context) {
        super.o000000O(context);
        Ooooooo().OooOO0o(this.o00000oO);
        if (this.o0000oo) {
            return;
        }
        this.o0000O00 = false;
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o00000O0(@InterfaceC0711Ka Bundle bundle) {
        super.o00000O0(bundle);
        this.o000000 = new Handler();
        this.o00000Oo = this.OoooO00 == 0;
        if (bundle != null) {
            this.o00000O0 = bundle.getInt(o0000OO, 0);
            this.o00000O = bundle.getInt(o0000OOO, 0);
            this.o00000OO = bundle.getBoolean(o0000OOo, true);
            this.o00000Oo = bundle.getBoolean(o0000Oo0, this.o00000Oo);
            this.o00000o0 = bundle.getInt(o0000Oo, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o00000oo() {
        super.o00000oo();
        Dialog dialog = this.o00000oo;
        if (dialog != null) {
            this.o0000 = true;
            dialog.setOnDismissListener(null);
            this.o00000oo.dismiss();
            if (!this.o0000O00) {
                onDismiss(this.o00000oo);
            }
            this.o00000oo = null;
            this.o0000oO = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC1485da
    public LayoutInflater o0000O00(@InterfaceC0711Ka Bundle bundle) {
        StringBuilder sb;
        String str;
        LayoutInflater layoutInflaterO0000O00 = super.o0000O00(bundle);
        if (this.o00000Oo && !this.o0000Ooo) {
            o00O0OO(bundle);
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("get layout inflater for DialogFragment ");
                sb2.append(this);
                sb2.append(" from dialog context");
            }
            Dialog dialog = this.o00000oo;
            return dialog != null ? layoutInflaterO0000O00.cloneInContext(dialog.getContext()) : layoutInflaterO0000O00;
        }
        if (FragmentManager.o0000O(2)) {
            String str2 = "getting layout inflater for DialogFragment " + this;
            if (this.o00000Oo) {
                sb = new StringBuilder();
                str = "mCreatingDialog = true: ";
            } else {
                sb = new StringBuilder();
                str = "mShowsDialog = false: ";
            }
            sb.append(str);
            sb.append(str2);
        }
        return layoutInflaterO0000O00;
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o0000OoO(@InterfaceC1485da Bundle bundle) {
        super.o0000OoO(bundle);
        Dialog dialog = this.o00000oo;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean(o0000OoO, false);
            bundle.putBundle(o0000OO0, bundleOnSaveInstanceState);
        }
        int i = this.o00000O0;
        if (i != 0) {
            bundle.putInt(o0000OO, i);
        }
        int i2 = this.o00000O;
        if (i2 != 0) {
            bundle.putInt(o0000OOO, i2);
        }
        boolean z = this.o00000OO;
        if (!z) {
            bundle.putBoolean(o0000OOo, z);
        }
        boolean z2 = this.o00000Oo;
        if (!z2) {
            bundle.putBoolean(o0000Oo0, z2);
        }
        int i3 = this.o00000o0;
        if (i3 != -1) {
            bundle.putInt(o0000Oo, i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o0000o(@InterfaceC0711Ka Bundle bundle) {
        Bundle bundle2;
        super.o0000o(bundle);
        if (this.o00000oo == null || bundle == null || (bundle2 = bundle.getBundle(o0000OO0)) == null) {
            return;
        }
        this.o00000oo.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o0000o0() {
        super.o0000o0();
        Dialog dialog = this.o00000oo;
        if (dialog != null) {
            this.o0000 = false;
            dialog.show();
            View decorView = this.o00000oo.getWindow().getDecorView();
            C1976kH.OooO0O0(decorView, this);
            C3146oH.OooO0O0(decorView, this);
            C2107mH.OooO0O0(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    public void o0000o0O() {
        super.o0000o0O();
        Dialog dialog = this.o00000oo;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void o000O000(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        Bundle bundle2;
        super.o000O000(layoutInflater, viewGroup, bundle);
        if (this.OoooOoo != null || this.o00000oo == null || bundle == null || (bundle2 = bundle.getBundle(o0000OO0)) == null) {
            return;
        }
        this.o00000oo.onRestoreInstanceState(bundle2);
    }

    @InterfaceC0711Ka
    public Dialog o00O0() {
        return this.o00000oo;
    }

    public void o00O00o() {
        o00O00oO(true, false, false);
    }

    public void o00O00o0() {
        o00O00oO(false, false, false);
    }

    public final void o00O00oO(boolean z, boolean z2, boolean z3) {
        if (this.o0000O00) {
            return;
        }
        this.o0000O00 = true;
        this.o0000oo = false;
        Dialog dialog = this.o00000oo;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.o00000oo.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.o000000.getLooper()) {
                    onDismiss(this.o00000oo);
                } else {
                    this.o000000.post(this.o000000O);
                }
            }
        }
        this.o0000 = true;
        if (this.o00000o0 >= 0) {
            if (z3) {
                Oooo0o().o000O0(this.o00000o0, 1);
            } else {
                Oooo0o().o000Oo0(this.o00000o0, 1, z);
            }
            this.o00000o0 = -1;
            return;
        }
        androidx.fragment.app.OooOO0 OooOo0 = Oooo0o().OooOo0();
        OooOo0.OoooO00(true);
        OooOo0.OooOoo0(this);
        if (z3) {
            OooOo0.OooOOoo();
        } else if (z) {
            OooOo0.OooOOo();
        } else {
            OooOo0.OooOOo0();
        }
    }

    @InterfaceC5439ww
    public int o00O0O0() {
        return this.o00000O;
    }

    public boolean o00O0O00() {
        return this.o00000Oo;
    }

    public boolean o00O0O0O() {
        return this.o00000OO;
    }

    @InterfaceC1485da
    @InterfaceC5202t0
    public Dialog o00O0O0o(@InterfaceC0711Ka Bundle bundle) {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("onCreateDialog called for DialogFragment ");
            sb.append(this);
        }
        return new DialogC3408oO0oOOOo(o000OoOO(), o00O0O0());
    }

    public final void o00O0OO(@InterfaceC0711Ka Bundle bundle) {
        if (this.o00000Oo && !this.o0000oO) {
            try {
                this.o0000Ooo = true;
                Dialog dialogO00O0O0o = o00O0O0o(bundle);
                this.o00000oo = dialogO00O0O0o;
                if (this.o00000Oo) {
                    o00O0Oo(dialogO00O0O0o, this.o00000O0);
                    Context contextOooOOoo = OooOOoo();
                    if (contextOooOOoo instanceof Activity) {
                        this.o00000oo.setOwnerActivity((Activity) contextOooOOoo);
                    }
                    this.o00000oo.setCancelable(this.o00000OO);
                    this.o00000oo.setOnCancelListener(this.o000000o);
                    this.o00000oo.setOnDismissListener(this.o00000);
                    this.o0000oO = true;
                } else {
                    this.o00000oo = null;
                }
            } finally {
                this.o0000Ooo = false;
            }
        }
    }

    @InterfaceC0711Ka
    public View o00O0OO0(int i) {
        Dialog dialog = this.o00000oo;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @InterfaceC1485da
    public final Dialog o00O0OOO() {
        Dialog dialogO00O0 = o00O0();
        if (dialogO00O0 != null) {
            return dialogO00O0;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void o00O0OOo(boolean z) {
        this.o00000OO = z;
        Dialog dialog = this.o00000oo;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o00O0Oo(@InterfaceC1485da Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void o00O0Oo0(boolean z) {
        this.o00000Oo = z;
    }

    public int o00O0OoO(@InterfaceC1485da androidx.fragment.app.OooOO0 oooOO0, @InterfaceC0711Ka String str) {
        this.o0000O00 = false;
        this.o0000oo = true;
        oooOO0.OooOO0O(this, str);
        this.o0000 = false;
        int iOooOOo0 = oooOO0.OooOOo0();
        this.o00000o0 = iOooOOo0;
        return iOooOOo0;
    }

    public void o00O0Ooo(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC0711Ka String str) {
        this.o0000O00 = false;
        this.o0000oo = true;
        androidx.fragment.app.OooOO0 OooOo0 = fragmentManager.OooOo0();
        OooOo0.OoooO00(true);
        OooOo0.OooOO0O(this, str);
        OooOo0.OooOOo0();
    }

    public void o00O0o00(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC0711Ka String str) {
        this.o0000O00 = false;
        this.o0000oo = true;
        androidx.fragment.app.OooOO0 OooOo0 = fragmentManager.OooOo0();
        OooOo0.OoooO00(true);
        OooOo0.OooOO0O(this, str);
        OooOo0.OooOOoo();
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC5202t0
    @Deprecated
    public void o0O0O00(@InterfaceC0711Ka Bundle bundle) {
        super.o0O0O00(bundle);
    }

    public void onDismiss(@InterfaceC1485da DialogInterface dialogInterface) {
        if (this.o0000) {
            return;
        }
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("onDismiss called for DialogFragment ");
            sb.append(this);
        }
        o00O00oO(true, true, false);
    }

    @InterfaceC5202t0
    public void oo00o() {
        o00O00oO(false, false, true);
    }

    public boolean oo0o0O0() {
        return this.o0000oO;
    }

    public void oo0oOO0(int i, @InterfaceC5439ww int i2) {
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Setting style and theme for DialogFragment ");
            sb.append(this);
            sb.append(" to ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
        }
        this.o00000O0 = i;
        if (i == 2 || i == 3) {
            this.o00000O = android.R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.o00000O = i2;
        }
    }

    public DialogInterfaceOnCancelListenerC3515oOO0o0OO(@O00O00OO int i) {
        super(i);
        this.o000000O = new OooO00o();
        this.o000000o = new OooO0O0();
        this.o00000 = new OooO0OO();
        this.o00000O0 = 0;
        this.o00000O = 0;
        this.o00000OO = true;
        this.o00000Oo = true;
        this.o00000o0 = -1;
        this.o00000oO = new C3516OooO0Oo();
        this.o0000oO = false;
    }

    public void onCancel(@InterfaceC1485da DialogInterface dialogInterface) {
    }
}
