package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.ninja.engine.AbstractC3435oO0oo0o0;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C2060ld;
import com.ninja.engine.C2871o0o000;
import com.ninja.engine.C2875o0o0000o;
import com.ninja.engine.C3430oO0oo0O;
import com.ninja.engine.C5637zz;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3426oO0oo0;
import com.ninja.engine.PH;
import com.ninja.engine.T6;
import com.ninja.engine.WE;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0393OooO0oo extends BaseAdapter {
    public static final int OooOoOO = -1;
    public final T6 OooOOoo;

    @InterfaceC0711Ka
    public final AbstractC3435oO0oo0o0 OooOo;
    public Collection<Long> OooOo0;
    public final InterfaceC3426oO0oo0<?> OooOo00;
    public C2871o0o000 OooOo0O;
    public final OooO00o OooOo0o;
    public static final int OooOoO0 = WE.OooOo().getMaximum(4);
    public static final int OooOoO = (WE.OooOo().getMaximum(5) + WE.OooOo().getMaximum(7)) - 1;

    public C0393OooO0oo(T6 t6, InterfaceC3426oO0oo0<?> interfaceC3426oO0oo0, OooO00o oooO00o, @InterfaceC0711Ka AbstractC3435oO0oo0o0 abstractC3435oO0oo0o0) {
        this.OooOOoo = t6;
        this.OooOo00 = interfaceC3426oO0oo0;
        this.OooOo0o = oooO00o;
        this.OooOo = abstractC3435oO0oo0o0;
        this.OooOo0 = interfaceC3426oO0oo0.OooOo00();
    }

    public boolean OooO(int i) {
        return (i + 1) % this.OooOOoo.OooOo0O == 0;
    }

    public int OooO00o(int i) {
        return OooO0O0() + (i - 1);
    }

    public int OooO0O0() {
        return this.OooOOoo.OooOOo(this.OooOo0o.OooOo());
    }

    public final String OooO0OO(Context context, long j) {
        return C3430oO0oo0O.OooO0o0(context, j, OooOO0o(j), OooOO0O(j), OooO0oO(j));
    }

    @Override // android.widget.Adapter
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < OooO0O0() || i > OooOOO0()) {
            return null;
        }
        return Long.valueOf(this.OooOOoo.OooOo(OooOOO(i)));
    }

    public final void OooO0o(Context context) {
        if (this.OooOo0O == null) {
            this.OooOo0O = new C2871o0o000(context);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i, @InterfaceC0711Ka View view, @InterfaceC1485da ViewGroup viewGroup) {
        int i2;
        OooO0o(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C1293ak.OooOO0O.o0ooOO0, viewGroup, false);
        }
        int iOooO0O0 = i - OooO0O0();
        if (iOooO0O0 >= 0) {
            T6 t6 = this.OooOOoo;
            if (iOooO0O0 >= t6.OooOo0o) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i2 = -1;
            } else {
                i2 = iOooO0O0 + 1;
                textView.setTag(t6);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, C5637zz.OooOoOO, Integer.valueOf(i2)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i2 = -1;
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        OooOOOO(textView, item.longValue(), i2);
        return textView;
    }

    @PH
    public boolean OooO0oO(long j) {
        Iterator<C2060ld<Long, Long>> it = this.OooOo00.OooO0o0().iterator();
        while (it.hasNext()) {
            Long l = it.next().OooO0O0;
            if (l != null && l.longValue() == j) {
                return true;
            }
        }
        return false;
    }

    public boolean OooO0oo(int i) {
        return i % this.OooOOoo.OooOo0O == 0;
    }

    public final boolean OooOO0(long j) {
        Iterator<Long> it = this.OooOo00.OooOo00().iterator();
        while (it.hasNext()) {
            if (WE.OooO00o(j) == WE.OooO00o(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    @PH
    public boolean OooOO0O(long j) {
        Iterator<C2060ld<Long, Long>> it = this.OooOo00.OooO0o0().iterator();
        while (it.hasNext()) {
            Long l = it.next().OooO00o;
            if (l != null && l.longValue() == j) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooOO0o(long j) {
        return WE.OooOo0O().getTimeInMillis() == j;
    }

    public int OooOOO(int i) {
        return (i - OooO0O0()) + 1;
    }

    public int OooOOO0() {
        return (OooO0O0() + this.OooOOoo.OooOo0o) - 1;
    }

    public final void OooOOOO(@InterfaceC0711Ka TextView textView, long j, int i) {
        C2875o0o0000o c2875o0o0000o;
        boolean z;
        C2875o0o0000o c2875o0o0000o2;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strOooO0OO = OooO0OO(context, j);
        textView.setContentDescription(strOooO0OO);
        boolean zOooOOo0 = this.OooOo0o.OooOO0o().OooOOo0(j);
        if (zOooOOo0) {
            textView.setEnabled(true);
            boolean zOooOO0 = OooOO0(j);
            textView.setSelected(zOooOO0);
            if (zOooOO0) {
                c2875o0o0000o2 = this.OooOo0O.OooO0O0;
            } else {
                c2875o0o0000o2 = OooOO0o(j) ? this.OooOo0O.OooO0OO : this.OooOo0O.OooO00o;
            }
            c2875o0o0000o = c2875o0o0000o2;
            z = zOooOO0;
        } else {
            textView.setEnabled(false);
            c2875o0o0000o = this.OooOo0O.OooO0oO;
            z = false;
        }
        AbstractC3435oO0oo0o0 abstractC3435oO0oo0o0 = this.OooOo;
        if (abstractC3435oO0oo0o0 == null || i == -1) {
            c2875o0o0000o.OooO0o(textView);
            return;
        }
        T6 t6 = this.OooOOoo;
        int i2 = t6.OooOo0;
        int i3 = t6.OooOo00;
        ColorStateList colorStateListOooO00o = abstractC3435oO0oo0o0.OooO00o(context, i2, i3, i, zOooOOo0, z);
        boolean z2 = z;
        c2875o0o0000o.OooO0oO(textView, colorStateListOooO00o, this.OooOo.OooOO0o(context, i2, i3, i, zOooOOo0, z2));
        Drawable drawableOooO0oO = this.OooOo.OooO0oO(context, i2, i3, i, zOooOOo0, z2);
        Drawable drawableOooO = this.OooOo.OooO(context, i2, i3, i, zOooOOo0, z2);
        Drawable drawableOooO0oo = this.OooOo.OooO0oo(context, i2, i3, i, zOooOOo0, z2);
        boolean z3 = z;
        textView.setCompoundDrawables(drawableOooO0oO, drawableOooO, drawableOooO0oo, this.OooOo.OooO0O0(context, i2, i3, i, zOooOOo0, z3));
        textView.setContentDescription(this.OooOo.OooOO0O(context, i2, i3, i, zOooOOo0, z3, strOooO0OO));
    }

    public final void OooOOOo(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (T6.OooOO0o(j).equals(this.OooOOoo)) {
            int iOooOoO0 = this.OooOOoo.OooOoO0(j);
            OooOOOO((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().OooO00o(iOooOoO0) - materialCalendarGridView.getFirstVisiblePosition()), j, iOooOoO0);
        }
    }

    public boolean OooOOo(int i) {
        return i >= OooO0O0() && i <= OooOOO0();
    }

    public void OooOOo0(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.OooOo0.iterator();
        while (it.hasNext()) {
            OooOOOo(materialCalendarGridView, it.next().longValue());
        }
        InterfaceC3426oO0oo0<?> interfaceC3426oO0oo0 = this.OooOo00;
        if (interfaceC3426oO0oo0 != null) {
            Iterator<Long> it2 = interfaceC3426oO0oo0.OooOo00().iterator();
            while (it2.hasNext()) {
                OooOOOo(materialCalendarGridView, it2.next().longValue());
            }
            this.OooOo0 = this.OooOo00.OooOo00();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return OooOoO;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.OooOOoo.OooOo0O;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
