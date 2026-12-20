package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2060ld;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2871o0o000;
import com.ninja.engine.C5013qH;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3426oO0oo0;
import com.ninja.engine.WE;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {
    public final Calendar OooOOoo;
    public final boolean OooOo00;

    public class OooO00o extends C0918OoooOOo {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o0000oo0(null);
        }
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    public static int OooO0Oo(@InterfaceC1485da View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    public static boolean OooO0o0(@InterfaceC0711Ka Long l, @InterfaceC0711Ka Long l2, @InterfaceC0711Ka Long l3, @InterfaceC0711Ka Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    public final void OooO00o(int i, Rect rect) {
        int iOooO0O0;
        if (i == 33) {
            iOooO0O0 = getAdapter().OooOOO0();
        } else {
            if (i != 130) {
                super.onFocusChanged(true, i, rect);
                return;
            }
            iOooO0O0 = getAdapter().OooO0O0();
        }
        setSelection(iOooO0O0);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C0393OooO0oo getAdapter() {
        return (C0393OooO0oo) super.getAdapter();
    }

    public final View OooO0OO(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@InterfaceC1485da Canvas canvas) {
        int iOooO00o;
        int iOooO0Oo;
        int iOooO00o2;
        int iOooO0Oo2;
        int i;
        int width;
        int right;
        int right2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C0393OooO0oo adapter = getAdapter();
        InterfaceC3426oO0oo0<?> interfaceC3426oO0oo0 = adapter.OooOo00;
        C2871o0o000 c2871o0o000 = adapter.OooOo0O;
        int iMax = Math.max(adapter.OooO0O0(), getFirstVisiblePosition());
        int iMin = Math.min(adapter.OooOOO0(), getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        Iterator<C2060ld<Long, Long>> it = interfaceC3426oO0oo0.OooO0o0().iterator();
        while (it.hasNext()) {
            C2060ld<Long, Long> next = it.next();
            Long l = next.OooO00o;
            if (l == null) {
                materialCalendarGridView = this;
            } else if (next.OooO0O0 != null) {
                Long l2 = l;
                long jLongValue = l2.longValue();
                Long l3 = next.OooO0O0;
                long jLongValue2 = l3.longValue();
                if (!OooO0o0(item, item2, l2, l3)) {
                    boolean zOooOOoo = C5013qH.OooOOoo(this);
                    if (jLongValue < item.longValue()) {
                        if (adapter.OooO0oo(iMax)) {
                            right2 = 0;
                        } else {
                            View viewOooO0OO = materialCalendarGridView.OooO0OO(iMax - 1);
                            right2 = !zOooOOoo ? viewOooO0OO.getRight() : viewOooO0OO.getLeft();
                        }
                        iOooO0Oo = right2;
                        iOooO00o = iMax;
                    } else {
                        materialCalendarGridView.OooOOoo.setTimeInMillis(jLongValue);
                        iOooO00o = adapter.OooO00o(materialCalendarGridView.OooOOoo.get(5));
                        iOooO0Oo = OooO0Oo(materialCalendarGridView.OooO0OO(iOooO00o));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        if (adapter.OooO(iMin)) {
                            right = getWidth();
                        } else {
                            View viewOooO0OO2 = materialCalendarGridView.OooO0OO(iMin);
                            right = !zOooOOoo ? viewOooO0OO2.getRight() : viewOooO0OO2.getLeft();
                        }
                        iOooO0Oo2 = right;
                        iOooO00o2 = iMin;
                    } else {
                        materialCalendarGridView.OooOOoo.setTimeInMillis(jLongValue2);
                        iOooO00o2 = adapter.OooO00o(materialCalendarGridView.OooOOoo.get(5));
                        iOooO0Oo2 = OooO0Oo(materialCalendarGridView.OooO0OO(iOooO00o2));
                    }
                    int itemId = (int) adapter.getItemId(iOooO00o);
                    int i2 = iMax;
                    int i3 = iMin;
                    int itemId2 = (int) adapter.getItemId(iOooO00o2);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        C0393OooO0oo c0393OooO0oo = adapter;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View viewOooO0OO3 = materialCalendarGridView.OooO0OO(numColumns);
                        int top = viewOooO0OO3.getTop() + c2871o0o000.OooO00o.OooO0o0();
                        Iterator<C2060ld<Long, Long>> it2 = it;
                        int bottom = viewOooO0OO3.getBottom() - c2871o0o000.OooO00o.OooO0O0();
                        if (zOooOOoo) {
                            int i4 = iOooO00o2 > numColumns2 ? 0 : iOooO0Oo2;
                            int width2 = numColumns > iOooO00o ? getWidth() : iOooO0Oo;
                            i = i4;
                            width = width2;
                        } else {
                            i = numColumns > iOooO00o ? 0 : iOooO0Oo;
                            width = iOooO00o2 > numColumns2 ? getWidth() : iOooO0Oo2;
                        }
                        canvas.drawRect(i, top, width, bottom, c2871o0o000.OooO0oo);
                        itemId++;
                        materialCalendarGridView = this;
                        itemId2 = itemId2;
                        adapter = c0393OooO0oo;
                        it = it2;
                    }
                    materialCalendarGridView = this;
                    iMax = i2;
                    iMin = i3;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            OooO00o(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().OooO0O0()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter().OooO0O0());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.OooOo00) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(C1864jG.OooOo, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter().OooO0O0()) {
            i = getAdapter().OooO0O0();
        }
        super.setSelection(i);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C0393OooO0oo)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C0393OooO0oo.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = WE.OooOo();
        if (C0390OooO0oO.o00OO(getContext())) {
            setNextFocusLeftId(C1293ak.C1297OooO0oo.oo0o0Oo);
            setNextFocusRightId(C1293ak.C1297OooO0oo.o0000Ooo);
        }
        this.OooOo00 = C0390OooO0oO.o00OOO0(getContext());
        C1864jG.o000OOO(this, new OooO00o());
    }
}
