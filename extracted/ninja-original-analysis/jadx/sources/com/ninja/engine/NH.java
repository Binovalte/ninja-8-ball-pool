package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
@SuppressLint({"AppCompatCustomView"})
public class NH extends ImageButton {
    public int OooOOoo;

    public NH(Context context) {
        this(context, null);
    }

    public final void OooO0OO(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.OooOOoo = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.OooOOoo;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        OooO0OO(i, true);
    }

    public NH(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NH(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = getVisibility();
    }
}
