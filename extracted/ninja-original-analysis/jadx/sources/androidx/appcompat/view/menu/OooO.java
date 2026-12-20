package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.ninja.engine.AbstractC1660g6;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC5439ww;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class OooO implements InterfaceC0178OooO0oO {
    public static final int OooOOO0 = 48;
    public OooOO0.OooO00o OooO;
    public final Context OooO00o;
    public final C0177OooO0o0 OooO0O0;
    public final boolean OooO0OO;
    public final int OooO0Oo;
    public View OooO0o;
    public final int OooO0o0;
    public int OooO0oO;
    public boolean OooO0oo;
    public AbstractC1660g6 OooOO0;
    public PopupWindow.OnDismissListener OooOO0O;
    public final PopupWindow.OnDismissListener OooOO0o;

    public class OooO00o implements PopupWindow.OnDismissListener {
        public OooO00o() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            OooO.this.OooO0oO();
        }
    }

    public OooO(@InterfaceC1485da Context context, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        this(context, c0177OooO0o0, null, false, C5554yj.OooO0O0.o00O00, 0);
    }

    public void OooO(boolean z) {
        this.OooO0oo = z;
        AbstractC1660g6 abstractC1660g6 = this.OooOO0;
        if (abstractC1660g6 != null) {
            abstractC1660g6.OooOo0(z);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0178OooO0oO
    public void OooO00o(@InterfaceC0711Ka OooOO0.OooO00o oooO00o) {
        this.OooO = oooO00o;
        AbstractC1660g6 abstractC1660g6 = this.OooOO0;
        if (abstractC1660g6 != null) {
            abstractC1660g6.OooO0oo(oooO00o);
        }
    }

    @InterfaceC1485da
    public final AbstractC1660g6 OooO0O0() {
        Display defaultDisplay = ((WindowManager) this.OooO00o.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        AbstractC1660g6 oooO0O0 = Math.min(point.x, point.y) >= this.OooO00o.getResources().getDimensionPixelSize(C5554yj.C5556OooO0o0.OooOo0o) ? new OooO0O0(this.OooO00o, this.OooO0o, this.OooO0Oo, this.OooO0o0, this.OooO0OO) : new ViewOnKeyListenerC0180OooOO0o(this.OooO00o, this.OooO0O0, this.OooO0o, this.OooO0Oo, this.OooO0o0, this.OooO0OO);
        oooO0O0.OooOOOO(this.OooO0O0);
        oooO0O0.OooOo(this.OooOO0o);
        oooO0O0.OooOOoo(this.OooO0o);
        oooO0O0.OooO0oo(this.OooO);
        oooO0O0.OooOo0(this.OooO0oo);
        oooO0O0.OooOo0O(this.OooO0oO);
        return oooO0O0;
    }

    public int OooO0OO() {
        return this.OooO0oO;
    }

    public ListView OooO0Oo() {
        return OooO0o0().OooOO0O();
    }

    public boolean OooO0o() {
        AbstractC1660g6 abstractC1660g6 = this.OooOO0;
        return abstractC1660g6 != null && abstractC1660g6.OooO0OO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public AbstractC1660g6 OooO0o0() {
        if (this.OooOO0 == null) {
            this.OooOO0 = OooO0O0();
        }
        return this.OooOO0;
    }

    public void OooO0oO() {
        this.OooOO0 = null;
        PopupWindow.OnDismissListener onDismissListener = this.OooOO0O;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void OooO0oo(@InterfaceC1485da View view) {
        this.OooO0o = view;
    }

    public void OooOO0(int i) {
        this.OooO0oO = i;
    }

    public void OooOO0O(@InterfaceC0711Ka PopupWindow.OnDismissListener onDismissListener) {
        this.OooOO0O = onDismissListener;
    }

    public void OooOO0o() {
        if (!OooOOOO()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public final void OooOOO(int i, int i2, boolean z, boolean z2) {
        AbstractC1660g6 abstractC1660g6OooO0o0 = OooO0o0();
        abstractC1660g6OooO0o0.OooOoO0(z2);
        if (z) {
            if ((C4373oo0oo0oo.OooO0Oo(this.OooO0oO, this.OooO0o.getLayoutDirection()) & 7) == 5) {
                i -= this.OooO0o.getWidth();
            }
            abstractC1660g6OooO0o0.OooOo0o(i);
            abstractC1660g6OooO0o0.OooOoO(i2);
            int i3 = (int) ((this.OooO00o.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC1660g6OooO0o0.OooOo00(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        abstractC1660g6OooO0o0.OooO00o();
    }

    public void OooOOO0(int i, int i2) {
        if (!OooOOOo(i, i2)) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean OooOOOO() {
        if (OooO0o()) {
            return true;
        }
        if (this.OooO0o == null) {
            return false;
        }
        OooOOO(0, 0, false, false);
        return true;
    }

    public boolean OooOOOo(int i, int i2) {
        if (OooO0o()) {
            return true;
        }
        if (this.OooO0o == null) {
            return false;
        }
        OooOOO(i, i2, true, true);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0178OooO0oO
    public void dismiss() {
        if (OooO0o()) {
            this.OooOO0.dismiss();
        }
    }

    public OooO(@InterfaceC1485da Context context, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da View view) {
        this(context, c0177OooO0o0, view, false, C5554yj.OooO0O0.o00O00, 0);
    }

    public OooO(@InterfaceC1485da Context context, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da View view, boolean z, @InterfaceC2615o0O00Ooo int i) {
        this(context, c0177OooO0o0, view, z, i, 0);
    }

    public OooO(@InterfaceC1485da Context context, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da View view, boolean z, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        this.OooO0oO = C4373oo0oo0oo.OooO0O0;
        this.OooOO0o = new OooO00o();
        this.OooO00o = context;
        this.OooO0O0 = c0177OooO0o0;
        this.OooO0o = view;
        this.OooO0OO = z;
        this.OooO0Oo = i;
        this.OooO0o0 = i2;
    }
}
