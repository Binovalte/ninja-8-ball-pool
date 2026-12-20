package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C2871o0o000;
import com.ninja.engine.C2875o0o0000o;
import com.ninja.engine.C3430oO0oo0O;
import com.ninja.engine.C5637zz;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.T6;
import com.ninja.engine.WE;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class OooOO0 extends RecyclerView.AbstractC0314OooO0oo<OooO0O0> {
    public final OooO0o<?> OooO0Oo;

    public class OooO00o implements View.OnClickListener {
        public final /* synthetic */ int OooOOoo;

        public OooO00o(int i) {
            this.OooOOoo = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OooOO0.this.OooO0Oo.o00O0o00(OooOO0.this.OooO0Oo.oo0o0O0().OooOO0O(T6.OooOO0O(this.OooOOoo, OooOO0.this.OooO0Oo.o00O0OOO().OooOo00)));
            OooOO0.this.OooO0Oo.o00oOOo(OooO0o.EnumC0388OooOO0o.DAY);
        }
    }

    public static class OooO0O0 extends RecyclerView.AbstractC0333Oooo00o {
        public final TextView Oooo0;

        public OooO0O0(TextView textView) {
            super(textView);
            this.Oooo0 = textView;
        }
    }

    public OooOO0(OooO0o<?> oooO0o) {
        this.OooO0Oo = oooO0o;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0oO() {
        return this.OooO0Oo.oo0o0O0().OooOooO();
    }

    @InterfaceC1485da
    public final View.OnClickListener Oooo0OO(int i) {
        return new OooO00o(i);
    }

    public int Oooo0o(int i) {
        return this.OooO0Oo.oo0o0O0().OooOoo0().OooOo0 + i;
    }

    public int Oooo0o0(int i) {
        return i - this.OooO0Oo.oo0o0O0().OooOoo0().OooOo0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: Oooo0oO, reason: merged with bridge method [inline-methods] */
    public void OooOo(@InterfaceC1485da OooO0O0 oooO0O0, int i) {
        int iOooo0o = Oooo0o(i);
        oooO0O0.Oooo0.setText(String.format(Locale.getDefault(), C5637zz.OooOoOO, Integer.valueOf(iOooo0o)));
        TextView textView = oooO0O0.Oooo0;
        textView.setContentDescription(C3430oO0oo0O.OooOO0O(textView.getContext(), iOooo0o));
        C2871o0o000 c2871o0o000O00O0OO = this.OooO0Oo.o00O0OO();
        Calendar calendarOooOo0O = WE.OooOo0O();
        C2875o0o0000o c2875o0o0000o = calendarOooOo0O.get(1) == iOooo0o ? c2871o0o000O00O0OO.OooO0o : c2871o0o000O00O0OO.OooO0Oo;
        Iterator<Long> it = this.OooO0Oo.o00O00Oo().OooOo00().iterator();
        while (it.hasNext()) {
            calendarOooOo0O.setTimeInMillis(it.next().longValue());
            if (calendarOooOo0O.get(1) == iOooo0o) {
                c2875o0o0000o = c2871o0o000O00O0OO.OooO0o0;
            }
        }
        c2875o0o0000o.OooO0o(oooO0O0.Oooo0);
        oooO0O0.Oooo0.setOnClickListener(Oooo0OO(iOooo0o));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
    public OooO0O0 OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        return new OooO0O0((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C1293ak.OooOO0O.o000000, viewGroup, false));
    }
}
