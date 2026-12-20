package com.ninja.engine;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.uA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C5270uA {
    public static final String OooO0oo = "TooltipPopup";
    public final Context OooO00o;
    public final View OooO0O0;
    public final TextView OooO0OO;
    public final WindowManager.LayoutParams OooO0Oo;
    public final int[] OooO0o;
    public final Rect OooO0o0;
    public final int[] OooO0oO;

    public C5270uA(@InterfaceC1485da Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.OooO0Oo = layoutParams;
        this.OooO0o0 = new Rect();
        this.OooO0o = new int[2];
        this.OooO0oO = new int[2];
        this.OooO00o = context;
        View viewInflate = LayoutInflater.from(context).inflate(C5554yj.OooOO0.OooOoo0, (ViewGroup) null);
        this.OooO0O0 = viewInflate;
        this.OooO0OO = (TextView) viewInflate.findViewById(C5554yj.C5557OooO0oO.Oooo0);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = C5118rg.OooO0o0;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = C5554yj.C5559OooOO0o.OooO0o0;
        layoutParams.flags = 24;
    }

    public static View OooO0O0(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    public final void OooO00o(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int height;
        int i3;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.OooO00o.getResources().getDimensionPixelOffset(C5554yj.C5556OooO0o0.o0000O00);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.OooO00o.getResources().getDimensionPixelOffset(C5554yj.C5556OooO0o0.o0000);
            height = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.OooO00o.getResources().getDimensionPixelOffset(z ? C5554yj.C5556OooO0o0.o0000O0 : C5554yj.C5556OooO0o0.o0000oO);
        View viewOooO0O0 = OooO0O0(view);
        if (viewOooO0O0 == null) {
            return;
        }
        viewOooO0O0.getWindowVisibleDisplayFrame(this.OooO0o0);
        Rect rect = this.OooO0o0;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.OooO00o.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", C0524Dm.OooO0OO);
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.OooO0o0.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewOooO0O0.getLocationOnScreen(this.OooO0oO);
        view.getLocationOnScreen(this.OooO0o);
        int[] iArr = this.OooO0o;
        int i4 = iArr[0];
        int[] iArr2 = this.OooO0oO;
        int i5 = i4 - iArr2[0];
        iArr[0] = i5;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i5 + i) - (viewOooO0O0.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.OooO0O0.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.OooO0O0.getMeasuredHeight();
        int i6 = this.OooO0o[1];
        int i7 = ((i3 + i6) - dimensionPixelOffset3) - measuredHeight;
        int i8 = i6 + height + dimensionPixelOffset3;
        if (!z ? measuredHeight + i8 <= this.OooO0o0.height() : i7 < 0) {
            layoutParams.y = i7;
        } else {
            layoutParams.y = i8;
        }
    }

    public void OooO0OO() {
        if (OooO0Oo()) {
            ((WindowManager) this.OooO00o.getSystemService("window")).removeView(this.OooO0O0);
        }
    }

    public boolean OooO0Oo() {
        return this.OooO0O0.getParent() != null;
    }

    public void OooO0o0(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (OooO0Oo()) {
            OooO0OO();
        }
        this.OooO0OO.setText(charSequence);
        OooO00o(view, i, i2, z, this.OooO0Oo);
        ((WindowManager) this.OooO00o.getSystemService("window")).addView(this.OooO0O0, this.OooO0Oo);
    }
}
