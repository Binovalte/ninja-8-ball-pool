package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import com.ninja.engine.Bz;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2086m1;
import com.ninja.engine.C5637zz;
import com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC2888o0o00O0o;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.PH;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0O0 extends DialogInterfaceOnCancelListenerC3515oOO0o0OO implements TimePickerView.InterfaceC0435OooO0Oo {
    public static final String o000O = "TIME_PICKER_INPUT_MODE";
    public static final int o000O0o0 = 0;
    public static final int o000O0oO = 1;
    public static final String o000O0oo = "TIME_PICKER_TIME_MODEL";
    public static final String o000OO00 = "TIME_PICKER_TITLE_RES";
    public static final String o000OO0o = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
    public static final String o000OOO = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
    public static final String o000OOo0 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
    public static final String o000OOoO = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
    public static final String o000Oo00 = "TIME_PICKER_OVERRIDE_THEME_RES_ID";
    public static final String o0OoO0o = "TIME_PICKER_TITLE_TEXT";

    @InterfaceC3612oOOOo00
    public int o000;
    public TimePickerView o0000oO0;
    public ViewStub o0000oOO;

    @InterfaceC0711Ka
    public com.google.android.material.timepicker.OooO0OO o0000oOo;

    @InterfaceC0711Ka
    public C0433OooO0o0 o0000oo0;

    @InterfaceC0711Ka
    public Bz o0000ooO;
    public Button o000O0;
    public CharSequence o000O00;

    @InterfaceC3612oOOOo00
    public int o000O000;
    public MaterialButton o000O00O;
    public CharSequence o000O0O;
    public CharSequence o000O0o;
    public C5637zz o000OO0O;
    public final Set<View.OnClickListener> o0000o0 = new LinkedHashSet();
    public final Set<View.OnClickListener> o0000o0O = new LinkedHashSet();
    public final Set<DialogInterface.OnCancelListener> o0000o0o = new LinkedHashSet();
    public final Set<DialogInterface.OnDismissListener> o0000o = new LinkedHashSet();

    @InterfaceC1513dw
    public int o000OoO = 0;

    @InterfaceC1513dw
    public int o000Ooo = 0;

    @InterfaceC1513dw
    public int o000Oo0 = 0;
    public int o000O0Oo = 0;
    public int o000O0O0 = 0;

    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = OooO0O0.this.o0000o0.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            OooO0O0.this.o00O00o0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public class ViewOnClickListenerC0060OooO0O0 implements View.OnClickListener {
        public ViewOnClickListenerC0060OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = OooO0O0.this.o0000o0O.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            OooO0O0.this.o00O00o0();
        }
    }

    public class OooO0OO implements View.OnClickListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OooO0O0 oooO0O0 = OooO0O0.this;
            oooO0O0.o000O0Oo = oooO0O0.o000O0Oo == 0 ? 1 : 0;
            OooO0O0 oooO0O1 = OooO0O0.this;
            oooO0O1.o00OOOo0(oooO0O1.o000O00O);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0O0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0431OooO0Oo {

        @InterfaceC0711Ka
        public Integer OooO0O0;
        public CharSequence OooO0Oo;
        public CharSequence OooO0o;
        public CharSequence OooO0oo;
        public C5637zz OooO00o = new C5637zz();

        @InterfaceC1513dw
        public int OooO0OO = 0;

        @InterfaceC1513dw
        public int OooO0o0 = 0;

        @InterfaceC1513dw
        public int OooO0oO = 0;
        public int OooO = 0;

        @InterfaceC1485da
        public OooO0O0 OooOO0() {
            return OooO0O0.o00OO(this);
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOO0O(@InterfaceC4663ooOoOooO(from = 0, to = 23) int i) {
            this.OooO00o.OooOOo(i);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOO0o(int i) {
            this.OooO0O0 = Integer.valueOf(i);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOOO(@InterfaceC1513dw int i) {
            this.OooO0oO = i;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOOO0(@InterfaceC4663ooOoOooO(from = 0, to = 59) int i) {
            this.OooO00o.OooOo(i);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOOOO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0oo = charSequence;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOOOo(@InterfaceC1513dw int i) {
            this.OooO0o0 = i;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOOo(@InterfaceC5439ww int i) {
            this.OooO = i;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOOo0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0o = charSequence;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOOoo(int i) {
            C5637zz c5637zz = this.OooO00o;
            int i2 = c5637zz.OooOo0O;
            int i3 = c5637zz.OooOo0o;
            C5637zz c5637zz2 = new C5637zz(i);
            this.OooO00o = c5637zz2;
            c5637zz2.OooOo(i3);
            this.OooO00o.OooOOo(i2);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOo0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0Oo = charSequence;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0431OooO0Oo OooOo00(@InterfaceC1513dw int i) {
            this.OooO0OO = i;
            return this;
        }
    }

    @InterfaceC1485da
    public static OooO0O0 o00OO(@InterfaceC1485da C0431OooO0Oo c0431OooO0Oo) {
        OooO0O0 oooO0O0 = new OooO0O0();
        Bundle bundle = new Bundle();
        bundle.putParcelable(o000O0oo, c0431OooO0Oo.OooO00o);
        if (c0431OooO0Oo.OooO0O0 != null) {
            bundle.putInt(o000O, c0431OooO0Oo.OooO0O0.intValue());
        }
        bundle.putInt(o000OO00, c0431OooO0Oo.OooO0OO);
        if (c0431OooO0Oo.OooO0Oo != null) {
            bundle.putCharSequence(o0OoO0o, c0431OooO0Oo.OooO0Oo);
        }
        bundle.putInt(o000OO0o, c0431OooO0Oo.OooO0o0);
        if (c0431OooO0Oo.OooO0o != null) {
            bundle.putCharSequence(o000OOO, c0431OooO0Oo.OooO0o);
        }
        bundle.putInt(o000OOo0, c0431OooO0Oo.OooO0oO);
        if (c0431OooO0Oo.OooO0oo != null) {
            bundle.putCharSequence(o000OOoO, c0431OooO0Oo.OooO0oo);
        }
        bundle.putInt(o000Oo00, c0431OooO0Oo.OooO);
        oooO0O0.o000o0O(bundle);
        return oooO0O0;
    }

    @Override // com.google.android.material.timepicker.TimePickerView.InterfaceC0435OooO0Oo
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooO0O0() {
        this.o000O0Oo = 1;
        o00OOOo0(this.o000O00O);
        this.o0000oo0.OooOO0O();
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public void o00000O0(@InterfaceC0711Ka Bundle bundle) {
        super.o00000O0(bundle);
        if (bundle == null) {
            bundle = OooOOo0();
        }
        o00OOO(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC1485da
    public final View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C1293ak.OooOO0O.ooOO, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(C1293ak.C1297OooO0oo.oo0oOO0);
        this.o0000oO0 = timePickerView;
        timePickerView.OoooOo0(this);
        this.o0000oOO = (ViewStub) viewGroup2.findViewById(C1293ak.C1297OooO0oo.oo0o0O0);
        this.o000O00O = (MaterialButton) viewGroup2.findViewById(C1293ak.C1297OooO0oo.o00O0OOo);
        TextView textView = (TextView) viewGroup2.findViewById(C1293ak.C1297OooO0oo.o000o00o);
        int i = this.o000OoO;
        if (i != 0) {
            textView.setText(i);
        } else if (!TextUtils.isEmpty(this.o000O0o)) {
            textView.setText(this.o000O0o);
        }
        o00OOOo0(this.o000O00O);
        Button button = (Button) viewGroup2.findViewById(C1293ak.C1297OooO0oo.o00O0Oo0);
        button.setOnClickListener(new OooO00o());
        int i2 = this.o000Ooo;
        if (i2 != 0) {
            button.setText(i2);
        } else if (!TextUtils.isEmpty(this.o000O0O)) {
            button.setText(this.o000O0O);
        }
        Button button2 = (Button) viewGroup2.findViewById(C1293ak.C1297OooO0oo.o00O0OO);
        this.o000O0 = button2;
        button2.setOnClickListener(new ViewOnClickListenerC0060OooO0O0());
        int i3 = this.o000Oo0;
        if (i3 != 0) {
            this.o000O0.setText(i3);
        } else if (!TextUtils.isEmpty(this.o000O00)) {
            this.o000O0.setText(this.o000O00);
        }
        oOooo0o();
        this.o000O00O.setOnClickListener(new OooO0OO());
        return viewGroup2;
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public void o00000oo() {
        super.o00000oo();
        this.o0000ooO = null;
        this.o0000oOo = null;
        this.o0000oo0 = null;
        TimePickerView timePickerView = this.o0000oO0;
        if (timePickerView != null) {
            timePickerView.OoooOo0(null);
            this.o0000oO0 = null;
        }
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public void o0000OoO(@InterfaceC1485da Bundle bundle) {
        super.o0000OoO(bundle);
        bundle.putParcelable(o000O0oo, this.o000OO0O);
        bundle.putInt(o000O, this.o000O0Oo);
        bundle.putInt(o000OO00, this.o000OoO);
        bundle.putCharSequence(o0OoO0o, this.o000O0o);
        bundle.putInt(o000OO0o, this.o000Ooo);
        bundle.putCharSequence(o000OOO, this.o000O0O);
        bundle.putInt(o000OOo0, this.o000Oo0);
        bundle.putCharSequence(o000OOoO, this.o000O00);
        bundle.putInt(o000Oo00, this.o000O0O0);
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000o0o(@InterfaceC1485da View view, @InterfaceC0711Ka Bundle bundle) {
        super.o0000o0o(view, bundle);
        if (this.o0000ooO instanceof C0433OooO0o0) {
            view.postDelayed(new Runnable() { // from class: com.ninja.engine.t5
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.oo0O();
                }
            }, 100L);
        }
    }

    public boolean o00O(@InterfaceC1485da View.OnClickListener onClickListener) {
        return this.o0000o0.add(onClickListener);
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    @InterfaceC1485da
    public final Dialog o00O0O0o(@InterfaceC0711Ka Bundle bundle) {
        Dialog dialog = new Dialog(o000OoOO(), o00OO0o());
        Context context = dialog.getContext();
        C1851j5 c1851j5 = new C1851j5(context, null, C1293ak.OooO0OO.o0o0OoO, C1293ak.OooOOO.oO0oOooo);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C1293ak.OooOOOO.oOOOo000, C1293ak.OooO0OO.o0o0OoO, C1293ak.OooOOO.oO0oOooo);
        this.o000O000 = typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOOOo00O, 0);
        this.o000 = typedArrayObtainStyledAttributes.getResourceId(C1293ak.OooOOOO.oOOOo00o, 0);
        int color = typedArrayObtainStyledAttributes.getColor(C1293ak.OooOOOO.oOOOo00, 0);
        typedArrayObtainStyledAttributes.recycle();
        c1851j5.OoooOoo(context);
        c1851j5.o00o0O(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(c1851j5);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        c1851j5.o00Ooo(C1864jG.OoooO(window.getDecorView()));
        return dialog;
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    public void o00O0OOo(boolean z) {
        super.o00O0OOo(z);
        oOooo0o();
    }

    public boolean o00O0oo(@InterfaceC1485da DialogInterface.OnDismissListener onDismissListener) {
        return this.o0000o.add(onDismissListener);
    }

    public boolean o00O0oo0(@InterfaceC1485da DialogInterface.OnCancelListener onCancelListener) {
        return this.o0000o0o.add(onCancelListener);
    }

    public boolean o00O0ooo(@InterfaceC1485da View.OnClickListener onClickListener) {
        return this.o0000o0O.add(onClickListener);
    }

    public void o00OO0() {
        this.o0000o0.clear();
    }

    public void o00OO000() {
        this.o0000o0o.clear();
    }

    public void o00OO00O() {
        this.o0000o.clear();
    }

    public void o00OO00o() {
        this.o0000o0O.clear();
    }

    @InterfaceC4663ooOoOooO(from = 0, to = 23)
    public int o00OO0O() {
        return this.o000OO0O.OooOo0O % 24;
    }

    public final Pair<Integer, Integer> o00OO0O0(int i) {
        if (i == 0) {
            return new Pair<>(Integer.valueOf(this.o000), Integer.valueOf(C1293ak.OooOOO0.o0000Ooo));
        }
        if (i == 1) {
            return new Pair<>(Integer.valueOf(this.o000O000), Integer.valueOf(C1293ak.OooOOO0.o00000O0));
        }
        throw new IllegalArgumentException("no icon for mode: " + i);
    }

    public int o00OO0OO() {
        return this.o000O0Oo;
    }

    public final int o00OO0o() {
        int i = this.o000O0O0;
        if (i != 0) {
            return i;
        }
        TypedValue typedValueOooO00o = C2086m1.OooO00o(o000OoOO(), C1293ak.OooO0OO.o0o0OoOO);
        if (typedValueOooO00o == null) {
            return 0;
        }
        return typedValueOooO00o.data;
    }

    @InterfaceC4663ooOoOooO(from = 0, to = 59)
    public int o00OO0o0() {
        return this.o000OO0O.OooOo0o;
    }

    @InterfaceC0711Ka
    public com.google.android.material.timepicker.OooO0OO o00OO0oO() {
        return this.o0000oOo;
    }

    public final Bz o00OO0oo(int i, @InterfaceC1485da TimePickerView timePickerView, @InterfaceC1485da ViewStub viewStub) {
        if (i != 0) {
            if (this.o0000oo0 == null) {
                this.o0000oo0 = new C0433OooO0o0((LinearLayout) viewStub.inflate(), this.o000OO0O);
            }
            this.o0000oo0.OooO0oo();
            return this.o0000oo0;
        }
        com.google.android.material.timepicker.OooO0OO oooO0OO = this.o0000oOo;
        if (oooO0OO == null) {
            oooO0OO = new com.google.android.material.timepicker.OooO0OO(timePickerView, this.o000OO0O);
        }
        this.o0000oOo = oooO0OO;
        return oooO0OO;
    }

    public final void o00OOO(@InterfaceC0711Ka Bundle bundle) {
        if (bundle == null) {
            return;
        }
        C5637zz c5637zz = (C5637zz) bundle.getParcelable(o000O0oo);
        this.o000OO0O = c5637zz;
        if (c5637zz == null) {
            this.o000OO0O = new C5637zz();
        }
        this.o000O0Oo = bundle.getInt(o000O, this.o000OO0O.OooOo0 != 1 ? 0 : 1);
        this.o000OoO = bundle.getInt(o000OO00, 0);
        this.o000O0o = bundle.getCharSequence(o0OoO0o);
        this.o000Ooo = bundle.getInt(o000OO0o, 0);
        this.o000O0O = bundle.getCharSequence(o000OOO);
        this.o000Oo0 = bundle.getInt(o000OOo0, 0);
        this.o000O00 = bundle.getCharSequence(o000OOoO);
        this.o000O0O0 = bundle.getInt(o000Oo00, 0);
    }

    public boolean o00OOO0(@InterfaceC1485da DialogInterface.OnDismissListener onDismissListener) {
        return this.o0000o.remove(onDismissListener);
    }

    public boolean o00OOO00(@InterfaceC1485da DialogInterface.OnCancelListener onCancelListener) {
        return this.o0000o0o.remove(onCancelListener);
    }

    public boolean o00OOO0O(@InterfaceC1485da View.OnClickListener onClickListener) {
        return this.o0000o0O.remove(onClickListener);
    }

    public void o00OOOO(@InterfaceC4663ooOoOooO(from = 0, to = 23) int i) {
        this.o000OO0O.OooOOO0(i);
        Bz bz = this.o0000ooO;
        if (bz != null) {
            bz.OooO0O0();
        }
    }

    @PH
    public void o00OOOO0(@InterfaceC0711Ka Bz bz) {
        this.o0000ooO = bz;
    }

    public void o00OOOOo(@InterfaceC4663ooOoOooO(from = 0, to = 59) int i) {
        this.o000OO0O.OooOo(i);
        Bz bz = this.o0000ooO;
        if (bz != null) {
            bz.OooO0O0();
        }
    }

    public final void o00OOOo0(MaterialButton materialButton) {
        if (materialButton == null || this.o0000oO0 == null || this.o0000oOO == null) {
            return;
        }
        Bz bz = this.o0000ooO;
        if (bz != null) {
            bz.OooO0oO();
        }
        Bz bzO00OO0oo = o00OO0oo(this.o000O0Oo, this.o0000oO0, this.o0000oOO);
        this.o0000ooO = bzO00OO0oo;
        bzO00OO0oo.OooO00o();
        this.o0000ooO.OooO0O0();
        Pair<Integer, Integer> pairO00OO0O0 = o00OO0O0(this.o000O0Oo);
        materialButton.setIconResource(((Integer) pairO00OO0O0.first).intValue());
        materialButton.setContentDescription(OoooO0O().getString(((Integer) pairO00OO0O0.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    public boolean o0o0Oo(@InterfaceC1485da View.OnClickListener onClickListener) {
        return this.o0000o0.remove(onClickListener);
    }

    public final void oOooo0o() {
        Button button = this.o000O0;
        if (button != null) {
            button.setVisibility(o00O0O0O() ? 0 : 8);
        }
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@InterfaceC1485da DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.o0000o0o.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@InterfaceC1485da DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.o0000o.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    public final /* synthetic */ void oo0O() {
        Bz bz = this.o0000ooO;
        if (bz instanceof C0433OooO0o0) {
            ((C0433OooO0o0) bz).OooOO0O();
        }
    }
}
