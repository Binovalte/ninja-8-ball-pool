package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o;
import com.ninja.engine.C2515o00oO000;
import com.ninja.engine.C4945pA;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1111Us;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ActionMenuItemView extends C2515o00oO000 implements OooOO0O.OooO00o, View.OnClickListener, ActionMenuView.OooO00o {
    public static final String OooOooO = "ActionMenuItemView";
    public static final int OooOooo = 32;
    public C0179OooO0oo OooOOoo;
    public OooO0O0 OooOo;
    public Drawable OooOo0;
    public CharSequence OooOo00;
    public C0177OooO0o0.OooO0O0 OooOo0O;
    public AbstractViewOnTouchListenerC4183oo00oo0o OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0;
    public int OooOoOO;
    public int OooOoo;
    public int OooOoo0;

    public class OooO00o extends AbstractViewOnTouchListenerC4183oo00oo0o {
        public OooO00o() {
            super(ActionMenuItemView.this);
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public InterfaceC1111Us OooO0O0() {
            OooO0O0 oooO0O0 = ActionMenuItemView.this.OooOo;
            if (oooO0O0 != null) {
                return oooO0O0.OooO00o();
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public boolean OooO0OO() {
            InterfaceC1111Us interfaceC1111UsOooO0O0;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0177OooO0o0.OooO0O0 oooO0O0 = actionMenuItemView.OooOo0O;
            return oooO0O0 != null && oooO0O0.OooO00o(actionMenuItemView.OooOOoo) && (interfaceC1111UsOooO0O0 = OooO0O0()) != null && interfaceC1111UsOooO0O0.OooO0OO();
        }
    }

    public static abstract class OooO0O0 {
        public abstract InterfaceC1111Us OooO00o();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public final boolean OooO() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.OooO00o
    public boolean OooO00o() {
        return OooO0oo();
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0O0(boolean z, char c) {
    }

    @Override // androidx.appcompat.widget.ActionMenuView.OooO00o
    public boolean OooO0OO() {
        return OooO0oo() && this.OooOOoo.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0Oo() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0o() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0oO(C0179OooO0oo c0179OooO0oo, int i) {
        this.OooOOoo = c0179OooO0oo;
        setIcon(c0179OooO0oo.getIcon());
        setTitle(c0179OooO0oo.OooOO0o(this));
        setId(c0179OooO0oo.getItemId());
        setVisibility(c0179OooO0oo.isVisible() ? 0 : 8);
        setEnabled(c0179OooO0oo.isEnabled());
        if (c0179OooO0oo.hasSubMenu() && this.OooOo0o == null) {
            this.OooOo0o = new OooO00o();
        }
    }

    public boolean OooO0oo() {
        return !TextUtils.isEmpty(getText());
    }

    public final void OooOO0() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.OooOo00);
        if (this.OooOo0 != null && (!this.OooOOoo.OooOooo() || (!this.OooOoO0 && !this.OooOoO))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.OooOo00 : null);
        CharSequence contentDescription = this.OooOOoo.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            contentDescription = z3 ? null : this.OooOOoo.getTitle();
        }
        setContentDescription(contentDescription);
        CharSequence tooltipText = this.OooOOoo.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            C4945pA.OooO00o(this, z3 ? null : this.OooOOoo.getTitle());
        } else {
            C4945pA.OooO00o(this, tooltipText);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public C0179OooO0oo getItemData() {
        return this.OooOOoo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0177OooO0o0.OooO0O0 oooO0O0 = this.OooOo0O;
        if (oooO0O0 != null) {
            oooO0O0.OooO00o(this.OooOOoo);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.OooOoO0 = OooO();
        OooOO0();
    }

    @Override // com.ninja.engine.C2515o00oO000, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        boolean zOooO0oo = OooO0oo();
        if (zOooO0oo && (i3 = this.OooOoo0) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.OooOoOO) : this.OooOoOO;
        if (mode != 1073741824 && this.OooOoOO > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (zOooO0oo || this.OooOo0 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.OooOo0.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC4183oo00oo0o abstractViewOnTouchListenerC4183oo00oo0o;
        if (this.OooOOoo.hasSubMenu() && (abstractViewOnTouchListenerC4183oo00oo0o = this.OooOo0o) != null && abstractViewOnTouchListenerC4183oo00oo0o.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setCheckable(boolean z) {
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.OooOoO != z) {
            this.OooOoO = z;
            C0179OooO0oo c0179OooO0oo = this.OooOOoo;
            if (c0179OooO0oo != null) {
                c0179OooO0oo.OooO0o0();
            }
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setIcon(Drawable drawable) {
        this.OooOo0 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.OooOoo;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        OooOO0();
    }

    public void setItemInvoker(C0177OooO0o0.OooO0O0 oooO0O0) {
        this.OooOo0O = oooO0O0;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        this.OooOoo0 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(OooO0O0 oooO0O0) {
        this.OooOo = oooO0O0;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setTitle(CharSequence charSequence) {
        this.OooOo00 = charSequence;
        OooOO0();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.OooOoO0 = OooO();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.Oooo00O, i, 0);
        this.OooOoOO = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5554yj.OooOOO0.Oooo00o, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.OooOoo = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.OooOoo0 = -1;
        setSaveEnabled(false);
    }
}
