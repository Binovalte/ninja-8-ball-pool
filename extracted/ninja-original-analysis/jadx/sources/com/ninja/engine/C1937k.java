package com.ninja.engine;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1937k extends Drawable implements Drawable.Callback, Animatable {
    public static final int OoooO0 = 2;
    public static final int OoooO00 = 1;
    public static final int OoooO0O = -1;
    public final Matrix OooOOoo = new Matrix();
    public boolean OooOo;
    public final E OooOo0;
    public C1517e OooOo00;
    public float OooOo0O;
    public boolean OooOo0o;
    public final ArrayList<InterfaceC1944OooOOo> OooOoO;
    public boolean OooOoO0;
    public final ValueAnimator.AnimatorUpdateListener OooOoOO;

    @InterfaceC0711Ka
    public C4574ooOOo0o0 OooOoo;

    @InterfaceC0711Ka
    public C4574ooOOo0o0 OooOoo0;

    @InterfaceC0711Ka
    public String OooOooO;

    @InterfaceC0711Ka
    public InterfaceC4572ooOOo0Oo OooOooo;
    public boolean Oooo;
    public boolean Oooo0;

    @InterfaceC0711Ka
    public C4145oo00Oo0 Oooo000;

    @InterfaceC0711Ka
    public C4146oo00Oo00 Oooo00O;

    @InterfaceC0711Ka
    public C5199sy Oooo00o;

    @InterfaceC0711Ka
    public C3318oO0OOoOo Oooo0O0;
    public int Oooo0OO;
    public boolean Oooo0o;
    public boolean Oooo0o0;
    public boolean Oooo0oO;
    public boolean Oooo0oo;

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO */
    public class OooO implements ValueAnimator.AnimatorUpdateListener {
        public OooO() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (C1937k.this.Oooo0O0 != null) {
                C1937k.this.Oooo0O0.Oooo0(C1937k.this.OooOo0.OooOOO());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO00o */
    public class OooO00o implements InterfaceC1944OooOOo {
        public final /* synthetic */ String OooO00o;

        public OooO00o(String str) {
            this.OooO00o = str;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o00oO0o(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO0O0 */
    public class OooO0O0 implements InterfaceC1944OooOOo {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ boolean OooO0OO;

        public OooO0O0(String str, String str2, boolean z) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
            this.OooO0OO = z;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o00oO0O(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO0OO */
    public class OooO0OO implements InterfaceC1944OooOOo {
        public final /* synthetic */ int OooO00o;
        public final /* synthetic */ int OooO0O0;

        public OooO0OO(int i, int i2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.oo000o(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO0Oo, reason: case insensitive filesystem */
    public class C1938OooO0Oo implements InterfaceC1944OooOOo {
        public final /* synthetic */ float OooO00o;
        public final /* synthetic */ float OooO0O0;

        public C1938OooO0Oo(float f, float f2) {
            this.OooO00o = f;
            this.OooO0O0 = f2;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o0ooOO0(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO0o */
    public class OooO0o implements InterfaceC1944OooOOo {
        public final /* synthetic */ float OooO00o;

        public OooO0o(float f) {
            this.OooO00o = f;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.oo0o0Oo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO0o0, reason: case insensitive filesystem */
    public class C1939OooO0o0 implements InterfaceC1944OooOOo {
        public final /* synthetic */ int OooO00o;

        public C1939OooO0o0(int i) {
            this.OooO00o = i;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.Ooooooo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooO0oO, reason: case insensitive filesystem */
    public class C1940OooO0oO implements InterfaceC1944OooOOo {
        public final /* synthetic */ C4914oooooo0 OooO00o;
        public final /* synthetic */ Object OooO0O0;
        public final /* synthetic */ F OooO0OO;

        public C1940OooO0oO(C4914oooooo0 c4914oooooo0, Object obj, F f) {
            this.OooO00o = c4914oooooo0;
            this.OooO0O0 = obj;
            this.OooO0OO = f;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.OooO(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.k$OooO0oo, reason: case insensitive filesystem */
    public class C1941OooO0oo<T> extends F<T> {
        public final /* synthetic */ InterfaceC2149mt OooO0Oo;

        public C1941OooO0oo(InterfaceC2149mt interfaceC2149mt) {
            this.OooO0Oo = interfaceC2149mt;
        }

        @Override // com.ninja.engine.F
        public T OooO00o(C2084m<T> c2084m) {
            return (T) this.OooO0Oo.OooO00o(c2084m);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOO0 */
    public class OooOO0 implements InterfaceC1944OooOOo {
        public OooOO0() {
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.OoooOOo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOO0O */
    public class OooOO0O implements InterfaceC1944OooOOo {
        public OooOO0O() {
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.OooooOO();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOO0o, reason: case insensitive filesystem */
    public class C1942OooOO0o implements InterfaceC1944OooOOo {
        public final /* synthetic */ int OooO00o;

        public C1942OooOO0o(int i) {
            this.OooO00o = i;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o0ooOOo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOOO */
    public class OooOOO implements InterfaceC1944OooOOo {
        public final /* synthetic */ int OooO00o;

        public OooOOO(int i) {
            this.OooO00o = i;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o00Ooo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOOO0 */
    public class OooOOO0 implements InterfaceC1944OooOOo {
        public final /* synthetic */ float OooO00o;

        public OooOOO0(float f) {
            this.OooO00o = f;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o0OOO0o(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOOOO */
    public class OooOOOO implements InterfaceC1944OooOOo {
        public final /* synthetic */ float OooO00o;

        public OooOOOO(float f) {
            this.OooO00o = f;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o00ooo(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOOOo, reason: case insensitive filesystem */
    public class C1943OooOOOo implements InterfaceC1944OooOOo {
        public final /* synthetic */ String OooO00o;

        public C1943OooOOOo(String str) {
            this.OooO00o = str;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o0ooOoO(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOOo, reason: case insensitive filesystem */
    public interface InterfaceC1944OooOOo {
        void OooO00o(C1517e c1517e);
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOOo0, reason: case insensitive filesystem */
    public class C1945OooOOo0 implements InterfaceC1944OooOOo {
        public final /* synthetic */ String OooO00o;

        public C1945OooOOo0(String str) {
            this.OooO00o = str;
        }

        @Override // com.ninja.engine.C1937k.InterfaceC1944OooOOo
        public void OooO00o(C1517e c1517e) {
            C1937k.this.o00o0O(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.k$OooOOoo, reason: case insensitive filesystem */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC1946OooOOoo {
    }

    public C1937k() {
        E e = new E();
        this.OooOo0 = e;
        this.OooOo0O = 1.0f;
        this.OooOo0o = true;
        this.OooOo = false;
        this.OooOoO0 = false;
        this.OooOoO = new ArrayList<>();
        OooO oooO = new OooO();
        this.OooOoOO = oooO;
        this.Oooo0OO = 255;
        this.Oooo0oo = true;
        this.Oooo = false;
        e.addUpdateListener(oooO);
    }

    public <T> void OooO(C4914oooooo0 c4914oooooo0, T t, F<T> f) {
        C3318oO0OOoOo c3318oO0OOoOo = this.Oooo0O0;
        if (c3318oO0OOoOo == null) {
            this.OooOoO.add(new C1940OooO0oO(c4914oooooo0, t, f));
            return;
        }
        boolean zIsEmpty = true;
        if (c4914oooooo0 == C4914oooooo0.OooO0OO) {
            c3318oO0OOoOo.OooO0o0(t, f);
        } else if (c4914oooooo0.OooO0Oo() != null) {
            c4914oooooo0.OooO0Oo().OooO0o0(t, f);
        } else {
            List<C4914oooooo0> listOooooO0 = OooooO0(c4914oooooo0);
            for (int i = 0; i < listOooooO0.size(); i++) {
                listOooooO0.get(i).OooO0Oo().OooO0o0(t, f);
            }
            zIsEmpty = true ^ listOooooO0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == InterfaceC5509y.OooOoo) {
                oo0o0Oo(Oooo0());
            }
        }
    }

    public void OooO0o(Animator.AnimatorListener animatorListener) {
        this.OooOo0.addListener(animatorListener);
    }

    @InterfaceC1300am(api = 19)
    public void OooO0oO(Animator.AnimatorPauseListener animatorPauseListener) {
        this.OooOo0.addPauseListener(animatorPauseListener);
    }

    public void OooO0oo(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.OooOo0.addUpdateListener(animatorUpdateListener);
    }

    public <T> void OooOO0(C4914oooooo0 c4914oooooo0, T t, InterfaceC2149mt<T> interfaceC2149mt) {
        OooO(c4914oooooo0, t, new C1941OooO0oo(interfaceC2149mt));
    }

    public final boolean OooOO0O() {
        return this.OooOo0o || this.OooOo;
    }

    public final float OooOO0o(Rect rect) {
        return rect.width() / rect.height();
    }

    public final void OooOOO() {
        C3318oO0OOoOo c3318oO0OOoOo = new C3318oO0OOoOo(this, O00O0000.OooO0O0(this.OooOo00), this.OooOo00.OooOO0(), this.OooOo00);
        this.Oooo0O0 = c3318oO0OOoOo;
        if (this.Oooo0o) {
            c3318oO0OOoOo.Oooo00O(true);
        }
    }

    public final boolean OooOOO0() {
        C1517e c1517e = this.OooOo00;
        return c1517e == null || getBounds().isEmpty() || OooOO0o(getBounds()) == OooOO0o(c1517e.OooO0O0());
    }

    public void OooOOOO() {
        this.OooOoO.clear();
        this.OooOo0.cancel();
    }

    public void OooOOOo() {
        if (this.OooOo0.isRunning()) {
            this.OooOo0.cancel();
        }
        this.OooOo00 = null;
        this.Oooo0O0 = null;
        this.OooOoo = null;
        this.OooOo0.OooO();
        invalidateSelf();
    }

    public final void OooOOo(@InterfaceC1485da Canvas canvas) {
        if (OooOOO0()) {
            OooOo00(canvas);
        } else {
            OooOOoo(canvas);
        }
    }

    public void OooOOo0() {
        this.Oooo0oo = false;
    }

    public final void OooOOoo(Canvas canvas) {
        float f;
        if (this.Oooo0O0 == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth = bounds.width() / this.OooOo00.OooO0O0().width();
        float fHeight = bounds.height() / this.OooOo00.OooO0O0().height();
        int iSave = -1;
        if (this.Oooo0oo) {
            float fMin = Math.min(fWidth, fHeight);
            if (fMin < 1.0f) {
                f = 1.0f / fMin;
                fWidth /= f;
                fHeight /= f;
            } else {
                f = 1.0f;
            }
            if (f > 1.0f) {
                iSave = canvas.save();
                float fWidth2 = bounds.width() / 2.0f;
                float fHeight2 = bounds.height() / 2.0f;
                float f2 = fWidth2 * fMin;
                float f3 = fMin * fHeight2;
                canvas.translate(fWidth2 - f2, fHeight2 - f3);
                canvas.scale(f, f, f2, f3);
            }
        }
        this.OooOOoo.reset();
        this.OooOOoo.preScale(fWidth, fHeight);
        this.Oooo0O0.OooO0o(canvas, this.OooOOoo, this.Oooo0OO);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    public C1517e OooOo() {
        return this.OooOo00;
    }

    public void OooOo0(boolean z) {
        if (this.Oooo0 == z) {
            return;
        }
        this.Oooo0 = z;
        if (this.OooOo00 != null) {
            OooOOO();
        }
    }

    public final void OooOo00(Canvas canvas) {
        float f;
        int iSave;
        if (this.Oooo0O0 == null) {
            return;
        }
        float f2 = this.OooOo0O;
        float fOooo000 = Oooo000(canvas);
        if (f2 > fOooo000) {
            f = this.OooOo0O / fOooo000;
        } else {
            fOooo000 = f2;
            f = 1.0f;
        }
        if (f > 1.0f) {
            iSave = canvas.save();
            float fWidth = this.OooOo00.OooO0O0().width() / 2.0f;
            float fHeight = this.OooOo00.OooO0O0().height() / 2.0f;
            float f3 = fWidth * fOooo000;
            float f4 = fHeight * fOooo000;
            canvas.translate((Oooo0o0() * fWidth) - f3, (Oooo0o0() * fHeight) - f4);
            canvas.scale(f, f, f3, f4);
        } else {
            iSave = -1;
        }
        this.OooOOoo.reset();
        this.OooOOoo.preScale(fOooo000, fOooo000);
        this.Oooo0O0.OooO0o(canvas, this.OooOOoo, this.Oooo0OO);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    public boolean OooOo0O() {
        return this.Oooo0;
    }

    @InterfaceC5202t0
    public void OooOo0o() {
        this.OooOoO.clear();
        this.OooOo0.OooOO0();
    }

    public final C4145oo00Oo0 OooOoO() {
        if (getCallback() == null) {
            return null;
        }
        if (this.Oooo000 == null) {
            this.Oooo000 = new C4145oo00Oo0(getCallback(), this.Oooo00O);
        }
        return this.Oooo000;
    }

    @InterfaceC0711Ka
    public final Context OooOoO0() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public int OooOoOO() {
        return (int) this.OooOo0.OooOOOO();
    }

    public final C4574ooOOo0o0 OooOoo() {
        C4574ooOOo0o0 c4574ooOOo0o0 = this.OooOoo0;
        if (c4574ooOOo0o0 != null) {
            return c4574ooOOo0o0;
        }
        if (getCallback() == null) {
            return null;
        }
        C4574ooOOo0o0 c4574ooOOo0o1 = this.OooOoo;
        if (c4574ooOOo0o1 != null && !c4574ooOOo0o1.OooO0O0(OooOoO0())) {
            this.OooOoo = null;
        }
        if (this.OooOoo == null) {
            this.OooOoo = new C4574ooOOo0o0(getCallback(), this.OooOooO, this.OooOooo, this.OooOo00.OooO());
        }
        return this.OooOoo;
    }

    @InterfaceC0711Ka
    public Bitmap OooOoo0(String str) {
        C4574ooOOo0o0 c4574ooOOo0o0OooOoo = OooOoo();
        if (c4574ooOOo0o0OooOoo != null) {
            return c4574ooOOo0o0OooOoo.OooO00o(str);
        }
        return null;
    }

    @InterfaceC0711Ka
    public String OooOooO() {
        return this.OooOooO;
    }

    public float OooOooo() {
        return this.OooOo0.OooOOo0();
    }

    public boolean Oooo() {
        C3318oO0OOoOo c3318oO0OOoOo = this.Oooo0O0;
        return c3318oO0OOoOo != null && c3318oO0OOoOo.Oooo0o0();
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float Oooo0() {
        return this.OooOo0.OooOOO();
    }

    public final float Oooo000(@InterfaceC1485da Canvas canvas) {
        return Math.min(canvas.getWidth() / this.OooOo00.OooO0O0().width(), canvas.getHeight() / this.OooOo00.OooO0O0().height());
    }

    public float Oooo00O() {
        return this.OooOo0.OooOOoo();
    }

    @InterfaceC0711Ka
    public C0997Rf Oooo00o() {
        C1517e c1517e = this.OooOo00;
        if (c1517e != null) {
            return c1517e.OooOOO();
        }
        return null;
    }

    public int Oooo0O0() {
        return this.OooOo0.getRepeatCount();
    }

    public int Oooo0OO() {
        return this.OooOo0.getRepeatMode();
    }

    public float Oooo0o() {
        return this.OooOo0.OooOo00();
    }

    public float Oooo0o0() {
        return this.OooOo0O;
    }

    @InterfaceC0711Ka
    public C5199sy Oooo0oO() {
        return this.Oooo00o;
    }

    @InterfaceC0711Ka
    public Typeface Oooo0oo(String str, String str2) {
        C4145oo00Oo0 c4145oo00Oo0OooOoO = OooOoO();
        if (c4145oo00Oo0OooOoO != null) {
            return c4145oo00Oo0OooOoO.OooO0O0(str, str2);
        }
        return null;
    }

    public boolean OoooO() {
        return this.OooOo0.getRepeatCount() == -1;
    }

    public boolean OoooO0() {
        E e = this.OooOo0;
        if (e == null) {
            return false;
        }
        return e.isRunning();
    }

    public boolean OoooO00() {
        C3318oO0OOoOo c3318oO0OOoOo = this.Oooo0O0;
        return c3318oO0OOoOo != null && c3318oO0OOoOo.Oooo0o();
    }

    public boolean OoooO0O() {
        return this.Oooo0oO;
    }

    public boolean OoooOO0() {
        return this.Oooo0;
    }

    public void OoooOOO() {
        this.OooOoO.clear();
        this.OooOo0.OooOo0O();
    }

    @InterfaceC5202t0
    public void OoooOOo() {
        if (this.Oooo0O0 == null) {
            this.OooOoO.add(new OooOO0());
            return;
        }
        if (OooOO0O() || Oooo0O0() == 0) {
            this.OooOo0.OooOo0o();
        }
        if (OooOO0O()) {
            return;
        }
        Ooooooo((int) (Oooo0o() < 0.0f ? Oooo00O() : OooOooo()));
        this.OooOo0.OooOO0();
    }

    public void OoooOo0() {
        this.OooOo0.removeAllListeners();
    }

    public void OoooOoO() {
        this.OooOo0.removeAllUpdateListeners();
        this.OooOo0.addUpdateListener(this.OooOoOO);
    }

    public void OoooOoo(Animator.AnimatorListener animatorListener) {
        this.OooOo0.removeListener(animatorListener);
    }

    @InterfaceC1300am(api = 19)
    public void Ooooo00(Animator.AnimatorPauseListener animatorPauseListener) {
        this.OooOo0.removePauseListener(animatorPauseListener);
    }

    public void Ooooo0o(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.OooOo0.removeUpdateListener(animatorUpdateListener);
    }

    public List<C4914oooooo0> OooooO0(C4914oooooo0 c4914oooooo0) {
        if (this.Oooo0O0 == null) {
            C3487oOO00oo0.OooO0o0("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.Oooo0O0.OooO0oo(c4914oooooo0, 0, arrayList, new C4914oooooo0(new String[0]));
        return arrayList;
    }

    @InterfaceC5202t0
    public void OooooOO() {
        if (this.Oooo0O0 == null) {
            this.OooOoO.add(new OooOO0O());
            return;
        }
        if (OooOO0O() || Oooo0O0() == 0) {
            this.OooOo0.OooOoo0();
        }
        if (OooOO0O()) {
            return;
        }
        Ooooooo((int) (Oooo0o() < 0.0f ? Oooo00O() : OooOooo()));
        this.OooOo0.OooOO0();
    }

    public void OooooOo() {
        this.OooOo0.OooOoo();
    }

    public boolean Oooooo(C1517e c1517e) {
        if (this.OooOo00 == c1517e) {
            return false;
        }
        this.Oooo = false;
        OooOOOo();
        this.OooOo00 = c1517e;
        OooOOO();
        this.OooOo0.OooOooO(c1517e);
        oo0o0Oo(this.OooOo0.getAnimatedFraction());
        o000000O(this.OooOo0O);
        Iterator it = new ArrayList(this.OooOoO).iterator();
        while (it.hasNext()) {
            InterfaceC1944OooOOo interfaceC1944OooOOo = (InterfaceC1944OooOOo) it.next();
            if (interfaceC1944OooOOo != null) {
                interfaceC1944OooOOo.OooO00o(c1517e);
            }
            it.remove();
        }
        this.OooOoO.clear();
        c1517e.OooOo(this.Oooo0o0);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable(null);
        imageView.setImageDrawable(this);
        return true;
    }

    public void Oooooo0(boolean z) {
        this.Oooo0oO = z;
    }

    public void OoooooO(C4146oo00Oo00 c4146oo00Oo00) {
        this.Oooo00O = c4146oo00Oo00;
        C4145oo00Oo0 c4145oo00Oo0 = this.Oooo000;
        if (c4145oo00Oo0 != null) {
            c4145oo00Oo0.OooO0Oo(c4146oo00Oo00);
        }
    }

    public void Ooooooo(int i) {
        if (this.OooOo00 == null) {
            this.OooOoO.add(new C1939OooO0o0(i));
        } else {
            this.OooOo0.OooOooo(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        this.Oooo = false;
        O0000O00.OooO00o("Drawable#draw");
        if (this.OooOoO0) {
            try {
                OooOOo(canvas);
            } catch (Throwable th) {
                C3487oOO00oo0.OooO0OO("Lottie crashed in draw!", th);
            }
        } else {
            OooOOo(canvas);
        }
        O0000O00.OooO0O0("Drawable#draw");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.Oooo0OO;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            return -1;
        }
        return (int) (c1517e.OooO0O0().height() * Oooo0o0());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            return -1;
        }
        return (int) (c1517e.OooO0O0().width() * Oooo0o0());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@InterfaceC1485da Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.Oooo) {
            return;
        }
        this.Oooo = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return OoooO0();
    }

    public void o00000(Boolean bool) {
        this.OooOo0o = bool.booleanValue();
    }

    public void o000000(boolean z) {
        this.OooOoO0 = z;
    }

    public void o000000O(float f) {
        this.OooOo0O = f;
    }

    public void o000000o(float f) {
        this.OooOo0.Oooo0(f);
    }

    @InterfaceC0711Ka
    public Bitmap o00000O(String str, @InterfaceC0711Ka Bitmap bitmap) {
        C4574ooOOo0o0 c4574ooOOo0o0OooOoo = OooOoo();
        if (c4574ooOOo0o0OooOoo == null) {
            C3487oOO00oo0.OooO0o0("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmapOooO0o0 = c4574ooOOo0o0OooOoo.OooO0o0(str, bitmap);
        invalidateSelf();
        return bitmapOooO0o0;
    }

    public void o00000O0(C5199sy c5199sy) {
        this.Oooo00o = c5199sy;
    }

    public boolean o00000OO() {
        return this.Oooo00o == null && this.OooOo00.OooO0OO().Oooo000() > 0;
    }

    public void o000OOo(int i) {
        this.OooOo0.setRepeatMode(i);
    }

    @Deprecated
    public void o000oOoO(boolean z) {
        this.OooOo0.setRepeatCount(z ? -1 : 0);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o00O0O(@InterfaceC0711Ka C4574ooOOo0o0 c4574ooOOo0o0) {
        this.OooOoo0 = c4574ooOOo0o0;
    }

    public void o00Oo0(@InterfaceC0711Ka String str) {
        this.OooOooO = str;
    }

    public void o00Ooo(int i) {
        if (this.OooOo00 == null) {
            this.OooOoO.add(new OooOOO(i));
        } else {
            this.OooOo0.Oooo000(i + 0.99f);
        }
    }

    public void o00o0O(String str) {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            this.OooOoO.add(new C1945OooOOo0(str));
            return;
        }
        T0 t0OooOO0O = c1517e.OooOO0O(str);
        if (t0OooOO0O != null) {
            o00Ooo((int) (t0OooOO0O.OooO0O0 + t0OooOO0O.OooO0OO));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void o00oO0O(String str, String str2, boolean z) {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            this.OooOoO.add(new OooO0O0(str, str2, z));
            return;
        }
        T0 t0OooOO0O = c1517e.OooOO0O(str);
        if (t0OooOO0O == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
        int i = (int) t0OooOO0O.OooO0O0;
        T0 t0OooOO0O2 = this.OooOo00.OooOO0O(str2);
        if (t0OooOO0O2 != null) {
            oo000o(i, (int) (t0OooOO0O2.OooO0O0 + (z ? 1.0f : 0.0f)));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str2 + ".");
    }

    public void o00oO0o(String str) {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            this.OooOoO.add(new OooO00o(str));
            return;
        }
        T0 t0OooOO0O = c1517e.OooOO0O(str);
        if (t0OooOO0O != null) {
            int i = (int) t0OooOO0O.OooO0O0;
            oo000o(i, ((int) t0OooOO0O.OooO0OO) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void o00ooo(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            this.OooOoO.add(new OooOOOO(f));
        } else {
            o00Ooo((int) A6.OooOO0O(c1517e.OooOOOo(), this.OooOo00.OooO0o(), f));
        }
    }

    public void o0O0O00(int i) {
        this.OooOo0.setRepeatCount(i);
    }

    public void o0OO00O(boolean z) {
        this.Oooo0o0 = z;
        C1517e c1517e = this.OooOo00;
        if (c1517e != null) {
            c1517e.OooOo(z);
        }
    }

    public void o0OOO0o(float f) {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            this.OooOoO.add(new OooOOO0(f));
        } else {
            o0ooOOo((int) A6.OooOO0O(c1517e.OooOOOo(), this.OooOo00.OooO0o(), f));
        }
    }

    public void o0Oo0oo(boolean z) {
        if (this.Oooo0o == z) {
            return;
        }
        this.Oooo0o = z;
        C3318oO0OOoOo c3318oO0OOoOo = this.Oooo0O0;
        if (c3318oO0OOoOo != null) {
            c3318oO0OOoOo.Oooo00O(z);
        }
    }

    public void o0OoOo0(boolean z) {
        this.OooOo = z;
    }

    public void o0ooOO0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f2) {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            this.OooOoO.add(new C1938OooO0Oo(f, f2));
        } else {
            oo000o((int) A6.OooOO0O(c1517e.OooOOOo(), this.OooOo00.OooO0o(), f), (int) A6.OooOO0O(this.OooOo00.OooOOOo(), this.OooOo00.OooO0o(), f2));
        }
    }

    public void o0ooOOo(int i) {
        if (this.OooOo00 == null) {
            this.OooOoO.add(new C1942OooOO0o(i));
        } else {
            this.OooOo0.Oooo00o(i);
        }
    }

    public void o0ooOoO(String str) {
        C1517e c1517e = this.OooOo00;
        if (c1517e == null) {
            this.OooOoO.add(new C1943OooOOOo(str));
            return;
        }
        T0 t0OooOO0O = c1517e.OooOO0O(str);
        if (t0OooOO0O != null) {
            o0ooOOo((int) t0OooOO0O.OooO0O0);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void oo000o(int i, int i2) {
        if (this.OooOo00 == null) {
            this.OooOoO.add(new OooO0OO(i, i2));
        } else {
            this.OooOo0.Oooo00O(i, i2 + 0.99f);
        }
    }

    public void oo0o0Oo(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (this.OooOo00 == null) {
            this.OooOoO.add(new OooO0o(f));
            return;
        }
        O0000O00.OooO00o("Drawable#setProgress");
        this.OooOo0.OooOooo(A6.OooOO0O(this.OooOo00.OooOOOo(), this.OooOo00.OooO0o(), f));
        O0000O00.OooO0O0("Drawable#setProgress");
    }

    public void ooOO(InterfaceC4572ooOOo0Oo interfaceC4572ooOOo0Oo) {
        this.OooOooo = interfaceC4572ooOOo0Oo;
        C4574ooOOo0o0 c4574ooOOo0o0 = this.OooOoo;
        if (c4574ooOOo0o0 != null) {
            c4574ooOOo0o0.OooO0Oo(interfaceC4572ooOOo0Oo);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo) int i) {
        this.Oooo0OO = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@InterfaceC0711Ka ColorFilter colorFilter) {
        C3487oOO00oo0.OooO0o0("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @InterfaceC5202t0
    public void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || ((View) callback).isInEditMode()) {
            return;
        }
        OoooOOo();
    }

    @Override // android.graphics.drawable.Animatable
    @InterfaceC5202t0
    public void stop() {
        OooOo0o();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
