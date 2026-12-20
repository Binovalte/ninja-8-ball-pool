package com.ninja.engine;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TableRow;
import com.yworks.util.annotation.Obfuscation;

/* JADX INFO: loaded from: classes2.dex */
@Obfuscation(applyToMembers = false)
public class UT extends TableRow implements View.OnClickListener, View.OnLongClickListener {
    public VT OooOOoo;

    public UT(@InterfaceC1485da Context context) {
        super(context);
        OooO00o();
    }

    public final void OooO00o() {
        super.setOnClickListener(this);
        super.setOnLongClickListener(this);
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(9.0f);
        gradientDrawable.setColor(-1726899713);
        gradientDrawable.setStroke(2, -15654315);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(5.0f);
        gradientDrawable2.setStroke(2, -15654349);
        stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawable2);
        setBackground(stateListDrawable);
    }

    public void OooO0O0(VT vt) {
        this.OooOOoo = vt;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        VT vt = this.OooOOoo;
        VT.OooO00o oooO00o = vt.OooOo00;
        if (oooO00o != null) {
            oooO00o.OooO00o(view, vt.indexOfChild(this));
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        VT vt = this.OooOOoo;
        VT.OooO0O0 oooO0O0 = vt.OooOo0;
        if (oooO0O0 == null) {
            return false;
        }
        oooO0O0.OooO00o(view, vt.indexOfChild(this));
        return true;
    }

    public UT(@InterfaceC1485da Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        OooO00o();
    }
}
