package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class O1 extends RecyclerView.OooOOOO {
    public static final int OooO = 0;
    public static final int OooOO0 = 1;
    public static final int OooOO0O = C1293ak.OooOOO.oO0oO00;

    @InterfaceC1485da
    public Drawable OooO00o;
    public int OooO0O0;

    @InterfaceC3158oO0000O
    public int OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public boolean OooO0oO;
    public final Rect OooO0oo;

    public O1(@InterfaceC1485da Context context, int i) {
        this(context, null, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    public void OooO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        if (this.OooO0Oo == 1) {
            OooOOO0(canvas, recyclerView);
        } else {
            OooOO0o(canvas, recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    public void OooO0oO(@InterfaceC1485da Rect rect, @InterfaceC1485da View view, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        rect.set(0, 0, 0, 0);
        if (OooOooo(recyclerView, view)) {
            if (this.OooO0Oo == 1) {
                rect.bottom = this.OooO0O0;
            } else if (C5013qH.OooOOoo(recyclerView)) {
                rect.left = this.OooO0O0;
            } else {
                rect.right = this.OooO0O0;
            }
        }
    }

    public final void OooOO0o(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView) {
        int height;
        int paddingTop;
        int i;
        int i2;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i3 = paddingTop + this.OooO0o0;
        int i4 = height - this.OooO0o;
        boolean zOooOOoo = C5013qH.OooOOoo(recyclerView);
        int childCount = recyclerView.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = recyclerView.getChildAt(i5);
            if (OooOooo(recyclerView, childAt)) {
                recyclerView.getLayoutManager().Ooooo0o(childAt, this.OooO0oo);
                int iRound = Math.round(childAt.getTranslationX());
                Rect rect = this.OooO0oo;
                if (zOooOOoo) {
                    i2 = rect.left + iRound;
                    i = this.OooO0O0 + i2;
                } else {
                    i = iRound + rect.right;
                    i2 = i - this.OooO0O0;
                }
                this.OooO00o.setBounds(i2, i3, i, i4);
                this.OooO00o.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.OooO00o.draw(canvas);
            }
        }
        canvas.restore();
    }

    @InterfaceC3158oO0000O
    public int OooOOO() {
        return this.OooO0OO;
    }

    public final void OooOOO0(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        boolean zOooOOoo = C5013qH.OooOOoo(recyclerView);
        int i = paddingLeft + (zOooOOoo ? this.OooO0o : this.OooO0o0);
        int i2 = width - (zOooOOoo ? this.OooO0o0 : this.OooO0o);
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            if (OooOooo(recyclerView, childAt)) {
                recyclerView.getLayoutManager().Ooooo0o(childAt, this.OooO0oo);
                int iRound = this.OooO0oo.bottom + Math.round(childAt.getTranslationY());
                this.OooO00o.setBounds(i, iRound - this.OooO0O0, i2, iRound);
                this.OooO00o.setAlpha(Math.round(childAt.getAlpha() * 255.0f));
                this.OooO00o.draw(canvas);
            }
        }
        canvas.restore();
    }

    @InterfaceC5553yi
    public int OooOOOO() {
        return this.OooO0o;
    }

    @InterfaceC5553yi
    public int OooOOOo() {
        return this.OooO0o0;
    }

    public int OooOOo() {
        return this.OooO0Oo;
    }

    @InterfaceC5553yi
    public int OooOOo0() {
        return this.OooO0O0;
    }

    public boolean OooOOoo() {
        return this.OooO0oO;
    }

    public void OooOo(@InterfaceC5553yi int i) {
        this.OooO0o0 = i;
    }

    public void OooOo0(@InterfaceC1485da Context context, @InterfaceC4555ooOOOOoo int i) {
        OooOo00(C3284oO0O0oO.OooO0oO(context, i));
    }

    public void OooOo00(@InterfaceC3158oO0000O int i) {
        this.OooO0OO = i;
        Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(this.OooO00o);
        this.OooO00o = drawableOooOOo;
        C3603oOOOOoO.OooOOO(drawableOooOOo, i);
    }

    public void OooOo0O(@InterfaceC5553yi int i) {
        this.OooO0o = i;
    }

    public void OooOo0o(@InterfaceC1485da Context context, @InterfaceC3522oOO0o0oo int i) {
        OooOo0O(context.getResources().getDimensionPixelOffset(i));
    }

    public void OooOoO(@InterfaceC5553yi int i) {
        this.OooO0O0 = i;
    }

    public void OooOoO0(@InterfaceC1485da Context context, @InterfaceC3522oOO0o0oo int i) {
        OooOo(context.getResources().getDimensionPixelOffset(i));
    }

    public void OooOoOO(@InterfaceC1485da Context context, @InterfaceC3522oOO0o0oo int i) {
        OooOoO(context.getResources().getDimensionPixelSize(i));
    }

    public void OooOoo(int i) {
        if (i == 0 || i == 1) {
            this.OooO0Oo = i;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i + ". It should be either HORIZONTAL or VERTICAL");
    }

    public void OooOoo0(boolean z) {
        this.OooO0oO = z;
    }

    public boolean OooOooO(int i, @InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
        return true;
    }

    public final boolean OooOooo(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view) {
        int iO0ooOO0 = recyclerView.o0ooOO0(view);
        RecyclerView.AbstractC0314OooO0oo adapter = recyclerView.getAdapter();
        boolean z = adapter != null && iO0ooOO0 == adapter.OooO0oO() - 1;
        if (iO0ooOO0 != -1) {
            return (!z || this.OooO0oO) && OooOooO(iO0ooOO0, adapter);
        }
        return false;
    }

    public O1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0OO0o, i);
    }

    public O1(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        this.OooO0oo = new Rect();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context, attributeSet, C1293ak.OooOOOO.oOOOO0OO, i, OooOO0O, new int[0]);
        this.OooO0OO = C1795i5.OooO00o(context, typedArrayOooOO0O, C1293ak.OooOOOO.oOOOO000).getDefaultColor();
        this.OooO0O0 = typedArrayOooOO0O.getDimensionPixelSize(C1293ak.OooOOOO.oOOOO00O, context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0OOooO));
        this.OooO0o0 = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.oOOOoo00, 0);
        this.OooO0o = typedArrayOooOO0O.getDimensionPixelOffset(C1293ak.OooOOOO.oOOOO00, 0);
        this.OooO0oO = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOOOO00o, true);
        typedArrayOooOO0O.recycle();
        this.OooO00o = new ShapeDrawable();
        OooOo00(this.OooO0OO);
        OooOoo(i2);
    }
}
