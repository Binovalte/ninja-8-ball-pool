package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class Yz extends AbstractC2709o0OO0o0o {

    @InterfaceC0687Ja
    public OooO00o o00O0O;

    @InterfaceC0687Ja
    public Integer ooOO;

    public interface OooO00o {
        void OooO00o(int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Yz(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
        super(context, attributeSet);
        C4897ooooo0.OooOOo0(context, "context");
    }

    @Override // com.ninja.engine.Zz.OooO0O0
    public void OooO00o(@InterfaceC1993ka Zz zz) {
        C4897ooooo0.OooOOo0(zz, "button");
        if (zz.OooO0Oo() || !isEnabled()) {
            return;
        }
        if (this.ooOO != null) {
            ArrayList<Zz> buttons = getButtons();
            Integer num = this.ooOO;
            if (num == null) {
                C4897ooooo0.Oooo0o0();
            }
            buttons.get(num.intValue()).OooO0o();
        }
        this.ooOO = Integer.valueOf(getButtons().indexOf(zz));
        zz.OooO0O0();
        OooOoo0();
        OooO00o oooO00o = this.o00O0O;
        if (oooO00o != null) {
            Integer num2 = this.ooOO;
            if (num2 == null) {
                C4897ooooo0.Oooo0o0();
            }
            oooO00o.OooO00o(num2.intValue());
        }
    }

    @Override // com.ninja.engine.AbstractC2709o0OO0o0o
    public void OooOoo() {
        if (this.ooOO != null) {
            ArrayList<Zz> buttons = getButtons();
            Integer num = this.ooOO;
            if (num == null) {
                C4897ooooo0.Oooo0o0();
            }
            Zz zz = buttons.get(num.intValue());
            zz.OooO0O0();
            zz.setClickable(false);
        }
        OooOoo0();
    }

    public final int getCheckedPosition() {
        Integer num = this.ooOO;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @InterfaceC0687Ja
    public final OooO00o getOnChangeListener() {
        return this.o00O0O;
    }

    public final void setCheckedPosition(int i) {
        this.ooOO = Integer.valueOf(i);
        for (C4615ooOo0Oo c4615ooOo0Oo : C3124o0ooooo0.o00oooOo(getButtons())) {
            int iOooO00o = c4615ooOo0Oo.OooO00o();
            Zz zz = (Zz) c4615ooOo0Oo.OooO0O0();
            if (i == iOooO00o) {
                zz.OooO0O0();
            } else {
                zz.OooO0o();
            }
        }
        OooOoo0();
    }

    public final void setOnChangeListener(@InterfaceC0687Ja OooO00o oooO00o) {
        this.o00O0O = oooO00o;
    }

    @InterfaceC0687Ja
    /* JADX INFO: renamed from: getCheckedPosition, reason: collision with other method in class */
    public final Integer m0getCheckedPosition() {
        return this.ooOO;
    }

    public final void setCheckedPosition(@InterfaceC0687Ja Integer num) {
        this.ooOO = num;
    }
}
