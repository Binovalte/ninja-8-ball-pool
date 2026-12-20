package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.gu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class C1715gu extends SpannableStringBuilder {

    @InterfaceC1485da
    public final Class<?> OooOOoo;

    @InterfaceC1485da
    public final List<OooO00o> OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.gu$OooO00o */
    public static class OooO00o implements TextWatcher, SpanWatcher {
        public final Object OooOOoo;
        public final AtomicInteger OooOo00 = new AtomicInteger(0);

        public OooO00o(Object obj) {
            this.OooOOoo = obj;
        }

        public final void OooO00o() {
            this.OooOo00.incrementAndGet();
        }

        public final boolean OooO0O0(Object obj) {
            return obj instanceof AbstractC3745oOOooO0O;
        }

        public final void OooO0OO() {
            this.OooOo00.decrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.OooOOoo).afterTextChanged(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ((TextWatcher) this.OooOOoo).beforeTextChanged(charSequence, i, i2, i3);
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i, int i2) {
            if (this.OooOo00.get() <= 0 || !OooO0O0(obj)) {
                ((SpanWatcher) this.OooOOoo).onSpanAdded(spannable, obj, i, i2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001e A[PHI: r11
          0x001e: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0013, B:12:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i, int i2, int i3, int i4) {
            int i5;
            int i6;
            if (this.OooOo00.get() <= 0 || !OooO0O0(obj)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    i5 = i;
                    i6 = i3;
                } else {
                    if (i > i2) {
                        i = 0;
                    }
                    if (i3 > i4) {
                        i5 = i;
                        i6 = 0;
                    } else {
                        i5 = i;
                        i6 = i3;
                    }
                }
                ((SpanWatcher) this.OooOOoo).onSpanChanged(spannable, obj, i5, i2, i6, i4);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i, int i2) {
            if (this.OooOo00.get() <= 0 || !OooO0O0(obj)) {
                ((SpanWatcher) this.OooOOoo).onSpanRemoved(spannable, obj, i, i2);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ((TextWatcher) this.OooOOoo).onTextChanged(charSequence, i, i2, i3);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public C1715gu(@InterfaceC1485da Class<?> cls) {
        this.OooOo00 = new ArrayList();
        C1827ih.OooOOO0(cls, "watcherClass cannot be null");
        this.OooOOoo = cls;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1485da
    public static C1715gu OooO0OO(@InterfaceC1485da Class<?> cls, @InterfaceC1485da CharSequence charSequence) {
        return new C1715gu(cls, charSequence);
    }

    public final void OooO() {
        for (int i = 0; i < this.OooOo00.size(); i++) {
            this.OooOo00.get(i).OooO0OO();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooO00o() {
        OooO0O0();
    }

    public final void OooO0O0() {
        for (int i = 0; i < this.OooOo00.size(); i++) {
            this.OooOo00.get(i).OooO00o();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooO0Oo() {
        OooO();
        OooO0o0();
    }

    public final OooO00o OooO0o(Object obj) {
        for (int i = 0; i < this.OooOo00.size(); i++) {
            OooO00o oooO00o = this.OooOo00.get(i);
            if (oooO00o.OooOOoo == obj) {
                return oooO00o;
            }
        }
        return null;
    }

    public final void OooO0o0() {
        for (int i = 0; i < this.OooOo00.size(); i++) {
            this.OooOo00.get(i).onTextChanged(this, 0, length(), length());
        }
    }

    public final boolean OooO0oO(@InterfaceC1485da Class<?> cls) {
        return this.OooOOoo == cls;
    }

    public final boolean OooO0oo(@InterfaceC0711Ka Object obj) {
        return obj != null && OooO0oO(obj.getClass());
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(@InterfaceC0711Ka Object obj) {
        OooO00o oooO00oOooO0o;
        if (OooO0oo(obj) && (oooO00oOooO0o = OooO0o(obj)) != null) {
            obj = oooO00oOooO0o;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(@InterfaceC0711Ka Object obj) {
        OooO00o oooO00oOooO0o;
        if (OooO0oo(obj) && (oooO00oOooO0o = OooO0o(obj)) != null) {
            obj = oooO00oOooO0o;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(@InterfaceC0711Ka Object obj) {
        OooO00o oooO00oOooO0o;
        if (OooO0oo(obj) && (oooO00oOooO0o = OooO0o(obj)) != null) {
            obj = oooO00oOooO0o;
        }
        return super.getSpanStart(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    @SuppressLint({"UnknownNullness"})
    public <T> T[] getSpans(int i, int i2, @InterfaceC1485da Class<T> cls) {
        if (!OooO0oO(cls)) {
            return (T[]) super.getSpans(i, i2, cls);
        }
        OooO00o[] oooO00oArr = (OooO00o[]) super.getSpans(i, i2, OooO00o.class);
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, oooO00oArr.length));
        for (int i3 = 0; i3 < oooO00oArr.length; i3++) {
            tArr[i3] = oooO00oArr[i3].OooOOoo;
        }
        return tArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i, int i2, @InterfaceC0711Ka Class cls) {
        if (cls == null || OooO0oO(cls)) {
            cls = OooO00o.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(@InterfaceC0711Ka Object obj) {
        OooO00o oooO00oOooO0o;
        if (OooO0oo(obj)) {
            oooO00oOooO0o = OooO0o(obj);
            if (oooO00oOooO0o != null) {
                obj = oooO00oOooO0o;
            }
        } else {
            oooO00oOooO0o = null;
        }
        super.removeSpan(obj);
        if (oooO00oOooO0o != null) {
            this.OooOo00.remove(oooO00oOooO0o);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(@InterfaceC0711Ka Object obj, int i, int i2, int i3) {
        if (OooO0oo(obj)) {
            OooO00o oooO00o = new OooO00o(obj);
            this.OooOo00.add(oooO00o);
            obj = oooO00o;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    @SuppressLint({"UnknownNullness"})
    public CharSequence subSequence(int i, int i2) {
        return new C1715gu(this.OooOOoo, this, i, i2);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public C1715gu(@InterfaceC1485da Class<?> cls, @InterfaceC1485da CharSequence charSequence) {
        super(charSequence);
        this.OooOo00 = new ArrayList();
        C1827ih.OooOOO0(cls, "watcherClass cannot be null");
        this.OooOOoo = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public C1715gu(@InterfaceC1485da Class<?> cls, @InterfaceC1485da CharSequence charSequence, int i, int i2) {
        super(charSequence, i, i2);
        this.OooOo00 = new ArrayList();
        C1827ih.OooOOO0(cls, "watcherClass cannot be null");
        this.OooOOoo = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        OooO0O0();
        super.replace(i, i2, charSequence);
        OooO();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @InterfaceC1485da
    public SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        OooO0O0();
        super.replace(i, i2, charSequence, i3, i4);
        OooO();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @InterfaceC1485da
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @InterfaceC1485da
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }
}
