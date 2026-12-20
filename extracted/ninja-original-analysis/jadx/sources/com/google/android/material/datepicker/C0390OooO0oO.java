package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.app.framework.utils.ShellUtils;
import com.google.android.material.internal.CheckableImageButton;
import com.ninja.engine.AbstractC1225Zb;
import com.ninja.engine.AbstractC1289ag;
import com.ninja.engine.AbstractC3435oO0oo0o0;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2060ld;
import com.ninja.engine.C2086m1;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C3718oOOoOo;
import com.ninja.engine.C5000q5;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5131rt;
import com.ninja.engine.C5489xk;
import com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO;
import com.ninja.engine.InterfaceC0567Fb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC1597f5;
import com.ninja.engine.InterfaceC2888o0o00O0o;
import com.ninja.engine.InterfaceC3426oO0oo0;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.PH;
import com.ninja.engine.T6;
import com.ninja.engine.ViewOnTouchListenerC4641ooOoO0oo;
import com.ninja.engine.WE;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0390OooO0oO<S> extends DialogInterfaceOnCancelListenerC3515oOO0o0OO {
    public static final String o000OOo0 = "OVERRIDE_THEME_RES_ID";
    public static final String o000OOoO = "DATE_SELECTOR_KEY";
    public static final String o000Oo = "TITLE_TEXT_KEY";
    public static final String o000Oo00 = "CALENDAR_CONSTRAINTS_KEY";
    public static final String o000Oo0O = "DAY_VIEW_DECORATOR_KEY";
    public static final String o000Oo0o = "TITLE_TEXT_RES_ID_KEY";
    public static final String o000OoOO = "POSITIVE_BUTTON_TEXT_RES_ID_KEY";
    public static final String o000OoOo = "POSITIVE_BUTTON_TEXT_KEY";
    public static final String o000Ooo0 = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY";
    public static final String o000OooO = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY";
    public static final String o000Oooo = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY";
    public static final String o000o00 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY";
    public static final String o000o000 = "NEGATIVE_BUTTON_TEXT_KEY";
    public static final String o000o00O = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY";
    public static final String o000o00o = "INPUT_MODE_KEY";
    public static final int o000o0OO = 0;
    public static final int o000o0Oo = 1;
    public com.google.android.material.datepicker.OooO0o<S> o000;

    @InterfaceC5439ww
    public int o0000oO0;

    @InterfaceC0711Ka
    public InterfaceC3426oO0oo0<S> o0000oOO;
    public AbstractC1289ag<S> o0000oOo;

    @InterfaceC0711Ka
    public com.google.android.material.datepicker.OooO00o o0000oo0;

    @InterfaceC0711Ka
    public AbstractC3435oO0oo0o0 o0000ooO;

    @InterfaceC0711Ka
    public C1851j5 o000O;

    @InterfaceC1513dw
    public int o000O0;

    @InterfaceC1513dw
    public int o000O00;

    @InterfaceC1513dw
    public int o000O000;
    public CharSequence o000O00O;

    @InterfaceC1513dw
    public int o000O0O;
    public CharSequence o000O0O0;
    public CharSequence o000O0Oo;
    public boolean o000O0o;
    public TextView o000O0o0;
    public TextView o000O0oO;
    public CheckableImageButton o000O0oo;
    public Button o000OO00;

    @InterfaceC1513dw
    public int o000OO0O;

    @InterfaceC0711Ka
    public CharSequence o000OO0o;

    @InterfaceC0711Ka
    public CharSequence o000OOO;
    public CharSequence o000Oo0;
    public CharSequence o000OoO;
    public int o000Ooo;
    public boolean o0OoO0o;
    public static final Object oooo00o = "CONFIRM_BUTTON_TAG";
    public static final Object o000o0O0 = "CANCEL_BUTTON_TAG";
    public static final Object o000o0O = "TOGGLE_BUTTON_TAG";
    public final LinkedHashSet<InterfaceC1597f5<? super S>> o0000o0 = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> o0000o0O = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnCancelListener> o0000o0o = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> o0000o = new LinkedHashSet<>();

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oO$OooO00o */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C0390OooO0oO.this.o0000o0.iterator();
            while (it.hasNext()) {
                ((InterfaceC1597f5) it.next()).OooO00o(C0390OooO0oO.this.o00OO0oO());
            }
            C0390OooO0oO.this.o00O00o0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oO$OooO0O0 */
    public class OooO0O0 implements View.OnClickListener {
        public OooO0O0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C0390OooO0oO.this.o0000o0O.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            C0390OooO0oO.this.o00O00o0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oO$OooO0OO */
    public class OooO0OO implements InterfaceC0567Fb {
        public final /* synthetic */ int OooO00o;
        public final /* synthetic */ View OooO0O0;
        public final /* synthetic */ int OooO0OO;

        public OooO0OO(int i, View view, int i2) {
            this.OooO00o = i;
            this.OooO0O0 = view;
            this.OooO0OO = i2;
        }

        @Override // com.ninja.engine.InterfaceC0567Fb
        public C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
            int i = c2109mJ.OooO0o(C2109mJ.OooOOO0.OooO()).OooO0O0;
            if (this.OooO00o >= 0) {
                this.OooO0O0.getLayoutParams().height = this.OooO00o + i;
                View view2 = this.OooO0O0;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.OooO0O0;
            view3.setPadding(view3.getPaddingLeft(), this.OooO0OO + i, this.OooO0O0.getPaddingRight(), this.OooO0O0.getPaddingBottom());
            return c2109mJ;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oO$OooO0Oo, reason: case insensitive filesystem */
    public class C0391OooO0Oo extends AbstractC1225Zb<S> {
        public C0391OooO0Oo() {
        }

        @Override // com.ninja.engine.AbstractC1225Zb
        public void OooO00o() {
            C0390OooO0oO.this.o000OO00.setEnabled(false);
        }

        @Override // com.ninja.engine.AbstractC1225Zb
        public void OooO0O0(S s) {
            C0390OooO0oO c0390OooO0oO = C0390OooO0oO.this;
            c0390OooO0oO.o00OOoo(c0390OooO0oO.o00OO0OO());
            C0390OooO0oO.this.o000OO00.setEnabled(C0390OooO0oO.this.o00OO0().OooOOoo());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oO$OooO0o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0o {
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0oO$OooO0o0, reason: case insensitive filesystem */
    public static final class C0392OooO0o0<S> {
        public final InterfaceC3426oO0oo0<S> OooO00o;
        public com.google.android.material.datepicker.OooO00o OooO0OO;

        @InterfaceC0711Ka
        public AbstractC3435oO0oo0o0 OooO0Oo;
        public int OooO0O0 = 0;
        public int OooO0o0 = 0;
        public CharSequence OooO0o = null;
        public int OooO0oO = 0;
        public CharSequence OooO0oo = null;
        public int OooO = 0;
        public CharSequence OooOO0 = null;
        public int OooOO0O = 0;
        public CharSequence OooOO0o = null;
        public int OooOOO0 = 0;
        public CharSequence OooOOO = null;

        @InterfaceC0711Ka
        public S OooOOOO = null;
        public int OooOOOo = 0;

        public C0392OooO0o0(InterfaceC3426oO0oo0<S> interfaceC3426oO0oo0) {
            this.OooO00o = interfaceC3426oO0oo0;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @InterfaceC1485da
        public static <S> C0392OooO0o0<S> OooO0OO(@InterfaceC1485da InterfaceC3426oO0oo0<S> interfaceC3426oO0oo0) {
            return new C0392OooO0o0<>(interfaceC3426oO0oo0);
        }

        @InterfaceC1485da
        public static C0392OooO0o0<Long> OooO0Oo() {
            return new C0392OooO0o0<>(new C5131rt());
        }

        public static boolean OooO0o(T6 t6, com.google.android.material.datepicker.OooO00o oooO00o) {
            return t6.compareTo(oooO00o.OooOoo0()) >= 0 && t6.compareTo(oooO00o.OooOOO0()) <= 0;
        }

        @InterfaceC1485da
        public static C0392OooO0o0<C2060ld<Long, Long>> OooO0o0() {
            return new C0392OooO0o0<>(new C5489xk());
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooO(int i) {
            this.OooOOOo = i;
            return this;
        }

        @InterfaceC1485da
        public C0390OooO0oO<S> OooO00o() {
            if (this.OooO0OO == null) {
                this.OooO0OO = new com.google.android.material.datepicker.OooO00o.OooO0O0().OooO00o();
            }
            if (this.OooO0o0 == 0) {
                this.OooO0o0 = this.OooO00o.OooOO0();
            }
            S s = this.OooOOOO;
            if (s != null) {
                this.OooO00o.OooO0o(s);
            }
            if (this.OooO0OO.OooOoO() == null) {
                this.OooO0OO.Oooo000(OooO0O0());
            }
            return C0390OooO0oO.o0o0Oo(this);
        }

        public final T6 OooO0O0() {
            if (!this.OooO00o.OooOo00().isEmpty()) {
                T6 t6OooOO0o = T6.OooOO0o(this.OooO00o.OooOo00().iterator().next().longValue());
                if (OooO0o(t6OooOO0o, this.OooO0OO)) {
                    return t6OooOO0o;
                }
            }
            T6 t6OooOOO0 = T6.OooOOO0();
            return OooO0o(t6OooOOO0, this.OooO0OO) ? t6OooOOO0 : this.OooO0OO.OooOoo0();
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooO0oO(com.google.android.material.datepicker.OooO00o oooO00o) {
            this.OooO0OO = oooO00o;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooO0oo(@InterfaceC0711Ka AbstractC3435oO0oo0o0 abstractC3435oO0oo0o0) {
            this.OooO0Oo = abstractC3435oO0oo0o0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOO0(@InterfaceC1513dw int i) {
            this.OooOOO0 = i;
            this.OooOOO = null;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOO0O(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooOOO = charSequence;
            this.OooOOO0 = 0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOO0o(@InterfaceC1513dw int i) {
            this.OooOO0O = i;
            this.OooOO0o = null;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOOO(@InterfaceC1513dw int i) {
            this.OooO = i;
            this.OooOO0 = null;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOOO0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooOO0o = charSequence;
            this.OooOO0O = 0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOOOO(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooOO0 = charSequence;
            this.OooO = 0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOOOo(@InterfaceC1513dw int i) {
            this.OooO0oO = i;
            this.OooO0oo = null;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOOo(S s) {
            this.OooOOOO = s;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOOo0(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0oo = charSequence;
            this.OooO0oO = 0;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOOoo(@InterfaceC0711Ka SimpleDateFormat simpleDateFormat) {
            this.OooO00o.OooOOOO(simpleDateFormat);
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOo0(@InterfaceC1513dw int i) {
            this.OooO0o0 = i;
            this.OooO0o = null;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOo00(@InterfaceC5439ww int i) {
            this.OooO0O0 = i;
            return this;
        }

        @InterfaceC2888o0o00O0o
        @InterfaceC1485da
        public C0392OooO0o0<S> OooOo0O(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0o = charSequence;
            this.OooO0o0 = 0;
            return this;
        }
    }

    public static boolean o00OO(@InterfaceC1485da Context context) {
        return o00OOO(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC3426oO0oo0<S> o00OO0() {
        if (this.o0000oOO == null) {
            this.o0000oOO = (InterfaceC3426oO0oo0) OooOOo0().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.o0000oOO;
    }

    @InterfaceC1485da
    public static Drawable o00OO00O(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, C2503o00o0o0O.OooO0O0(context, C1293ak.C1296OooO0oO.o000O00O));
        stateListDrawable.addState(new int[0], C2503o00o0o0O.OooO0O0(context, C1293ak.C1296OooO0oO.o000O0Oo));
        return stateListDrawable;
    }

    @InterfaceC0711Ka
    public static CharSequence o00OO0O0(@InterfaceC0711Ka CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), ShellUtils.COMMAND_LINE_END);
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    public static int o00OO0o(@InterfaceC1485da Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C1293ak.OooO0o.o0OoOooO);
        int i = T6.OooOOO0().OooOo0O;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C1293ak.OooO0o.o0Ooo00o) * i) + ((i - 1) * resources.getDimensionPixelOffset(C1293ak.OooO0o.o0Oooo0o));
    }

    public static boolean o00OOO(@InterfaceC1485da Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C2086m1.OooO0oO(context, C1293ak.OooO0OO.o0o0O0o0, com.google.android.material.datepicker.OooO0o.class.getCanonicalName()), new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    public static boolean o00OOO0(@InterfaceC1485da Context context) {
        return o00OOO(context, C1293ak.OooO0OO.o0ooO00o);
    }

    public static long o00OOOo() {
        return T6.OooOOO0().OooOo;
    }

    public static long o00OOOoO() {
        return WE.OooOo0O().getTimeInMillis();
    }

    @InterfaceC1485da
    public static <S> C0390OooO0oO<S> o0o0Oo(@InterfaceC1485da C0392OooO0o0<S> c0392OooO0o0) {
        C0390OooO0oO<S> c0390OooO0oO = new C0390OooO0oO<>();
        Bundle bundle = new Bundle();
        bundle.putInt(o000OOo0, c0392OooO0o0.OooO0O0);
        bundle.putParcelable("DATE_SELECTOR_KEY", c0392OooO0o0.OooO00o);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c0392OooO0o0.OooO0OO);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", c0392OooO0o0.OooO0Oo);
        bundle.putInt(o000Oo0o, c0392OooO0o0.OooO0o0);
        bundle.putCharSequence(o000Oo, c0392OooO0o0.OooO0o);
        bundle.putInt(o000o00o, c0392OooO0o0.OooOOOo);
        bundle.putInt(o000OoOO, c0392OooO0o0.OooO0oO);
        bundle.putCharSequence(o000OoOo, c0392OooO0o0.OooO0oo);
        bundle.putInt(o000Ooo0, c0392OooO0o0.OooO);
        bundle.putCharSequence(o000OooO, c0392OooO0o0.OooOO0);
        bundle.putInt(o000Oooo, c0392OooO0o0.OooOO0O);
        bundle.putCharSequence(o000o000, c0392OooO0o0.OooOO0o);
        bundle.putInt(o000o00, c0392OooO0o0.OooOOO0);
        bundle.putCharSequence(o000o00O, c0392OooO0o0.OooOOO);
        c0390OooO0oO.o000o0O(bundle);
        return c0390OooO0oO;
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public final void o00000O0(@InterfaceC0711Ka Bundle bundle) {
        super.o00000O0(bundle);
        if (bundle == null) {
            bundle = OooOOo0();
        }
        this.o0000oO0 = bundle.getInt(o000OOo0);
        this.o0000oOO = (InterfaceC3426oO0oo0) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.o0000oo0 = (com.google.android.material.datepicker.OooO00o) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.o0000ooO = (AbstractC3435oO0oo0o0) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.o000O000 = bundle.getInt(o000Oo0o);
        this.o000OoO = bundle.getCharSequence(o000Oo);
        this.o000Ooo = bundle.getInt(o000o00o);
        this.o000O0O = bundle.getInt(o000OoOO);
        this.o000Oo0 = bundle.getCharSequence(o000OoOo);
        this.o000O00 = bundle.getInt(o000Ooo0);
        this.o000O00O = bundle.getCharSequence(o000OooO);
        this.o000O0 = bundle.getInt(o000Oooo);
        this.o000O0Oo = bundle.getCharSequence(o000o000);
        this.o000OO0O = bundle.getInt(o000o00);
        this.o000O0O0 = bundle.getCharSequence(o000o00O);
        CharSequence text = this.o000OoO;
        if (text == null) {
            text = o000OoOO().getResources().getText(this.o000O000);
        }
        this.o000OO0o = text;
        this.o000OOO = o00OO0O0(text);
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC1485da
    public final View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        View viewFindViewById;
        LinearLayout.LayoutParams layoutParams;
        View viewInflate = layoutInflater.inflate(this.o000O0o ? C1293ak.OooOO0O.o00000OO : C1293ak.OooOO0O.o00000O, viewGroup);
        Context context = viewInflate.getContext();
        AbstractC3435oO0oo0o0 abstractC3435oO0oo0o0 = this.o0000ooO;
        if (abstractC3435oO0oo0o0 != null) {
            abstractC3435oO0oo0o0.OooOOO0(context);
        }
        if (this.o000O0o) {
            viewFindViewById = viewInflate.findViewById(C1293ak.C1297OooO0oo.o00O);
            layoutParams = new LinearLayout.LayoutParams(o00OO0o(context), -2);
        } else {
            viewFindViewById = viewInflate.findViewById(C1293ak.C1297OooO0oo.o00OO000);
            layoutParams = new LinearLayout.LayoutParams(o00OO0o(context), -1);
        }
        viewFindViewById.setLayoutParams(layoutParams);
        TextView textView = (TextView) viewInflate.findViewById(C1293ak.C1297OooO0oo.oo0O);
        this.o000O0oO = textView;
        C1864jG.o000OOoO(textView, 1);
        this.o000O0oo = (CheckableImageButton) viewInflate.findViewById(C1293ak.C1297OooO0oo.o00OOO00);
        this.o000O0o0 = (TextView) viewInflate.findViewById(C1293ak.C1297OooO0oo.o00OOO);
        oo0O(context);
        this.o000OO00 = (Button) viewInflate.findViewById(C1293ak.C1297OooO0oo.o0000Ooo);
        if (o00OO0().OooOOoo()) {
            this.o000OO00.setEnabled(true);
        } else {
            this.o000OO00.setEnabled(false);
        }
        this.o000OO00.setTag(oooo00o);
        CharSequence charSequence = this.o000Oo0;
        if (charSequence != null) {
            this.o000OO00.setText(charSequence);
        } else {
            int i = this.o000O0O;
            if (i != 0) {
                this.o000OO00.setText(i);
            }
        }
        CharSequence charSequence2 = this.o000O00O;
        if (charSequence2 != null) {
            this.o000OO00.setContentDescription(charSequence2);
        } else if (this.o000O00 != 0) {
            this.o000OO00.setContentDescription(OooOOoo().getResources().getText(this.o000O00));
        }
        this.o000OO00.setOnClickListener(new OooO00o());
        Button button = (Button) viewInflate.findViewById(C1293ak.C1297OooO0oo.oo0o0Oo);
        button.setTag(o000o0O0);
        CharSequence charSequence3 = this.o000O0Oo;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i2 = this.o000O0;
            if (i2 != 0) {
                button.setText(i2);
            }
        }
        CharSequence text = this.o000O0O0;
        if (text != null) {
            button.setContentDescription(text);
        } else if (this.o000OO0O != 0) {
            text = OooOOoo().getResources().getText(this.o000OO0O);
            button.setContentDescription(text);
        }
        button.setOnClickListener(new OooO0O0());
        return viewInflate;
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public final void o0000OoO(@InterfaceC1485da Bundle bundle) {
        super.o0000OoO(bundle);
        bundle.putInt(o000OOo0, this.o0000oO0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.o0000oOO);
        com.google.android.material.datepicker.OooO00o.OooO0O0 oooO0O0 = new com.google.android.material.datepicker.OooO00o.OooO0O0(this.o0000oo0);
        com.google.android.material.datepicker.OooO0o<S> oooO0o = this.o000;
        T6 t6O00O0OOO = oooO0o == null ? null : oooO0o.o00O0OOO();
        if (t6O00O0OOO != null) {
            oooO0O0.OooO0Oo(t6O00O0OOO.OooOo);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", oooO0O0.OooO00o());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.o0000ooO);
        bundle.putInt(o000Oo0o, this.o000O000);
        bundle.putCharSequence(o000Oo, this.o000OoO);
        bundle.putInt(o000o00o, this.o000Ooo);
        bundle.putInt(o000OoOO, this.o000O0O);
        bundle.putCharSequence(o000OoOo, this.o000Oo0);
        bundle.putInt(o000Ooo0, this.o000O00);
        bundle.putCharSequence(o000OooO, this.o000O00O);
        bundle.putInt(o000Oooo, this.o000O0);
        bundle.putCharSequence(o000o000, this.o000O0Oo);
        bundle.putInt(o000o00, this.o000OO0O);
        bundle.putCharSequence(o000o00O, this.o000O0O0);
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public void o0000o0() {
        super.o0000o0();
        Window window = o00O0OOO().getWindow();
        if (this.o000O0o) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.o000O);
            o00OO00o(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = OoooO0O().getDimensionPixelOffset(C1293ak.OooO0o.o0Ooo0O0);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.o000O, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC4641ooOoO0oo(o00O0OOO(), rect));
        }
        o00OOOo0();
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, androidx.fragment.app.Fragment
    public void o0000o0O() {
        this.o0000oOo.o00O00OO();
        super.o0000o0O();
    }

    public void o00O() {
        this.o0000o0O.clear();
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO
    @InterfaceC1485da
    public final Dialog o00O0O0o(@InterfaceC0711Ka Bundle bundle) {
        Dialog dialog = new Dialog(o000OoOO(), o00OO0oo(o000OoOO()));
        Context context = dialog.getContext();
        this.o000O0o = o00OO(context);
        this.o000O = new C1851j5(context, null, C1293ak.OooO0OO.o0o0O0o0, C1293ak.OooOOO.oO0o0O00);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C1293ak.OooOOOO.oOO0oOO0, C1293ak.OooO0OO.o0o0O0o0, C1293ak.OooOOO.oO0o0O00);
        int color = typedArrayObtainStyledAttributes.getColor(C1293ak.OooOOOO.oOO0oOOO, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.o000O.OoooOoo(context);
        this.o000O.o00o0O(ColorStateList.valueOf(color));
        this.o000O.o00Ooo(C1864jG.OoooO(dialog.getWindow().getDecorView()));
        return dialog;
    }

    public boolean o00O0oO(DialogInterface.OnCancelListener onCancelListener) {
        return this.o0000o0o.add(onCancelListener);
    }

    public boolean o00O0oOO(DialogInterface.OnDismissListener onDismissListener) {
        return this.o0000o.add(onDismissListener);
    }

    public boolean o00O0oOo(View.OnClickListener onClickListener) {
        return this.o0000o0O.add(onClickListener);
    }

    public void o00O0oo() {
        this.o0000o0o.clear();
    }

    public boolean o00O0oo0(InterfaceC1597f5<? super S> interfaceC1597f5) {
        return this.o0000o0.add(interfaceC1597f5);
    }

    public void o00O0ooo() {
        this.o0000o.clear();
    }

    public void o00OO000() {
        this.o0000o0.clear();
    }

    public final void o00OO00o(Window window) {
        if (this.o0OoO0o) {
            return;
        }
        View viewFindViewById = o000Oooo().findViewById(C1293ak.C1297OooO0oo.o000OooO);
        C3718oOOoOo.OooO0O0(window, true, C5013qH.OooOO0(viewFindViewById), null);
        C1864jG.o000oo0o(viewFindViewById, new OooO0OO(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.o0OoO0o = true;
    }

    public final String o00OO0O() {
        return o00OO0().OooOOO(o000OoOO());
    }

    public String o00OO0OO() {
        return o00OO0().OooO0Oo(OooOOoo());
    }

    public int o00OO0o0() {
        return this.o000Ooo;
    }

    @InterfaceC0711Ka
    public final S o00OO0oO() {
        return o00OO0().OooOo0();
    }

    public final int o00OO0oo(Context context) {
        int i = this.o0000oO0;
        return i != 0 ? i : o00OO0().OooOOOo(context);
    }

    public final boolean o00OOO00() {
        return OoooO0O().getConfiguration().orientation == 2;
    }

    public final /* synthetic */ void o00OOO0O(View view) {
        this.o000OO00.setEnabled(o00OO0().OooOOoo());
        this.o000O0oo.toggle();
        this.o000Ooo = this.o000Ooo == 1 ? 0 : 1;
        o00OOooo(this.o000O0oo);
        o00OOOo0();
    }

    public boolean o00OOOO(DialogInterface.OnDismissListener onDismissListener) {
        return this.o0000o.remove(onDismissListener);
    }

    public boolean o00OOOO0(DialogInterface.OnCancelListener onCancelListener) {
        return this.o0000o0o.remove(onCancelListener);
    }

    public boolean o00OOOOo(View.OnClickListener onClickListener) {
        return this.o0000o0O.remove(onClickListener);
    }

    public final void o00OOOo0() {
        int iO00OO0oo = o00OO0oo(o000OoOO());
        C5000q5 c5000q5O00O0OoO = com.google.android.material.datepicker.OooO0o.o00O0OoO(o00OO0(), iO00OO0oo, this.o0000oo0, this.o0000ooO);
        this.o000 = c5000q5O00O0OoO;
        if (this.o000Ooo == 1) {
            c5000q5O00O0OoO = C5000q5.o00O00o(o00OO0(), iO00OO0oo, this.o0000oo0);
        }
        this.o0000oOo = c5000q5O00O0OoO;
        o00OOooO();
        o00OOoo(o00OO0OO());
        androidx.fragment.app.OooOO0 OooOo0 = OooOOo().OooOo0();
        OooOo0.OooOoo(C1293ak.C1297OooO0oo.o00O, this.o0000oOo);
        OooOo0.OooOOoo();
        this.o0000oOo.oOO00O(new C0391OooO0Oo());
    }

    @PH
    public void o00OOoo(String str) {
        this.o000O0oO.setContentDescription(o00OO0O());
        this.o000O0oO.setText(str);
    }

    public final void o00OOooO() {
        this.o000O0o0.setText((this.o000Ooo == 1 && o00OOO00()) ? this.o000OOO : this.o000OO0o);
    }

    public final void o00OOooo(@InterfaceC1485da CheckableImageButton checkableImageButton) {
        this.o000O0oo.setContentDescription(checkableImageButton.getContext().getString(this.o000Ooo == 1 ? C1293ak.OooOOO0.o000OOoO : C1293ak.OooOOO0.o000Oo0O));
    }

    public boolean oOooo0o(InterfaceC1597f5<? super S> interfaceC1597f5) {
        return this.o0000o0.remove(interfaceC1597f5);
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@InterfaceC1485da DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.o0000o0o.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // com.ninja.engine.DialogInterfaceOnCancelListenerC3515oOO0o0OO, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@InterfaceC1485da DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.o0000o.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) Oooooo();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    public final void oo0O(Context context) {
        this.o000O0oo.setTag(o000o0O);
        this.o000O0oo.setImageDrawable(o00OO00O(context));
        this.o000O0oo.setChecked(this.o000Ooo != 0);
        C1864jG.o000OOO(this.o000O0oo, null);
        o00OOooo(this.o000O0oo);
        this.o000O0oo.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.L1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.o00OOO0O(view);
            }
        });
    }
}
