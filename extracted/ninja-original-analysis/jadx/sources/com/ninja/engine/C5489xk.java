package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.datepicker.C0390OooO0oO;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: com.ninja.engine.xk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5489xk implements InterfaceC3426oO0oo0<C2060ld<Long, Long>> {
    public static final Parcelable.Creator<C5489xk> CREATOR = new OooO0OO();

    @InterfaceC0711Ka
    public CharSequence OooOOoo;
    public String OooOo00;

    @InterfaceC0711Ka
    public SimpleDateFormat OooOoO;
    public final String OooOo0 = " ";

    @InterfaceC0711Ka
    public Long OooOo0O = null;

    @InterfaceC0711Ka
    public Long OooOo0o = null;

    @InterfaceC0711Ka
    public Long OooOo = null;

    @InterfaceC0711Ka
    public Long OooOoO0 = null;

    /* JADX INFO: renamed from: com.ninja.engine.xk$OooO00o */
    public class OooO00o extends com.google.android.material.datepicker.OooO0OO {
        public final /* synthetic */ TextInputLayout OooOoOO;
        public final /* synthetic */ AbstractC1225Zb OooOoo;
        public final /* synthetic */ TextInputLayout OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, DateFormat dateFormat, TextInputLayout textInputLayout, com.google.android.material.datepicker.OooO00o oooO00o, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC1225Zb abstractC1225Zb) {
            super(str, dateFormat, textInputLayout, oooO00o);
            this.OooOoOO = textInputLayout2;
            this.OooOoo0 = textInputLayout3;
            this.OooOoo = abstractC1225Zb;
        }

        @Override // com.google.android.material.datepicker.OooO0OO
        public void OooO0o() {
            C5489xk.this.OooOo = null;
            C5489xk.this.OooOoO(this.OooOoOO, this.OooOoo0, this.OooOoo);
        }

        @Override // com.google.android.material.datepicker.OooO0OO
        public void OooO0oO(@InterfaceC0711Ka Long l) {
            C5489xk.this.OooOo = l;
            C5489xk.this.OooOoO(this.OooOoOO, this.OooOoo0, this.OooOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xk$OooO0O0 */
    public class OooO0O0 extends com.google.android.material.datepicker.OooO0OO {
        public final /* synthetic */ TextInputLayout OooOoOO;
        public final /* synthetic */ AbstractC1225Zb OooOoo;
        public final /* synthetic */ TextInputLayout OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(String str, DateFormat dateFormat, TextInputLayout textInputLayout, com.google.android.material.datepicker.OooO00o oooO00o, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, AbstractC1225Zb abstractC1225Zb) {
            super(str, dateFormat, textInputLayout, oooO00o);
            this.OooOoOO = textInputLayout2;
            this.OooOoo0 = textInputLayout3;
            this.OooOoo = abstractC1225Zb;
        }

        @Override // com.google.android.material.datepicker.OooO0OO
        public void OooO0o() {
            C5489xk.this.OooOoO0 = null;
            C5489xk.this.OooOoO(this.OooOoOO, this.OooOoo0, this.OooOoo);
        }

        @Override // com.google.android.material.datepicker.OooO0OO
        public void OooO0oO(@InterfaceC0711Ka Long l) {
            C5489xk.this.OooOoO0 = l;
            C5489xk.this.OooOoO(this.OooOoOO, this.OooOoo0, this.OooOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xk$OooO0OO */
    public class OooO0OO implements Parcelable.Creator<C5489xk> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5489xk createFromParcel(@InterfaceC1485da Parcel parcel) {
            C5489xk c5489xk = new C5489xk();
            c5489xk.OooOo0O = (Long) parcel.readValue(Long.class.getClassLoader());
            c5489xk.OooOo0o = (Long) parcel.readValue(Long.class.getClassLoader());
            return c5489xk;
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C5489xk[] newArray(int i) {
            return new C5489xk[i];
        }
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public View OooO0OO(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle, com.google.android.material.datepicker.OooO00o oooO00o, @InterfaceC1485da AbstractC1225Zb<C2060ld<Long, Long>> abstractC1225Zb) {
        View viewInflate = layoutInflater.inflate(C1293ak.OooOO0O.o0000O00, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(C1293ak.C1297OooO0oo.o0o0Oo);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(C1293ak.C1297OooO0oo.o00OOO0O);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (C5510y0.OooO0O0()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.OooOo00 = viewInflate.getResources().getString(C1293ak.OooOOO0.o000Ooo);
        SimpleDateFormat simpleDateFormatOooO0oO = this.OooOoO;
        boolean z = simpleDateFormatOooO0oO != null;
        if (!z) {
            simpleDateFormatOooO0oO = WE.OooO0oO();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatOooO0oO;
        Long l = this.OooOo0O;
        if (l != null) {
            editText.setText(simpleDateFormat.format(l));
            this.OooOo = this.OooOo0O;
        }
        Long l2 = this.OooOo0o;
        if (l2 != null) {
            editText2.setText(simpleDateFormat.format(l2));
            this.OooOoO0 = this.OooOo0o;
        }
        String pattern = z ? simpleDateFormat.toPattern() : WE.OooO0oo(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new OooO00o(pattern, simpleDateFormat, textInputLayout, oooO00o, textInputLayout, textInputLayout2, abstractC1225Zb));
        editText2.addTextChangedListener(new OooO0O0(pattern, simpleDateFormat, textInputLayout2, oooO00o, textInputLayout, textInputLayout2, abstractC1225Zb));
        C3429oO0oo00o.OooO0OO(editText, editText2);
        return viewInflate;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public String OooO0Oo(@InterfaceC1485da Context context) {
        Resources resources = context.getResources();
        Long l = this.OooOo0O;
        if (l == null && this.OooOo0o == null) {
            return resources.getString(C1293ak.OooOOO0.o000O0O0);
        }
        Long l2 = this.OooOo0o;
        if (l2 == null) {
            return resources.getString(C1293ak.OooOOO0.o000O0, C3430oO0oo0O.OooO0OO(l.longValue()));
        }
        if (l == null) {
            return resources.getString(C1293ak.OooOOO0.o000O00O, C3430oO0oo0O.OooO0OO(l2.longValue()));
        }
        C2060ld<String, String> c2060ldOooO00o = C3430oO0oo0O.OooO00o(l, l2);
        return resources.getString(C1293ak.OooOOO0.o000O0Oo, c2060ldOooO00o.OooO00o, c2060ldOooO00o.OooO0O0);
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public Collection<C2060ld<Long, Long>> OooO0o0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2060ld(this.OooOo0O, this.OooOo0o));
        return arrayList;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public int OooOO0() {
        return C1293ak.OooOOO0.o000OO0O;
    }

    public final void OooOO0O(@InterfaceC1485da TextInputLayout textInputLayout, @InterfaceC1485da TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.OooOo00.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOO0o, reason: merged with bridge method [inline-methods] */
    public C2060ld<Long, Long> OooOo0() {
        return new C2060ld<>(this.OooOo0O, this.OooOo0o);
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public String OooOOO(@InterfaceC1485da Context context) {
        Resources resources = context.getResources();
        C2060ld<String, String> c2060ldOooO00o = C3430oO0oo0O.OooO00o(this.OooOo0O, this.OooOo0o);
        String str = c2060ldOooO00o.OooO00o;
        String string = str == null ? resources.getString(C1293ak.OooOOO0.o0000o0o) : str;
        String str2 = c2060ldOooO00o.OooO0O0;
        return resources.getString(C1293ak.OooOOO0.o0000o0, string, str2 == null ? resources.getString(C1293ak.OooOOO0.o0000o0o) : str2);
    }

    public final boolean OooOOO0(long j, long j2) {
        return j <= j2;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public void OooOOOO(@InterfaceC0711Ka SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            simpleDateFormat = (SimpleDateFormat) WE.OooOOo0(simpleDateFormat);
        }
        this.OooOoO = simpleDateFormat;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public int OooOOOo(@InterfaceC1485da Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return C2086m1.OooO0oO(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(C1293ak.OooO0o.o0Oooo0) ? C1293ak.OooO0OO.o0o0O0o : C1293ak.OooO0OO.o0o00ooo, C0390OooO0oO.class.getCanonicalName());
    }

    public final void OooOOo(@InterfaceC1485da TextInputLayout textInputLayout, @InterfaceC1485da TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.OooOo00);
        textInputLayout2.setError(" ");
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public boolean OooOOoo() {
        Long l = this.OooOo0O;
        return (l == null || this.OooOo0o == null || !OooOOO0(l.longValue(), this.OooOo0o.longValue())) ? false : true;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    /* JADX INFO: renamed from: OooOo, reason: merged with bridge method [inline-methods] */
    public void OooO0o(@InterfaceC1485da C2060ld<Long, Long> c2060ld) {
        Long l = c2060ld.OooO00o;
        if (l != null && c2060ld.OooO0O0 != null) {
            C1827ih.OooO00o(OooOOO0(l.longValue(), c2060ld.OooO0O0.longValue()));
        }
        Long l2 = c2060ld.OooO00o;
        this.OooOo0O = l2 == null ? null : Long.valueOf(WE.OooO00o(l2.longValue()));
        Long l3 = c2060ld.OooO0O0;
        this.OooOo0o = l3 != null ? Long.valueOf(WE.OooO00o(l3.longValue())) : null;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public Collection<Long> OooOo00() {
        ArrayList arrayList = new ArrayList();
        Long l = this.OooOo0O;
        if (l != null) {
            arrayList.add(l);
        }
        Long l2 = this.OooOo0o;
        if (l2 != null) {
            arrayList.add(l2);
        }
        return arrayList;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public void OooOo0O(long j) {
        Long l = this.OooOo0O;
        if (l != null) {
            if (this.OooOo0o == null && OooOOO0(l.longValue(), j)) {
                this.OooOo0o = Long.valueOf(j);
                return;
            }
            this.OooOo0o = null;
        }
        this.OooOo0O = Long.valueOf(j);
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC0711Ka
    public String OooOo0o() {
        if (TextUtils.isEmpty(this.OooOOoo)) {
            return null;
        }
        return this.OooOOoo.toString();
    }

    public final void OooOoO(@InterfaceC1485da TextInputLayout textInputLayout, @InterfaceC1485da TextInputLayout textInputLayout2, @InterfaceC1485da AbstractC1225Zb<C2060ld<Long, Long>> abstractC1225Zb) {
        Long l = this.OooOo;
        if (l != null && this.OooOoO0 != null) {
            if (OooOOO0(l.longValue(), this.OooOoO0.longValue())) {
                this.OooOo0O = this.OooOo;
                this.OooOo0o = this.OooOoO0;
                abstractC1225Zb.OooO0O0(OooOo0());
            } else {
                OooOOo(textInputLayout, textInputLayout2);
            }
            OooOoO0(textInputLayout, textInputLayout2);
        }
        OooOO0O(textInputLayout, textInputLayout2);
        abstractC1225Zb.OooO00o();
        OooOoO0(textInputLayout, textInputLayout2);
    }

    public final void OooOoO0(@InterfaceC1485da TextInputLayout textInputLayout, @InterfaceC1485da TextInputLayout textInputLayout2) {
        CharSequence error;
        if (TextUtils.isEmpty(textInputLayout.getError())) {
            error = !TextUtils.isEmpty(textInputLayout2.getError()) ? textInputLayout2.getError() : null;
        } else {
            error = textInputLayout.getError();
        }
        this.OooOOoo = error;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        parcel.writeValue(this.OooOo0O);
        parcel.writeValue(this.OooOo0o);
    }
}
