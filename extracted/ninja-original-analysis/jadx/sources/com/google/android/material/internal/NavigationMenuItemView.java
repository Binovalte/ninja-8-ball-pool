package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.C0179OooO0oo;
import androidx.appcompat.view.menu.OooOO0O;
import androidx.appcompat.widget.C0197OooO0Oo;
import com.ninja.engine.C0752Lm;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C4181oo00oo00;
import com.ninja.engine.C4945pA;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3525oOO0oO00;
import com.ninja.engine.Ny;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class NavigationMenuItemView extends C4181oo00oo00 implements OooOO0O.OooO00o {
    public static final int[] o0OoOo0 = {R.attr.state_checked};
    public int OoooOoO;
    public boolean OoooOoo;
    public boolean Ooooo00;
    public boolean Ooooo0o;
    public final CheckedTextView OooooO0;
    public FrameLayout OooooOO;
    public C0179OooO0oo OooooOo;
    public boolean Oooooo;
    public ColorStateList Oooooo0;
    public Drawable OoooooO;
    public final C0918OoooOOo Ooooooo;

    public class OooO00o extends C0918OoooOOo {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o0000o(NavigationMenuItemView.this.Ooooo00);
        }
    }

    public NavigationMenuItemView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private void setActionView(@InterfaceC0711Ka View view) {
        if (view != null) {
            if (this.OooooOO == null) {
                this.OooooOO = (FrameLayout) ((ViewStub) findViewById(C1293ak.C1297OooO0oo.o0000o0o)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.OooooOO.removeAllViews();
            this.OooooOO.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0O0(boolean z, char c) {
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0Oo() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0o() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0oO(@InterfaceC1485da C0179OooO0oo c0179OooO0oo, int i) {
        this.OooooOo = c0179OooO0oo;
        if (c0179OooO0oo.getItemId() > 0) {
            setId(c0179OooO0oo.getItemId());
        }
        setVisibility(c0179OooO0oo.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            C1864jG.o000OoOo(this, Oooo00O());
        }
        setCheckable(c0179OooO0oo.isCheckable());
        setChecked(c0179OooO0oo.isChecked());
        setEnabled(c0179OooO0oo.isEnabled());
        setTitle(c0179OooO0oo.getTitle());
        setIcon(c0179OooO0oo.getIcon());
        setActionView(c0179OooO0oo.getActionView());
        setContentDescription(c0179OooO0oo.getContentDescription());
        C4945pA.OooO00o(this, c0179OooO0oo.getTooltipText());
        Oooo000();
    }

    public void Oooo0() {
        FrameLayout frameLayout = this.OooooOO;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.OooooO0.setCompoundDrawables(null, null, null, null);
    }

    public final void Oooo000() {
        C0197OooO0Oo.OooO0O0 oooO0O0;
        int i;
        if (Oooo0O0()) {
            this.OooooO0.setVisibility(8);
            FrameLayout frameLayout = this.OooooOO;
            if (frameLayout == null) {
                return;
            }
            oooO0O0 = (C0197OooO0Oo.OooO0O0) frameLayout.getLayoutParams();
            i = -1;
        } else {
            this.OooooO0.setVisibility(0);
            FrameLayout frameLayout2 = this.OooooOO;
            if (frameLayout2 == null) {
                return;
            }
            oooO0O0 = (C0197OooO0Oo.OooO0O0) frameLayout2.getLayoutParams();
            i = -2;
        }
        ((LinearLayout.LayoutParams) oooO0O0).width = i;
        this.OooooOO.setLayoutParams(oooO0O0);
    }

    @InterfaceC0711Ka
    public final StateListDrawable Oooo00O() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(C5554yj.OooO0O0.o00000, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(o0OoOo0, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    public void Oooo00o(@InterfaceC1485da C0179OooO0oo c0179OooO0oo, boolean z) {
        this.Ooooo0o = z;
        OooO0oO(c0179OooO0oo, 0);
    }

    public final boolean Oooo0O0() {
        return this.OooooOo.getTitle() == null && this.OooooOo.getIcon() == null && this.OooooOo.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public C0179OooO0oo getItemData() {
        return this.OooooOo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        C0179OooO0oo c0179OooO0oo = this.OooooOo;
        if (c0179OooO0oo != null && c0179OooO0oo.isCheckable() && this.OooooOo.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, o0OoOo0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.Ooooo00 != z) {
            this.Ooooo00 = z;
            this.Ooooooo.OooOO0o(this.OooooO0, 2048);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setChecked(boolean z) {
        refreshDrawableState();
        this.OooooO0.setChecked(z);
        CheckedTextView checkedTextView = this.OooooO0;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.Ooooo0o) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setIcon(@InterfaceC0711Ka Drawable drawable) {
        if (drawable != null) {
            if (this.Oooooo) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = C3603oOOOOoO.OooOOo(drawable).mutate();
                C3603oOOOOoO.OooOOOO(drawable, this.Oooooo0);
            }
            int i = this.OoooOoO;
            drawable.setBounds(0, 0, i, i);
        } else if (this.OoooOoo) {
            if (this.OoooooO == null) {
                Drawable drawableOooO0oO = C0752Lm.OooO0oO(getResources(), C1293ak.C1296OooO0oO.o000ooo0, getContext().getTheme());
                this.OoooooO = drawableOooO0oO;
                if (drawableOooO0oO != null) {
                    int i2 = this.OoooOoO;
                    drawableOooO0oO.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.OoooooO;
        }
        Ny.OooOo0(this.OooooO0, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.OooooO0.setCompoundDrawablePadding(i);
    }

    public void setIconSize(@InterfaceC3525oOO0oO00 int i) {
        this.OoooOoO = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.Oooooo0 = colorStateList;
        this.Oooooo = colorStateList != null;
        C0179OooO0oo c0179OooO0oo = this.OooooOo;
        if (c0179OooO0oo != null) {
            setIcon(c0179OooO0oo.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.OooooO0.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.OoooOoo = z;
    }

    public void setTextAppearance(int i) {
        Ny.OooOooO(this.OooooO0, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.OooooO0.setTextColor(colorStateList);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setTitle(CharSequence charSequence) {
        this.OooooO0.setText(charSequence);
    }

    public NavigationMenuItemView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Ooooo0o = true;
        OooO00o oooO00o = new OooO00o();
        this.Ooooooo = oooO00o;
        setOrientation(0);
        LayoutInflater.from(context).inflate(C1293ak.OooOO0O.Oooo, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o000OoO));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(C1293ak.C1297OooO0oo.o0000o);
        this.OooooO0 = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C1864jG.o000OOO(checkedTextView, oooO00o);
    }
}
