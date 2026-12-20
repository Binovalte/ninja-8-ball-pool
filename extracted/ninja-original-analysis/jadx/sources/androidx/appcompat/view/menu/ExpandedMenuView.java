package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.Sz;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class ExpandedMenuView extends ListView implements C0177OooO0o0.OooO0O0, OooOO0O, AdapterView.OnItemClickListener {
    public static final int[] OooOo0 = {R.attr.background, R.attr.divider};
    public C0177OooO0o0 OooOOoo;
    public int OooOo00;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO0O0
    public boolean OooO00o(C0179OooO0oo c0179OooO0oo) {
        return this.OooOOoo.Oooo(c0179OooO0oo, 0);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O
    public void OooO0o0(C0177OooO0o0 c0177OooO0o0) {
        this.OooOOoo = c0177OooO0o0;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O
    public int getWindowAnimations() {
        return this.OooOo00;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        OooO00o((C0179OooO0oo) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, OooOo0, i, 0);
        if (szOooo00O.OooOoo(0)) {
            setBackgroundDrawable(szOooo00O.OooO0oo(0));
        }
        if (szOooo00O.OooOoo(1)) {
            setDivider(szOooo00O.OooO0oo(1));
        }
        szOooo00O.Oooo0();
    }
}
