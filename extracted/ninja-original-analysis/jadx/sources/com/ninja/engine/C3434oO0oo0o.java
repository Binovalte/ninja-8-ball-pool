package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.oO0oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3434oO0oo0o extends BaseAdapter {
    public static final int OooOo0O = 4;
    public static final int OooOo0o;

    @InterfaceC1485da
    public final Calendar OooOOoo;
    public final int OooOo0;
    public final int OooOo00;

    static {
        OooOo0o = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C3434oO0oo0o() {
        Calendar calendarOooOo = WE.OooOo();
        this.OooOOoo = calendarOooOo;
        this.OooOo00 = calendarOooOo.getMaximum(7);
        this.OooOo0 = calendarOooOo.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i) {
        if (i >= this.OooOo00) {
            return null;
        }
        return Integer.valueOf(OooO0O0(i));
    }

    public final int OooO0O0(int i) {
        int i2 = i + this.OooOo0;
        int i3 = this.OooOo00;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.OooOo00;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @InterfaceC0711Ka
    @SuppressLint({"WrongConstant"})
    public View getView(int i, @InterfaceC0711Ka View view, @InterfaceC1485da ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C1293ak.OooOO0O.o0ooOOo, viewGroup, false);
        }
        this.OooOOoo.set(7, OooO0O0(i));
        textView.setText(this.OooOOoo.getDisplayName(7, OooOo0o, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C1293ak.OooOOO0.o0000ooO), this.OooOOoo.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C3434oO0oo0o(int i) {
        Calendar calendarOooOo = WE.OooOo();
        this.OooOOoo = calendarOooOo;
        this.OooOo00 = calendarOooOo.getMaximum(7);
        this.OooOo0 = i;
    }
}
