package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class L7 extends AbstractC2709o0OO0o0o {
    public ArrayList<Integer> o00O0O;

    @InterfaceC0687Ja
    public OooO00o ooOO;

    public interface OooO00o {
        void OooO00o(int i, boolean z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
        super(context, attributeSet);
        C4897ooooo0.OooOOo0(context, "context");
        this.o00O0O = new ArrayList<>();
    }

    @Override // com.ninja.engine.Zz.OooO0O0
    public void OooO00o(@InterfaceC1993ka Zz zz) {
        C4897ooooo0.OooOOo0(zz, "button");
        if (isEnabled()) {
            int iIndexOf = getButtons().indexOf(zz);
            if (zz.OooO0Oo()) {
                zz.OooO0o();
                this.o00O0O.remove(Integer.valueOf(iIndexOf));
            } else {
                zz.OooO0O0();
                this.o00O0O.add(Integer.valueOf(iIndexOf));
            }
            Collections.sort(this.o00O0O);
            OooOoo0();
            OooO00o oooO00o = this.ooOO;
            if (oooO00o != null) {
                oooO00o.OooO00o(iIndexOf, zz.OooO0Oo());
            }
        }
    }

    @Override // com.ninja.engine.AbstractC2709o0OO0o0o
    public void OooOoo() {
        setCheckedPositions(new ArrayList(this.o00O0O));
        OooOoo0();
    }

    @InterfaceC1993ka
    public final List<Integer> getCheckedPositions() {
        return this.o00O0O;
    }

    @InterfaceC0687Ja
    public final OooO00o getOnChangeListener() {
        return this.ooOO;
    }

    public final void setCheckedPositions(@InterfaceC1993ka List<Integer> list) {
        C4897ooooo0.OooOOo0(list, "checkedPositions");
        this.o00O0O.clear();
        this.o00O0O.addAll(list);
        for (C4615ooOo0Oo c4615ooOo0Oo : C3124o0ooooo0.o00oooOo(getButtons())) {
            int iOooO00o = c4615ooOo0Oo.OooO00o();
            Zz zz = (Zz) c4615ooOo0Oo.OooO0O0();
            if (list.contains(Integer.valueOf(iOooO00o))) {
                zz.OooO0O0();
            } else {
                zz.OooO0o();
            }
        }
        OooOoo0();
    }

    public final void setOnChangeListener(@InterfaceC0687Ja OooO00o oooO00o) {
        this.ooOO = oooO00o;
    }
}
