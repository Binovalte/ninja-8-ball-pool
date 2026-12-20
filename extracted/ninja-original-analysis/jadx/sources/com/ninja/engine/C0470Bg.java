package com.ninja.engine;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0177OooO0o0;

/* JADX INFO: renamed from: com.ninja.engine.Bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0470Bg {
    public final Context OooO00o;
    public final C0177OooO0o0 OooO0O0;
    public final View OooO0OO;
    public final androidx.appcompat.view.menu.OooO OooO0Oo;
    public InterfaceC0471OooO0Oo OooO0o;
    public InterfaceC0472OooO0o0 OooO0o0;
    public View.OnTouchListener OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.Bg$OooO0O0 */
    public class OooO0O0 implements PopupWindow.OnDismissListener {
        public OooO0O0() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C0470Bg c0470Bg = C0470Bg.this;
            InterfaceC0471OooO0Oo interfaceC0471OooO0Oo = c0470Bg.OooO0o;
            if (interfaceC0471OooO0Oo != null) {
                interfaceC0471OooO0Oo.OooO00o(c0470Bg);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Bg$OooO0OO */
    public class OooO0OO extends AbstractViewOnTouchListenerC4183oo00oo0o {
        public OooO0OO(View view) {
            super(view);
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public InterfaceC1111Us OooO0O0() {
            return C0470Bg.this.OooO0Oo.OooO0o0();
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public boolean OooO0OO() {
            C0470Bg.this.OooOO0o();
            return true;
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public boolean OooO0Oo() {
            C0470Bg.this.OooO00o();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Bg$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0471OooO0Oo {
        void OooO00o(C0470Bg c0470Bg);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Bg$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC0472OooO0o0 {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public C0470Bg(@InterfaceC1485da Context context, @InterfaceC1485da View view) {
        this(context, view, 0);
    }

    public void OooO(int i) {
        this.OooO0Oo.OooOO0(i);
    }

    public void OooO00o() {
        this.OooO0Oo.dismiss();
    }

    @InterfaceC1485da
    public View.OnTouchListener OooO0O0() {
        if (this.OooO0oO == null) {
            this.OooO0oO = new OooO0OO(this.OooO0OO);
        }
        return this.OooO0oO;
    }

    public int OooO0OO() {
        return this.OooO0Oo.OooO0OO();
    }

    @InterfaceC1485da
    public Menu OooO0Oo() {
        return this.OooO0O0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public ListView OooO0o() {
        if (this.OooO0Oo.OooO0o()) {
            return this.OooO0Oo.OooO0Oo();
        }
        return null;
    }

    @InterfaceC1485da
    public MenuInflater OooO0o0() {
        return new Pw(this.OooO00o);
    }

    public void OooO0oO(@InterfaceC1953k6 int i) {
        OooO0o0().inflate(i, this.OooO0O0);
    }

    public void OooO0oo(boolean z) {
        this.OooO0Oo.OooO(z);
    }

    public void OooOO0(@InterfaceC0711Ka InterfaceC0471OooO0Oo interfaceC0471OooO0Oo) {
        this.OooO0o = interfaceC0471OooO0Oo;
    }

    public void OooOO0O(@InterfaceC0711Ka InterfaceC0472OooO0o0 interfaceC0472OooO0o0) {
        this.OooO0o0 = interfaceC0472OooO0o0;
    }

    public void OooOO0o() {
        this.OooO0Oo.OooOO0o();
    }

    public C0470Bg(@InterfaceC1485da Context context, @InterfaceC1485da View view, int i) {
        this(context, view, i, C5554yj.OooO0O0.o00O00, 0);
    }

    public C0470Bg(@InterfaceC1485da Context context, @InterfaceC1485da View view, int i, @InterfaceC2615o0O00Ooo int i2, @InterfaceC5439ww int i3) {
        this.OooO00o = context;
        this.OooO0OO = view;
        C0177OooO0o0 c0177OooO0o0 = new C0177OooO0o0(context);
        this.OooO0O0 = c0177OooO0o0;
        c0177OooO0o0.OoooOo0(new OooO00o());
        androidx.appcompat.view.menu.OooO oooO = new androidx.appcompat.view.menu.OooO(context, c0177OooO0o0, view, false, i2, i3);
        this.OooO0Oo = oooO;
        oooO.OooOO0(i);
        oooO.OooOO0O(new OooO0O0());
    }

    /* JADX INFO: renamed from: com.ninja.engine.Bg$OooO00o */
    public class OooO00o implements C0177OooO0o0.OooO00o {
        public OooO00o() {
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            InterfaceC0472OooO0o0 interfaceC0472OooO0o0 = C0470Bg.this.OooO0o0;
            if (interfaceC0472OooO0o0 != null) {
                return interfaceC0472OooO0o0.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        }
    }
}
