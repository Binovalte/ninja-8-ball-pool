package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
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

/* JADX INFO: renamed from: com.ninja.engine.rt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5131rt implements InterfaceC3426oO0oo0<Long> {
    public static final Parcelable.Creator<C5131rt> CREATOR = new OooO0O0();

    @InterfaceC0711Ka
    public CharSequence OooOOoo;

    @InterfaceC0711Ka
    public SimpleDateFormat OooOo0;

    @InterfaceC0711Ka
    public Long OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.rt$OooO00o */
    public class OooO00o extends com.google.android.material.datepicker.OooO0OO {
        public final /* synthetic */ AbstractC1225Zb OooOoOO;
        public final /* synthetic */ TextInputLayout OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, DateFormat dateFormat, TextInputLayout textInputLayout, com.google.android.material.datepicker.OooO00o oooO00o, AbstractC1225Zb abstractC1225Zb, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, oooO00o);
            this.OooOoOO = abstractC1225Zb;
            this.OooOoo0 = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.OooO0OO
        public void OooO0o() {
            C5131rt.this.OooOOoo = this.OooOoo0.getError();
            this.OooOoOO.OooO00o();
        }

        @Override // com.google.android.material.datepicker.OooO0OO
        public void OooO0oO(@InterfaceC0711Ka Long l) {
            if (l == null) {
                C5131rt.this.OooO0oo();
            } else {
                C5131rt.this.OooOo0O(l.longValue());
            }
            C5131rt.this.OooOOoo = null;
            this.OooOoOO.OooO0O0(C5131rt.this.OooOo0());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.rt$OooO0O0 */
    public class OooO0O0 implements Parcelable.Creator<C5131rt> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5131rt createFromParcel(@InterfaceC1485da Parcel parcel) {
            C5131rt c5131rt = new C5131rt();
            c5131rt.OooOo00 = (Long) parcel.readValue(Long.class.getClassLoader());
            return c5131rt;
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C5131rt[] newArray(int i) {
            return new C5131rt[i];
        }
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public Long OooOo0() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public View OooO0OO(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle, com.google.android.material.datepicker.OooO00o oooO00o, @InterfaceC1485da AbstractC1225Zb<Long> abstractC1225Zb) {
        View viewInflate = layoutInflater.inflate(C1293ak.OooOO0O.o0000, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(C1293ak.C1297OooO0oo.o00OOO0);
        EditText editText = textInputLayout.getEditText();
        if (C5510y0.OooO0O0()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatOooO0oO = this.OooOo0;
        boolean z = simpleDateFormatOooO0oO != null;
        if (!z) {
            simpleDateFormatOooO0oO = WE.OooO0oO();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatOooO0oO;
        String pattern = z ? simpleDateFormat.toPattern() : WE.OooO0oo(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l = this.OooOo00;
        if (l != null) {
            editText.setText(simpleDateFormat.format(l));
        }
        editText.addTextChangedListener(new OooO00o(pattern, simpleDateFormat, textInputLayout, oooO00o, abstractC1225Zb, textInputLayout));
        C3429oO0oo00o.OooO0OO(editText);
        return viewInflate;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public String OooO0Oo(@InterfaceC1485da Context context) {
        Resources resources = context.getResources();
        Long l = this.OooOo00;
        if (l == null) {
            return resources.getString(C1293ak.OooOOO0.o0000oo0);
        }
        return resources.getString(C1293ak.OooOOO0.o0000oOO, C3430oO0oo0O.OooOOO0(l.longValue()));
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public Collection<C2060ld<Long, Long>> OooO0o0() {
        return new ArrayList();
    }

    public final void OooO0oo() {
        this.OooOo00 = null;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public int OooOO0() {
        return C1293ak.OooOOO0.o0000oOo;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public void OooO0o(@InterfaceC0711Ka Long l) {
        this.OooOo00 = l == null ? null : Long.valueOf(WE.OooO00o(l.longValue()));
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public String OooOOO(@InterfaceC1485da Context context) {
        Resources resources = context.getResources();
        Long l = this.OooOo00;
        return resources.getString(C1293ak.OooOOO0.o0000o0O, l == null ? resources.getString(C1293ak.OooOOO0.o0000o0o) : C3430oO0oo0O.OooOOO0(l.longValue()));
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public void OooOOOO(@InterfaceC0711Ka SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            simpleDateFormat = (SimpleDateFormat) WE.OooOOo0(simpleDateFormat);
        }
        this.OooOo0 = simpleDateFormat;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public int OooOOOo(Context context) {
        return C2086m1.OooO0oO(context, C1293ak.OooO0OO.o0o0O0o, C0390OooO0oO.class.getCanonicalName());
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public boolean OooOOoo() {
        return this.OooOo00 != null;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC1485da
    public Collection<Long> OooOo00() {
        ArrayList arrayList = new ArrayList();
        Long l = this.OooOo00;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    public void OooOo0O(long j) {
        this.OooOo00 = Long.valueOf(j);
    }

    @Override // com.ninja.engine.InterfaceC3426oO0oo0
    @InterfaceC0711Ka
    public String OooOo0o() {
        if (TextUtils.isEmpty(this.OooOOoo)) {
            return null;
        }
        return this.OooOOoo.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        parcel.writeValue(this.OooOo00);
    }
}
