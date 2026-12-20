package com.ninja.engine;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ListAdapter;

/* JADX INFO: renamed from: com.ninja.engine.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1847j1 extends androidx.appcompat.app.OooO00o.C0001OooO00o {

    @InterfaceC0711Ka
    public Drawable OooO0OO;

    @InterfaceC1485da
    public final Rect OooO0Oo;

    @InterfaceC2615o0O00Ooo
    public static final int OooO0o0 = C1293ak.OooO0OO.Oooo;

    @InterfaceC5439ww
    public static final int OooO0o = C1293ak.OooOOO.o00o0OOo;

    @InterfaceC2615o0O00Ooo
    public static final int OooO0oO = C1293ak.OooO0OO.o0o00o0O;

    public C1847j1(@InterfaceC1485da Context context) {
        this(context, 0);
    }

    public static Context Oooo(@InterfaceC1485da Context context) {
        int iOoooO0 = OoooO0(context);
        Context contextOooO0OO = C5144s5.OooO0OO(context, null, OooO0o0, OooO0o);
        return iOoooO0 == 0 ? contextOooO0OO : new C3788oOo00OOo(contextOooO0OO, iOoooO0);
    }

    public static int OoooO0(@InterfaceC1485da Context context) {
        TypedValue typedValueOooO00o = C2086m1.OooO00o(context, OooO0oO);
        if (typedValueOooO00o == null) {
            return 0;
        }
        return typedValueOooO00o.data;
    }

    public static int OoooO0O(@InterfaceC1485da Context context, int i) {
        return i == 0 ? OoooO0(context) : i;
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC1485da
    public androidx.appcompat.app.OooO00o OooO00o() {
        androidx.appcompat.app.OooO00o OooO00o = super.OooO00o();
        Window window = OooO00o.getWindow();
        View decorView = window.getDecorView();
        Drawable drawable = this.OooO0OO;
        if (drawable instanceof C1851j5) {
            ((C1851j5) drawable).o00Ooo(C1864jG.OoooO(decorView));
        }
        window.setBackgroundDrawable(M1.OooO0O0(this.OooO0OO, this.OooO0Oo));
        decorView.setOnTouchListener(new ViewOnTouchListenerC4641ooOoO0oo(OooO00o, this.OooO0Oo));
        return OooO00o;
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooO, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooO0OO(@InterfaceC0711Ka ListAdapter listAdapter, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooO0OO(listAdapter, onClickListener);
    }

    @InterfaceC0711Ka
    public Drawable OoooO00() {
        return this.OooO0OO;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C1847j1 OoooOO0(@InterfaceC0711Ka Drawable drawable) {
        this.OooO0OO = drawable;
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C1847j1 OoooOOO(@InterfaceC5553yi int i) {
        if (OooO0O0().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.OooO0Oo.left = i;
        } else {
            this.OooO0Oo.right = i;
        }
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C1847j1 OoooOOo(@InterfaceC5553yi int i) {
        if (OooO0O0().getResources().getConfiguration().getLayoutDirection() == 1) {
            this.OooO0Oo.right = i;
        } else {
            this.OooO0Oo.left = i;
        }
        return this;
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C1847j1 OoooOo0(@InterfaceC5553yi int i) {
        this.OooO0Oo.top = i;
        return this;
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooOoO, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooO0Oo(boolean z) {
        return (C1847j1) super.OooO0Oo(z);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooOoo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooO0o0(@InterfaceC0711Ka Cursor cursor, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener, @InterfaceC1485da String str) {
        return (C1847j1) super.OooO0o0(cursor, onClickListener, str);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: Ooooo00, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooO0o(@InterfaceC0711Ka View view) {
        return (C1847j1) super.OooO0o(view);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: Ooooo0o, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooO0oO(@InterfaceC3612oOOOo00 int i) {
        return (C1847j1) super.OooO0oO(i);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooooO0, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooO0oo(@InterfaceC0711Ka Drawable drawable) {
        return (C1847j1) super.OooO0oo(drawable);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooooOO, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooO(@InterfaceC2615o0O00Ooo int i) {
        return (C1847j1) super.OooO(i);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooooOo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOO0O(@InterfaceC2575o00oooo int i, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOO0O(i, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooooo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOOO0(@InterfaceC1513dw int i) {
        return (C1847j1) super.OooOOO0(i);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooooo0, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOO0o(@InterfaceC0711Ka CharSequence[] charSequenceArr, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOO0o(charSequenceArr, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooooO, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOOO(@InterfaceC0711Ka CharSequence charSequence) {
        return (C1847j1) super.OooOOO(charSequence);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: Ooooooo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOOOO(@InterfaceC2575o00oooo int i, @InterfaceC0711Ka boolean[] zArr, @InterfaceC0711Ka DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (C1847j1) super.OooOOOO(i, zArr, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00000, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo0o(@InterfaceC0711Ka View view) {
        return (C1847j1) super.Oooo0o(view);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000000, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo0O0(@InterfaceC1513dw int i) {
        return (C1847j1) super.Oooo0O0(i);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000000O, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo0OO(@InterfaceC0711Ka CharSequence charSequence) {
        return (C1847j1) super.Oooo0OO(charSequence);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000000o, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo0o0(int i) {
        return (C1847j1) super.Oooo0o0(i);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo0(@InterfaceC0711Ka CharSequence[] charSequenceArr, int i, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.Oooo0(charSequenceArr, i, onClickListener);
    }

    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    public C1847j1 o000oOoO(@InterfaceC5553yi int i) {
        this.OooO0Oo.bottom = i;
        return this;
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00O0O, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOOo(@InterfaceC1513dw int i, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOOo(i, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00Oo0, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOOoo(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOOoo(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00Ooo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOo00(@InterfaceC0711Ka Drawable drawable) {
        return (C1847j1) super.OooOo00(drawable);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00o0O, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOo0(@InterfaceC1513dw int i, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOo0(i, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00oO0O, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOoO0(@InterfaceC0711Ka DialogInterface.OnDismissListener onDismissListener) {
        return (C1847j1) super.OooOoO0(onDismissListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00oO0o, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOo(@InterfaceC0711Ka DialogInterface.OnCancelListener onCancelListener) {
        return (C1847j1) super.OooOo(onCancelListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o00ooo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOo0O(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOo0O(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0O0O00, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo00o(@InterfaceC0711Ka ListAdapter listAdapter, int i, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.Oooo00o(listAdapter, i, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0OO00O, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo000(@InterfaceC2575o00oooo int i, int i2, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.Oooo000(i, i2, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0OOO0o, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOoo(@InterfaceC0711Ka CharSequence charSequence, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOoo(charSequence, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0Oo0oo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOooO(@InterfaceC0711Ka Drawable drawable) {
        return (C1847j1) super.OooOooO(drawable);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0OoOo0, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOOOo(@InterfaceC0711Ka Cursor cursor, @InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC0711Ka DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (C1847j1) super.OooOOOo(cursor, str, str2, onMultiChoiceClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0ooOO0, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOoO(@InterfaceC0711Ka AdapterView.OnItemSelectedListener onItemSelectedListener) {
        return (C1847j1) super.OooOoO(onItemSelectedListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0ooOOo, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOoOO(@InterfaceC0711Ka DialogInterface.OnKeyListener onKeyListener) {
        return (C1847j1) super.OooOoOO(onKeyListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0ooOoO, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOoo0(@InterfaceC1513dw int i, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.OooOoo0(i, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: oo000o, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOo0o(@InterfaceC0711Ka Drawable drawable) {
        return (C1847j1) super.OooOo0o(drawable);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: oo0o0Oo, reason: merged with bridge method [inline-methods] */
    public C1847j1 Oooo00O(@InterfaceC0711Ka Cursor cursor, int i, @InterfaceC1485da String str, @InterfaceC0711Ka DialogInterface.OnClickListener onClickListener) {
        return (C1847j1) super.Oooo00O(cursor, i, str, onClickListener);
    }

    @Override // androidx.appcompat.app.OooO00o.C0001OooO00o
    @InterfaceC2888o0o00O0o
    @InterfaceC1485da
    /* JADX INFO: renamed from: ooOO, reason: merged with bridge method [inline-methods] */
    public C1847j1 OooOOo0(@InterfaceC0711Ka CharSequence[] charSequenceArr, @InterfaceC0711Ka boolean[] zArr, @InterfaceC0711Ka DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        return (C1847j1) super.OooOOo0(charSequenceArr, zArr, onMultiChoiceClickListener);
    }

    public C1847j1(@InterfaceC1485da Context context, int i) {
        super(Oooo(context), OoooO0O(context, i));
        Context contextOooO0O0 = OooO0O0();
        Resources.Theme theme = contextOooO0O0.getTheme();
        int i2 = OooO0o0;
        int i3 = OooO0o;
        this.OooO0Oo = M1.OooO00o(contextOooO0O0, i2, i3);
        int iOooO0OO = H1.OooO0OO(contextOooO0O0, C1293ak.OooO0OO.o00OoOO, getClass().getCanonicalName());
        TypedArray typedArrayObtainStyledAttributes = contextOooO0O0.obtainStyledAttributes(null, C1293ak.OooOOOO.ooooO0oo, i2, i3);
        int color = typedArrayObtainStyledAttributes.getColor(C1293ak.OooOOOO.oOO0, iOooO0OO);
        typedArrayObtainStyledAttributes.recycle();
        C1851j5 c1851j5 = new C1851j5(contextOooO0O0, null, i2, i3);
        c1851j5.OoooOoo(contextOooO0O0);
        c1851j5.o00o0O(ColorStateList.valueOf(color));
        if (Build.VERSION.SDK_INT >= 28) {
            TypedValue typedValue = new TypedValue();
            theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
            float dimension = typedValue.getDimension(OooO0O0().getResources().getDisplayMetrics());
            if (typedValue.type == 5 && dimension >= 0.0f) {
                c1851j5.ooOO(dimension);
            }
        }
        this.OooO0OO = c1851j5;
    }
}
