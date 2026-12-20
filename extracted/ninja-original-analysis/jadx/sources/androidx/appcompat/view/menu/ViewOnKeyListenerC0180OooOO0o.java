package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.ninja.engine.AbstractC1660g6;
import com.ninja.engine.C1728h6;
import com.ninja.engine.C5554yj;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.OooOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC0180OooOO0o extends AbstractC1660g6 implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, OooOO0, View.OnKeyListener {
    public static final int Oooo0oO = C5554yj.OooOO0.OooOo00;
    public final int OooOo;
    public final C0177OooO0o0 OooOo0;
    public final Context OooOo00;
    public final C0176OooO0Oo OooOo0O;
    public final boolean OooOo0o;
    public final int OooOoO;
    public final int OooOoO0;
    public final C1728h6 OooOoOO;
    public PopupWindow.OnDismissListener OooOooO;
    public View OooOooo;
    public boolean Oooo0;
    public View Oooo000;
    public OooOO0.OooO00o Oooo00O;
    public ViewTreeObserver Oooo00o;
    public boolean Oooo0O0;
    public int Oooo0OO;
    public boolean Oooo0o;
    public final ViewTreeObserver.OnGlobalLayoutListener OooOoo0 = new OooO00o();
    public final View.OnAttachStateChangeListener OooOoo = new OooO0O0();
    public int Oooo0o0 = 0;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.OooOO0o$OooO00o */
    public class OooO00o implements ViewTreeObserver.OnGlobalLayoutListener {
        public OooO00o() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC0180OooOO0o.this.OooO0OO() || ViewOnKeyListenerC0180OooOO0o.this.OooOoOO.Oooo0o0()) {
                return;
            }
            View view = ViewOnKeyListenerC0180OooOO0o.this.Oooo000;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC0180OooOO0o.this.dismiss();
            } else {
                ViewOnKeyListenerC0180OooOO0o.this.OooOoOO.OooO00o();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.OooOO0o$OooO0O0 */
    public class OooO0O0 implements View.OnAttachStateChangeListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC0180OooOO0o.this.Oooo00o;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC0180OooOO0o.this.Oooo00o = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC0180OooOO0o viewOnKeyListenerC0180OooOO0o = ViewOnKeyListenerC0180OooOO0o.this;
                viewOnKeyListenerC0180OooOO0o.Oooo00o.removeGlobalOnLayoutListener(viewOnKeyListenerC0180OooOO0o.OooOoo0);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewOnKeyListenerC0180OooOO0o(Context context, C0177OooO0o0 c0177OooO0o0, View view, int i, int i2, boolean z) {
        this.OooOo00 = context;
        this.OooOo0 = c0177OooO0o0;
        this.OooOo0o = z;
        this.OooOo0O = new C0176OooO0Oo(c0177OooO0o0, LayoutInflater.from(context), z, Oooo0oO);
        this.OooOoO0 = i;
        this.OooOoO = i2;
        Resources resources = context.getResources();
        this.OooOo = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C5554yj.C5556OooO0o0.OooOo));
        this.OooOooo = view;
        this.OooOoOO = new C1728h6(context, null, i, i2);
        c0177OooO0o0.OooO0OO(this, context);
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public void OooO00o() {
        if (!OooOoo()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0O0(C0177OooO0o0 c0177OooO0o0, boolean z) {
        if (c0177OooO0o0 != this.OooOo0) {
            return;
        }
        dismiss();
        OooOO0.OooO00o oooO00o = this.Oooo00O;
        if (oooO00o != null) {
            oooO00o.OooO0O0(c0177OooO0o0, z);
        }
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public boolean OooO0OO() {
        return !this.Oooo0 && this.OooOoOO.OooO0OO();
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0Oo(boolean z) {
        this.Oooo0O0 = false;
        C0176OooO0Oo c0176OooO0Oo = this.OooOo0O;
        if (c0176OooO0Oo != null) {
            c0176OooO0Oo.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o0() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0oo(OooOO0.OooO00o oooO00o) {
        this.Oooo00O = oooO00o;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooOO0(Parcelable parcelable) {
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public ListView OooOO0O() {
        return this.OooOoOO.OooOO0O();
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooOO0o(OooOOO0 oooOOO0) {
        if (oooOOO0.hasVisibleItems()) {
            OooO oooO = new OooO(this.OooOo00, oooOOO0, this.Oooo000, this.OooOo0o, this.OooOoO0, this.OooOoO);
            oooO.OooO00o(this.Oooo00O);
            oooO.OooO(AbstractC1660g6.OooOoOO(oooOOO0));
            oooO.OooOO0O(this.OooOooO);
            this.OooOooO = null;
            this.OooOo0.OooO0o(false);
            int iOooO0Oo = this.OooOoOO.OooO0Oo();
            int iOooOOOO = this.OooOoOO.OooOOOO();
            if ((Gravity.getAbsoluteGravity(this.Oooo0o0, this.OooOooo.getLayoutDirection()) & 7) == 5) {
                iOooO0Oo += this.OooOooo.getWidth();
            }
            if (oooO.OooOOOo(iOooO0Oo, iOooOOOO)) {
                OooOO0.OooO00o oooO00o = this.Oooo00O;
                if (oooO00o == null) {
                    return true;
                }
                oooO00o.OooO0OO(oooOOO0);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public Parcelable OooOOO() {
        return null;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOOOO(C0177OooO0o0 c0177OooO0o0) {
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOOoo(View view) {
        this.OooOooo = view;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo(PopupWindow.OnDismissListener onDismissListener) {
        this.OooOooO = onDismissListener;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo0(boolean z) {
        this.OooOo0O.OooO0o0(z);
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo0O(int i) {
        this.Oooo0o0 = i;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo0o(int i) {
        this.OooOoOO.OooO0o(i);
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOoO(int i) {
        this.OooOoOO.OooOO0o(i);
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOoO0(boolean z) {
        this.Oooo0o = z;
    }

    public final boolean OooOoo() {
        View view;
        if (OooO0OO()) {
            return true;
        }
        if (this.Oooo0 || (view = this.OooOooo) == null) {
            return false;
        }
        this.Oooo000 = view;
        this.OooOoOO.OooooOO(this);
        this.OooOoOO.OooooOo(this);
        this.OooOoOO.OooooO0(true);
        View view2 = this.Oooo000;
        boolean z = this.Oooo00o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.Oooo00o = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.OooOoo0);
        }
        view2.addOnAttachStateChangeListener(this.OooOoo);
        this.OooOoOO.OoooO0O(view2);
        this.OooOoOO.OoooOOO(this.Oooo0o0);
        if (!this.Oooo0O0) {
            this.Oooo0OO = AbstractC1660g6.OooOOo(this.OooOo0O, null, this.OooOo00, this.OooOo);
            this.Oooo0O0 = true;
        }
        this.OooOoOO.OoooOO0(this.Oooo0OO);
        this.OooOoOO.OoooOoo(2);
        this.OooOoOO.OoooOOo(OooOOo0());
        this.OooOoOO.OooO00o();
        ListView listViewOooOO0O = this.OooOoOO.OooOO0O();
        listViewOooOO0O.setOnKeyListener(this);
        if (this.Oooo0o && this.OooOo0.OooOoOO() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.OooOo00).inflate(C5554yj.OooOO0.OooOOoo, (ViewGroup) listViewOooOO0O, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.OooOo0.OooOoOO());
            }
            frameLayout.setEnabled(false);
            listViewOooOO0O.addHeaderView(frameLayout, null, false);
        }
        this.OooOoOO.OooOOo0(this.OooOo0O);
        this.OooOoOO.OooO00o();
        return true;
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public void dismiss() {
        if (OooO0OO()) {
            this.OooOoOO.dismiss();
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.Oooo0 = true;
        this.OooOo0.close();
        ViewTreeObserver viewTreeObserver = this.Oooo00o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.Oooo00o = this.Oooo000.getViewTreeObserver();
            }
            this.Oooo00o.removeGlobalOnLayoutListener(this.OooOoo0);
            this.Oooo00o = null;
        }
        this.Oooo000.removeOnAttachStateChangeListener(this.OooOoo);
        PopupWindow.OnDismissListener onDismissListener = this.OooOooO;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }
}
