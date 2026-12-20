package androidx.recyclerview.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class OooOO0 extends RecyclerView.OooOOOO {
    public static final int OooO0Oo = 0;
    public static final String OooO0o = "DividerItem";
    public static final int OooO0o0 = 1;
    public static final int[] OooO0oO = {R.attr.listDivider};
    public Drawable OooO00o;
    public int OooO0O0;
    public final Rect OooO0OO = new Rect();

    @SuppressLint({"UnknownNullness"})
    public OooOO0(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(OooO0oO);
        this.OooO00o = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        OooOOOo(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    @SuppressLint({"UnknownNullness"})
    public void OooO(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (recyclerView.getLayoutManager() == null || this.OooO00o == null) {
            return;
        }
        if (this.OooO0O0 == 1) {
            OooOOO0(canvas, recyclerView);
        } else {
            OooOO0o(canvas, recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
    @SuppressLint({"UnknownNullness"})
    public void OooO0oO(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO) {
        Drawable drawable = this.OooO00o;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.OooO0O0 == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    public final void OooOO0o(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.getLayoutManager().Ooooo0o(childAt, this.OooO0OO);
            int iRound = this.OooO0OO.right + Math.round(childAt.getTranslationX());
            this.OooO00o.setBounds(iRound - this.OooO00o.getIntrinsicWidth(), paddingTop, iRound, height);
            this.OooO00o.draw(canvas);
        }
        canvas.restore();
    }

    @InterfaceC0711Ka
    public Drawable OooOOO() {
        return this.OooO00o;
    }

    public final void OooOOO0(Canvas canvas, RecyclerView recyclerView) {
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
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.oo0o0Oo(childAt, this.OooO0OO);
            int iRound = this.OooO0OO.bottom + Math.round(childAt.getTranslationY());
            this.OooO00o.setBounds(paddingLeft, iRound - this.OooO00o.getIntrinsicHeight(), width, iRound);
            this.OooO00o.draw(canvas);
        }
        canvas.restore();
    }

    public void OooOOOO(@InterfaceC1485da Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.OooO00o = drawable;
    }

    public void OooOOOo(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.OooO0O0 = i;
    }
}
