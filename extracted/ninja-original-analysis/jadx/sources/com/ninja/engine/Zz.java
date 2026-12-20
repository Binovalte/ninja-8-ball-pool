package com.ninja.engine;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public final class Zz extends LinearLayout implements InterfaceC4577ooOOoO {
    public int OooOOoo;

    @InterfaceC1993ka
    public View OooOo;
    public boolean OooOo0;
    public int OooOo00;

    @InterfaceC1993ka
    public InterfaceC4577ooOOoO OooOo0O;

    @InterfaceC1993ka
    public View OooOo0o;

    @InterfaceC1993ka
    public OooO0OO OooOoO;
    public int OooOoO0;

    @InterfaceC1993ka
    public InterfaceC1249OooO0Oo OooOoOO;

    @InterfaceC0687Ja
    public InterfaceC1250OooO0o0 OooOoo;

    @InterfaceC0687Ja
    public InterfaceC1250OooO0o0 OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public int Oooo0;
    public float Oooo000;
    public float Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;

    public static final class OooO00o implements View.OnClickListener {
        public final /* synthetic */ OooO0O0 OooOo00;

        public OooO00o(OooO0O0 oooO0O0) {
            this.OooOo00 = oooO0O0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.OooOo00.OooO00o(Zz.this);
        }
    }

    public interface OooO0O0 {
        void OooO00o(@InterfaceC1993ka Zz zz);
    }

    public enum OooO0OO {
        LEFT,
        CENTER,
        RIGHT
    }

    /* JADX INFO: renamed from: com.ninja.engine.Zz$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC1249OooO0Oo {
        void OooO00o(@InterfaceC1993ka Zz zz, @InterfaceC1993ka View view, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Zz$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC1250OooO0o0 {
        void OooO00o(@InterfaceC1993ka View view, int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Zz(@InterfaceC1993ka Context context, int i, @InterfaceC1993ka OooO0OO oooO0OO, @InterfaceC1993ka OooO0O0 oooO0O0, int i2, @InterfaceC1993ka InterfaceC1249OooO0Oo interfaceC1249OooO0Oo, @InterfaceC0687Ja InterfaceC1250OooO0o0 interfaceC1250OooO0o0, @InterfaceC0687Ja InterfaceC1250OooO0o0 interfaceC1250OooO0o1, int i3, int i4, float f, float f2, int i5, int i6, int i7, int i8) {
        super(context);
        C4897ooooo0.OooOOo0(context, "context");
        C4897ooooo0.OooOOo0(oooO0OO, "positionType");
        C4897ooooo0.OooOOo0(oooO0O0, "listener");
        C4897ooooo0.OooOOo0(interfaceC1249OooO0Oo, "prepareDecorator");
        this.OooOoO0 = i;
        this.OooOoO = oooO0OO;
        this.OooOoOO = interfaceC1249OooO0Oo;
        this.OooOoo0 = interfaceC1250OooO0o0;
        this.OooOoo = interfaceC1250OooO0o1;
        this.OooOooO = i3;
        this.OooOooo = i4;
        this.Oooo000 = f;
        this.Oooo00O = f2;
        this.Oooo00o = i5;
        this.Oooo0 = i6;
        this.Oooo0O0 = i7;
        this.Oooo0OO = i8;
        this.OooOo00 = -1;
        this.OooOo0O = this;
        Object systemService = context.getSystemService("layout_inflater");
        if (systemService == null) {
            throw new WB("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        View viewInflate = ((LayoutInflater) systemService).inflate(C1495dk.OooO.Oooo0OO, (ViewGroup) this, true);
        if (viewInflate == null) {
            throw new WB("null cannot be cast to non-null type android.widget.LinearLayout");
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        View viewFindViewById = linearLayout.findViewById(C1495dk.C1498OooO0oO.ooOO);
        if (viewFindViewById == null) {
            throw new WB("null cannot be cast to non-null type android.widget.RelativeLayout");
        }
        ViewGroup viewGroup = (RelativeLayout) viewFindViewById;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14, -1);
        layoutParams.addRule(15, -1);
        View viewInflate2 = LayoutInflater.from(context).inflate(i2, viewGroup, false);
        C4897ooooo0.OooO0oo(viewInflate2, "LayoutInflater.from(cont…veLayoutContainer, false)");
        this.OooOo = viewInflate2;
        viewGroup.addView(viewInflate2, layoutParams);
        View viewFindViewById2 = linearLayout.findViewById(C1495dk.C1498OooO0oO.o000000);
        C4897ooooo0.OooO0oo(viewFindViewById2, "layoutView.findViewById(R.id.separator)");
        this.OooOo0o = viewFindViewById2;
        View viewFindViewById3 = findViewById(C1495dk.C1498OooO0oO.OooOoo);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.OooOOoo, this.OooOo00, 1.0f);
        if (this.Oooo0OO > 0 && !OooO0o0()) {
            layoutParams2.setMargins(this.Oooo0OO, 0, 0, 0);
        }
        setLayoutParams(layoutParams2);
        setOrientation(0);
        setBackground(OooO0OO(this.Oooo00o, this.Oooo0));
        this.OooOo0o.setBackgroundColor(this.Oooo0O0);
        viewFindViewById3.setOnClickListener(new OooO00o(oooO0O0));
        this.OooOoOO.OooO00o(this, this.OooOo, this.OooOoO0);
        InterfaceC1250OooO0o0 interfaceC1250OooO0o2 = this.OooOoo;
        if (interfaceC1250OooO0o2 != null) {
            interfaceC1250OooO0o2.OooO00o(this.OooOo, this.OooOoO0);
        }
    }

    private final float[] getCornerRadii() {
        if (this.Oooo0OO > 0) {
            float f = this.Oooo000;
            return new float[]{f, f, f, f, f, f, f, f};
        }
        boolean zOooO00o = this.OooOo0O.OooO00o();
        int i = C1262aA.OooO00o[this.OooOoO.ordinal()];
        if (i == 1) {
            return zOooO00o ? getRightCornerRadii() : getLeftCornerRadii();
        }
        if (i != 2) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        return zOooO00o ? getLeftCornerRadii() : getRightCornerRadii();
    }

    private final float[] getLeftCornerRadii() {
        float f = this.Oooo000;
        return new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
    }

    private final float[] getRightCornerRadii() {
        float f = this.Oooo000;
        return new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f};
    }

    @Override // com.ninja.engine.InterfaceC4577ooOOoO
    public boolean OooO00o() {
        return getResources().getBoolean(C1495dk.OooO0OO.OooO0OO);
    }

    public final void OooO0O0() {
        setBackground(OooO0OO(this.OooOooO, this.OooOooo));
        this.OooOo0 = true;
        InterfaceC1250OooO0o0 interfaceC1250OooO0o0 = this.OooOoo0;
        if (interfaceC1250OooO0o0 != null) {
            interfaceC1250OooO0o0.OooO00o(this.OooOo, this.OooOoO0);
        }
    }

    public final GradientDrawable OooO0OO(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(getCornerRadii());
        float f = this.Oooo00O;
        if (f > 0) {
            gradientDrawable.setStroke((int) f, i2);
        }
        return gradientDrawable;
    }

    public final boolean OooO0Oo() {
        return this.OooOo0;
    }

    public final void OooO0o() {
        setBackground(OooO0OO(this.Oooo00o, this.Oooo0));
        this.OooOo0 = false;
        InterfaceC1250OooO0o0 interfaceC1250OooO0o0 = this.OooOoo;
        if (interfaceC1250OooO0o0 != null) {
            interfaceC1250OooO0o0.OooO00o(this.OooOo, this.OooOoO0);
        }
    }

    public final boolean OooO0o0() {
        OooO0OO oooO0OO;
        OooO0OO oooO0OO2;
        if (this.OooOo0O.OooO00o()) {
            oooO0OO = this.OooOoO;
            oooO0OO2 = OooO0OO.RIGHT;
        } else {
            oooO0OO = this.OooOoO;
            oooO0OO2 = OooO0OO.LEFT;
        }
        return C4897ooooo0.OooO0oO(oooO0OO, oooO0OO2);
    }

    public final float getBorderRadius() {
        return this.Oooo000;
    }

    public final float getBorderWidth() {
        return this.Oooo00O;
    }

    public final int getCheckedBackgroundColor() {
        return this.OooOooO;
    }

    public final int getCheckedBorderColor() {
        return this.OooOooo;
    }

    @InterfaceC0687Ja
    public final InterfaceC1250OooO0o0 getCheckedDecorator() {
        return this.OooOoo0;
    }

    public final int getPosition() {
        return this.OooOoO0;
    }

    @InterfaceC1993ka
    public final OooO0OO getPositionType() {
        return this.OooOoO;
    }

    @InterfaceC1993ka
    public final InterfaceC1249OooO0Oo getPrepareDecorator() {
        return this.OooOoOO;
    }

    @InterfaceC1993ka
    public final InterfaceC4577ooOOoO getRightToLeftProvider() {
        return this.OooOo0O;
    }

    @InterfaceC1993ka
    public final View getSeparator() {
        return this.OooOo0o;
    }

    public final int getSeparatorColor() {
        return this.Oooo0O0;
    }

    public final int getToggleHeight() {
        return this.OooOo00;
    }

    public final int getToggleMargin() {
        return this.Oooo0OO;
    }

    public final int getToggleWidth() {
        return this.OooOOoo;
    }

    public final int getUncheckedBackgroundColor() {
        return this.Oooo00o;
    }

    public final int getUncheckedBorderColor() {
        return this.Oooo0;
    }

    @InterfaceC0687Ja
    public final InterfaceC1250OooO0o0 getUncheckedDecorator() {
        return this.OooOoo;
    }

    @InterfaceC1993ka
    public final View getView() {
        return this.OooOo;
    }

    public final void setBorderRadius(float f) {
        this.Oooo000 = f;
    }

    public final void setBorderWidth(float f) {
        this.Oooo00O = f;
    }

    public final void setChecked(boolean z) {
        this.OooOo0 = z;
    }

    public final void setCheckedBackgroundColor(int i) {
        this.OooOooO = i;
    }

    public final void setCheckedBorderColor(int i) {
        this.OooOooo = i;
    }

    public final void setCheckedDecorator(@InterfaceC0687Ja InterfaceC1250OooO0o0 interfaceC1250OooO0o0) {
        this.OooOoo0 = interfaceC1250OooO0o0;
    }

    public final void setPosition(int i) {
        this.OooOoO0 = i;
    }

    public final void setPositionType(@InterfaceC1993ka OooO0OO oooO0OO) {
        C4897ooooo0.OooOOo0(oooO0OO, "<set-?>");
        this.OooOoO = oooO0OO;
    }

    public final void setPrepareDecorator(@InterfaceC1993ka InterfaceC1249OooO0Oo interfaceC1249OooO0Oo) {
        C4897ooooo0.OooOOo0(interfaceC1249OooO0Oo, "<set-?>");
        this.OooOoOO = interfaceC1249OooO0Oo;
    }

    public final void setRightToLeftProvider(@InterfaceC1993ka InterfaceC4577ooOOoO interfaceC4577ooOOoO) {
        C4897ooooo0.OooOOo0(interfaceC4577ooOOoO, "<set-?>");
        this.OooOo0O = interfaceC4577ooOOoO;
    }

    public final void setSeparator(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOo0(view, "<set-?>");
        this.OooOo0o = view;
    }

    public final void setSeparatorColor(int i) {
        this.Oooo0O0 = i;
    }

    public final void setSeparatorVisibility(boolean z) {
        this.OooOo0o.setVisibility(z ? 0 : 8);
    }

    public final void setToggleHeight(int i) {
        this.OooOo00 = i;
    }

    public final void setToggleMargin(int i) {
        this.Oooo0OO = i;
    }

    public final void setToggleWidth(int i) {
        this.OooOOoo = i;
    }

    public final void setUncheckedBackgroundColor(int i) {
        this.Oooo00o = i;
    }

    public final void setUncheckedBorderColor(int i) {
        this.Oooo0 = i;
    }

    public final void setUncheckedDecorator(@InterfaceC0687Ja InterfaceC1250OooO0o0 interfaceC1250OooO0o0) {
        this.OooOoo = interfaceC1250OooO0o0;
    }

    public final void setView(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOo0(view, "<set-?>");
        this.OooOo = view;
    }
}
