package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.ninja.engine.Az;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C5637zz;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout implements Az {
    public static final String OoooooO = "android.view.View";
    public final Chip OoooOoO;
    public final Chip OoooOoo;
    public final ClockHandView Ooooo00;
    public final ClockFaceView Ooooo0o;
    public final MaterialButtonToggleGroup OooooO0;
    public final View.OnClickListener OooooOO;
    public InterfaceC0436OooO0o0 OooooOo;
    public InterfaceC0435OooO0Oo Oooooo;
    public OooO0o Oooooo0;

    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.Oooooo0 != null) {
                TimePickerView.this.Oooooo0.OooO0o(((Integer) view.getTag(C1293ak.C1297OooO0oo.o00o0ooo)).intValue());
            }
        }
    }

    public class OooO0O0 extends GestureDetector.SimpleOnGestureListener {
        public OooO0O0() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            InterfaceC0435OooO0Oo interfaceC0435OooO0Oo = TimePickerView.this.Oooooo;
            if (interfaceC0435OooO0Oo == null) {
                return false;
            }
            interfaceC0435OooO0Oo.OooO0O0();
            return true;
        }
    }

    public class OooO0OO implements View.OnTouchListener {
        public final /* synthetic */ GestureDetector OooOOoo;

        public OooO0OO(GestureDetector gestureDetector) {
            this.OooOOoo = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.OooOOoo.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0435OooO0Oo {
        void OooO0O0();
    }

    public interface OooO0o {
        void OooO0o(int i);
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC0436OooO0o0 {
        void OooO0o0(int i);
    }

    public TimePickerView(Context context) {
        this(context, null);
    }

    @Override // com.ninja.engine.Az
    public void OooO00o(int i) {
        OooooOO(this.OoooOoO, i == 12);
        OooooOO(this.OoooOoo, i == 10);
    }

    @Override // com.ninja.engine.Az
    @SuppressLint({"DefaultLocale"})
    public void OooO0O0(int i, int i2, int i3) {
        this.OooooO0.OooO0o0(i == 1 ? C1293ak.C1297OooO0oo.oo00o : C1293ak.C1297OooO0oo.o00O00oO);
        Locale locale = getResources().getConfiguration().locale;
        String str = String.format(locale, C5637zz.OooOoO, Integer.valueOf(i3));
        String str2 = String.format(locale, C5637zz.OooOoO, Integer.valueOf(i2));
        if (!TextUtils.equals(this.OoooOoO.getText(), str)) {
            this.OoooOoO.setText(str);
        }
        if (TextUtils.equals(this.OoooOoo.getText(), str2)) {
            return;
        }
        this.OoooOoo.setText(str2);
    }

    @Override // com.ninja.engine.Az
    public void OooO0OO(String[] strArr, @InterfaceC1513dw int i) {
        this.Ooooo0o.OooO0OO(strArr, i);
    }

    @Override // com.ninja.engine.Az
    public void OooO0o0(float f) {
        this.Ooooo00.OooOOo0(f);
    }

    public void Oooo(ClockHandView.OooO0OO oooO0OO) {
        this.Ooooo00.OooO0O0(oooO0OO);
    }

    public void OoooO(int i) {
        this.Ooooo0o.OooooO0(i);
    }

    public final /* synthetic */ void OoooO0(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
        InterfaceC0436OooO0o0 interfaceC0436OooO0o0;
        if (z && (interfaceC0436OooO0o0 = this.OooooOo) != null) {
            interfaceC0436OooO0o0.OooO0o0(i == C1293ak.C1297OooO0oo.oo00o ? 1 : 0);
        }
    }

    public int OoooO00() {
        return this.Ooooo0o.OoooOoO();
    }

    public void OoooO0O(boolean z) {
        this.Ooooo00.OooOOO(z);
    }

    public void OoooOO0(float f, boolean z) {
        this.Ooooo00.OooOOo(f, z);
    }

    public void OoooOOO(C0918OoooOOo c0918OoooOOo) {
        C1864jG.o000OOO(this.OoooOoo, c0918OoooOOo);
    }

    public void OoooOOo(ClockHandView.OooO0O0 oooO0O0) {
        this.Ooooo00.OooOo0(oooO0O0);
    }

    public void OoooOo0(@InterfaceC0711Ka InterfaceC0435OooO0Oo interfaceC0435OooO0Oo) {
        this.Oooooo = interfaceC0435OooO0Oo;
    }

    public void OoooOoO(InterfaceC0436OooO0o0 interfaceC0436OooO0o0) {
        this.OooooOo = interfaceC0436OooO0o0;
    }

    public void OoooOoo(OooO0o oooO0o) {
        this.Oooooo0 = oooO0o;
    }

    public final void Ooooo00() {
        this.OoooOoO.setTag(C1293ak.C1297OooO0oo.o00o0ooo, 12);
        this.OoooOoo.setTag(C1293ak.C1297OooO0oo.o00o0ooo, 10);
        this.OoooOoO.setOnClickListener(this.OooooOO);
        this.OoooOoo.setOnClickListener(this.OooooOO);
        this.OoooOoO.setAccessibilityClassName("android.view.View");
        this.OoooOoo.setAccessibilityClassName("android.view.View");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void Ooooo0o() {
        OooO0OO oooO0OO = new OooO0OO(new GestureDetector(getContext(), new OooO0O0()));
        this.OoooOoO.setOnTouchListener(oooO0OO);
        this.OoooOoo.setOnTouchListener(oooO0OO);
    }

    public void OooooO0() {
        this.OooooO0.setVisibility(0);
    }

    public final void OooooOO(Chip chip, boolean z) {
        chip.setChecked(z);
        C1864jG.o000OOoO(chip, z ? 2 : 0);
    }

    public void o000oOoO(C0918OoooOOo c0918OoooOOo) {
        C1864jG.o000OOO(this.OoooOoO, c0918OoooOOo);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@InterfaceC1485da View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            this.OoooOoo.sendAccessibilityEvent(8);
        }
    }

    public TimePickerView(Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimePickerView(Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooooOO = new OooO00o();
        LayoutInflater.from(context).inflate(C1293ak.OooOO0O.o0OoOo0, this);
        this.Ooooo0o = (ClockFaceView) findViewById(C1293ak.C1297OooO0oo.o00O00Oo);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(C1293ak.C1297OooO0oo.o00O0);
        this.OooooO0 = materialButtonToggleGroup;
        materialButtonToggleGroup.OooO0O0(new MaterialButtonToggleGroup.InterfaceC0377OooO0Oo() { // from class: com.google.android.material.timepicker.OooO0o
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC0377OooO0Oo
            public final void OooO00o(MaterialButtonToggleGroup materialButtonToggleGroup2, int i2, boolean z) {
                this.OooO00o.OoooO0(materialButtonToggleGroup2, i2, z);
            }
        });
        this.OoooOoO = (Chip) findViewById(C1293ak.C1297OooO0oo.o00O0OO0);
        this.OoooOoo = (Chip) findViewById(C1293ak.C1297OooO0oo.o00O0O0);
        this.Ooooo00 = (ClockHandView) findViewById(C1293ak.C1297OooO0oo.o00O00o0);
        Ooooo0o();
        Ooooo00();
    }
}
