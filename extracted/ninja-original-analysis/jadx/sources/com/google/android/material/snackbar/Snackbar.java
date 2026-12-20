package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ninja.engine.C1293ak;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC2888o0o00O0o;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.InterfaceC4561ooOOOoOo;

/* JADX INFO: loaded from: classes.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {
    public static final int[] OoooOOO;
    public static final int[] OoooOOo;

    @InterfaceC0711Ka
    public final AccessibilityManager OoooO;
    public boolean OoooOO0;

    @InterfaceC0711Ka
    public BaseTransientBottomBar.AbstractC0422OooOOoo<Snackbar> o000oOoO;

    public static class OooO00o extends BaseTransientBottomBar.AbstractC0422OooOOoo<Snackbar> {
        public static final int OooO = 3;
        public static final int OooO0o = 0;
        public static final int OooO0oO = 1;
        public static final int OooO0oo = 2;
        public static final int OooOO0 = 4;

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC0422OooOOoo
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public void OooO00o(Snackbar snackbar, int i) {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC0422OooOOoo
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(Snackbar snackbar) {
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public static final class SnackbarLayout extends BaseTransientBottomBar.C0425OooOo0o {
        public SnackbarLayout(Context context) {
            super(context);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C0425OooOo0o, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C0425OooOo0o, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(@InterfaceC0711Ka Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C0425OooOo0o, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(@InterfaceC0711Ka Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C0425OooOo0o, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C0425OooOo0o, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C0425OooOo0o, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C0425OooOo0o, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(@InterfaceC0711Ka View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    static {
        int i = C1293ak.OooO0OO.oO00Oo;
        OoooOOO = new int[]{i};
        OoooOOo = new int[]{i, C1293ak.OooO0OO.oO00OoO};
    }

    public Snackbar(@InterfaceC1485da Context context, @InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC1485da InterfaceC4561ooOOOoOo interfaceC4561ooOOOoOo) {
        super(context, viewGroup, view, interfaceC4561ooOOOoOo);
        this.OoooO = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    @InterfaceC1485da
    public static Snackbar o000000(@InterfaceC1485da View view, @InterfaceC1513dw int i, int i2) {
        return o000000O(view, view.getResources().getText(i), i2);
    }

    @InterfaceC1485da
    public static Snackbar o000000O(@InterfaceC1485da View view, @InterfaceC1485da CharSequence charSequence, int i) {
        return o000000o(null, view, charSequence, i);
    }

    @InterfaceC1485da
    public static Snackbar o000000o(@InterfaceC0711Ka Context context, @InterfaceC1485da View view, @InterfaceC1485da CharSequence charSequence, int i) {
        ViewGroup viewGroupO0ooOOo = o0ooOOo(view);
        if (viewGroupO0ooOOo == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroupO0ooOOo.getContext();
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(oo0o0Oo(context) ? C1293ak.OooOO0O.o000000o : C1293ak.OooOO0O.Oooo00O, viewGroupO0ooOOo, false);
        Snackbar snackbar = new Snackbar(context, viewGroupO0ooOOo, snackbarContentLayout, snackbarContentLayout);
        snackbar.o0000O00(charSequence);
        snackbar.Oooooo(i);
        return snackbar;
    }

    @InterfaceC1485da
    public static Snackbar o000OOo(@InterfaceC1485da Context context, @InterfaceC1485da View view, @InterfaceC1485da CharSequence charSequence, int i) {
        return o000000o(context, view, charSequence, i);
    }

    @Deprecated
    public static boolean o0OO00O(@InterfaceC1485da Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(OoooOOO);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    @InterfaceC0711Ka
    public static ViewGroup o0ooOOo(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    public static boolean oo0o0Oo(@InterfaceC1485da Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(OoooOOo);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void OooOoOO() {
        super.OooOoOO();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public int Oooo00o() {
        int iOooo00o = super.Oooo00o();
        if (iOooo00o == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return this.OoooO.getRecommendedTimeoutMillis(iOooo00o, (this.OoooOO0 ? 4 : 0) | 3);
        }
        if (this.OoooOO0 && this.OoooO.isTouchExplorationEnabled()) {
            return -2;
        }
        return iOooo00o;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public boolean OoooO0O() {
        return super.OoooO0O();
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o0000(@InterfaceC1513dw int i) {
        return o0000O00(Oooo00O().getText(i));
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o00000(@InterfaceC1513dw int i, View.OnClickListener onClickListener) {
        return o00000O0(Oooo00O().getText(i), onClickListener);
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o00000O(@InterfaceC3158oO0000O int i) {
        o0ooOoO().setTextColor(i);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o00000O0(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka final View.OnClickListener onClickListener) {
        Button buttonO0ooOoO = o0ooOoO();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            buttonO0ooOoO.setVisibility(8);
            buttonO0ooOoO.setOnClickListener(null);
            this.OoooOO0 = false;
        } else {
            this.OoooOO0 = true;
            buttonO0ooOoO.setVisibility(0);
            buttonO0ooOoO.setText(charSequence);
            buttonO0ooOoO.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.Qt
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.o0O0O00(onClickListener, view);
                }
            });
        }
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o00000OO(ColorStateList colorStateList) {
        o0ooOoO().setTextColor(colorStateList);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o00000Oo(@InterfaceC3158oO0000O int i) {
        return o00000o0(ColorStateList.valueOf(i));
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o00000o0(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooO.setBackgroundTintList(colorStateList);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    @Deprecated
    public Snackbar o00000oO(@InterfaceC0711Ka OooO00o oooO00o) {
        BaseTransientBottomBar.AbstractC0422OooOOoo<Snackbar> abstractC0422OooOOoo = this.o000oOoO;
        if (abstractC0422OooOOoo != null) {
            Ooooo00(abstractC0422OooOOoo);
        }
        if (oooO00o != null) {
            OooOo0(oooO00o);
        }
        this.o000oOoO = oooO00o;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o00000oo(@InterfaceC3525oOO0oO00 int i) {
        o0OOO0o().setMaxInlineActionWidth(i);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o0000O0(int i) {
        o0Oo0oo().setMaxLines(i);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o0000O00(@InterfaceC1485da CharSequence charSequence) {
        o0Oo0oo().setText(charSequence);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o0000Ooo(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooO.setBackgroundTintMode(mode);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o0000oO(ColorStateList colorStateList) {
        o0Oo0oo().setTextColor(colorStateList);
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public Snackbar o0000oo(@InterfaceC3158oO0000O int i) {
        o0Oo0oo().setTextColor(i);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void o00O0O() {
        super.o00O0O();
    }

    public final /* synthetic */ void o0O0O00(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        OooOoo0(1);
    }

    public final SnackbarContentLayout o0OOO0o() {
        return (SnackbarContentLayout) this.OooO.getChildAt(0);
    }

    public final TextView o0Oo0oo() {
        return o0OOO0o().getMessageView();
    }

    public final Button o0ooOoO() {
        return o0OOO0o().getActionView();
    }
}
