package com.ninja.engine;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0176OooO0Oo;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;

/* JADX INFO: renamed from: com.ninja.engine.g6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1660g6 implements InterfaceC1111Us, androidx.appcompat.view.menu.OooOO0, AdapterView.OnItemClickListener {
    public Rect OooOOoo;

    public static int OooOOo(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        View view = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    public static boolean OooOoOO(C0177OooO0o0 c0177OooO0o0) {
        int size = c0177OooO0o0.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = c0177OooO0o0.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    public static C0176OooO0Oo OooOoo0(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0176OooO0Oo) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0176OooO0Oo) listAdapter;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0oO(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public androidx.appcompat.view.menu.OooOO0O OooOOO0(ViewGroup viewGroup) {
        throw new UnsupportedOperationException("MenuPopups manage their own views");
    }

    public abstract void OooOOOO(C0177OooO0o0 c0177OooO0o0);

    public boolean OooOOOo() {
        return true;
    }

    public Rect OooOOo0() {
        return this.OooOOoo;
    }

    public abstract void OooOOoo(View view);

    public abstract void OooOo(PopupWindow.OnDismissListener onDismissListener);

    public abstract void OooOo0(boolean z);

    public void OooOo00(Rect rect) {
        this.OooOOoo = rect;
    }

    public abstract void OooOo0O(int i);

    public abstract void OooOo0o(int i);

    public abstract void OooOoO(int i);

    public abstract void OooOoO0(boolean z);

    @Override // androidx.appcompat.view.menu.OooOO0
    public int getId() {
        return 0;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        OooOoo0(listAdapter).OooOOoo.OoooO00((MenuItem) listAdapter.getItem(i), this, OooOOOo() ? 0 : 4);
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO(@InterfaceC1485da Context context, @InterfaceC0711Ka C0177OooO0o0 c0177OooO0o0) {
    }
}
