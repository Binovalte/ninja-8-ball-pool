package com.ninja.engine;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,88:1\n55#1,12:89\n84#1,3:101\n55#1,12:104\n84#1,3:116\n55#1,12:119\n84#1,3:131\n*S KotlinDebug\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n30#1:89,12\n30#1:101,3\n39#1:104,12\n39#1:116,3\n48#1:119,12\n48#1:131,3\n*E\n"})
public final class Oy {

    /* JADX INFO: renamed from: com.ninja.engine.Oy$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0939OooO0Oo implements TextWatcher {
        public final /* synthetic */ InterfaceC4234oo0OO00<Editable, C1736hE> OooOOoo;
        public final /* synthetic */ InterfaceC4247oo0OOOo<CharSequence, Integer, Integer, Integer, C1736hE> OooOo0;
        public final /* synthetic */ InterfaceC4247oo0OOOo<CharSequence, Integer, Integer, Integer, C1736hE> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public C0939OooO0Oo(InterfaceC4234oo0OO00<? super Editable, C1736hE> interfaceC4234oo0OO00, InterfaceC4247oo0OOOo<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C1736hE> interfaceC4247oo0OOOo, InterfaceC4247oo0OOOo<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C1736hE> interfaceC4247oo0OOOo2) {
            this.OooOOoo = interfaceC4234oo0OO00;
            this.OooOo00 = interfaceC4247oo0OOOo;
            this.OooOo0 = interfaceC4247oo0OOOo2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.OooOOoo.OooOoO(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.OooOo00.Oooo0o0(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.OooOo0.Oooo0o0(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    @InterfaceC1993ka
    public static final TextWatcher OooO00o(@InterfaceC1993ka TextView textView, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C1736hE> interfaceC4247oo0OOOo, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C1736hE> interfaceC4247oo0OOOo2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Editable, C1736hE> interfaceC4234oo0OO00) {
        C0939OooO0Oo c0939OooO0Oo = new C0939OooO0Oo(interfaceC4234oo0OO00, interfaceC4247oo0OOOo, interfaceC4247oo0OOOo2);
        textView.addTextChangedListener(c0939OooO0Oo);
        return c0939OooO0Oo;
    }

    public static /* synthetic */ TextWatcher OooO0O0(TextView textView, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo, InterfaceC4247oo0OOOo interfaceC4247oo0OOOo2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            interfaceC4247oo0OOOo = OooO00o.OooOo00;
        }
        if ((i & 2) != 0) {
            interfaceC4247oo0OOOo2 = OooO0O0.OooOo00;
        }
        if ((i & 4) != 0) {
            interfaceC4234oo0OO00 = OooO0OO.OooOo00;
        }
        C0939OooO0Oo c0939OooO0Oo = new C0939OooO0Oo(interfaceC4234oo0OO00, interfaceC4247oo0OOOo, interfaceC4247oo0OOOo2);
        textView.addTextChangedListener(c0939OooO0Oo);
        return c0939OooO0Oo;
    }

    @InterfaceC1993ka
    public static final TextWatcher OooO0OO(@InterfaceC1993ka TextView textView, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Editable, C1736hE> interfaceC4234oo0OO00) {
        C0940OooO0o0 c0940OooO0o0 = new C0940OooO0o0(interfaceC4234oo0OO00);
        textView.addTextChangedListener(c0940OooO0o0);
        return c0940OooO0o0;
    }

    @InterfaceC1993ka
    public static final TextWatcher OooO0Oo(@InterfaceC1993ka TextView textView, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C1736hE> interfaceC4247oo0OOOo) {
        OooO0o oooO0o = new OooO0o(interfaceC4247oo0OOOo);
        textView.addTextChangedListener(oooO0o);
        return oooO0o;
    }

    @InterfaceC1993ka
    public static final TextWatcher OooO0o0(@InterfaceC1993ka TextView textView, @InterfaceC1993ka InterfaceC4247oo0OOOo<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, C1736hE> interfaceC4247oo0OOOo) {
        C0941OooO0oO c0941OooO0oO = new C0941OooO0oO(interfaceC4247oo0OOOo);
        textView.addTextChangedListener(c0941OooO0oO);
        return c0941OooO0oO;
    }

    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Editable, C1736hE> {
        public static final OooO0OO OooOo00 = new OooO0OO();

        public OooO0OO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(Editable editable) {
            OooO0OO(editable);
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(Editable editable) {
        }
    }

    @InterfaceC1585eu({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,82:1\n63#2:83\n62#3:84\n*E\n"})
    public static final class OooO0o implements TextWatcher {
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOOoo;

        public OooO0o(InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
            this.OooOOoo = interfaceC4247oo0OOOo;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.OooOOoo.Oooo0o0(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oy$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n*L\n1#1,82:1\n63#2:83\n59#3:84\n*E\n"})
    public static final class C0941OooO0oO implements TextWatcher {
        public final /* synthetic */ InterfaceC4247oo0OOOo OooOOoo;

        public C0941OooO0oO(InterfaceC4247oo0OOOo interfaceC4247oo0OOOo) {
            this.OooOOoo = interfaceC4247oo0OOOo;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.OooOOoo.Oooo0o0(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class OooO00o extends O000OO0O implements InterfaceC4247oo0OOOo<CharSequence, Integer, Integer, Integer, C1736hE> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(4);
        }

        @Override // com.ninja.engine.InterfaceC4247oo0OOOo
        public /* bridge */ /* synthetic */ C1736hE Oooo0o0(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            OooO0OO(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class OooO0O0 extends O000OO0O implements InterfaceC4247oo0OOOo<CharSequence, Integer, Integer, Integer, C1736hE> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(4);
        }

        @Override // com.ninja.engine.InterfaceC4247oo0OOOo
        public /* bridge */ /* synthetic */ C1736hE Oooo0o0(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
            OooO0OO(charSequence, num.intValue(), num2.intValue(), num3.intValue());
            return C1736hE.OooO00o;
        }

        public final void OooO0OO(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oy$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,82:1\n59#2:83\n62#3:84\n*E\n"})
    public static final class C0940OooO0o0 implements TextWatcher {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooOOoo;

        public C0940OooO0o0(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooOOoo = interfaceC4234oo0OO00;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            this.OooOOoo.OooOoO(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
