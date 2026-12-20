package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5301uk extends ConstraintLayout {
    public static final String Ooooo0o = "skip";
    public static final int OooooO0 = 1;
    public static final int OooooOO = 2;
    public static final float OooooOo = 0.66f;
    public final Runnable OoooOoO;
    public int OoooOoo;
    public C1851j5 Ooooo00;

    public C5301uk(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static boolean OoooO0(View view) {
        return Ooooo0o.equals(view.getTag());
    }

    @InterfaceC3525oOO0oO00
    public int Oooo() {
        return this.OoooOoo;
    }

    public final void Oooo0o(List<View> list, androidx.constraintlayout.widget.OooO0o oooO0o, int i) {
        Iterator<View> it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            oooO0o.Oooo0o(it.next().getId(), C1293ak.C1297OooO0oo.o00000O, i, size);
            size += 360.0f / list.size();
        }
    }

    public final Drawable Oooo0oO() {
        C1851j5 c1851j5 = new C1851j5();
        this.Ooooo00 = c1851j5;
        c1851j5.o00O0O(new C5490xl(0.5f));
        this.Ooooo00.o00o0O(ColorStateList.valueOf(-1));
        return this.Ooooo00;
    }

    @InterfaceC3525oOO0oO00
    public int Oooo0oo(int i) {
        return i == 2 ? Math.round(this.OoooOoo * 0.66f) : this.OoooOoo;
    }

    public final void OoooO() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.OoooOoO);
            handler.post(this.OoooOoO);
        }
    }

    public void OoooO00(@InterfaceC3525oOO0oO00 int i) {
        this.OoooOoo = i;
        OoooO0O();
    }

    public void OoooO0O() {
        androidx.constraintlayout.widget.OooO0o oooO0o = new androidx.constraintlayout.widget.OooO0o();
        oooO0o.Oooo00o(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != C1293ak.C1297OooO0oo.o00000O && !OoooO0(childAt)) {
                int i2 = (Integer) childAt.getTag(C1293ak.C1297OooO0oo.o00O00o);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            Oooo0o((List) entry.getValue(), oooO0o, Oooo0oo(((Integer) entry.getKey()).intValue()));
        }
        oooO0o.OooOOo(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(C1864jG.OooOooO());
        }
        OoooO();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        OoooO0O();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        OoooO();
    }

    @Override // android.view.View
    public void setBackgroundColor(@InterfaceC3158oO0000O int i) {
        this.Ooooo00.o00o0O(ColorStateList.valueOf(i));
    }

    public C5301uk(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C5301uk(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(C1293ak.OooOO0O.Oooooo0, this);
        C1864jG.o000OoOo(this, Oooo0oO());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.oOoOOooo, i, 0);
        this.OoooOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(C1293ak.OooOOOO.oOoOo000, 0);
        this.OoooOoO = new Runnable() { // from class: com.ninja.engine.tk
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OoooO0O();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
