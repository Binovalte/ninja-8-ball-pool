package com.ninja.engine;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.o00OoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogC2474o00OoooO extends DialogC3408oO0oOOOo implements InterfaceC2430o00Oo00 {
    public AbstractC2443o00OoO0o OooOo0O;
    public final C4904oooooO0o.OooO00o OooOo0o;

    public DialogC2474o00OoooO(@InterfaceC1485da Context context) {
        this(context, 0);
    }

    private static int OooOO0(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C5554yj.OooO0O0.o0000OOO, typedValue, true);
        return typedValue.resourceId;
    }

    private void OooOO0O() {
        C1976kH.OooO0O0(getWindow().getDecorView(), this);
        C2107mH.OooO0O0(getWindow().getDecorView(), this);
        C2043lH.OooO0O0(getWindow().getDecorView(), this);
    }

    public AbstractC2290o000OO0O OooO() {
        return OooO0oo().OooOoo();
    }

    @InterfaceC1485da
    public AbstractC2443o00OoO0o OooO0oo() {
        if (this.OooOo0O == null) {
            this.OooOo0O = AbstractC2443o00OoO0o.OooOOOO(this, this);
        }
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.InterfaceC2430o00Oo00
    @InterfaceC0711Ka
    public AbstractC2274o000O OooOO0o(AbstractC2274o000O.OooO00o oooO00o) {
        return null;
    }

    public boolean OooOOO(int i) {
        return OooO0oo().o000oOoO(i);
    }

    public boolean OooOOO0(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void addContentView(@InterfaceC1485da View view, ViewGroup.LayoutParams layoutParams) {
        OooO0oo().OooO0o(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        OooO0oo().Oooo0oO();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C4904oooooO0o.OooO0o0(this.OooOo0o, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    @InterfaceC0711Ka
    public <T extends View> T findViewById(@InterfaceC4558ooOOOoO int i) {
        return (T) OooO0oo().OooOOoo(i);
    }

    @Override // android.app.Dialog
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void invalidateOptionsMenu() {
        OooO0oo().Oooo000();
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void onCreate(Bundle bundle) {
        OooO0oo().OooOooo();
        super.onCreate(bundle);
        OooO0oo().Oooo0o(bundle);
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void onStop() {
        super.onStop();
        OooO0oo().OoooO0O();
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(@O00O00OO int i) {
        OooOO0O();
        OooO0oo().OoooOoO(i);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        OooO0oo().Ooooooo(getContext().getString(i));
    }

    public DialogC2474o00OoooO(@InterfaceC1485da Context context, int i) {
        super(context, OooOO0(context, i));
        this.OooOo0o = new C4904oooooO0o.OooO00o() { // from class: com.ninja.engine.o0O00o0
            @Override // com.ninja.engine.C4904oooooO0o.OooO00o
            public final boolean OooOoOO(KeyEvent keyEvent) {
                return this.OooOOoo.OooOOO0(keyEvent);
            }
        };
        AbstractC2443o00OoO0o abstractC2443o00OoO0oOooO0oo = OooO0oo();
        abstractC2443o00OoO0oOooO0oo.OoooooO(OooOO0(context, i));
        abstractC2443o00OoO0oOooO0oo.Oooo0o(null);
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(@InterfaceC1485da View view) {
        OooOO0O();
        OooO0oo().OoooOoo(view);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        OooO0oo().Ooooooo(charSequence);
    }

    public DialogC2474o00OoooO(@InterfaceC1485da Context context, boolean z, @InterfaceC0711Ka DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.OooOo0o = new C4904oooooO0o.OooO00o() { // from class: com.ninja.engine.o0O00o0
            @Override // com.ninja.engine.C4904oooooO0o.OooO00o
            public final boolean OooOoOO(KeyEvent keyEvent) {
                return this.OooOOoo.OooOOO0(keyEvent);
            }
        };
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }

    @Override // com.ninja.engine.DialogC3408oO0oOOOo, android.app.Dialog
    public void setContentView(@InterfaceC1485da View view, ViewGroup.LayoutParams layoutParams) {
        OooOO0O();
        OooO0oo().Ooooo00(view, layoutParams);
    }

    @Override // com.ninja.engine.InterfaceC2430o00Oo00
    public void OooOOOo(AbstractC2274o000O abstractC2274o000O) {
    }

    @Override // com.ninja.engine.InterfaceC2430o00Oo00
    public void Oooo0(AbstractC2274o000O abstractC2274o000O) {
    }
}
