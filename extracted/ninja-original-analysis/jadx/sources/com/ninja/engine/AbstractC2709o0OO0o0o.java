package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0OO0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2709o0OO0o0o extends LinearLayout implements Zz.OooO0O0 {
    public static final int OoooO;
    public static final int OoooO0;
    public static final int OoooO00 = 0;
    public static final int OoooO0O;
    public static final OooO00o OoooOO0;
    public static final int OoooOOO;
    public static final int OoooOOo;
    public static final int OoooOo0;
    public static final int OoooOoO = 0;
    public static final int OoooOoo;
    public static final boolean Ooooo00;
    public static final float Ooooo0o;
    public static final float OooooO0 = 0.0f;
    public static final float OooooOO = 0.0f;
    public static final float OooooOo;
    public static final int Oooooo;
    public static final float Oooooo0;
    public static final int OoooooO;
    public static final int Ooooooo;
    public static final boolean o000oOoO;
    public int OooOOoo;
    public int OooOo;
    public int OooOo0;
    public int OooOo00;
    public float OooOo0O;
    public float OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;
    public float OooOoo;
    public boolean OooOoo0;
    public float OooOooO;
    public float OooOooo;
    public int Oooo0;
    public float Oooo000;
    public float Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;

    @InterfaceC0687Ja
    public Zz.InterfaceC1250OooO0o0 Oooo0o;

    @InterfaceC1993ka
    public Zz.InterfaceC1249OooO0Oo Oooo0o0;

    @InterfaceC0687Ja
    public Zz.InterfaceC1250OooO0o0 Oooo0oO;

    @InterfaceC1993ka
    public ArrayList<Zz> Oooo0oo;
    public static final OooO0O0 o0OoOo0 = new OooO0O0(null);
    public static final int Oooo = 4;

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o0o$OooO00o */
    public static final class OooO00o implements Zz.InterfaceC1249OooO0Oo {
        @Override // com.ninja.engine.Zz.InterfaceC1249OooO0Oo
        public void OooO00o(@InterfaceC1993ka Zz zz, @InterfaceC1993ka View view, int i) {
            C4897ooooo0.OooOOo0(zz, "toggleSwitchButton");
            C4897ooooo0.OooOOo0(view, "view");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o0o$OooO0O0 */
    public static final class OooO0O0 {
        public OooO0O0() {
        }

        public final int OoooO() {
            return AbstractC2709o0OO0o0o.OoooO0O;
        }

        public final int OoooO0() {
            return AbstractC2709o0OO0o0o.OoooO00;
        }

        public final int OoooO00() {
            return AbstractC2709o0OO0o0o.Oooo;
        }

        public final int OoooO0O() {
            return AbstractC2709o0OO0o0o.OoooO0;
        }

        public final int OoooOO0() {
            return AbstractC2709o0OO0o0o.OoooO;
        }

        public final boolean OoooOOO() {
            return AbstractC2709o0OO0o0o.o000oOoO;
        }

        public final int OoooOOo() {
            return AbstractC2709o0OO0o0o.OoooOOo;
        }

        public final int OoooOo0() {
            return AbstractC2709o0OO0o0o.OoooOOO;
        }

        public final int OoooOoO() {
            return AbstractC2709o0OO0o0o.OoooOo0;
        }

        public final int OoooOoo() {
            return AbstractC2709o0OO0o0o.OoooOoO;
        }

        public final int Ooooo00() {
            return AbstractC2709o0OO0o0o.OoooOoo;
        }

        public final boolean Ooooo0o() {
            return AbstractC2709o0OO0o0o.Ooooo00;
        }

        public final float OooooO0() {
            return AbstractC2709o0OO0o0o.Ooooo0o;
        }

        public final float OooooOO() {
            return AbstractC2709o0OO0o0o.OooooO0;
        }

        public final float OooooOo() {
            return AbstractC2709o0OO0o0o.OooooOO;
        }

        public final float Oooooo() {
            return AbstractC2709o0OO0o0o.Oooooo0;
        }

        public final float Oooooo0() {
            return AbstractC2709o0OO0o0o.OooooOo;
        }

        public final int OoooooO() {
            return AbstractC2709o0OO0o0o.Oooooo;
        }

        public final int Ooooooo() {
            return AbstractC2709o0OO0o0o.OoooooO;
        }

        public final OooO00o o000oOoO() {
            return AbstractC2709o0OO0o0o.OoooOO0;
        }

        public final int o0OoOo0() {
            return AbstractC2709o0OO0o0o.Ooooooo;
        }

        public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
            this();
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO00o() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0O0() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0OO() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0Oo() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0o() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0o0() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0oO() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooO0oo() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOO0() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOO0O() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOO0o() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOOO() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOOO0() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOOOO() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOOOo() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOOo() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOOo0() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOOoo() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOo0() {
        }

        @InterfaceC4832oooo000O
        public static /* synthetic */ void OooOo00() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o0o$OooO0OO */
    public static final class OooO0OO implements Zz.InterfaceC1250OooO0o0 {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.Zz.InterfaceC1250OooO0o0
        public void OooO00o(@InterfaceC1993ka View view, int i) {
            C4897ooooo0.OooOOo0(view, "view");
            View viewFindViewById = view.findViewById(C1495dk.C1498OooO0oO.o0000O0O);
            if (viewFindViewById == null) {
                throw new WB("null cannot be cast to non-null type android.widget.TextView");
            }
            ((TextView) viewFindViewById).setTextColor(AbstractC2709o0OO0o0o.this.getCheckedTextColor());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o0o$OooO0Oo, reason: case insensitive filesystem */
    public static final class C2710OooO0Oo implements Zz.InterfaceC1249OooO0Oo {
        public final /* synthetic */ List OooO0O0;

        public C2710OooO0Oo(List list) {
            this.OooO0O0 = list;
        }

        @Override // com.ninja.engine.Zz.InterfaceC1249OooO0Oo
        public void OooO00o(@InterfaceC1993ka Zz zz, @InterfaceC1993ka View view, int i) {
            C4897ooooo0.OooOOo0(zz, "toggleSwitchButton");
            C4897ooooo0.OooOOo0(view, "view");
            View viewFindViewById = view.findViewById(C1495dk.C1498OooO0oO.o0000O0O);
            if (viewFindViewById == null) {
                throw new WB("null cannot be cast to non-null type android.widget.TextView");
            }
            TextView textView = (TextView) viewFindViewById;
            textView.setText((CharSequence) this.OooO0O0.get(i));
            textView.setTextSize(0, AbstractC2709o0OO0o0o.this.getTextSize());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO0o0o$OooO0o0, reason: case insensitive filesystem */
    public static final class C2711OooO0o0 implements Zz.InterfaceC1250OooO0o0 {
        public C2711OooO0o0() {
        }

        @Override // com.ninja.engine.Zz.InterfaceC1250OooO0o0
        public void OooO00o(@InterfaceC1993ka View view, int i) {
            C4897ooooo0.OooOOo0(view, "view");
            View viewFindViewById = view.findViewById(C1495dk.C1498OooO0oO.o0000O0O);
            if (viewFindViewById == null) {
                throw new WB("null cannot be cast to non-null type android.widget.TextView");
            }
            ((TextView) viewFindViewById).setTextColor(AbstractC2709o0OO0o0o.this.getUncheckedTextColor());
        }
    }

    static {
        int i = C1495dk.C1496OooO0Oo.OooOooO;
        OoooO0 = i;
        OoooO0O = i;
        OoooO = android.R.color.white;
        OoooOO0 = new OooO00o();
        o000oOoO = true;
        OoooOOO = C1495dk.OooO.Oooo0o0;
        OoooOOo = -2;
        OoooOo0 = -2;
        OoooOoo = C1495dk.C1496OooO0Oo.o000oOoO;
        Ooooo00 = true;
        Ooooo0o = 16.0f;
        OooooOo = 38.0f;
        Oooooo0 = 72.0f;
        int i2 = C1495dk.C1496OooO0Oo.OoooOO0;
        Oooooo = i2;
        OoooooO = i2;
        Ooooooo = C1495dk.C1496OooO0Oo.OoooO0O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2709o0OO0o0o(@InterfaceC1993ka Context context) {
        super(context);
        C4897ooooo0.OooOOo0(context, "context");
        OooO0O0 oooO0O0 = o0OoOo0;
        this.OooOoo0 = oooO0O0.Ooooo0o();
        this.OooOooO = oooO0O0.OooooOo();
        this.Oooo00o = oooO0O0.OoooOOo();
        this.Oooo0 = oooO0O0.OoooOoO();
        this.Oooo0O0 = oooO0O0.OoooOo0();
        this.Oooo0OO = oooO0O0.OoooOoo();
        this.Oooo0o0 = oooO0O0.o000oOoO();
        this.Oooo0oo = new ArrayList<>();
        OooOooo();
        this.OooOOoo = C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooO0O());
        this.OooOo00 = C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooO());
        this.OooOo0 = C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooOO0());
        this.OooOo0O = C1669gF.OooO00o(context, oooO0O0.OoooO00());
        this.OooOo0o = C1669gF.OooO00o(context, oooO0O0.OoooO0());
        this.OooOo = C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooooO());
        this.OooOoO0 = C3284oO0O0oO.OooO0oO(context, oooO0O0.Ooooooo());
        this.OooOoO = C3284oO0O0oO.OooO0oO(context, oooO0O0.o0OoOo0());
        this.OooOoOO = C3284oO0O0oO.OooO0oO(context, oooO0O0.Ooooo00());
        this.OooOoo = C1669gF.OooO00o(context, oooO0O0.OooooO0());
        Context context2 = getContext();
        C4897ooooo0.OooO0oo(context2, "getContext()");
        this.OooOooo = C1669gF.OooO00o(context2, oooO0O0.OooooOO());
        Context context3 = getContext();
        C4897ooooo0.OooO0oo(context3, "getContext()");
        this.Oooo000 = C1669gF.OooO00o(context3, oooO0O0.Oooooo0());
        Context context4 = getContext();
        C4897ooooo0.OooO0oo(context4, "getContext()");
        this.Oooo00O = C1669gF.OooO00o(context4, oooO0O0.Oooooo());
    }

    private static final int getBORDER_RADIUS_DP() {
        return o0OoOo0.OoooO00();
    }

    private static final int getBORDER_WIDTH() {
        return o0OoOo0.OoooO0();
    }

    private static final int getCHECKED_BACKGROUND_COLOR() {
        return o0OoOo0.OoooO0O();
    }

    private static final int getCHECKED_BORDER_COLOR() {
        return o0OoOo0.OoooO();
    }

    private static final int getCHECKED_TEXT_COLOR() {
        return o0OoOo0.OoooOO0();
    }

    private static final OooO00o getEMPTY_TOGGLE_DECORATOR() {
        return o0OoOo0.o000oOoO();
    }

    private static final boolean getENABLED() {
        return o0OoOo0.OoooOOO();
    }

    private static final int getLAYOUT_HEIGHT() {
        return o0OoOo0.OoooOOo();
    }

    private static final int getLAYOUT_ID() {
        return o0OoOo0.OoooOo0();
    }

    private static final int getLAYOUT_WIDTH() {
        return o0OoOo0.OoooOoO();
    }

    private static final int getNUM_ENTRIES() {
        return o0OoOo0.OoooOoo();
    }

    private static final int getSEPARATOR_COLOR() {
        return o0OoOo0.Ooooo00();
    }

    private static final boolean getSEPARATOR_VISIBLE() {
        return o0OoOo0.Ooooo0o();
    }

    private static final float getTEXT_SIZE() {
        return o0OoOo0.OooooO0();
    }

    private static final float getTOGGLE_DISTANCE() {
        return o0OoOo0.OooooOO();
    }

    private static final float getTOGGLE_ELEVATION() {
        return o0OoOo0.OooooOo();
    }

    private static final float getTOGGLE_HEIGHT() {
        return o0OoOo0.Oooooo0();
    }

    private static final float getTOGGLE_WIDTH() {
        return o0OoOo0.Oooooo();
    }

    private static final int getUNCHECKED_BACKGROUND_COLOR() {
        return o0OoOo0.OoooooO();
    }

    private static final int getUNCHECKED_BORDER_COLOR() {
        return o0OoOo0.Ooooooo();
    }

    private static final int getUNCHECKED_TEXT_COLOR() {
        return o0OoOo0.o0OoOo0();
    }

    public final Zz.OooO0OO OooOo(int i, int i2) {
        if (i == 0) {
            return Zz.OooO0OO.LEFT;
        }
        return i == i2 + (-1) ? Zz.OooO0OO.RIGHT : Zz.OooO0OO.CENTER;
    }

    public final boolean OooOo0o() {
        return this.OooOooo > ((float) 0);
    }

    public final boolean OooOoO() {
        return this.Oooo00o == -1;
    }

    public final boolean OooOoO0() {
        return this.OooOo0o > 0.0f;
    }

    public final boolean OooOoOO() {
        return this.Oooo0 == -1;
    }

    public abstract void OooOoo();

    public final void OooOoo0() {
        for (C4615ooOo0Oo c4615ooOo0Oo : C3124o0ooooo0.o00oooOo(this.Oooo0oo)) {
            int iOooO00o = c4615ooOo0Oo.OooO00o();
            Zz zz = (Zz) c4615ooOo0Oo.OooO0O0();
            boolean z = false;
            if (this.OooOoo0 && iOooO00o < this.Oooo0oo.size() - 1 && !OooOoO0() && !OooOo0o() && zz.OooO0Oo() == this.Oooo0oo.get(iOooO00o + 1).OooO0Oo()) {
                z = true;
            }
            zz.setSeparatorVisibility(z);
        }
    }

    public final void OooOooO() {
        Oooo00O(this.Oooo0O0, this.Oooo0OO, this.Oooo0o0, this.Oooo0o, this.Oooo0oO);
        OooOoo();
    }

    public final void OooOooo() {
        setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        setOrientation(0);
    }

    public final void Oooo000(int i, int i2, @InterfaceC1993ka Zz.InterfaceC1249OooO0Oo interfaceC1249OooO0Oo) {
        C4897ooooo0.OooOOo0(interfaceC1249OooO0Oo, "prepareDecorator");
        Oooo00O(i, i2, interfaceC1249OooO0Oo, null, null);
    }

    public final void Oooo00O(int i, int i2, @InterfaceC1993ka Zz.InterfaceC1249OooO0Oo interfaceC1249OooO0Oo, @InterfaceC0687Ja Zz.InterfaceC1250OooO0o0 interfaceC1250OooO0o0, @InterfaceC0687Ja Zz.InterfaceC1250OooO0o0 interfaceC1250OooO0o1) {
        AbstractC2709o0OO0o0o abstractC2709o0OO0o0o;
        AbstractC2709o0OO0o0o abstractC2709o0OO0o0o2 = this;
        int i3 = i2;
        C4897ooooo0.OooOOo0(interfaceC1249OooO0Oo, "prepareDecorator");
        removeAllViews();
        abstractC2709o0OO0o0o2.Oooo0oo.clear();
        abstractC2709o0OO0o0o2.Oooo0O0 = i;
        abstractC2709o0OO0o0o2.Oooo0OO = i3;
        abstractC2709o0OO0o0o2.Oooo0o = interfaceC1250OooO0o0;
        abstractC2709o0OO0o0o2.Oooo0oO = interfaceC1250OooO0o1;
        int i4 = i3 - 1;
        if (i4 >= 0) {
            int i5 = 0;
            while (true) {
                Zz.OooO0OO oooO0OOOooOo = abstractC2709o0OO0o0o2.OooOo(i5, i3);
                Context context = getContext();
                C4897ooooo0.OooO0oo(context, "context");
                int i6 = i5;
                int i7 = i4;
                Zz zz = new Zz(context, i6, oooO0OOOooOo, this, i, interfaceC1249OooO0Oo, interfaceC1250OooO0o0, interfaceC1250OooO0o1, abstractC2709o0OO0o0o2.OooOOoo, abstractC2709o0OO0o0o2.OooOo00, abstractC2709o0OO0o0o2.OooOo0O, abstractC2709o0OO0o0o2.OooOo0o, abstractC2709o0OO0o0o2.OooOo, abstractC2709o0OO0o0o2.OooOoO0, abstractC2709o0OO0o0o2.OooOoOO, (int) abstractC2709o0OO0o0o2.OooOooo);
                abstractC2709o0OO0o0o = this;
                abstractC2709o0OO0o0o.Oooo0oo.add(zz);
                abstractC2709o0OO0o0o.addView(zz);
                if (i6 == i7) {
                    break;
                }
                i5 = i6 + 1;
                i3 = i2;
                abstractC2709o0OO0o0o2 = abstractC2709o0OO0o0o;
                i4 = i7;
            }
        } else {
            abstractC2709o0OO0o0o = abstractC2709o0OO0o0o2;
        }
        abstractC2709o0OO0o0o.setElevation(abstractC2709o0OO0o0o.OooOooO);
        OooOoo0();
    }

    public final float getBorderRadius() {
        return this.OooOo0O;
    }

    public final float getBorderWidth() {
        return this.OooOo0o;
    }

    @InterfaceC1993ka
    public final ArrayList<Zz> getButtons() {
        return this.Oooo0oo;
    }

    public final int getCheckedBackgroundColor() {
        return this.OooOOoo;
    }

    public final int getCheckedBorderColor() {
        return this.OooOo00;
    }

    @InterfaceC0687Ja
    public final Zz.InterfaceC1250OooO0o0 getCheckedDecorator() {
        return this.Oooo0o;
    }

    public final int getCheckedTextColor() {
        return this.OooOo0;
    }

    public final int getLayoutHeight() {
        return this.Oooo00o;
    }

    public final int getLayoutId() {
        return this.Oooo0O0;
    }

    public final int getLayoutWidth() {
        return this.Oooo0;
    }

    public final int getNumEntries() {
        return this.Oooo0OO;
    }

    @InterfaceC1993ka
    public final Zz.InterfaceC1249OooO0Oo getPrepareDecorator() {
        return this.Oooo0o0;
    }

    public final int getSeparatorColor() {
        return this.OooOoOO;
    }

    public final boolean getSeparatorVisible() {
        return this.OooOoo0;
    }

    public final float getTextSize() {
        return this.OooOoo;
    }

    public final float getToggleElevation() {
        return this.OooOooO;
    }

    public final float getToggleHeight() {
        return this.Oooo000;
    }

    public final float getToggleMargin() {
        return this.OooOooo;
    }

    public final float getToggleWidth() {
        return this.Oooo00O;
    }

    public final int getUncheckedBackgroundColor() {
        return this.OooOo;
    }

    public final int getUncheckedBorderColor() {
        return this.OooOoO0;
    }

    @InterfaceC0687Ja
    public final Zz.InterfaceC1250OooO0o0 getUncheckedDecorator() {
        return this.Oooo0oO;
    }

    public final int getUncheckedTextColor() {
        return this.OooOoO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (Zz zz : this.Oooo0oo) {
            if (!OooOoOO()) {
                zz.getLayoutParams().width = (int) this.Oooo00O;
            }
            if (!OooOoO()) {
                zz.getLayoutParams().height = (int) this.Oooo000;
            }
        }
    }

    public final void setBorderRadius(float f) {
        this.OooOo0O = f;
    }

    public final void setBorderWidth(float f) {
        this.OooOo0o = f;
    }

    public final void setButtons(@InterfaceC1993ka ArrayList<Zz> arrayList) {
        C4897ooooo0.OooOOo0(arrayList, "<set-?>");
        this.Oooo0oo = arrayList;
    }

    public final void setCheckedBackgroundColor(int i) {
        this.OooOOoo = i;
    }

    public final void setCheckedBorderColor(int i) {
        this.OooOo00 = i;
    }

    public final void setCheckedDecorator(@InterfaceC0687Ja Zz.InterfaceC1250OooO0o0 interfaceC1250OooO0o0) {
        this.Oooo0o = interfaceC1250OooO0o0;
    }

    public final void setCheckedTextColor(int i) {
        this.OooOo0 = i;
    }

    @Override // android.view.View
    public final void setElevation(float f) {
        super.setElevation(f);
        int i = 0;
        if (f > 0) {
            setClipToPadding(false);
            i = (int) f;
        } else {
            setClipToPadding(true);
        }
        setPadding(i, i, i, i);
        Iterator<Zz> it = this.Oooo0oo.iterator();
        while (it.hasNext()) {
            C1864jG.o000o00O(it.next(), f);
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        setAlpha(z ? 1.0f : 0.6f);
    }

    public final void setEntries(int i) {
        String[] stringArray = getResources().getStringArray(i);
        C4897ooooo0.OooO0oo(stringArray, "resources.getStringArray(stringArrayId)");
        setEntries(stringArray);
    }

    public final void setLayoutHeight(int i) {
        this.Oooo00o = i;
    }

    public final void setLayoutId(int i) {
        this.Oooo0O0 = i;
    }

    public final void setLayoutWidth(int i) {
        this.Oooo0 = i;
    }

    public final void setNumEntries(int i) {
        this.Oooo0OO = i;
    }

    public final void setPrepareDecorator(@InterfaceC1993ka Zz.InterfaceC1249OooO0Oo interfaceC1249OooO0Oo) {
        C4897ooooo0.OooOOo0(interfaceC1249OooO0Oo, "<set-?>");
        this.Oooo0o0 = interfaceC1249OooO0Oo;
    }

    public final void setSeparatorColor(int i) {
        this.OooOoOO = i;
    }

    public final void setSeparatorVisible(boolean z) {
        this.OooOoo0 = z;
    }

    public final void setTextSize(float f) {
        this.OooOoo = f;
    }

    public final void setToggleElevation(float f) {
        this.OooOooO = f;
    }

    public final void setToggleHeight(float f) {
        this.Oooo000 = f;
    }

    public final void setToggleMargin(float f) {
        this.OooOooo = f;
    }

    public final void setToggleWidth(float f) {
        this.Oooo00O = f;
    }

    public final void setUncheckedBackgroundColor(int i) {
        this.OooOo = i;
    }

    public final void setUncheckedBorderColor(int i) {
        this.OooOoO0 = i;
    }

    public final void setUncheckedDecorator(@InterfaceC0687Ja Zz.InterfaceC1250OooO0o0 interfaceC1250OooO0o0) {
        this.Oooo0oO = interfaceC1250OooO0o0;
    }

    public final void setUncheckedTextColor(int i) {
        this.OooOoO = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2709o0OO0o0o(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
        super(context, attributeSet);
        C4897ooooo0.OooOOo0(context, "context");
        OooO0O0 oooO0O0 = o0OoOo0;
        this.OooOoo0 = oooO0O0.Ooooo0o();
        this.OooOooO = oooO0O0.OooooOo();
        this.Oooo00o = oooO0O0.OoooOOo();
        this.Oooo0 = oooO0O0.OoooOoO();
        this.Oooo0O0 = oooO0O0.OoooOo0();
        this.Oooo0OO = oooO0O0.OoooOoo();
        this.Oooo0o0 = oooO0O0.o000oOoO();
        this.Oooo0oo = new ArrayList<>();
        if (attributeSet == null) {
            throw new RuntimeException("AttributeSet is null!");
        }
        OooOooo();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1495dk.OooOOO.o00OO0O, 0, 0);
        try {
            this.OooOOoo = typedArrayObtainStyledAttributes.getColor(C1495dk.OooOOO.o00OOO00, C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooO0O()));
            this.OooOo00 = typedArrayObtainStyledAttributes.getColor(C1495dk.OooOOO.o00OOO0, C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooO()));
            this.OooOo0 = typedArrayObtainStyledAttributes.getColor(C1495dk.OooOOO.o00OOO0O, C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooOO0()));
            this.OooOo0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1495dk.OooOOO.oo0O, (int) C1669gF.OooO00o(context, oooO0O0.OoooO00()));
            this.OooOo0o = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1495dk.OooOOO.o00OO, (int) C1669gF.OooO00o(context, oooO0O0.OoooO0()));
            setEnabled(typedArrayObtainStyledAttributes.getBoolean(C1495dk.OooOOO.o00OO0OO, oooO0O0.OoooOOO()));
            this.OooOo = typedArrayObtainStyledAttributes.getColor(C1495dk.OooOOO.o00OOoo, C3284oO0O0oO.OooO0oO(context, oooO0O0.OoooooO()));
            this.OooOoO0 = typedArrayObtainStyledAttributes.getColor(C1495dk.OooOOO.o00OOooO, C3284oO0O0oO.OooO0oO(context, oooO0O0.Ooooooo()));
            this.OooOoO = typedArrayObtainStyledAttributes.getColor(C1495dk.OooOOO.o00OOooo, C3284oO0O0oO.OooO0oO(context, oooO0O0.o0OoOo0()));
            this.OooOoOO = typedArrayObtainStyledAttributes.getColor(C1495dk.OooOOO.o00OOO, C3284oO0O0oO.OooO0oO(context, oooO0O0.Ooooo00()));
            this.OooOoo0 = typedArrayObtainStyledAttributes.getBoolean(C1495dk.OooOOO.o00OOOO0, oooO0O0.Ooooo0o());
            this.OooOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1495dk.OooOOO.o00OO0o0, (int) C1669gF.OooO00o(context, oooO0O0.OooooO0()));
            this.OooOooO = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1495dk.OooOOO.o0o0Oo, (int) C1669gF.OooO00o(context, oooO0O0.OooooOo()));
            int i = C1495dk.OooOOO.o00OOOo;
            Context context2 = getContext();
            C4897ooooo0.OooO0oo(context2, "getContext()");
            this.OooOooo = typedArrayObtainStyledAttributes.getDimension(i, C1669gF.OooO00o(context2, oooO0O0.OooooOO()));
            int i2 = C1495dk.OooOOO.o00OOOo0;
            Context context3 = getContext();
            C4897ooooo0.OooO0oo(context3, "getContext()");
            this.Oooo000 = typedArrayObtainStyledAttributes.getDimension(i2, C1669gF.OooO00o(context3, oooO0O0.Oooooo0()));
            int i3 = C1495dk.OooOOO.o00OOOoO;
            Context context4 = getContext();
            C4897ooooo0.OooO0oo(context4, "getContext()");
            this.Oooo00O = typedArrayObtainStyledAttributes.getDimension(i3, C1669gF.OooO00o(context4, oooO0O0.Oooooo()));
            this.Oooo00o = typedArrayObtainStyledAttributes.getLayoutDimension(C1495dk.OooOOO.o00OO0oo, oooO0O0.OoooOOo());
            this.Oooo0 = typedArrayObtainStyledAttributes.getLayoutDimension(C1495dk.OooOOO.o00OO0oO, oooO0O0.OoooOoO());
            CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(C1495dk.OooOOO.o00OO0o);
            if (textArray == null || textArray.length == 0) {
                ArrayList arrayList = new ArrayList();
                String string = typedArrayObtainStyledAttributes.getString(C1495dk.OooOOO.o00OOOOo);
                String string2 = typedArrayObtainStyledAttributes.getString(C1495dk.OooOOO.oOooo0o);
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    arrayList.add(string);
                    String string3 = typedArrayObtainStyledAttributes.getString(C1495dk.OooOOO.o00OOOO);
                    if (!TextUtils.isEmpty(string3)) {
                        arrayList.add(string3);
                    }
                    arrayList.add(string2);
                    setEntries(arrayList);
                }
            } else {
                setEntries(textArray);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setEntries(@InterfaceC1993ka List<String> list) {
        C4897ooooo0.OooOOo0(list, "entries");
        Oooo00O(C1495dk.OooO.Oooo0o0, list.size(), new C2710OooO0Oo(list), new OooO0OO(), new C2711OooO0o0());
    }

    public final void setEntries(@InterfaceC1993ka CharSequence[] charSequenceArr) {
        C4897ooooo0.OooOOo0(charSequenceArr, "entries");
        ArrayList arrayList = new ArrayList();
        for (CharSequence charSequence : charSequenceArr) {
            arrayList.add(charSequence.toString());
        }
        setEntries(arrayList);
    }

    public final void setEntries(@InterfaceC1993ka String[] strArr) {
        C4897ooooo0.OooOOo0(strArr, "entries");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str);
        }
        setEntries(arrayList);
    }
}
