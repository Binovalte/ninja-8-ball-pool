package com.ninja.engine;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C5000q5<S> extends AbstractC1289ag<S> {
    public static final String o00000O = "DATE_SELECTOR_KEY";
    public static final String o00000O0 = "THEME_RES_ID_KEY";
    public static final String o00000OO = "CALENDAR_CONSTRAINTS_KEY";

    @InterfaceC0711Ka
    public com.google.android.material.datepicker.OooO00o o00000;

    @InterfaceC5439ww
    public int o000000O;

    @InterfaceC0711Ka
    public InterfaceC3426oO0oo0<S> o000000o;

    /* JADX INFO: renamed from: com.ninja.engine.q5$OooO00o */
    public class OooO00o extends AbstractC1225Zb<S> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.AbstractC1225Zb
        public void OooO00o() {
            Iterator<AbstractC1225Zb<S>> it = C5000q5.this.o000000.iterator();
            while (it.hasNext()) {
                it.next().OooO00o();
            }
        }

        @Override // com.ninja.engine.AbstractC1225Zb
        public void OooO0O0(S s) {
            Iterator<AbstractC1225Zb<S>> it = C5000q5.this.o000000.iterator();
            while (it.hasNext()) {
                it.next().OooO0O0(s);
            }
        }
    }

    @InterfaceC1485da
    public static <T> C5000q5<T> o00O00o(InterfaceC3426oO0oo0<T> interfaceC3426oO0oo0, @InterfaceC5439ww int i, @InterfaceC1485da com.google.android.material.datepicker.OooO00o oooO00o) {
        C5000q5<T> c5000q5 = new C5000q5<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("DATE_SELECTOR_KEY", interfaceC3426oO0oo0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", oooO00o);
        c5000q5.o000o0O(bundle);
        return c5000q5;
    }

    @Override // androidx.fragment.app.Fragment
    public void o00000O0(@InterfaceC0711Ka Bundle bundle) {
        super.o00000O0(bundle);
        if (bundle == null) {
            bundle = OooOOo0();
        }
        this.o000000O = bundle.getInt("THEME_RES_ID_KEY");
        this.o000000o = (InterfaceC3426oO0oo0) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.o00000 = (com.google.android.material.datepicker.OooO00o) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC1485da
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        return this.o000000o.OooO0OO(layoutInflater.cloneInContext(new ContextThemeWrapper(OooOOoo(), this.o000000O)), viewGroup, bundle, this.o00000, new OooO00o());
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000OoO(@InterfaceC1485da Bundle bundle) {
        super.o0000OoO(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.o000000O);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.o000000o);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.o00000);
    }

    @Override // com.ninja.engine.AbstractC1289ag
    @InterfaceC1485da
    public InterfaceC3426oO0oo0<S> o00O00Oo() {
        InterfaceC3426oO0oo0<S> interfaceC3426oO0oo0 = this.o000000o;
        if (interfaceC3426oO0oo0 != null) {
            return interfaceC3426oO0oo0;
        }
        throw new IllegalStateException("dateSelector should not be null. Use MaterialTextInputPicker#newInstance() to create this fragment with a DateSelector, and call this method after the fragment has been created.");
    }
}
