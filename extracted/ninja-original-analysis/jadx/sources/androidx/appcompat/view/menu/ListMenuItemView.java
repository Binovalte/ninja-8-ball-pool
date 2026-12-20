package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.Sz;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ListMenuItemView extends LinearLayout implements OooOO0O.OooO00o, AbsListView.SelectionBoundsAdjuster {
    public static final String Oooo0O0 = "ListMenuItemView";
    public C0179OooO0oo OooOOoo;
    public TextView OooOo;
    public RadioButton OooOo0;
    public ImageView OooOo00;
    public TextView OooOo0O;
    public CheckBox OooOo0o;
    public ImageView OooOoO;
    public ImageView OooOoO0;
    public LinearLayout OooOoOO;
    public int OooOoo;
    public Drawable OooOoo0;
    public Context OooOooO;
    public boolean OooOooo;
    public boolean Oooo0;
    public Drawable Oooo000;
    public boolean Oooo00O;
    public LayoutInflater Oooo00o;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o000o0O0);
    }

    private LayoutInflater getInflater() {
        if (this.Oooo00o == null) {
            this.Oooo00o = LayoutInflater.from(getContext());
        }
        return this.Oooo00o;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.OooOoO0;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public final void OooO() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C5554yj.OooOO0.OooOOo, (ViewGroup) this, false);
        this.OooOo0 = radioButton;
        OooO00o(radioButton);
    }

    public final void OooO00o(View view) {
        OooO0OO(view, -1);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0O0(boolean z, char c) {
        int i = (z && this.OooOOoo.OooOooO()) ? 0 : 8;
        if (i == 0) {
            this.OooOo.setText(this.OooOOoo.OooOO0O());
        }
        if (this.OooOo.getVisibility() != i) {
            this.OooOo.setVisibility(i);
        }
    }

    public final void OooO0OO(View view, int i) {
        LinearLayout linearLayout = this.OooOoOO;
        if (linearLayout != null) {
            linearLayout.addView(view, i);
        } else {
            addView(view, i);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0Oo() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public boolean OooO0o() {
        return this.Oooo0;
    }

    public final void OooO0o0() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C5554yj.OooOO0.OooOOOO, (ViewGroup) this, false);
        this.OooOo0o = checkBox;
        OooO00o(checkBox);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void OooO0oO(C0179OooO0oo c0179OooO0oo, int i) {
        this.OooOOoo = c0179OooO0oo;
        setVisibility(c0179OooO0oo.isVisible() ? 0 : 8);
        setTitle(c0179OooO0oo.OooOO0o(this));
        setCheckable(c0179OooO0oo.isCheckable());
        OooO0O0(c0179OooO0oo.OooOooO(), c0179OooO0oo.OooOO0());
        setIcon(c0179OooO0oo.getIcon());
        setEnabled(c0179OooO0oo.isEnabled());
        setSubMenuArrowVisible(c0179OooO0oo.hasSubMenu());
        setContentDescription(c0179OooO0oo.getContentDescription());
    }

    public final void OooO0oo() {
        ImageView imageView = (ImageView) getInflater().inflate(C5554yj.OooOO0.OooOOOo, (ViewGroup) this, false);
        this.OooOo00 = imageView;
        OooO0OO(imageView, 0);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.OooOoO;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.OooOoO.getLayoutParams();
        rect.top += this.OooOoO.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public C0179OooO0oo getItemData() {
        return this.OooOOoo;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.OooOoo0);
        TextView textView = (TextView) findViewById(C5554yj.C5557OooO0oO.o00oO0o);
        this.OooOo0O = textView;
        int i = this.OooOoo;
        if (i != -1) {
            textView.setTextAppearance(this.OooOooO, i);
        }
        this.OooOo = (TextView) findViewById(C5554yj.C5557OooO0oO.Oooooo);
        ImageView imageView = (ImageView) findViewById(C5554yj.C5557OooO0oO.o00Oo0);
        this.OooOoO0 = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.Oooo000);
        }
        this.OooOoO = (ImageView) findViewById(C5554yj.C5557OooO0oO.OooOoo);
        this.OooOoOO = (LinearLayout) findViewById(C5554yj.C5557OooO0oO.OooOo00);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.OooOo00 != null && this.OooOooo) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.OooOo00.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.OooOo0 == null && this.OooOo0o == null) {
            return;
        }
        if (this.OooOOoo.OooOOOo()) {
            if (this.OooOo0 == null) {
                OooO();
            }
            compoundButton = this.OooOo0;
            view = this.OooOo0o;
        } else {
            if (this.OooOo0o == null) {
                OooO0o0();
            }
            compoundButton = this.OooOo0o;
            view = this.OooOo0;
        }
        if (z) {
            compoundButton.setChecked(this.OooOOoo.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.OooOo0o;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.OooOo0;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if (this.OooOOoo.OooOOOo()) {
            if (this.OooOo0 == null) {
                OooO();
            }
            compoundButton = this.OooOo0;
        } else {
            if (this.OooOo0o == null) {
                OooO0o0();
            }
            compoundButton = this.OooOo0o;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.Oooo0 = z;
        this.OooOooo = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.OooOoO;
        if (imageView != null) {
            imageView.setVisibility((this.Oooo00O || !z) ? 8 : 0);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setIcon(Drawable drawable) {
        boolean z = this.OooOOoo.OooOoo() || this.Oooo0;
        if (z || this.OooOooo) {
            ImageView imageView = this.OooOo00;
            if (imageView == null && drawable == null && !this.OooOooo) {
                return;
            }
            if (imageView == null) {
                OooO0oo();
            }
            if (drawable == null && !this.OooOooo) {
                this.OooOo00.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.OooOo00;
            if (!z) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.OooOo00.getVisibility() != 0) {
                this.OooOo00.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0O.OooO00o
    public void setTitle(CharSequence charSequence) {
        int i;
        TextView textView;
        if (charSequence != null) {
            this.OooOo0O.setText(charSequence);
            if (this.OooOo0O.getVisibility() == 0) {
                return;
            }
            textView = this.OooOo0O;
            i = 0;
        } else {
            i = 8;
            if (this.OooOo0O.getVisibility() == 8) {
                return;
            } else {
                textView = this.OooOo0O;
            }
        }
        textView.setVisibility(i);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        Sz szOooo00O = Sz.Oooo00O(getContext(), attributeSet, C5554yj.OooOOO0.o00o0O00, i, 0);
        this.OooOoo0 = szOooo00O.OooO0oo(C5554yj.OooOOO0.o00o0OOo);
        this.OooOoo = szOooo00O.OooOo0(C5554yj.OooOOO0.o00o0O0O, -1);
        this.OooOooo = szOooo00O.OooO00o(C5554yj.OooOOO0.o00o0Oo, false);
        this.OooOooO = context;
        this.Oooo000 = szOooo00O.OooO0oo(C5554yj.OooOOO0.o00o0OoO);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, C5554yj.OooO0O0.o000OoO, 0);
        this.Oooo00O = typedArrayObtainStyledAttributes.hasValue(0);
        szOooo00O.Oooo0();
        typedArrayObtainStyledAttributes.recycle();
    }
}
