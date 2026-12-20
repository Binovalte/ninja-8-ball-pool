package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.ninja.engine.Bz;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C3075o0ooO0o;
import com.ninja.engine.C3284oO0O0oO;
import com.ninja.engine.C3545oOO0ooOO;
import com.ninja.engine.C3854oOoOOo0o;
import com.ninja.engine.C5637zz;

/* JADX INFO: loaded from: classes.dex */
public class OooO0OO implements ClockHandView.OooO0OO, TimePickerView.OooO0o, TimePickerView.InterfaceC0436OooO0o0, ClockHandView.OooO0O0, Bz {
    public static final int OooOoOO = 30;
    public static final int OooOoo0 = 6;
    public final TimePickerView OooOOoo;
    public float OooOo0;
    public final C5637zz OooOo00;
    public float OooOo0O;
    public boolean OooOo0o = false;
    public static final String[] OooOo = {"12", C3545oOO0ooOO.Oooo0OO, C3854oOoOOo0o.o00o0oO, C3854oOoOOo0o.o00o0oOO, "4", "5", "6", "7", "8", "9", "10", "11"};
    public static final String[] OooOoO0 = {ChipTextInputComboView.OooO0O0.OooOo00, C3545oOO0ooOO.Oooo0OO, C3854oOoOOo0o.o00o0oO, C3854oOoOOo0o.o00o0oOO, "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
    public static final String[] OooOoO = {ChipTextInputComboView.OooO0O0.OooOo00, "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    public class OooO00o extends C3075o0ooO0o {
        public OooO00o(Context context, int i) {
            super(context, i);
        }

        @Override // com.ninja.engine.C3075o0ooO0o, com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o000O000(view.getResources().getString(OooO0OO.this.OooOo00.OooO0oO(), String.valueOf(OooO0OO.this.OooOo00.OooO0oo())));
        }
    }

    public class OooO0O0 extends C3075o0ooO0o {
        public OooO0O0(Context context, int i) {
            super(context, i);
        }

        @Override // com.ninja.engine.C3075o0ooO0o, com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o000O000(view.getResources().getString(C1293ak.OooOOO0.o0OOO0o, String.valueOf(OooO0OO.this.OooOo00.OooOo0o)));
        }
    }

    public OooO0OO(TimePickerView timePickerView, C5637zz c5637zz) {
        this.OooOOoo = timePickerView;
        this.OooOo00 = c5637zz;
        initialize();
    }

    public final String[] OooO() {
        return this.OooOo00.OooOo0 == 1 ? OooOoO0 : OooOo;
    }

    @Override // com.ninja.engine.Bz
    public void OooO00o() {
        this.OooOOoo.setVisibility(0);
    }

    @Override // com.ninja.engine.Bz
    public void OooO0O0() {
        this.OooOo0O = OooOO0();
        C5637zz c5637zz = this.OooOo00;
        this.OooOo0 = c5637zz.OooOo0o * 6;
        OooOO0o(c5637zz.OooOo, false);
        OooOOO();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OooO0O0
    public void OooO0OO(float f, boolean z) {
        this.OooOo0o = true;
        C5637zz c5637zz = this.OooOo00;
        int i = c5637zz.OooOo0o;
        int i2 = c5637zz.OooOo0O;
        if (c5637zz.OooOo == 10) {
            this.OooOOoo.OoooOO0(this.OooOo0O, false);
            AccessibilityManager accessibilityManager = (AccessibilityManager) C3284oO0O0oO.OooOOoo(this.OooOOoo.getContext(), AccessibilityManager.class);
            if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                OooOO0o(12, true);
            }
        } else {
            int iRound = Math.round(f);
            if (!z) {
                this.OooOo00.OooOo(((iRound + 15) / 30) * 5);
                this.OooOo0 = this.OooOo00.OooOo0o * 6;
            }
            this.OooOOoo.OoooOO0(this.OooOo0, z);
        }
        this.OooOo0o = false;
        OooOOO();
        OooOO0O(i2, i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OooO0OO
    public void OooO0Oo(float f, boolean z) {
        if (this.OooOo0o) {
            return;
        }
        C5637zz c5637zz = this.OooOo00;
        int i = c5637zz.OooOo0O;
        int i2 = c5637zz.OooOo0o;
        int iRound = Math.round(f);
        C5637zz c5637zz2 = this.OooOo00;
        if (c5637zz2.OooOo == 12) {
            c5637zz2.OooOo((iRound + 3) / 6);
            this.OooOo0 = (float) Math.floor(this.OooOo00.OooOo0o * 6);
        } else {
            int i3 = (iRound + 15) / 30;
            if (c5637zz2.OooOo0 == 1) {
                i3 %= 12;
                if (this.OooOOoo.OoooO00() == 2) {
                    i3 += 12;
                }
            }
            this.OooOo00.OooOOO0(i3);
            this.OooOo0O = OooOO0();
        }
        if (z) {
            return;
        }
        OooOOO();
        OooOO0O(i, i2);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OooO0o
    public void OooO0o(int i) {
        OooOO0o(i, true);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.InterfaceC0436OooO0o0
    public void OooO0o0(int i) {
        this.OooOo00.OooOoO0(i);
    }

    @Override // com.ninja.engine.Bz
    public void OooO0oO() {
        this.OooOOoo.setVisibility(8);
    }

    public final int OooOO0() {
        return (this.OooOo00.OooO0oo() * 30) % 360;
    }

    public final void OooOO0O(int i, int i2) {
        C5637zz c5637zz = this.OooOo00;
        if (c5637zz.OooOo0o == i2 && c5637zz.OooOo0O == i) {
            return;
        }
        this.OooOOoo.performHapticFeedback(4);
    }

    public void OooOO0o(int i, boolean z) {
        boolean z2 = i == 12;
        this.OooOOoo.OoooO0O(z2);
        this.OooOo00.OooOo = i;
        this.OooOOoo.OooO0OO(z2 ? OooOoO : OooO(), z2 ? C1293ak.OooOOO0.o0OOO0o : this.OooOo00.OooO0oO());
        OooOOO0();
        this.OooOOoo.OoooOO0(z2 ? this.OooOo0 : this.OooOo0O, z);
        this.OooOOoo.OooO00o(i);
        this.OooOOoo.OoooOOO(new OooO00o(this.OooOOoo.getContext(), C1293ak.OooOOO0.o0ooOO0));
        this.OooOOoo.o000oOoO(new OooO0O0(this.OooOOoo.getContext(), C1293ak.OooOOO0.o0ooOoO));
    }

    public final void OooOOO() {
        TimePickerView timePickerView = this.OooOOoo;
        C5637zz c5637zz = this.OooOo00;
        timePickerView.OooO0O0(c5637zz.OooOoO0, c5637zz.OooO0oo(), this.OooOo00.OooOo0o);
    }

    public final void OooOOO0() {
        C5637zz c5637zz = this.OooOo00;
        int i = 1;
        if (c5637zz.OooOo == 10 && c5637zz.OooOo0 == 1 && c5637zz.OooOo0O >= 12) {
            i = 2;
        }
        this.OooOOoo.OoooO(i);
    }

    public final void OooOOOO() {
        OooOOOo(OooOo, C5637zz.OooOoOO);
        OooOOOo(OooOoO, C5637zz.OooOoO);
    }

    public final void OooOOOo(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = C5637zz.OooO0O0(this.OooOOoo.getResources(), strArr[i], str);
        }
    }

    @Override // com.ninja.engine.Bz
    public void initialize() {
        if (this.OooOo00.OooOo0 == 0) {
            this.OooOOoo.OooooO0();
        }
        this.OooOOoo.Oooo(this);
        this.OooOOoo.OoooOoo(this);
        this.OooOOoo.OoooOoO(this);
        this.OooOOoo.OoooOOo(this);
        OooOOOO();
        OooO0O0();
    }
}
