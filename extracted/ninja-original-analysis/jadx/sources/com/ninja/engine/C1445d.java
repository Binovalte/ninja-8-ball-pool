package com.ninja.engine;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.ninja.engine.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1445d extends C2477o00o0 {
    public static final InterfaceC5201t<Throwable> Oooo = new OooO00o();
    public static final String Oooo0oo = "d";

    @InterfaceC0711Ka
    public InterfaceC5201t<Throwable> OooOo;
    public final InterfaceC5201t<C1517e> OooOo0O;
    public final InterfaceC5201t<Throwable> OooOo0o;
    public final C1937k OooOoO;

    @InterfaceC3612oOOOo00
    public int OooOoO0;
    public boolean OooOoOO;

    @InterfaceC0598Gk
    public int OooOoo;
    public String OooOoo0;
    public boolean OooOooO;
    public boolean OooOooo;
    public boolean Oooo0;
    public boolean Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public EnumC0477Bl Oooo0O0;
    public final Set<InterfaceC5443x> Oooo0OO;

    @InterfaceC0711Ka
    public D<C1517e> Oooo0o;
    public int Oooo0o0;

    @InterfaceC0711Ka
    public C1517e Oooo0oO;

    /* JADX INFO: renamed from: com.ninja.engine.d$OooO00o */
    public class OooO00o implements InterfaceC5201t<Throwable> {
        @Override // com.ninja.engine.InterfaceC5201t
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (!C1862jF.OooOO0O(th)) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
            C3487oOO00oo0.OooO0o("Unable to load composition.", th);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.d$OooO0O0 */
    public class OooO0O0 implements InterfaceC5201t<C1517e> {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC5201t
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void onResult(C1517e c1517e) {
            C1445d.this.setComposition(c1517e);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.d$OooO0OO */
    public class OooO0OO implements InterfaceC5201t<Throwable> {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.InterfaceC5201t
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            if (C1445d.this.OooOoO0 != 0) {
                C1445d c1445d = C1445d.this;
                c1445d.setImageResource(c1445d.OooOoO0);
            }
            (C1445d.this.OooOo == null ? C1445d.Oooo : C1445d.this.OooOo).onResult(th);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.d$OooO0Oo, reason: case insensitive filesystem */
    public class CallableC1446OooO0Oo implements Callable<C<C1517e>> {
        public final /* synthetic */ int OooO00o;

        public CallableC1446OooO0Oo(int i) {
            this.OooO00o = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1445d.this.Oooo0 ? C1649g.OooOo0(C1445d.this.getContext(), this.OooO00o) : C1649g.OooOo0O(C1445d.this.getContext(), this.OooO00o, null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.d$OooO0o */
    public class OooO0o<T> extends F<T> {
        public final /* synthetic */ InterfaceC2149mt OooO0Oo;

        public OooO0o(InterfaceC2149mt interfaceC2149mt) {
            this.OooO0Oo = interfaceC2149mt;
        }

        @Override // com.ninja.engine.F
        public T OooO00o(C2084m<T> c2084m) {
            return (T) this.OooO0Oo.OooO00o(c2084m);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.d$OooO0o0, reason: case insensitive filesystem */
    public class CallableC1447OooO0o0 implements Callable<C<C1517e>> {
        public final /* synthetic */ String OooO00o;

        public CallableC1447OooO0o0(String str) {
            this.OooO00o = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1445d.this.Oooo0 ? C1649g.OooO0oO(C1445d.this.getContext(), this.OooO00o) : C1649g.OooO0oo(C1445d.this.getContext(), this.OooO00o, null);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.d$OooO0oO, reason: case insensitive filesystem */
    public static /* synthetic */ class C1448OooO0oO {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC0477Bl.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC0477Bl.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC0477Bl.SOFTWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC0477Bl.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.d$OooO0oo, reason: case insensitive filesystem */
    public static class C1449OooO0oo extends View.BaseSavedState {
        public static final Parcelable.Creator<C1449OooO0oo> CREATOR = new OooO00o();
        public String OooOOoo;
        public int OooOo;
        public float OooOo0;
        public int OooOo00;
        public boolean OooOo0O;
        public String OooOo0o;
        public int OooOoO0;

        /* JADX INFO: renamed from: com.ninja.engine.d$OooO0oo$OooO00o */
        public class OooO00o implements Parcelable.Creator<C1449OooO0oo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C1449OooO0oo createFromParcel(Parcel parcel) {
                return new C1449OooO0oo(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C1449OooO0oo[] newArray(int i) {
                return new C1449OooO0oo[i];
            }
        }

        public C1449OooO0oo(Parcel parcel) {
            super(parcel);
            this.OooOOoo = parcel.readString();
            this.OooOo0 = parcel.readFloat();
            this.OooOo0O = parcel.readInt() == 1;
            this.OooOo0o = parcel.readString();
            this.OooOo = parcel.readInt();
            this.OooOoO0 = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.OooOOoo);
            parcel.writeFloat(this.OooOo0);
            parcel.writeInt(this.OooOo0O ? 1 : 0);
            parcel.writeString(this.OooOo0o);
            parcel.writeInt(this.OooOo);
            parcel.writeInt(this.OooOoO0);
        }

        public /* synthetic */ C1449OooO0oo(Parcel parcel, OooO00o oooO00o) {
            this(parcel);
        }

        public C1449OooO0oo(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public C1445d(Context context) {
        super(context);
        this.OooOo0O = new OooO0O0();
        this.OooOo0o = new OooO0OO();
        this.OooOoO0 = 0;
        this.OooOoO = new C1937k();
        this.OooOooO = false;
        this.OooOooo = false;
        this.Oooo000 = false;
        this.Oooo00O = false;
        this.Oooo00o = false;
        this.Oooo0 = true;
        this.Oooo0O0 = EnumC0477Bl.AUTOMATIC;
        this.Oooo0OO = new HashSet();
        this.Oooo0o0 = 0;
        OooOo0o(null, C1001Rj.OooO0O0.o000oo0);
    }

    private void setCompositionTask(D<C1517e> d) {
        OooOOOO();
        OooOOO();
        this.Oooo0o = d.OooO0o(this.OooOo0O).OooO0o0(this.OooOo0o);
    }

    public void OooO(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.OooOoO.OooO0oo(animatorUpdateListener);
    }

    public void OooO0oO(Animator.AnimatorListener animatorListener) {
        this.OooOoO.OooO0o(animatorListener);
    }

    @InterfaceC1300am(api = 19)
    public void OooO0oo(Animator.AnimatorPauseListener animatorPauseListener) {
        this.OooOoO.OooO0oO(animatorPauseListener);
    }

    public boolean OooOO0(@InterfaceC1485da InterfaceC5443x interfaceC5443x) {
        C1517e c1517e = this.Oooo0oO;
        if (c1517e != null) {
            interfaceC5443x.OooO00o(c1517e);
        }
        return this.Oooo0OO.add(interfaceC5443x);
    }

    public <T> void OooOO0O(C4914oooooo0 c4914oooooo0, T t, F<T> f) {
        this.OooOoO.OooO(c4914oooooo0, t, f);
    }

    public <T> void OooOO0o(C4914oooooo0 c4914oooooo0, T t, InterfaceC2149mt<T> interfaceC2149mt) {
        this.OooOoO.OooO(c4914oooooo0, t, new OooO0o(interfaceC2149mt));
    }

    public final void OooOOO() {
        D<C1517e> d = this.Oooo0o;
        if (d != null) {
            d.OooOO0O(this.OooOo0O);
            this.Oooo0o.OooOO0(this.OooOo0o);
        }
    }

    @InterfaceC5202t0
    public void OooOOO0() {
        this.Oooo000 = false;
        this.OooOooo = false;
        this.OooOooO = false;
        this.OooOoO.OooOOOO();
        OooOOo();
    }

    public final void OooOOOO() {
        this.Oooo0oO = null;
        this.OooOoO.OooOOOo();
    }

    public void OooOOOo() {
        this.OooOoO.OooOOo0();
    }

    public final void OooOOo() {
        C1517e c1517e;
        C1517e c1517e2;
        int i;
        int i2 = C1448OooO0oO.OooO00o[this.Oooo0O0.ordinal()];
        int i3 = 2;
        if (i2 != 1 && (i2 == 2 || i2 != 3 || (((c1517e = this.Oooo0oO) != null && c1517e.OooOOo() && Build.VERSION.SDK_INT < 28) || (((c1517e2 = this.Oooo0oO) != null && c1517e2.OooOOO0() > 4) || (i = Build.VERSION.SDK_INT) == 24 || i == 25)))) {
            i3 = 1;
        }
        if (i3 != getLayerType()) {
            setLayerType(i3, null);
        }
    }

    public void OooOOo0(boolean z) {
        this.OooOoO.OooOo0(z);
    }

    public final D<C1517e> OooOOoo(String str) {
        if (isInEditMode()) {
            return new D<>(new CallableC1447OooO0o0(str), true);
        }
        return this.Oooo0 ? C1649g.OooO0o0(getContext(), str) : C1649g.OooO0o(getContext(), str, null);
    }

    public boolean OooOo() {
        return this.OooOoO.OoooO0();
    }

    public boolean OooOo0() {
        return this.OooOoO.Oooo();
    }

    public final D<C1517e> OooOo00(@InterfaceC0598Gk int i) {
        if (isInEditMode()) {
            return new D<>(new CallableC1446OooO0Oo(i), true);
        }
        return this.Oooo0 ? C1649g.OooOOoo(getContext(), i) : C1649g.OooOo00(getContext(), i, null);
    }

    public boolean OooOo0O() {
        return this.OooOoO.OoooO00();
    }

    public final void OooOo0o(@InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1001Rj.C1006OooOO0o.o0ooOO, i, 0);
        this.Oooo0 = typedArrayObtainStyledAttributes.getBoolean(C1001Rj.C1006OooOO0o.o00oOOO0, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOoO0);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOOoO);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oo00O);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C1001Rj.C1006OooOO0o.o00oOoO0, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(C1001Rj.C1006OooOO0o.o00oOOoO);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(C1001Rj.C1006OooOO0o.o00oo00O)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(C1001Rj.C1006OooOO0o.o00oOOo0, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(C1001Rj.C1006OooOO0o.o00oOO, false)) {
            this.Oooo000 = true;
            this.Oooo00o = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C1001Rj.C1006OooOO0o.o00oOo0O, false)) {
            this.OooOoO.o0O0O00(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOoOo)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(C1001Rj.C1006OooOO0o.o00oOoOo, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOoOO)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(C1001Rj.C1006OooOO0o.o00oOoOO, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOooo)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(C1001Rj.C1006OooOO0o.o00oOooo, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(C1001Rj.C1006OooOO0o.o00oOooO));
        setProgress(typedArrayObtainStyledAttributes.getFloat(C1001Rj.C1006OooOO0o.o00oOo0o, 0.0f));
        OooOOo0(typedArrayObtainStyledAttributes.getBoolean(C1001Rj.C1006OooOO0o.o00oOOOo, false));
        if (typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOOOO)) {
            OooOO0O(new C4914oooooo0("**"), InterfaceC5509y.OooOooo, new F(new C1930jt(C2503o00o0o0O.OooO00o(getContext(), typedArrayObtainStyledAttributes.getResourceId(C1001Rj.C1006OooOO0o.o00oOOOO, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOoo0)) {
            this.OooOoO.o000000O(typedArrayObtainStyledAttributes.getFloat(C1001Rj.C1006OooOO0o.o00oOoo0, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1001Rj.C1006OooOO0o.o00oOoO)) {
            int i2 = C1001Rj.C1006OooOO0o.o00oOoO;
            EnumC0477Bl enumC0477Bl = EnumC0477Bl.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i2, enumC0477Bl.ordinal());
            if (iOrdinal >= EnumC0477Bl.values().length) {
                iOrdinal = enumC0477Bl.ordinal();
            }
            setRenderMode(EnumC0477Bl.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(C1001Rj.C1006OooOO0o.o00oOo00, false));
        typedArrayObtainStyledAttributes.recycle();
        this.OooOoO.o00000(Boolean.valueOf(C1862jF.OooO0o(getContext()) != 0.0f));
        OooOOo();
        this.OooOoOO = true;
    }

    @Deprecated
    public void OooOoO(boolean z) {
        this.OooOoO.o0O0O00(z ? -1 : 0);
    }

    public boolean OooOoO0() {
        return this.OooOoO.OoooOO0();
    }

    @InterfaceC5202t0
    public void OooOoOO() {
        this.Oooo00o = false;
        this.Oooo000 = false;
        this.OooOooo = false;
        this.OooOooO = false;
        this.OooOoO.OoooOOO();
        OooOOo();
    }

    public void OooOoo() {
        this.OooOoO.OoooOo0();
    }

    @InterfaceC5202t0
    public void OooOoo0() {
        if (!isShown()) {
            this.OooOooO = true;
        } else {
            this.OooOoO.OoooOOo();
            OooOOo();
        }
    }

    public void OooOooO() {
        this.Oooo0OO.clear();
    }

    public void OooOooo() {
        this.OooOoO.OoooOoO();
    }

    public final void Oooo() {
        boolean zOooOo = OooOo();
        setImageDrawable(null);
        setImageDrawable(this.OooOoO);
        if (zOooOo) {
            this.OooOoO.OooooOO();
        }
    }

    public void Oooo0(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.OooOoO.Ooooo0o(animatorUpdateListener);
    }

    public void Oooo000(Animator.AnimatorListener animatorListener) {
        this.OooOoO.OoooOoo(animatorListener);
    }

    @InterfaceC1300am(api = 19)
    public void Oooo00O(Animator.AnimatorPauseListener animatorPauseListener) {
        this.OooOoO.Ooooo00(animatorPauseListener);
    }

    public boolean Oooo00o(@InterfaceC1485da InterfaceC5443x interfaceC5443x) {
        return this.Oooo0OO.remove(interfaceC5443x);
    }

    public List<C4914oooooo0> Oooo0O0(C4914oooooo0 c4914oooooo0) {
        return this.OooOoO.OooooO0(c4914oooooo0);
    }

    @InterfaceC5202t0
    public void Oooo0OO() {
        if (isShown()) {
            this.OooOoO.OooooOO();
            OooOOo();
        } else {
            this.OooOooO = false;
            this.OooOooo = true;
        }
    }

    public void Oooo0o(InputStream inputStream, @InterfaceC0711Ka String str) {
        setCompositionTask(C1649g.OooOO0(inputStream, str));
    }

    public void Oooo0o0() {
        this.OooOoO.OooooOo();
    }

    public void Oooo0oO(String str, @InterfaceC0711Ka String str2) {
        Oooo0o(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void Oooo0oo(String str, @InterfaceC0711Ka String str2) {
        setCompositionTask(C1649g.OooOo(getContext(), str, str2));
    }

    @InterfaceC0711Ka
    public Bitmap OoooO(String str, @InterfaceC0711Ka Bitmap bitmap) {
        return this.OooOoO.o00000O(str, bitmap);
    }

    public void OoooO0(String str, String str2, boolean z) {
        this.OooOoO.o00oO0O(str, str2, z);
    }

    public void OoooO00(int i, int i2) {
        this.OooOoO.oo000o(i, i2);
    }

    public void OoooO0O(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
        this.OooOoO.o0ooOO0(f, f2);
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z) {
        O0000O00.OooO00o("buildDrawingCache");
        this.Oooo0o0++;
        super.buildDrawingCache(z);
        if (this.Oooo0o0 == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z) == null) {
            setRenderMode(EnumC0477Bl.HARDWARE);
        }
        this.Oooo0o0--;
        O0000O00.OooO0O0("buildDrawingCache");
    }

    @InterfaceC0711Ka
    public C1517e getComposition() {
        return this.Oooo0oO;
    }

    public long getDuration() {
        C1517e c1517e = this.Oooo0oO;
        if (c1517e != null) {
            return (long) c1517e.OooO0Oo();
        }
        return 0L;
    }

    public int getFrame() {
        return this.OooOoO.OooOoOO();
    }

    @InterfaceC0711Ka
    public String getImageAssetsFolder() {
        return this.OooOoO.OooOooO();
    }

    public float getMaxFrame() {
        return this.OooOoO.OooOooo();
    }

    public float getMinFrame() {
        return this.OooOoO.Oooo00O();
    }

    @InterfaceC0711Ka
    public C0997Rf getPerformanceTracker() {
        return this.OooOoO.Oooo00o();
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float getProgress() {
        return this.OooOoO.Oooo0();
    }

    public int getRepeatCount() {
        return this.OooOoO.Oooo0O0();
    }

    public int getRepeatMode() {
        return this.OooOoO.Oooo0OO();
    }

    public float getScale() {
        return this.OooOoO.Oooo0o0();
    }

    public float getSpeed() {
        return this.OooOoO.Oooo0o();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@InterfaceC1485da Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C1937k c1937k = this.OooOoO;
        if (drawable2 == c1937k) {
            super.invalidateDrawable(c1937k);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && (this.Oooo00o || this.Oooo000)) {
            OooOoo0();
            this.Oooo00o = false;
            this.Oooo000 = false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            onVisibilityChanged(this, getVisibility());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        if (OooOo()) {
            OooOOO0();
            this.Oooo000 = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1449OooO0oo)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1449OooO0oo c1449OooO0oo = (C1449OooO0oo) parcelable;
        super.onRestoreInstanceState(c1449OooO0oo.getSuperState());
        String str = c1449OooO0oo.OooOOoo;
        this.OooOoo0 = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.OooOoo0);
        }
        int i = c1449OooO0oo.OooOo00;
        this.OooOoo = i;
        if (i != 0) {
            setAnimation(i);
        }
        setProgress(c1449OooO0oo.OooOo0);
        if (c1449OooO0oo.OooOo0O) {
            OooOoo0();
        }
        this.OooOoO.o00Oo0(c1449OooO0oo.OooOo0o);
        setRepeatMode(c1449OooO0oo.OooOo);
        setRepeatCount(c1449OooO0oo.OooOoO0);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C1449OooO0oo c1449OooO0oo = new C1449OooO0oo(super.onSaveInstanceState());
        c1449OooO0oo.OooOOoo = this.OooOoo0;
        c1449OooO0oo.OooOo00 = this.OooOoo;
        c1449OooO0oo.OooOo0 = this.OooOoO.Oooo0();
        c1449OooO0oo.OooOo0O = this.OooOoO.OoooO0() || (!C1864jG.o0000oo(this) && this.Oooo000);
        c1449OooO0oo.OooOo0o = this.OooOoO.OooOooO();
        c1449OooO0oo.OooOo = this.OooOoO.Oooo0OO();
        c1449OooO0oo.OooOoO0 = this.OooOoO.Oooo0O0();
        return c1449OooO0oo;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@InterfaceC1485da View view, int i) {
        if (this.OooOoOO) {
            if (!isShown()) {
                if (OooOo()) {
                    OooOoOO();
                    this.OooOooo = true;
                    return;
                }
                return;
            }
            if (this.OooOooo) {
                Oooo0OO();
            } else if (this.OooOooO) {
                OooOoo0();
            }
            this.OooOooo = false;
            this.OooOooO = false;
        }
    }

    public void setAnimation(@InterfaceC0598Gk int i) {
        this.OooOoo = i;
        this.OooOoo0 = null;
        setCompositionTask(OooOo00(i));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        Oooo0oO(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.Oooo0 ? C1649g.OooOo0o(getContext(), str) : C1649g.OooOo(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.OooOoO.Oooooo0(z);
    }

    public void setCacheComposition(boolean z) {
        this.Oooo0 = z;
    }

    public void setComposition(@InterfaceC1485da C1517e c1517e) {
        if (O0000O00.OooO00o) {
            StringBuilder sb = new StringBuilder();
            sb.append("Set Composition \n");
            sb.append(c1517e);
        }
        this.OooOoO.setCallback(this);
        this.Oooo0oO = c1517e;
        this.Oooo00O = true;
        boolean zOooooo = this.OooOoO.Oooooo(c1517e);
        this.Oooo00O = false;
        OooOOo();
        if (getDrawable() != this.OooOoO || zOooooo) {
            if (!zOooooo) {
                Oooo();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<InterfaceC5443x> it = this.Oooo0OO.iterator();
            while (it.hasNext()) {
                it.next().OooO00o(c1517e);
            }
        }
    }

    public void setFailureListener(@InterfaceC0711Ka InterfaceC5201t<Throwable> interfaceC5201t) {
        this.OooOo = interfaceC5201t;
    }

    public void setFallbackResource(@InterfaceC3612oOOOo00 int i) {
        this.OooOoO0 = i;
    }

    public void setFontAssetDelegate(C4146oo00Oo00 c4146oo00Oo00) {
        this.OooOoO.OoooooO(c4146oo00Oo00);
    }

    public void setFrame(int i) {
        this.OooOoO.Ooooooo(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.OooOoO.o0OoOo0(z);
    }

    public void setImageAssetDelegate(InterfaceC4572ooOOo0Oo interfaceC4572ooOOo0Oo) {
        this.OooOoO.ooOO(interfaceC4572ooOOo0Oo);
    }

    public void setImageAssetsFolder(String str) {
        this.OooOoO.o00Oo0(str);
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        OooOOO();
        super.setImageBitmap(bitmap);
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        OooOOO();
        super.setImageDrawable(drawable);
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageResource(int i) {
        OooOOO();
        super.setImageResource(i);
    }

    public void setMaxFrame(int i) {
        this.OooOoO.o00Ooo(i);
    }

    public void setMaxProgress(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooOoO.o00ooo(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.OooOoO.o00oO0o(str);
    }

    public void setMinFrame(int i) {
        this.OooOoO.o0ooOOo(i);
    }

    public void setMinProgress(float f) {
        this.OooOoO.o0OOO0o(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.OooOoO.o0Oo0oo(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.OooOoO.o0OO00O(z);
    }

    public void setProgress(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        this.OooOoO.oo0o0Oo(f);
    }

    public void setRenderMode(EnumC0477Bl enumC0477Bl) {
        this.Oooo0O0 = enumC0477Bl;
        OooOOo();
    }

    public void setRepeatCount(int i) {
        this.OooOoO.o0O0O00(i);
    }

    public void setRepeatMode(int i) {
        this.OooOoO.o000OOo(i);
    }

    public void setSafeMode(boolean z) {
        this.OooOoO.o000000(z);
    }

    public void setScale(float f) {
        this.OooOoO.o000000O(f);
        if (getDrawable() == this.OooOoO) {
            Oooo();
        }
    }

    public void setSpeed(float f) {
        this.OooOoO.o000000o(f);
    }

    public void setTextDelegate(C5199sy c5199sy) {
        this.OooOoO.o00000O0(c5199sy);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C1937k c1937k;
        if (!this.Oooo00O && drawable == (c1937k = this.OooOoO) && c1937k.OoooO0()) {
            OooOoOO();
        } else if (!this.Oooo00O && (drawable instanceof C1937k)) {
            C1937k c1937k2 = (C1937k) drawable;
            if (c1937k2.OoooO0()) {
                c1937k2.OoooOOO();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public C1445d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOo0O = new OooO0O0();
        this.OooOo0o = new OooO0OO();
        this.OooOoO0 = 0;
        this.OooOoO = new C1937k();
        this.OooOooO = false;
        this.OooOooo = false;
        this.Oooo000 = false;
        this.Oooo00O = false;
        this.Oooo00o = false;
        this.Oooo0 = true;
        this.Oooo0O0 = EnumC0477Bl.AUTOMATIC;
        this.Oooo0OO = new HashSet();
        this.Oooo0o0 = 0;
        OooOo0o(attributeSet, C1001Rj.OooO0O0.o000oo0);
    }

    public void setAnimation(String str) {
        this.OooOoo0 = str;
        this.OooOoo = 0;
        setCompositionTask(OooOOoo(str));
    }

    public void setMaxFrame(String str) {
        this.OooOoO.o00o0O(str);
    }

    public void setMinFrame(String str) {
        this.OooOoO.o0ooOoO(str);
    }

    public C1445d(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0O = new OooO0O0();
        this.OooOo0o = new OooO0OO();
        this.OooOoO0 = 0;
        this.OooOoO = new C1937k();
        this.OooOooO = false;
        this.OooOooo = false;
        this.Oooo000 = false;
        this.Oooo00O = false;
        this.Oooo00o = false;
        this.Oooo0 = true;
        this.Oooo0O0 = EnumC0477Bl.AUTOMATIC;
        this.Oooo0OO = new HashSet();
        this.Oooo0o0 = 0;
        OooOo0o(attributeSet, i);
    }
}
