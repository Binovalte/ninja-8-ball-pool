package com.ninja.engine;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.o000OO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2290o000OO0O {

    @Deprecated
    public static final int OooO00o = 0;

    @Deprecated
    public static final int OooO0O0 = 1;

    @Deprecated
    public static final int OooO0OO = 2;
    public static final int OooO0Oo = 1;
    public static final int OooO0o = 4;
    public static final int OooO0o0 = 2;
    public static final int OooO0oO = 8;
    public static final int OooO0oo = 16;

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0O$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0O$OooO0O0 */
    public static class OooO0O0 extends ViewGroup.MarginLayoutParams {
        public int OooO00o;

        public OooO0O0(int i) {
            this(-2, -1, i);
        }

        public OooO0O0(int i, int i2) {
            super(i, i2);
            this.OooO00o = 8388627;
        }

        public OooO0O0(int i, int i2, int i3) {
            super(i, i2);
            this.OooO00o = i3;
        }

        public OooO0O0(@InterfaceC1485da Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO00o = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.OooOooo);
            this.OooO00o = typedArrayObtainStyledAttributes.getInt(C5554yj.OooOOO0.Oooo000, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public OooO0O0(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO00o = 0;
        }

        public OooO0O0(OooO0O0 oooO0O0) {
            super((ViewGroup.MarginLayoutParams) oooO0O0);
            this.OooO00o = 0;
            this.OooO00o = oooO0O0.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0O$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0O$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC2291OooO0Oo {
        void OooO00o(boolean z);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0O$OooO0o */
    @Deprecated
    public static abstract class OooO0o {
        public static final int OooO00o = -1;

        public abstract OooO0o OooO(CharSequence charSequence);

        public abstract CharSequence OooO00o();

        public abstract View OooO0O0();

        public abstract Drawable OooO0OO();

        public abstract int OooO0Oo();

        public abstract CharSequence OooO0o();

        public abstract Object OooO0o0();

        public abstract void OooO0oO();

        public abstract OooO0o OooO0oo(@InterfaceC1513dw int i);

        public abstract OooO0o OooOO0(int i);

        public abstract OooO0o OooOO0O(View view);

        public abstract OooO0o OooOO0o(@InterfaceC3612oOOOo00 int i);

        public abstract OooO0o OooOOO(InterfaceC2293OooO0oO interfaceC2293OooO0oO);

        public abstract OooO0o OooOOO0(Drawable drawable);

        public abstract OooO0o OooOOOO(Object obj);

        public abstract OooO0o OooOOOo(int i);

        public abstract OooO0o OooOOo0(CharSequence charSequence);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0O$OooO0o0, reason: case insensitive filesystem */
    @Deprecated
    public interface InterfaceC2292OooO0o0 {
        boolean OooO00o(int i, long j);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OO0O$OooO0oO, reason: case insensitive filesystem */
    @Deprecated
    public interface InterfaceC2293OooO0oO {
        void OooO00o(OooO0o oooO0o, androidx.fragment.app.OooOO0 oooOO0);

        void OooO0O0(OooO0o oooO0o, androidx.fragment.app.OooOO0 oooOO0);

        void OooO0OO(OooO0o oooO0o, androidx.fragment.app.OooOO0 oooOO0);
    }

    @Deprecated
    public abstract void OooO(OooO0o oooO0o, int i);

    public abstract void OooO0oO(InterfaceC2291OooO0Oo interfaceC2291OooO0Oo);

    @Deprecated
    public abstract void OooO0oo(OooO0o oooO0o);

    @Deprecated
    public abstract void OooOO0(OooO0o oooO0o, int i, boolean z);

    @Deprecated
    public abstract void OooOO0O(OooO0o oooO0o, boolean z);

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOO0o() {
        return false;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOOO0() {
        return false;
    }

    public abstract View OooOOOO();

    public abstract int OooOOOo();

    public abstract int OooOOo();

    public float OooOOo0() {
        return 0.0f;
    }

    public int OooOOoo() {
        return 0;
    }

    @InterfaceC0711Ka
    public abstract CharSequence OooOo();

    @Deprecated
    public abstract int OooOo0();

    @Deprecated
    public abstract int OooOo00();

    @Deprecated
    public abstract int OooOo0O();

    @InterfaceC0711Ka
    @Deprecated
    public abstract OooO0o OooOo0o();

    @Deprecated
    public abstract int OooOoO();

    @Deprecated
    public abstract OooO0o OooOoO0(int i);

    public Context OooOoOO() {
        return null;
    }

    public abstract void OooOoo();

    @InterfaceC0711Ka
    public abstract CharSequence OooOoo0();

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOooO() {
        return false;
    }

    public boolean OooOooo() {
        return false;
    }

    @Deprecated
    public abstract void Oooo(OooO0o oooO0o);

    public abstract boolean Oooo000();

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo00O() {
        return false;
    }

    @Deprecated
    public abstract OooO0o Oooo00o();

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo0OO(int i, KeyEvent keyEvent) {
        return false;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo0o() {
        return false;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo0o0(KeyEvent keyEvent) {
        return false;
    }

    @Deprecated
    public abstract void Oooo0oO();

    public abstract void Oooo0oo(InterfaceC2291OooO0Oo interfaceC2291OooO0Oo);

    public abstract void OoooO(@InterfaceC0711Ka Drawable drawable);

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OoooO0() {
        return false;
    }

    @Deprecated
    public abstract void OoooO00(int i);

    @Deprecated
    public abstract void OoooO0O(OooO0o oooO0o);

    public abstract void OoooOO0(int i);

    public abstract void OoooOOO(View view, OooO0O0 oooO0O0);

    public abstract void OoooOo0(boolean z);

    public abstract void OoooOoO(int i);

    public abstract void OoooOoo(int i, int i2);

    public abstract void Ooooo00(boolean z);

    public abstract void Ooooo0o(boolean z);

    public abstract void OooooO0(boolean z);

    public abstract void OooooOO(boolean z);

    public void OooooOo(float f) {
        if (f != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    public void Oooooo(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    public void Oooooo0(int i) {
        if (i != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public AbstractC2274o000O o000000(AbstractC2274o000O.OooO00o oooO00o) {
        return null;
    }

    public abstract void o000OOo();

    public abstract void o000oOoO(View view);

    public abstract void o00Oo0(@InterfaceC3612oOOOo00 int i);

    public abstract void o00Ooo(Drawable drawable);

    @Deprecated
    public abstract void o00o0O(SpinnerAdapter spinnerAdapter, InterfaceC2292OooO0o0 interfaceC2292OooO0o0);

    @Deprecated
    public abstract void o00oO0O(int i);

    @Deprecated
    public abstract void o00oO0o(int i);

    public abstract void o00ooo(@InterfaceC3612oOOOo00 int i);

    public abstract void o0OO00O(@InterfaceC1513dw int i);

    public abstract void o0OOO0o(int i);

    public abstract void o0Oo0oo(CharSequence charSequence);

    public abstract void oo000o(Drawable drawable);

    public abstract void oo0o0Oo(CharSequence charSequence);

    public void Oooo0O0() {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOO(boolean z) {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void Oooo0(Configuration configuration) {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OoooOOo(boolean z) {
    }

    public void OoooooO(@InterfaceC1513dw int i) {
    }

    public void Ooooooo(@InterfaceC0711Ka CharSequence charSequence) {
    }

    public void o00O0O(boolean z) {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o0O0O00(CharSequence charSequence) {
    }

    public void o0OoOo0(@InterfaceC3612oOOOo00 int i) {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o0ooOO0(boolean z) {
    }

    public void o0ooOOo(Drawable drawable) {
    }

    public void o0ooOoO(Drawable drawable) {
    }

    public void ooOO(@InterfaceC0711Ka Drawable drawable) {
    }
}
