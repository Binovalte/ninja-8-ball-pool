package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.ninja.engine.Bz;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C3075o0ooO0o;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5637zz;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.Qy;
import java.lang.reflect.Field;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0433OooO0o0 implements TimePickerView.OooO0o, Bz {
    public final LinearLayout OooOOoo;
    public final ChipTextInputComboView OooOo;
    public final C5637zz OooOo00;
    public final ChipTextInputComboView OooOo0o;
    public final EditText OooOoO;
    public final ViewOnKeyListenerC0432OooO0Oo OooOoO0;
    public final EditText OooOoOO;
    public MaterialButtonToggleGroup OooOoo0;
    public final TextWatcher OooOo0 = new OooO00o();
    public final TextWatcher OooOo0O = new OooO0O0();

    /* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0o0$OooO00o */
    public class OooO00o extends Qy {
        public OooO00o() {
        }

        @Override // com.ninja.engine.Qy, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C0433OooO0o0.this.OooOo00.OooOo(0);
                } else {
                    C0433OooO0o0.this.OooOo00.OooOo(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0o0$OooO0O0 */
    public class OooO0O0 extends Qy {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.Qy, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    C0433OooO0o0.this.OooOo00.OooOOO0(0);
                } else {
                    C0433OooO0o0.this.OooOo00.OooOOO0(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0o0$OooO0OO */
    public class OooO0OO implements View.OnClickListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0433OooO0o0.this.OooO0o(((Integer) view.getTag(C1293ak.C1297OooO0oo.o00o0ooo)).intValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0o0$OooO0Oo, reason: case insensitive filesystem */
    public class C0434OooO0Oo extends C3075o0ooO0o {
        public final /* synthetic */ C5637zz OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0434OooO0Oo(Context context, int i, C5637zz c5637zz) {
            super(context, i);
            this.OooO0o0 = c5637zz;
        }

        @Override // com.ninja.engine.C3075o0ooO0o, com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o000O000(view.getResources().getString(this.OooO0o0.OooO0oO(), String.valueOf(this.OooO0o0.OooO0oo())));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.OooO0o0$OooO0o0, reason: collision with other inner class name */
    public class C0061OooO0o0 extends C3075o0ooO0o {
        public final /* synthetic */ C5637zz OooO0o0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0061OooO0o0(Context context, int i, C5637zz c5637zz) {
            super(context, i);
            this.OooO0o0 = c5637zz;
        }

        @Override // com.ninja.engine.C3075o0ooO0o, com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o000O000(view.getResources().getString(C1293ak.OooOOO0.o0OOO0o, String.valueOf(this.OooO0o0.OooOo0o)));
        }
    }

    public C0433OooO0o0(LinearLayout linearLayout, C5637zz c5637zz) {
        this.OooOOoo = linearLayout;
        this.OooOo00 = c5637zz;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(C1293ak.C1297OooO0oo.o00O0O0o);
        this.OooOo0o = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(C1293ak.C1297OooO0oo.o00O0O00);
        this.OooOo = chipTextInputComboView2;
        TextView textView = (TextView) chipTextInputComboView.findViewById(C1293ak.C1297OooO0oo.o00O0O0O);
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(C1293ak.C1297OooO0oo.o00O0O0O);
        textView.setText(resources.getString(C1293ak.OooOOO0.o00000OO));
        textView2.setText(resources.getString(C1293ak.OooOOO0.o00000O));
        chipTextInputComboView.setTag(C1293ak.C1297OooO0oo.o00o0ooo, 12);
        chipTextInputComboView2.setTag(C1293ak.C1297OooO0oo.o00o0ooo, 10);
        if (c5637zz.OooOo0 == 0) {
            OooOOO();
        }
        OooO0OO oooO0OO = new OooO0OO();
        chipTextInputComboView2.setOnClickListener(oooO0OO);
        chipTextInputComboView.setOnClickListener(oooO0OO);
        chipTextInputComboView2.OooO0OO(c5637zz.OooO());
        chipTextInputComboView.OooO0OO(c5637zz.OooOO0O());
        this.OooOoO = chipTextInputComboView2.OooO0o().getEditText();
        this.OooOoOO = chipTextInputComboView.OooO0o().getEditText();
        this.OooOoO0 = new ViewOnKeyListenerC0432OooO0Oo(chipTextInputComboView2, chipTextInputComboView, c5637zz);
        chipTextInputComboView2.OooO0oO(new C0434OooO0Oo(linearLayout.getContext(), C1293ak.OooOOO0.o0ooOO0, c5637zz));
        chipTextInputComboView.OooO0oO(new C0061OooO0o0(linearLayout.getContext(), C1293ak.OooOOO0.o0ooOoO, c5637zz));
        initialize();
    }

    public static void OooOO0o(EditText editText, @InterfaceC3158oO0000O int i) {
        try {
            Context context = editText.getContext();
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(editText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable drawableOooO0O0 = C2503o00o0o0O.OooO0O0(context, i2);
            drawableOooO0O0.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, new Drawable[]{drawableOooO0O0, drawableOooO0O0});
        } catch (Throwable unused) {
        }
    }

    public final /* synthetic */ void OooO(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
        if (z) {
            this.OooOo00.OooOoO0(i == C1293ak.C1297OooO0oo.oo00o ? 1 : 0);
        }
    }

    @Override // com.ninja.engine.Bz
    public void OooO00o() {
        this.OooOOoo.setVisibility(0);
        OooO0o(this.OooOo00.OooOo);
    }

    @Override // com.ninja.engine.Bz
    public void OooO0O0() {
        OooOOO0(this.OooOo00);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OooO0o
    public void OooO0o(int i) {
        this.OooOo00.OooOo = i;
        this.OooOo0o.setChecked(i == 12);
        this.OooOo.setChecked(i == 10);
        OooOOOO();
    }

    public final void OooO0o0() {
        this.OooOoO.addTextChangedListener(this.OooOo0O);
        this.OooOoOO.addTextChangedListener(this.OooOo0);
    }

    @Override // com.ninja.engine.Bz
    public void OooO0oO() {
        View focusedChild = this.OooOOoo.getFocusedChild();
        if (focusedChild != null) {
            C5013qH.OooOOo(focusedChild, false);
        }
        this.OooOOoo.setVisibility(8);
    }

    public void OooO0oo() {
        this.OooOo0o.setChecked(false);
        this.OooOo.setChecked(false);
    }

    public final void OooOO0() {
        this.OooOoO.removeTextChangedListener(this.OooOo0O);
        this.OooOoOO.removeTextChangedListener(this.OooOo0);
    }

    public void OooOO0O() {
        this.OooOo0o.setChecked(this.OooOo00.OooOo == 12);
        this.OooOo.setChecked(this.OooOo00.OooOo == 10);
    }

    public final void OooOOO() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.OooOOoo.findViewById(C1293ak.C1297OooO0oo.o00O0);
        this.OooOoo0 = materialButtonToggleGroup;
        materialButtonToggleGroup.OooO0O0(new MaterialButtonToggleGroup.InterfaceC0377OooO0Oo() { // from class: com.ninja.engine.Cz
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC0377OooO0Oo
            public final void OooO00o(MaterialButtonToggleGroup materialButtonToggleGroup2, int i, boolean z) {
                this.OooO00o.OooO(materialButtonToggleGroup2, i, z);
            }
        });
        this.OooOoo0.setVisibility(0);
        OooOOOO();
    }

    public final void OooOOO0(C5637zz c5637zz) {
        OooOO0();
        Locale locale = this.OooOOoo.getResources().getConfiguration().locale;
        String str = String.format(locale, C5637zz.OooOoO, Integer.valueOf(c5637zz.OooOo0o));
        String str2 = String.format(locale, C5637zz.OooOoO, Integer.valueOf(c5637zz.OooO0oo()));
        this.OooOo0o.OooOO0(str);
        this.OooOo.OooOO0(str2);
        OooO0o0();
        OooOOOO();
    }

    public final void OooOOOO() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.OooOoo0;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.OooO0o0(this.OooOo00.OooOoO0 == 0 ? C1293ak.C1297OooO0oo.o00O00oO : C1293ak.C1297OooO0oo.oo00o);
    }

    @Override // com.ninja.engine.Bz
    public void initialize() {
        OooO0o0();
        OooOOO0(this.OooOo00);
        this.OooOoO0.OooO00o();
    }
}
