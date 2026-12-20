package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.AbstractC3435oO0oo0o0;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3426oO0oo0;
import com.ninja.engine.T6;

/* JADX INFO: loaded from: classes.dex */
public class OooO extends RecyclerView.AbstractC0314OooO0oo<OooO0O0> {

    @InterfaceC1485da
    public final com.google.android.material.datepicker.OooO00o OooO0Oo;

    @InterfaceC0711Ka
    public final AbstractC3435oO0oo0o0 OooO0o;
    public final InterfaceC3426oO0oo0<?> OooO0o0;
    public final OooO0o.OooOOO0 OooO0oO;
    public final int OooO0oo;

    public class OooO00o implements AdapterView.OnItemClickListener {
        public final /* synthetic */ MaterialCalendarGridView OooOOoo;

        public OooO00o(MaterialCalendarGridView materialCalendarGridView) {
            this.OooOOoo = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.OooOOoo.getAdapter().OooOOo(i)) {
                OooO.this.OooO0oO.OooO00o(this.OooOOoo.getAdapter().getItem(i).longValue());
            }
        }
    }

    public static class OooO0O0 extends RecyclerView.AbstractC0333Oooo00o {
        public final TextView Oooo0;
        public final MaterialCalendarGridView Oooo0O0;

        public OooO0O0(@InterfaceC1485da LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C1293ak.C1297OooO0oo.o00O0oOO);
            this.Oooo0 = textView;
            C1864jG.o000OOo0(textView, true);
            this.Oooo0O0 = (MaterialCalendarGridView) linearLayout.findViewById(C1293ak.C1297OooO0oo.o00O0o0);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public OooO(@InterfaceC1485da Context context, InterfaceC3426oO0oo0<?> interfaceC3426oO0oo0, @InterfaceC1485da com.google.android.material.datepicker.OooO00o oooO00o, @InterfaceC0711Ka AbstractC3435oO0oo0o0 abstractC3435oO0oo0o0, OooO0o.OooOOO0 oooOOO0) {
        T6 t6OooOoo0 = oooO00o.OooOoo0();
        T6 t6OooOOO0 = oooO00o.OooOOO0();
        T6 t6OooOoO = oooO00o.OooOoO();
        if (t6OooOoo0.compareTo(t6OooOoO) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (t6OooOoO.compareTo(t6OooOOO0) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.OooO0oo = (C0393OooO0oo.OooOoO0 * OooO0o.o00O0OOo(context)) + (C0390OooO0oO.o00OO(context) ? OooO0o.o00O0OOo(context) : 0);
        this.OooO0Oo = oooO00o;
        this.OooO0o0 = interfaceC3426oO0oo0;
        this.OooO0o = abstractC3435oO0oo0o0;
        this.OooO0oO = oooOOO0;
        Oooo00O(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0oO() {
        return this.OooO0Oo.OooOoO0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public long OooO0oo(int i) {
        return this.OooO0Oo.OooOoo0().OooOoo0(i).OooOoOO();
    }

    @InterfaceC1485da
    public T6 Oooo0OO(int i) {
        return this.OooO0Oo.OooOoo0().OooOoo0(i);
    }

    public int Oooo0o(@InterfaceC1485da T6 t6) {
        return this.OooO0Oo.OooOoo0().OooOoo(t6);
    }

    @InterfaceC1485da
    public CharSequence Oooo0o0(int i) {
        return Oooo0OO(i).OooOoO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: Oooo0oO, reason: merged with bridge method [inline-methods] */
    public void OooOo(@InterfaceC1485da OooO0O0 oooO0O0, int i) {
        T6 t6OooOoo0 = this.OooO0Oo.OooOoo0().OooOoo0(i);
        oooO0O0.Oooo0.setText(t6OooOoo0.OooOoO());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) oooO0O0.Oooo0O0.findViewById(C1293ak.C1297OooO0oo.o00O0o0);
        if (materialCalendarGridView.getAdapter() == null || !t6OooOoo0.equals(materialCalendarGridView.getAdapter().OooOOoo)) {
            C0393OooO0oo c0393OooO0oo = new C0393OooO0oo(t6OooOoo0, this.OooO0o0, this.OooO0Oo, this.OooO0o);
            materialCalendarGridView.setNumColumns(t6OooOoo0.OooOo0O);
            materialCalendarGridView.setAdapter((ListAdapter) c0393OooO0oo);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().OooOOo0(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new OooO00o(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
    public OooO0O0 OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C1293ak.OooOO0O.o0OO00O, viewGroup, false);
        if (!C0390OooO0oO.o00OO(viewGroup.getContext())) {
            return new OooO0O0(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C0320OooOOo0(-1, this.OooO0oo));
        return new OooO0O0(linearLayout, true);
    }
}
