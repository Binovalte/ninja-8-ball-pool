package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.ninja.engine.AbstractC3780oOo00O0;
import com.ninja.engine.C0490Cd;
import com.ninja.engine.C0920OoooOoO;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1795i5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C2515o00oO000;
import com.ninja.engine.C3076o0ooO0o0;
import com.ninja.engine.C3391oO0oO000;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3660oOOo00O;
import com.ninja.engine.C4548ooOOOO0o;
import com.ninja.engine.C5013qH;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.Ny;
import com.ninja.engine.Q0;
import com.ninja.engine.Qy;
import com.ninja.engine.S9;
import com.ninja.engine.Sz;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class OooO00o extends LinearLayout {
    public final TextInputLayout OooOOoo;
    public View.OnLongClickListener OooOo;

    @InterfaceC1485da
    public final CheckableImageButton OooOo0;

    @InterfaceC1485da
    public final FrameLayout OooOo00;
    public ColorStateList OooOo0O;
    public PorterDuff.Mode OooOo0o;
    public final C0426OooO0Oo OooOoO;

    @InterfaceC1485da
    public final CheckableImageButton OooOoO0;
    public int OooOoOO;
    public ColorStateList OooOoo;
    public final LinkedHashSet<TextInputLayout.OooO> OooOoo0;
    public PorterDuff.Mode OooOooO;
    public int OooOooo;

    @InterfaceC1485da
    public final TextView Oooo0;

    @InterfaceC1485da
    public ImageView.ScaleType Oooo000;
    public View.OnLongClickListener Oooo00O;

    @InterfaceC0711Ka
    public CharSequence Oooo00o;
    public boolean Oooo0O0;
    public EditText Oooo0OO;

    @InterfaceC0711Ka
    public C0920OoooOoO.InterfaceC0922OooO0o0 Oooo0o;

    @InterfaceC0711Ka
    public final AccessibilityManager Oooo0o0;
    public final TextWatcher Oooo0oO;
    public final TextInputLayout.InterfaceC0430OooO0oo Oooo0oo;

    /* JADX INFO: renamed from: com.google.android.material.textfield.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0059OooO00o extends Qy {
        public C0059OooO00o() {
        }

        @Override // com.ninja.engine.Qy, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            OooO00o.this.OooOOOO().OooO00o(editable);
        }

        @Override // com.ninja.engine.Qy, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            OooO00o.this.OooOOOO().OooO0O0(charSequence, i, i2, i3);
        }
    }

    public class OooO0O0 implements TextInputLayout.InterfaceC0430OooO0oo {
        public OooO0O0() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC0430OooO0oo
        public void OooO00o(@InterfaceC1485da TextInputLayout textInputLayout) {
            if (OooO00o.this.Oooo0OO == textInputLayout.getEditText()) {
                return;
            }
            if (OooO00o.this.Oooo0OO != null) {
                OooO00o.this.Oooo0OO.removeTextChangedListener(OooO00o.this.Oooo0oO);
                if (OooO00o.this.Oooo0OO.getOnFocusChangeListener() == OooO00o.this.OooOOOO().OooO0o0()) {
                    OooO00o.this.Oooo0OO.setOnFocusChangeListener(null);
                }
            }
            OooO00o.this.Oooo0OO = textInputLayout.getEditText();
            if (OooO00o.this.Oooo0OO != null) {
                OooO00o.this.Oooo0OO.addTextChangedListener(OooO00o.this.Oooo0oO);
            }
            OooO00o.this.OooOOOO().OooOOO(OooO00o.this.Oooo0OO);
            OooO00o oooO00o = OooO00o.this;
            oooO00o.o00O0O(oooO00o.OooOOOO());
        }
    }

    public class OooO0OO implements View.OnAttachStateChangeListener {
        public OooO0OO() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            OooO00o.this.OooO0oo();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            OooO00o.this.OoooO0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public static class C0426OooO0Oo {
        public final SparseArray<AbstractC3780oOo00O0> OooO00o = new SparseArray<>();
        public final OooO00o OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;

        public C0426OooO0Oo(OooO00o oooO00o, Sz sz) {
            this.OooO0O0 = oooO00o;
            this.OooO0OO = sz.OooOo0(C1293ak.OooOOOO.oo0OO00o, 0);
            this.OooO0Oo = sz.OooOo0(C1293ak.OooOOOO.oo0OOo00, 0);
        }

        public final AbstractC3780oOo00O0 OooO0O0(int i) {
            if (i == -1) {
                return new C3391oO0oO000(this.OooO0O0);
            }
            if (i == 0) {
                return new S9(this.OooO0O0);
            }
            if (i == 1) {
                return new C0490Cd(this.OooO0O0, this.OooO0Oo);
            }
            if (i == 2) {
                return new C3076o0ooO0o0(this.OooO0O0);
            }
            if (i == 3) {
                return new C3660oOOo00O(this.OooO0O0);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i);
        }

        public AbstractC3780oOo00O0 OooO0OO(int i) {
            AbstractC3780oOo00O0 abstractC3780oOo00O0 = this.OooO00o.get(i);
            if (abstractC3780oOo00O0 != null) {
                return abstractC3780oOo00O0;
            }
            AbstractC3780oOo00O0 abstractC3780oOo00O0OooO0O0 = OooO0O0(i);
            this.OooO00o.append(i, abstractC3780oOo00O0OooO0O0);
            return abstractC3780oOo00O0OooO0O0;
        }
    }

    public OooO00o(TextInputLayout textInputLayout, Sz sz) {
        super(textInputLayout.getContext());
        this.OooOoOO = 0;
        this.OooOoo0 = new LinkedHashSet<>();
        this.Oooo0oO = new C0059OooO00o();
        OooO0O0 oooO0O0 = new OooO0O0();
        this.Oooo0oo = oooO0O0;
        this.Oooo0o0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.OooOOoo = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.OooOo00 = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonOooOO0O = OooOO0O(this, layoutInflaterFrom, C1293ak.C1297OooO0oo.o00ooOo0);
        this.OooOo0 = checkableImageButtonOooOO0O;
        CheckableImageButton checkableImageButtonOooOO0O2 = OooOO0O(frameLayout, layoutInflaterFrom, C1293ak.C1297OooO0oo.o00ooOOo);
        this.OooOoO0 = checkableImageButtonOooOO0O2;
        this.OooOoO = new C0426OooO0Oo(this, sz);
        C2515o00oO000 c2515o00oO000 = new C2515o00oO000(getContext());
        this.Oooo0 = c2515o00oO000;
        OooOooo(sz);
        OooOooO(sz);
        Oooo000(sz);
        frameLayout.addView(checkableImageButtonOooOO0O2);
        addView(c2515o00oO000);
        addView(frameLayout);
        addView(checkableImageButtonOooOO0O);
        textInputLayout.OooO(oooO0O0);
        addOnAttachStateChangeListener(new OooO0OO());
    }

    public void OooO() {
        this.OooOoO0.performClick();
        this.OooOoO0.jumpDrawablesToCurrentState();
    }

    public void OooO0oO(@InterfaceC1485da TextInputLayout.OooO oooO) {
        this.OooOoo0.add(oooO);
    }

    public final void OooO0oo() {
        if (this.Oooo0o == null || this.Oooo0o0 == null || !C1864jG.o0000oo(this)) {
            return;
        }
        C0920OoooOoO.OooO0O0(this.Oooo0o0, this.Oooo0o);
    }

    public void OooOO0() {
        this.OooOoo0.clear();
    }

    public final CheckableImageButton OooOO0O(ViewGroup viewGroup, LayoutInflater layoutInflater, @InterfaceC4558ooOOOoO int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(C1293ak.OooOO0O.OoooO00, viewGroup, false);
        checkableImageButton.setId(i);
        C4548ooOOOO0o.OooO0o0(checkableImageButton);
        if (C1795i5.OooOO0(getContext())) {
            Q0.OooO0oo((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final void OooOO0o(int i) {
        Iterator<TextInputLayout.OooO> it = this.OooOoo0.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(this.OooOOoo, i);
        }
    }

    @InterfaceC0711Ka
    public CharSequence OooOOO() {
        return this.OooOoO0.getContentDescription();
    }

    @InterfaceC0711Ka
    public CheckableImageButton OooOOO0() {
        if (Oooo0O0()) {
            return this.OooOo0;
        }
        if (OooOoo() && Oooo0()) {
            return this.OooOoO0;
        }
        return null;
    }

    public AbstractC3780oOo00O0 OooOOOO() {
        return this.OooOoO.OooO0OO(this.OooOoOO);
    }

    @InterfaceC0711Ka
    public Drawable OooOOOo() {
        return this.OooOoO0.getDrawable();
    }

    public int OooOOo() {
        return this.OooOoOO;
    }

    public int OooOOo0() {
        return this.OooOooo;
    }

    @InterfaceC1485da
    public ImageView.ScaleType OooOOoo() {
        return this.Oooo000;
    }

    @InterfaceC0711Ka
    public Drawable OooOo() {
        return this.OooOoO0.getDrawable();
    }

    public Drawable OooOo0() {
        return this.OooOo0.getDrawable();
    }

    public CheckableImageButton OooOo00() {
        return this.OooOoO0;
    }

    public final int OooOo0O(AbstractC3780oOo00O0 abstractC3780oOo00O0) {
        int i = this.OooOoO.OooO0OO;
        return i == 0 ? abstractC3780oOo00O0.OooO0Oo() : i;
    }

    @InterfaceC0711Ka
    public CharSequence OooOo0o() {
        return this.OooOoO0.getContentDescription();
    }

    @InterfaceC0711Ka
    public ColorStateList OooOoO() {
        return this.Oooo0.getTextColors();
    }

    @InterfaceC0711Ka
    public CharSequence OooOoO0() {
        return this.Oooo00o;
    }

    public int OooOoOO() {
        return C1864jG.o00O0O(this) + C1864jG.o00O0O(this.Oooo0) + ((Oooo0() || Oooo0O0()) ? this.OooOoO0.getMeasuredWidth() + Q0.OooO0OO((ViewGroup.MarginLayoutParams) this.OooOoO0.getLayoutParams()) : 0);
    }

    public boolean OooOoo() {
        return this.OooOoOO != 0;
    }

    public TextView OooOoo0() {
        return this.Oooo0;
    }

    public final void OooOooO(Sz sz) {
        if (!sz.OooOoo(C1293ak.OooOOOO.oo0OOo0)) {
            if (sz.OooOoo(C1293ak.OooOOOO.oo0Ooo)) {
                this.OooOoo = C1795i5.OooO0O0(getContext(), sz, C1293ak.OooOOOO.oo0Ooo);
            }
            if (sz.OooOoo(C1293ak.OooOOOO.oo0OoO)) {
                this.OooOooO = C5013qH.OooOo0(sz.OooOOOO(C1293ak.OooOOOO.oo0OoO, -1), null);
            }
        }
        if (sz.OooOoo(C1293ak.OooOOOO.oo0OO00)) {
            OoooOoO(sz.OooOOOO(C1293ak.OooOOOO.oo0OO00, 0));
            if (sz.OooOoo(C1293ak.OooOOOO.oo0OoOO0)) {
                o000oOoO(sz.OooOo(C1293ak.OooOOOO.oo0OoOO0));
            }
            OoooO(sz.OooO00o(C1293ak.OooOOOO.oo0O0ooo, true));
        } else if (sz.OooOoo(C1293ak.OooOOOO.oo0OOo0)) {
            if (sz.OooOoo(C1293ak.OooOOOO.oo0OOo0o)) {
                this.OooOoo = C1795i5.OooO0O0(getContext(), sz, C1293ak.OooOOOO.oo0OOo0o);
            }
            if (sz.OooOoo(C1293ak.OooOOOO.oo0OOo)) {
                this.OooOooO = C5013qH.OooOo0(sz.OooOOOO(C1293ak.OooOOOO.oo0OOo, -1), null);
            }
            OoooOoO(sz.OooO00o(C1293ak.OooOOOO.oo0OOo0, false) ? 1 : 0);
            o000oOoO(sz.OooOo(C1293ak.OooOOOO.oo0OOOoo));
        }
        OoooOo0(sz.OooO0oO(C1293ak.OooOOOO.oo0OO000, getResources().getDimensionPixelSize(C1293ak.OooO0o.oO0Oo)));
        if (sz.OooOoo(C1293ak.OooOOOO.oo0Oo0)) {
            Ooooo0o(C4548ooOOOO0o.OooO0O0(sz.OooOOOO(C1293ak.OooOOOO.oo0Oo0, -1)));
        }
    }

    public final void OooOooo(Sz sz) {
        if (sz.OooOoo(C1293ak.OooOOOO.oo0OO0O0)) {
            this.OooOo0O = C1795i5.OooO0O0(getContext(), sz, C1293ak.OooOOOO.oo0OO0O0);
        }
        if (sz.OooOoo(C1293ak.OooOOOO.oo0OO0O)) {
            this.OooOo0o = C5013qH.OooOo0(sz.OooOOOO(C1293ak.OooOOOO.oo0OO0O, -1), null);
        }
        if (sz.OooOoo(C1293ak.OooOOOO.oo0OOo0O)) {
            Oooooo(sz.OooO0oo(C1293ak.OooOOOO.oo0OOo0O));
        }
        this.OooOo0.setContentDescription(getResources().getText(C1293ak.OooOOO0.OoooOO0));
        C1864jG.o000o0O(this.OooOo0, 2);
        this.OooOo0.setClickable(false);
        this.OooOo0.setPressable(false);
        this.OooOo0.setFocusable(false);
    }

    public void Oooo(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC3780oOo00O0 abstractC3780oOo00O0OooOOOO = OooOOOO();
        boolean z3 = true;
        if (!abstractC3780oOo00O0OooOOOO.OooOO0o() || (zIsChecked = this.OooOoO0.isChecked()) == abstractC3780oOo00O0OooOOOO.OooOOO0()) {
            z2 = false;
        } else {
            this.OooOoO0.setChecked(!zIsChecked);
            z2 = true;
        }
        if (!abstractC3780oOo00O0OooOOOO.OooOO0() || (zIsActivated = this.OooOoO0.isActivated()) == abstractC3780oOo00O0OooOOOO.OooOO0O()) {
            z3 = z2;
        } else {
            OoooO0O(!zIsActivated);
        }
        if (z || z3) {
            Oooo0oO();
        }
    }

    public boolean Oooo0() {
        return this.OooOo00.getVisibility() == 0 && this.OooOoO0.getVisibility() == 0;
    }

    public final void Oooo000(Sz sz) {
        this.Oooo0.setVisibility(8);
        this.Oooo0.setId(C1293ak.C1297OooO0oo.o00ooo0o);
        this.Oooo0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        C1864jG.o000OOoO(this.Oooo0, 1);
        o0ooOOo(sz.OooOo0(C1293ak.OooOOOO.oo0OoO00, 0));
        if (sz.OooOoo(C1293ak.OooOOOO.oo0OoO0)) {
            o0ooOoO(sz.OooO0Oo(C1293ak.OooOOOO.oo0OoO0));
        }
        o0ooOO0(sz.OooOo(C1293ak.OooOOOO.oo0Oo));
    }

    public boolean Oooo00O() {
        return this.OooOoO0.OooO00o();
    }

    public boolean Oooo00o() {
        return OooOoo() && this.OooOoO0.isChecked();
    }

    public boolean Oooo0O0() {
        return this.OooOo0.getVisibility() == 0;
    }

    public boolean Oooo0OO() {
        return this.OooOoOO == 1;
    }

    public void Oooo0o() {
        o000OOo();
        Oooo0oo();
        Oooo0oO();
        if (OooOOOO().OooOo00()) {
            o0OO00O(this.OooOOoo.o0OOO0o());
        }
    }

    public void Oooo0o0(boolean z) {
        this.Oooo0O0 = z;
        o000000O();
    }

    public void Oooo0oO() {
        C4548ooOOOO0o.OooO0Oo(this.OooOOoo, this.OooOoO0, this.OooOoo);
    }

    public void Oooo0oo() {
        C4548ooOOOO0o.OooO0Oo(this.OooOOoo, this.OooOo0, this.OooOo0O);
    }

    public void OoooO(boolean z) {
        this.OooOoO0.setCheckable(z);
    }

    public final void OoooO0() {
        AccessibilityManager accessibilityManager;
        C0920OoooOoO.InterfaceC0922OooO0o0 interfaceC0922OooO0o0 = this.Oooo0o;
        if (interfaceC0922OooO0o0 == null || (accessibilityManager = this.Oooo0o0) == null) {
            return;
        }
        C0920OoooOoO.OooO0oo(accessibilityManager, interfaceC0922OooO0o0);
    }

    public void OoooO00(@InterfaceC1485da TextInputLayout.OooO oooO) {
        this.OooOoo0.remove(oooO);
    }

    public void OoooO0O(boolean z) {
        this.OooOoO0.setActivated(z);
    }

    public void OoooOO0(@InterfaceC1513dw int i) {
        o000oOoO(i != 0 ? getResources().getText(i) : null);
    }

    public void OoooOOO(@InterfaceC3612oOOOo00 int i) {
        OoooOOo(i != 0 ? C2503o00o0o0O.OooO0O0(getContext(), i) : null);
    }

    public void OoooOOo(@InterfaceC0711Ka Drawable drawable) {
        this.OooOoO0.setImageDrawable(drawable);
        if (drawable != null) {
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOoO0, this.OooOoo, this.OooOooO);
            Oooo0oO();
        }
    }

    public void OoooOo0(@InterfaceC5553yi int i) {
        if (i < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != this.OooOooo) {
            this.OooOooo = i;
            C4548ooOOOO0o.OooO0oO(this.OooOoO0, i);
            C4548ooOOOO0o.OooO0oO(this.OooOo0, i);
        }
    }

    public void OoooOoO(int i) {
        if (this.OooOoOO == i) {
            return;
        }
        o0Oo0oo(OooOOOO());
        int i2 = this.OooOoOO;
        this.OooOoOO = i;
        OooOO0o(i2);
        OooooOo(i != 0);
        AbstractC3780oOo00O0 abstractC3780oOo00O0OooOOOO = OooOOOO();
        OoooOOO(OooOo0O(abstractC3780oOo00O0OooOOOO));
        OoooOO0(abstractC3780oOo00O0OooOOOO.OooO0OO());
        OoooO(abstractC3780oOo00O0OooOOOO.OooOO0o());
        if (!abstractC3780oOo00O0OooOOOO.OooO(this.OooOOoo.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.OooOOoo.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        o0OOO0o(abstractC3780oOo00O0OooOOOO);
        OoooOoo(abstractC3780oOo00O0OooOOOO.OooO0o());
        EditText editText = this.Oooo0OO;
        if (editText != null) {
            abstractC3780oOo00O0OooOOOO.OooOOO(editText);
            o00O0O(abstractC3780oOo00O0OooOOOO);
        }
        C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOoO0, this.OooOoo, this.OooOooO);
        Oooo(true);
    }

    public void OoooOoo(@InterfaceC0711Ka View.OnClickListener onClickListener) {
        C4548ooOOOO0o.OooO0oo(this.OooOoO0, onClickListener, this.Oooo00O);
    }

    public void Ooooo00(@InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        this.Oooo00O = onLongClickListener;
        C4548ooOOOO0o.OooO(this.OooOoO0, onLongClickListener);
    }

    public void Ooooo0o(@InterfaceC1485da ImageView.ScaleType scaleType) {
        this.Oooo000 = scaleType;
        C4548ooOOOO0o.OooOO0(this.OooOoO0, scaleType);
        C4548ooOOOO0o.OooOO0(this.OooOo0, scaleType);
    }

    public void OooooO0(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOoo != colorStateList) {
            this.OooOoo = colorStateList;
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOoO0, colorStateList, this.OooOooO);
        }
    }

    public void OooooOO(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (this.OooOooO != mode) {
            this.OooOooO = mode;
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOoO0, this.OooOoo, mode);
        }
    }

    public void OooooOo(boolean z) {
        if (Oooo0() != z) {
            this.OooOoO0.setVisibility(z ? 0 : 8);
            o0O0O00();
            o000000();
            this.OooOOoo.o00000O();
        }
    }

    public void Oooooo(@InterfaceC0711Ka Drawable drawable) {
        this.OooOo0.setImageDrawable(drawable);
        o000OOo();
        C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOo0, this.OooOo0O, this.OooOo0o);
    }

    public void Oooooo0(@InterfaceC3612oOOOo00 int i) {
        Oooooo(i != 0 ? C2503o00o0o0O.OooO0O0(getContext(), i) : null);
        Oooo0oo();
    }

    public void OoooooO(@InterfaceC0711Ka View.OnClickListener onClickListener) {
        C4548ooOOOO0o.OooO0oo(this.OooOo0, onClickListener, this.OooOo);
    }

    public void Ooooooo(@InterfaceC0711Ka View.OnLongClickListener onLongClickListener) {
        this.OooOo = onLongClickListener;
        C4548ooOOOO0o.OooO(this.OooOo0, onLongClickListener);
    }

    public void o000000() {
        if (this.OooOOoo.OooOo0O == null) {
            return;
        }
        C1864jG.o000ooO(this.Oooo0, getContext().getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Oo0O), this.OooOOoo.OooOo0O.getPaddingTop(), (Oooo0() || Oooo0O0()) ? 0 : C1864jG.o00O0O(this.OooOOoo.OooOo0O), this.OooOOoo.OooOo0O.getPaddingBottom());
    }

    public final void o000000O() {
        int visibility = this.Oooo0.getVisibility();
        int i = (this.Oooo00o == null || this.Oooo0O0) ? 8 : 0;
        if (visibility != i) {
            OooOOOO().OooOOo0(i == 0);
        }
        o0O0O00();
        this.Oooo0.setVisibility(i);
        this.OooOOoo.o00000O();
    }

    public final void o000OOo() {
        this.OooOo0.setVisibility(OooOo0() != null && this.OooOOoo.OoooO() && this.OooOOoo.o0OOO0o() ? 0 : 8);
        o0O0O00();
        o000000();
        if (OooOoo()) {
            return;
        }
        this.OooOOoo.o00000O();
    }

    public void o000oOoO(@InterfaceC0711Ka CharSequence charSequence) {
        if (OooOOO() != charSequence) {
            this.OooOoO0.setContentDescription(charSequence);
        }
    }

    public final void o00O0O(AbstractC3780oOo00O0 abstractC3780oOo00O0) {
        if (this.Oooo0OO == null) {
            return;
        }
        if (abstractC3780oOo00O0.OooO0o0() != null) {
            this.Oooo0OO.setOnFocusChangeListener(abstractC3780oOo00O0.OooO0o0());
        }
        if (abstractC3780oOo00O0.OooO0oO() != null) {
            this.OooOoO0.setOnFocusChangeListener(abstractC3780oOo00O0.OooO0oO());
        }
    }

    public void o00Oo0(@InterfaceC1513dw int i) {
        o00Ooo(i != 0 ? getResources().getText(i) : null);
    }

    public void o00Ooo(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOoO0.setContentDescription(charSequence);
    }

    public void o00o0O(@InterfaceC3612oOOOo00 int i) {
        o00ooo(i != 0 ? C2503o00o0o0O.OooO0O0(getContext(), i) : null);
    }

    public void o00oO0O(@InterfaceC0711Ka PorterDuff.Mode mode) {
        this.OooOooO = mode;
        C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOoO0, this.OooOoo, mode);
    }

    public void o00oO0o(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoo = colorStateList;
        C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOoO0, colorStateList, this.OooOooO);
    }

    public void o00ooo(@InterfaceC0711Ka Drawable drawable) {
        this.OooOoO0.setImageDrawable(drawable);
    }

    public final void o0O0O00() {
        this.OooOo00.setVisibility((this.OooOoO0.getVisibility() != 0 || Oooo0O0()) ? 8 : 0);
        setVisibility((Oooo0() || Oooo0O0() || ((this.Oooo00o == null || this.Oooo0O0) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void o0OO00O(boolean z) {
        if (!z || OooOOOo() == null) {
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOoO0, this.OooOoo, this.OooOooO);
            return;
        }
        Drawable drawableMutate = C3603oOOOOoO.OooOOo(OooOOOo()).mutate();
        C3603oOOOOoO.OooOOO(drawableMutate, this.OooOOoo.getErrorCurrentTextColors());
        this.OooOoO0.setImageDrawable(drawableMutate);
    }

    public final void o0OOO0o(@InterfaceC1485da AbstractC3780oOo00O0 abstractC3780oOo00O0) {
        abstractC3780oOo00O0.OooOOoo();
        this.Oooo0o = abstractC3780oOo00O0.OooO0oo();
        OooO0oo();
    }

    public final void o0Oo0oo(@InterfaceC1485da AbstractC3780oOo00O0 abstractC3780oOo00O0) {
        OoooO0();
        this.Oooo0o = null;
        abstractC3780oOo00O0.OooOo0();
    }

    public void o0OoOo0(@InterfaceC0711Ka ColorStateList colorStateList) {
        if (this.OooOo0O != colorStateList) {
            this.OooOo0O = colorStateList;
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOo0, colorStateList, this.OooOo0o);
        }
    }

    public void o0ooOO0(@InterfaceC0711Ka CharSequence charSequence) {
        this.Oooo00o = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.Oooo0.setText(charSequence);
        o000000O();
    }

    public void o0ooOOo(@InterfaceC5439ww int i) {
        Ny.OooOooO(this.Oooo0, i);
    }

    public void o0ooOoO(@InterfaceC1485da ColorStateList colorStateList) {
        this.Oooo0.setTextColor(colorStateList);
    }

    public void oo000o(boolean z) {
        if (z && this.OooOoOO != 1) {
            OoooOoO(1);
        } else {
            if (z) {
                return;
            }
            OoooOoO(0);
        }
    }

    public void oo0o0Oo(boolean z) {
        if (this.OooOoOO == 1) {
            this.OooOoO0.performClick();
            if (z) {
                this.OooOoO0.jumpDrawablesToCurrentState();
            }
        }
    }

    public void ooOO(@InterfaceC0711Ka PorterDuff.Mode mode) {
        if (this.OooOo0o != mode) {
            this.OooOo0o = mode;
            C4548ooOOOO0o.OooO00o(this.OooOOoo, this.OooOo0, this.OooOo0O, mode);
        }
    }
}
