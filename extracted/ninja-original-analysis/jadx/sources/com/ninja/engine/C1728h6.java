package com.ninja.engine;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0176OooO0Oo;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.h6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C1728h6 extends O0OO0OO implements InterfaceC1456d6 {
    public static final String o00O0O = "MenuPopupWindow";
    public static Method o00Oo0;
    public InterfaceC1456d6 ooOO;

    /* JADX INFO: renamed from: com.ninja.engine.h6$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.h6$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(PopupWindow popupWindow, boolean z) {
            popupWindow.setTouchModal(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.h6$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static class OooO0OO extends C3647oOOOooOO {
        public final int Oooo0;
        public final int Oooo00o;
        public InterfaceC1456d6 Oooo0O0;
        public MenuItem Oooo0OO;

        public OooO0OO(Context context, boolean z) {
            super(context, z);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.Oooo00o = 21;
                this.Oooo0 = 22;
            } else {
                this.Oooo00o = 22;
                this.Oooo0 = 21;
            }
        }

        @Override // com.ninja.engine.C3647oOOOooOO
        public /* bridge */ /* synthetic */ int OooO0Oo(int i, boolean z) {
            return super.OooO0Oo(i, z);
        }

        @Override // com.ninja.engine.C3647oOOOooOO
        public /* bridge */ /* synthetic */ boolean OooO0o(MotionEvent motionEvent, int i) {
            return super.OooO0o(motionEvent, i);
        }

        @Override // com.ninja.engine.C3647oOOOooOO
        public /* bridge */ /* synthetic */ int OooO0o0(int i, int i2, int i3, int i4, int i5) {
            return super.OooO0o0(i, i2, i3, i4, i5);
        }

        public void OooOOOo() {
            setSelection(-1);
        }

        @Override // com.ninja.engine.C3647oOOOooOO, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // com.ninja.engine.C3647oOOOooOO, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // com.ninja.engine.C3647oOOOooOO, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // com.ninja.engine.C3647oOOOooOO, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // com.ninja.engine.C3647oOOOooOO, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C0176OooO0Oo c0176OooO0Oo;
            int headersCount;
            int iPointToPosition;
            int i;
            if (this.Oooo0O0 != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c0176OooO0Oo = (C0176OooO0Oo) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c0176OooO0Oo = (C0176OooO0Oo) adapter;
                    headersCount = 0;
                }
                C0179OooO0oo item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= c0176OooO0Oo.getCount()) ? null : c0176OooO0Oo.getItem(i);
                MenuItem menuItem = this.Oooo0OO;
                if (menuItem != item) {
                    C0177OooO0o0 c0177OooO0o0OooO0O0 = c0176OooO0Oo.OooO0O0();
                    if (menuItem != null) {
                        this.Oooo0O0.OooO0oo(c0177OooO0o0OooO0O0, menuItem);
                    }
                    this.Oooo0OO = item;
                    if (item != null) {
                        this.Oooo0O0.OooO0o0(c0177OooO0o0OooO0O0, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.Oooo00o) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i != this.Oooo0) {
                return super.onKeyDown(i, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C0176OooO0Oo) adapter).OooO0O0().OooO0o(false);
            return true;
        }

        @Override // com.ninja.engine.C3647oOOOooOO, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC1456d6 interfaceC1456d6) {
            this.Oooo0O0 = interfaceC1456d6;
        }

        @Override // com.ninja.engine.C3647oOOOooOO, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                o00Oo0 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    public C1728h6(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // com.ninja.engine.InterfaceC1456d6
    public void OooO0o0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
        InterfaceC1456d6 interfaceC1456d6 = this.ooOO;
        if (interfaceC1456d6 != null) {
            interfaceC1456d6.OooO0o0(c0177OooO0o0, menuItem);
        }
    }

    @Override // com.ninja.engine.InterfaceC1456d6
    public void OooO0oo(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
        InterfaceC1456d6 interfaceC1456d6 = this.ooOO;
        if (interfaceC1456d6 != null) {
            interfaceC1456d6.OooO0oo(c0177OooO0o0, menuItem);
        }
    }

    @Override // com.ninja.engine.O0OO0OO
    @InterfaceC1485da
    public C3647oOOOooOO OooOo0(Context context, boolean z) {
        OooO0OO oooO0OO = new OooO0OO(context, z);
        oooO0OO.setHoverListener(this);
        return oooO0OO;
    }

    public void o00o0O(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO00o(this.OoooOOo, (Transition) obj);
        }
    }

    public void o00oO0o(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            OooO0O0.OooO00o(this.OoooOOo, z);
            return;
        }
        Method method = o00Oo0;
        if (method != null) {
            try {
                method.invoke(this.OoooOOo, Boolean.valueOf(z));
            } catch (Exception unused) {
            }
        }
    }

    public void o00ooo(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            OooO00o.OooO0O0(this.OoooOOo, (Transition) obj);
        }
    }

    public void oo000o(InterfaceC1456d6 interfaceC1456d6) {
        this.ooOO = interfaceC1456d6;
    }
}
