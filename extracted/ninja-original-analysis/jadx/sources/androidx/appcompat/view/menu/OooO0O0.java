package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.ninja.engine.AbstractC1660g6;
import com.ninja.engine.C1728h6;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1456d6;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2615o0O00Ooo;
import com.ninja.engine.InterfaceC5439ww;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0O0 extends AbstractC1660g6 implements OooOO0, View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int OoooO = C5554yj.OooOO0.OooOO0o;
    public static final int OoooOO0 = 0;
    public static final int OoooOOO = 200;
    public static final int o000oOoO = 1;
    public final boolean OooOo;
    public final int OooOo0;
    public final Context OooOo00;
    public final int OooOo0O;
    public final int OooOo0o;
    public final Handler OooOoO0;
    public OooOO0.OooO00o Oooo;
    public View Oooo00O;
    public View Oooo00o;
    public boolean Oooo0O0;
    public boolean Oooo0OO;
    public int Oooo0o;
    public int Oooo0o0;
    public boolean Oooo0oo;
    public PopupWindow.OnDismissListener OoooO0;
    public ViewTreeObserver OoooO00;
    public boolean OoooO0O;
    public final List<C0177OooO0o0> OooOoO = new ArrayList();
    public final List<C0175OooO0Oo> OooOoOO = new ArrayList();
    public final ViewTreeObserver.OnGlobalLayoutListener OooOoo0 = new OooO00o();
    public final View.OnAttachStateChangeListener OooOoo = new ViewOnAttachStateChangeListenerC0002OooO0O0();
    public final InterfaceC1456d6 OooOooO = new OooO0OO();
    public int OooOooo = 0;
    public int Oooo000 = 0;
    public boolean Oooo0oO = false;
    public int Oooo0 = Oooo00O();

    public class OooO00o implements ViewTreeObserver.OnGlobalLayoutListener {
        public OooO00o() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!OooO0O0.this.OooO0OO() || OooO0O0.this.OooOoOO.size() <= 0 || OooO0O0.this.OooOoOO.get(0).OooO00o.Oooo0o0()) {
                return;
            }
            View view = OooO0O0.this.Oooo00o;
            if (view == null || !view.isShown()) {
                OooO0O0.this.dismiss();
                return;
            }
            Iterator<C0175OooO0Oo> it = OooO0O0.this.OooOoOO.iterator();
            while (it.hasNext()) {
                it.next().OooO00o.OooO00o();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC0002OooO0O0 implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0002OooO0O0() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = OooO0O0.this.OoooO00;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    OooO0O0.this.OoooO00 = view.getViewTreeObserver();
                }
                OooO0O0 oooO0O0 = OooO0O0.this;
                oooO0O0.OoooO00.removeGlobalOnLayoutListener(oooO0O0.OooOoo0);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class OooO0OO implements InterfaceC1456d6 {

        public class OooO00o implements Runnable {
            public final /* synthetic */ C0175OooO0Oo OooOOoo;
            public final /* synthetic */ C0177OooO0o0 OooOo0;
            public final /* synthetic */ MenuItem OooOo00;

            public OooO00o(C0175OooO0Oo c0175OooO0Oo, MenuItem menuItem, C0177OooO0o0 c0177OooO0o0) {
                this.OooOOoo = c0175OooO0Oo;
                this.OooOo00 = menuItem;
                this.OooOo0 = c0177OooO0o0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0175OooO0Oo c0175OooO0Oo = this.OooOOoo;
                if (c0175OooO0Oo != null) {
                    OooO0O0.this.OoooO0O = true;
                    c0175OooO0Oo.OooO0O0.OooO0o(false);
                    OooO0O0.this.OoooO0O = false;
                }
                if (this.OooOo00.isEnabled() && this.OooOo00.hasSubMenu()) {
                    this.OooOo0.Oooo(this.OooOo00, 4);
                }
            }
        }

        public OooO0OO() {
        }

        @Override // com.ninja.engine.InterfaceC1456d6
        public void OooO0o0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            OooO0O0.this.OooOoO0.removeCallbacksAndMessages(null);
            int size = OooO0O0.this.OooOoOO.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (c0177OooO0o0 == OooO0O0.this.OooOoOO.get(i).OooO0O0) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            OooO0O0.this.OooOoO0.postAtTime(new OooO00o(i2 < OooO0O0.this.OooOoOO.size() ? OooO0O0.this.OooOoOO.get(i2) : null, menuItem, c0177OooO0o0), c0177OooO0o0, SystemClock.uptimeMillis() + 200);
        }

        @Override // com.ninja.engine.InterfaceC1456d6
        public void OooO0oo(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            OooO0O0.this.OooOoO0.removeCallbacksAndMessages(c0177OooO0o0);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0O0$OooO0Oo, reason: case insensitive filesystem */
    public static class C0175OooO0Oo {
        public final C1728h6 OooO00o;
        public final C0177OooO0o0 OooO0O0;
        public final int OooO0OO;

        public C0175OooO0Oo(@InterfaceC1485da C1728h6 c1728h6, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0, int i) {
            this.OooO00o = c1728h6;
            this.OooO0O0 = c0177OooO0o0;
            this.OooO0OO = i;
        }

        public ListView OooO00o() {
            return this.OooO00o.OooOO0O();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0o0 {
    }

    public OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da View view, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2, boolean z) {
        this.OooOo00 = context;
        this.Oooo00O = view;
        this.OooOo0O = i;
        this.OooOo0o = i2;
        this.OooOo = z;
        Resources resources = context.getResources();
        this.OooOo0 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C5554yj.C5556OooO0o0.OooOo));
        this.OooOoO0 = new Handler();
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public void OooO00o() {
        if (OooO0OO()) {
            return;
        }
        Iterator<C0177OooO0o0> it = this.OooOoO.iterator();
        while (it.hasNext()) {
            Oooo0(it.next());
        }
        this.OooOoO.clear();
        View view = this.Oooo00O;
        this.Oooo00o = view;
        if (view != null) {
            boolean z = this.OoooO00 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.OoooO00 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.OooOoo0);
            }
            this.Oooo00o.addOnAttachStateChangeListener(this.OooOoo);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0O0(C0177OooO0o0 c0177OooO0o0, boolean z) {
        int iOooOooO = OooOooO(c0177OooO0o0);
        if (iOooOooO < 0) {
            return;
        }
        int i = iOooOooO + 1;
        if (i < this.OooOoOO.size()) {
            this.OooOoOO.get(i).OooO0O0.OooO0o(false);
        }
        C0175OooO0Oo c0175OooO0OoRemove = this.OooOoOO.remove(iOooOooO);
        c0175OooO0OoRemove.OooO0O0.OoooO(this);
        if (this.OoooO0O) {
            c0175OooO0OoRemove.OooO00o.o00ooo(null);
            c0175OooO0OoRemove.OooO00o.OoooO(0);
        }
        c0175OooO0OoRemove.OooO00o.dismiss();
        int size = this.OooOoOO.size();
        this.Oooo0 = size > 0 ? this.OooOoOO.get(size - 1).OooO0OO : Oooo00O();
        if (size != 0) {
            if (z) {
                this.OooOoOO.get(0).OooO0O0.OooO0o(false);
                return;
            }
            return;
        }
        dismiss();
        OooOO0.OooO00o oooO00o = this.Oooo;
        if (oooO00o != null) {
            oooO00o.OooO0O0(c0177OooO0o0, true);
        }
        ViewTreeObserver viewTreeObserver = this.OoooO00;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.OoooO00.removeGlobalOnLayoutListener(this.OooOoo0);
            }
            this.OoooO00 = null;
        }
        this.Oooo00o.removeOnAttachStateChangeListener(this.OooOoo);
        this.OoooO0.onDismiss();
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public boolean OooO0OO() {
        return this.OooOoOO.size() > 0 && this.OooOoOO.get(0).OooO00o.OooO0OO();
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0Oo(boolean z) {
        Iterator<C0175OooO0Oo> it = this.OooOoOO.iterator();
        while (it.hasNext()) {
            AbstractC1660g6.OooOoo0(it.next().OooO00o().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o0() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0oo(OooOO0.OooO00o oooO00o) {
        this.Oooo = oooO00o;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooOO0(Parcelable parcelable) {
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public ListView OooOO0O() {
        if (this.OooOoOO.isEmpty()) {
            return null;
        }
        List<C0175OooO0Oo> list = this.OooOoOO;
        return list.get(list.size() - 1).OooO00o();
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooOO0o(OooOOO0 oooOOO0) {
        for (C0175OooO0Oo c0175OooO0Oo : this.OooOoOO) {
            if (oooOOO0 == c0175OooO0Oo.OooO0O0) {
                c0175OooO0Oo.OooO00o().requestFocus();
                return true;
            }
        }
        if (!oooOOO0.hasVisibleItems()) {
            return false;
        }
        OooOOOO(oooOOO0);
        OooOO0.OooO00o oooO00o = this.Oooo;
        if (oooO00o != null) {
            oooO00o.OooO0OO(oooOOO0);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public Parcelable OooOOO() {
        return null;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOOOO(C0177OooO0o0 c0177OooO0o0) {
        c0177OooO0o0.OooO0OO(this, this.OooOo00);
        if (OooO0OO()) {
            Oooo0(c0177OooO0o0);
        } else {
            this.OooOoO.add(c0177OooO0o0);
        }
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public boolean OooOOOo() {
        return false;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOOoo(@InterfaceC1485da View view) {
        if (this.Oooo00O != view) {
            this.Oooo00O = view;
            this.Oooo000 = C4373oo0oo0oo.OooO0Oo(this.OooOooo, view.getLayoutDirection());
        }
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo(PopupWindow.OnDismissListener onDismissListener) {
        this.OoooO0 = onDismissListener;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo0(boolean z) {
        this.Oooo0oO = z;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo0O(int i) {
        if (this.OooOooo != i) {
            this.OooOooo = i;
            this.Oooo000 = C4373oo0oo0oo.OooO0Oo(i, this.Oooo00O.getLayoutDirection());
        }
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOo0o(int i) {
        this.Oooo0O0 = true;
        this.Oooo0o0 = i;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOoO(int i) {
        this.Oooo0OO = true;
        this.Oooo0o = i;
    }

    @Override // com.ninja.engine.AbstractC1660g6
    public void OooOoO0(boolean z) {
        this.Oooo0oo = z;
    }

    public final C1728h6 OooOoo() {
        C1728h6 c1728h6 = new C1728h6(this.OooOo00, null, this.OooOo0O, this.OooOo0o);
        c1728h6.oo000o(this.OooOooO);
        c1728h6.OooooOo(this);
        c1728h6.OooooOO(this);
        c1728h6.OoooO0O(this.Oooo00O);
        c1728h6.OoooOOO(this.Oooo000);
        c1728h6.OooooO0(true);
        c1728h6.OoooOoo(2);
        return c1728h6;
    }

    public final int OooOooO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        int size = this.OooOoOO.size();
        for (int i = 0; i < size; i++) {
            if (c0177OooO0o0 == this.OooOoOO.get(i).OooO0O0) {
                return i;
            }
        }
        return -1;
    }

    public final MenuItem OooOooo(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da C0177OooO0o0 c0177OooO0o1) {
        int size = c0177OooO0o0.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0177OooO0o0.getItem(i);
            if (item.hasSubMenu() && c0177OooO0o1 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    public final void Oooo0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        C0175OooO0Oo c0175OooO0Oo;
        View viewOooo000;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.OooOo00);
        C0176OooO0Oo c0176OooO0Oo = new C0176OooO0Oo(c0177OooO0o0, layoutInflaterFrom, this.OooOo, OoooO);
        if (!OooO0OO() && this.Oooo0oO) {
            c0176OooO0Oo.OooO0o0(true);
        } else if (OooO0OO()) {
            c0176OooO0Oo.OooO0o0(AbstractC1660g6.OooOoOO(c0177OooO0o0));
        }
        int iOooOOo = AbstractC1660g6.OooOOo(c0176OooO0Oo, null, this.OooOo00, this.OooOo0);
        C1728h6 c1728h6OooOoo = OooOoo();
        c1728h6OooOoo.OooOOo0(c0176OooO0Oo);
        c1728h6OooOoo.OoooOO0(iOooOOo);
        c1728h6OooOoo.OoooOOO(this.Oooo000);
        if (this.OooOoOO.size() > 0) {
            List<C0175OooO0Oo> list = this.OooOoOO;
            c0175OooO0Oo = list.get(list.size() - 1);
            viewOooo000 = Oooo000(c0175OooO0Oo, c0177OooO0o0);
        } else {
            c0175OooO0Oo = null;
            viewOooo000 = null;
        }
        if (viewOooo000 != null) {
            c1728h6OooOoo.o00oO0o(false);
            c1728h6OooOoo.o00o0O(null);
            int iOooo00o = Oooo00o(iOooOOo);
            boolean z = iOooo00o == 1;
            this.Oooo0 = iOooo00o;
            if (Build.VERSION.SDK_INT >= 26) {
                c1728h6OooOoo.OoooO0O(viewOooo000);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.Oooo00O.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewOooo000.getLocationOnScreen(iArr2);
                if ((this.Oooo000 & 7) == 5) {
                    iArr[0] = iArr[0] + this.Oooo00O.getWidth();
                    iArr2[0] = iArr2[0] + viewOooo000.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.Oooo000 & 5) == 5) {
                if (z) {
                    i3 = i + iOooOOo;
                } else {
                    iOooOOo = viewOooo000.getWidth();
                    i3 = i - iOooOOo;
                }
            } else if (z) {
                iOooOOo = viewOooo000.getWidth();
                i3 = i + iOooOOo;
            } else {
                i3 = i - iOooOOo;
            }
            c1728h6OooOoo.OooO0o(i3);
            c1728h6OooOoo.Oooooo(true);
            c1728h6OooOoo.OooOO0o(i2);
        } else {
            if (this.Oooo0O0) {
                c1728h6OooOoo.OooO0o(this.Oooo0o0);
            }
            if (this.Oooo0OO) {
                c1728h6OooOoo.OooOO0o(this.Oooo0o);
            }
            c1728h6OooOoo.OoooOOo(OooOOo0());
        }
        this.OooOoOO.add(new C0175OooO0Oo(c1728h6OooOoo, c0177OooO0o0, this.Oooo0));
        c1728h6OooOoo.OooO00o();
        ListView listViewOooOO0O = c1728h6OooOoo.OooOO0O();
        listViewOooOO0O.setOnKeyListener(this);
        if (c0175OooO0Oo == null && this.Oooo0oo && c0177OooO0o0.OooOoOO() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(C5554yj.OooOO0.OooOOoo, (ViewGroup) listViewOooOO0O, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c0177OooO0o0.OooOoOO());
            listViewOooOO0O.addHeaderView(frameLayout, null, false);
            c1728h6OooOoo.OooO00o();
        }
    }

    @InterfaceC0711Ka
    public final View Oooo000(@InterfaceC1485da C0175OooO0Oo c0175OooO0Oo, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        C0176OooO0Oo c0176OooO0Oo;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemOooOooo = OooOooo(c0175OooO0Oo.OooO0O0, c0177OooO0o0);
        if (menuItemOooOooo == null) {
            return null;
        }
        ListView listViewOooO00o = c0175OooO0Oo.OooO00o();
        ListAdapter adapter = listViewOooO00o.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c0176OooO0Oo = (C0176OooO0Oo) headerViewListAdapter.getWrappedAdapter();
        } else {
            c0176OooO0Oo = (C0176OooO0Oo) adapter;
            headersCount = 0;
        }
        int count = c0176OooO0Oo.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemOooOooo == c0176OooO0Oo.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewOooO00o.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewOooO00o.getChildCount()) {
            return listViewOooO00o.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    public final int Oooo00O() {
        return this.Oooo00O.getLayoutDirection() == 1 ? 0 : 1;
    }

    public final int Oooo00o(int i) {
        List<C0175OooO0Oo> list = this.OooOoOO;
        ListView listViewOooO00o = list.get(list.size() - 1).OooO00o();
        int[] iArr = new int[2];
        listViewOooO00o.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.Oooo00o.getWindowVisibleDisplayFrame(rect);
        if (this.Oooo0 == 1) {
            return (iArr[0] + listViewOooO00o.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public void dismiss() {
        int size = this.OooOoOO.size();
        if (size > 0) {
            C0175OooO0Oo[] c0175OooO0OoArr = (C0175OooO0Oo[]) this.OooOoOO.toArray(new C0175OooO0Oo[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0175OooO0Oo c0175OooO0Oo = c0175OooO0OoArr[i];
                if (c0175OooO0Oo.OooO00o.OooO0OO()) {
                    c0175OooO0Oo.OooO00o.dismiss();
                }
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0175OooO0Oo c0175OooO0Oo;
        int size = this.OooOoOO.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0175OooO0Oo = null;
                break;
            }
            c0175OooO0Oo = this.OooOoOO.get(i);
            if (!c0175OooO0Oo.OooO00o.OooO0OO()) {
                break;
            } else {
                i++;
            }
        }
        if (c0175OooO0Oo != null) {
            c0175OooO0Oo.OooO0O0.OooO0o(false);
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
