package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.ninja.engine.C5118rg;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class OooO0o implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, OooOO0.OooO00o {
    public C0177OooO0o0 OooOOoo;
    public OooO0OO OooOo0;
    public androidx.appcompat.app.OooO00o OooOo00;
    public OooOO0.OooO00o OooOo0O;

    public OooO0o(C0177OooO0o0 c0177OooO0o0) {
        this.OooOOoo = c0177OooO0o0;
    }

    public void OooO00o() {
        androidx.appcompat.app.OooO00o oooO00o = this.OooOo00;
        if (oooO00o != null) {
            oooO00o.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
    public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, boolean z) {
        if (z || c0177OooO0o0 == this.OooOOoo) {
            OooO00o();
        }
        OooOO0.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            oooO00o.OooO0O0(c0177OooO0o0, z);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
    public boolean OooO0OO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        OooOO0.OooO00o oooO00o = this.OooOo0O;
        if (oooO00o != null) {
            return oooO00o.OooO0OO(c0177OooO0o0);
        }
        return false;
    }

    public void OooO0Oo(OooOO0.OooO00o oooO00o) {
        this.OooOo0O = oooO00o;
    }

    public void OooO0o0(IBinder iBinder) {
        C0177OooO0o0 c0177OooO0o0 = this.OooOOoo;
        androidx.appcompat.app.OooO00o.C0001OooO00o c0001OooO00o = new androidx.appcompat.app.OooO00o.C0001OooO00o(c0177OooO0o0.OooOo());
        OooO0OO oooO0OO = new OooO0OO(c0001OooO00o.OooO0O0(), C5554yj.OooOO0.OooOOo0);
        this.OooOo0 = oooO0OO;
        oooO0OO.OooO0oo(this);
        this.OooOOoo.OooO0O0(this.OooOo0);
        c0001OooO00o.OooO0OO(this.OooOo0.OooO00o(), this);
        View viewOooOoo0 = c0177OooO0o0.OooOoo0();
        if (viewOooOoo0 != null) {
            c0001OooO00o.OooO0o(viewOooOoo0);
        } else {
            c0001OooO00o.OooO0oo(c0177OooO0o0.OooOoO()).Oooo0OO(c0177OooO0o0.OooOoOO());
        }
        c0001OooO00o.OooOoOO(this);
        androidx.appcompat.app.OooO00o OooO00o = c0001OooO00o.OooO00o();
        this.OooOo00 = OooO00o;
        OooO00o.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.OooOo00.getWindow().getAttributes();
        attributes.type = C5118rg.OooO0o;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.OooOo00.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.OooOOoo.Oooo((C0179OooO0oo) this.OooOo0.OooO00o().getItem(i), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.OooOo0.OooO0O0(this.OooOOoo, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.OooOo00.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.OooOo00.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.OooOOoo.OooO0o(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.OooOOoo.performShortcut(i, keyEvent, 0);
    }
}
