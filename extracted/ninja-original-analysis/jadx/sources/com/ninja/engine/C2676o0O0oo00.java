package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC5173sc(markerClass = {InterfaceC3868oOoOo0.class})
public class C2676o0O0oo00 extends Drawable implements C5383vy.OooO0O0 {
    public static final int Oooo = 1;

    @Deprecated
    public static final int Oooo0 = 8388693;
    public static final String Oooo000 = "Badge";
    public static final int Oooo00O = 8388661;
    public static final int Oooo00o = 8388659;

    @Deprecated
    public static final int Oooo0O0 = 8388691;
    public static final String Oooo0o = "+";
    public static final String Oooo0oO = "…";
    public static final int Oooo0oo = 0;
    public static final int OoooO0 = -2;
    public static final int OoooO00 = -1;
    public static final float OoooO0O = 0.3f;

    @InterfaceC1485da
    public final WeakReference<Context> OooOOoo;
    public float OooOo;

    @InterfaceC1485da
    public final C5383vy OooOo0;

    @InterfaceC1485da
    public final C1851j5 OooOo00;

    @InterfaceC1485da
    public final Rect OooOo0O;

    @InterfaceC1485da
    public final C4348oo0oOOo OooOo0o;
    public int OooOoO;
    public float OooOoO0;
    public float OooOoOO;
    public float OooOoo;
    public float OooOoo0;

    @InterfaceC0711Ka
    public WeakReference<View> OooOooO;

    @InterfaceC0711Ka
    public WeakReference<FrameLayout> OooOooo;

    @InterfaceC5439ww
    public static final int Oooo0OO = C1293ak.OooOOO.oOo0o0oO;

    @InterfaceC2615o0O00Ooo
    public static final int Oooo0o0 = C1293ak.OooO0OO.o000000O;

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oo00$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ View OooOOoo;
        public final /* synthetic */ FrameLayout OooOo00;

        public OooO00o(View view, FrameLayout frameLayout) {
            this.OooOOoo = view;
            this.OooOo00 = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            C2676o0O0oo00.this.o0000(this.OooOOoo, this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oo00$OooO0O0 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    public C2676o0O0oo00(@InterfaceC1485da Context context, @EK int i, @InterfaceC2615o0O00Ooo int i2, @InterfaceC5439ww int i3, @InterfaceC0711Ka C4348oo0oOOo.OooO00o oooO00o) {
        this.OooOOoo = new WeakReference<>(context);
        Ry.OooO0OO(context);
        this.OooOo0O = new Rect();
        C5383vy c5383vy = new C5383vy(this);
        this.OooOo0 = c5383vy;
        c5383vy.OooO0oO().setTextAlign(Paint.Align.CENTER);
        C4348oo0oOOo c4348oo0oOOo = new C4348oo0oOOo(context, i, i2, i3, oooO00o);
        this.OooOo0o = c4348oo0oOOo;
        this.OooOo00 = new C1851j5(C0668Iq.OooO0O0(context, OoooO0() ? c4348oo0oOOo.OooOOOO() : c4348oo0oOOo.OooOO0O(), OoooO0() ? c4348oo0oOOo.OooOOO() : c4348oo0oOOo.OooOO0()).OooOOO0());
        Oooooo0();
    }

    @InterfaceC1485da
    public static C2676o0O0oo00 OooO0o(@InterfaceC1485da Context context) {
        return new C2676o0O0oo00(context, 0, Oooo0o0, Oooo0OO, null);
    }

    @InterfaceC1485da
    public static C2676o0O0oo00 OooO0oO(@InterfaceC1485da Context context, @EK int i) {
        return new C2676o0O0oo00(context, i, Oooo0o0, Oooo0OO, null);
    }

    @InterfaceC1485da
    public static C2676o0O0oo00 OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da C4348oo0oOOo.OooO00o oooO00o) {
        return new C2676o0O0oo00(context, 0, Oooo0o0, Oooo0OO, oooO00o);
    }

    public static void o0000Ooo(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    public final void OooO(Canvas canvas) {
        String strOooOOO0 = OooOOO0();
        if (strOooOOO0 != null) {
            Rect rect = new Rect();
            this.OooOo0.OooO0oO().getTextBounds(strOooOOO0, 0, strOooOOO0.length(), rect);
            float fExactCenterY = this.OooOoO0 - rect.exactCenterY();
            canvas.drawText(strOooOOO0, this.OooOo, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), this.OooOo0.OooO0oO());
        }
    }

    @Override // com.ninja.engine.C5383vy.OooO0O0
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooO00o() {
        invalidateSelf();
    }

    public final void OooO0O0(@InterfaceC1485da View view) {
        float y;
        float x;
        View viewOooOOoo = OooOOoo();
        if (viewOooOOoo == null) {
            if (!(view.getParent() instanceof View)) {
                return;
            }
            float y2 = view.getY();
            x = view.getX();
            viewOooOOoo = (View) view.getParent();
            y = y2;
        } else if (!OoooOO0()) {
            y = 0.0f;
            x = 0.0f;
        } else {
            if (!(viewOooOOoo.getParent() instanceof View)) {
                return;
            }
            y = viewOooOOoo.getY();
            x = viewOooOOoo.getX();
            viewOooOOoo = (View) viewOooOOoo.getParent();
        }
        float fOooo0OO = Oooo0OO(viewOooOOoo, y);
        float fOooOoO = OooOoO(viewOooOOoo, x);
        float fOooOOo0 = OooOOo0(viewOooOOoo, y);
        float fOooo000 = Oooo000(viewOooOOoo, x);
        if (fOooo0OO < 0.0f) {
            this.OooOoO0 += Math.abs(fOooo0OO);
        }
        if (fOooOoO < 0.0f) {
            this.OooOo += Math.abs(fOooOoO);
        }
        if (fOooOOo0 > 0.0f) {
            this.OooOoO0 -= Math.abs(fOooOOo0);
        }
        if (fOooo000 > 0.0f) {
            this.OooOo -= Math.abs(fOooo000);
        }
    }

    public final void OooO0OO(@InterfaceC1485da Rect rect, @InterfaceC1485da View view) {
        float fRound = OoooO0() ? this.OooOo0o.OooO0Oo : this.OooOo0o.OooO0OO;
        this.OooOoOO = fRound;
        if (fRound != -1.0f) {
            this.OooOoo0 = fRound;
        } else {
            this.OooOoo0 = Math.round((OoooO0() ? this.OooOo0o.OooO0oO : this.OooOo0o.OooO0o0) / 2.0f);
            fRound = Math.round((OoooO0() ? this.OooOo0o.OooO0oo : this.OooOo0o.OooO0o) / 2.0f);
        }
        this.OooOoo = fRound;
        if (OoooO0()) {
            String strOooOOO0 = OooOOO0();
            this.OooOoo0 = Math.max(this.OooOoo0, (this.OooOo0.OooO0oo(strOooOOO0) / 2.0f) + this.OooOo0o.OooO());
            float fMax = Math.max(this.OooOoo, (this.OooOo0.OooO0o(strOooOOO0) / 2.0f) + this.OooOo0o.OooOOO0());
            this.OooOoo = fMax;
            this.OooOoo0 = Math.max(this.OooOoo0, fMax);
        }
        int iOooo0o = Oooo0o();
        int iOooO0oo = this.OooOo0o.OooO0oo();
        this.OooOoO0 = (iOooO0oo == 8388691 || iOooO0oo == 8388693) ? rect.bottom - iOooo0o : rect.top + iOooo0o;
        int iOooo0o0 = Oooo0o0();
        int iOooO0oo2 = this.OooOo0o.OooO0oo();
        this.OooOo = (iOooO0oo2 == 8388659 || iOooO0oo2 == 8388691 ? C1864jG.Ooooo0o(view) != 0 : C1864jG.Ooooo0o(view) == 0) ? (rect.right + this.OooOoo0) - iOooo0o0 : (rect.left - this.OooOoo0) + iOooo0o0;
        if (this.OooOo0o.Oooo00o()) {
            OooO0O0(view);
        }
    }

    public void OooO0Oo() {
        if (this.OooOo0o.Oooo000()) {
            this.OooOo0o.OooO00o();
            OooooO0();
        }
    }

    public void OooO0o0() {
        if (this.OooOo0o.Oooo00O()) {
            this.OooOo0o.OooO0O0();
            OooooOO();
        }
    }

    public int OooOO0() {
        return this.OooOo0o.OooO0Oo();
    }

    @InterfaceC5553yi
    public int OooOO0O() {
        return this.OooOo0o.OooO0o0();
    }

    @InterfaceC3158oO0000O
    public int OooOO0o() {
        return this.OooOo00.OooOoO().getDefaultColor();
    }

    public int OooOOO() {
        return this.OooOo0o.OooO0oo();
    }

    @InterfaceC0711Ka
    public final String OooOOO0() {
        if (OoooO()) {
            return Oooo0();
        }
        if (OoooO0O()) {
            return OooOooO();
        }
        return null;
    }

    @InterfaceC1485da
    public Locale OooOOOO() {
        return this.OooOo0o.OooOoO();
    }

    @InterfaceC3158oO0000O
    public int OooOOOo() {
        return this.OooOo0.OooO0oO().getColor();
    }

    @InterfaceC0711Ka
    public CharSequence OooOOo() {
        if (!isVisible()) {
            return null;
        }
        if (OoooO()) {
            return Oooo0O0();
        }
        return OoooO0O() ? OooOooo() : OooOo00();
    }

    public final float OooOOo0(View view, float f) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.OooOoO0 + this.OooOoo) - (((View) view.getParent()).getHeight() - view.getY())) + f;
    }

    @InterfaceC0711Ka
    public FrameLayout OooOOoo() {
        WeakReference<FrameLayout> weakReference = this.OooOooo;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @InterfaceC5553yi
    public int OooOo() {
        return this.OooOo0o.OooO();
    }

    public int OooOo0() {
        return this.OooOo0o.OooOo0();
    }

    public final CharSequence OooOo00() {
        return this.OooOo0o.OooOOo();
    }

    @InterfaceC5553yi
    public int OooOo0O() {
        return this.OooOo0o.OooOo00();
    }

    @InterfaceC5553yi
    public int OooOo0o() {
        return this.OooOo0o.OooOo0();
    }

    public final float OooOoO(View view, float f) {
        return (this.OooOo - this.OooOoo0) + view.getX() + f;
    }

    @InterfaceC5553yi
    public int OooOoO0() {
        return this.OooOo0o.OooOo0O();
    }

    public int OooOoOO() {
        return this.OooOo0o.OooOo0o();
    }

    public int OooOoo() {
        if (this.OooOo0o.Oooo000()) {
            return this.OooOo0o.OooOoO0();
        }
        return 0;
    }

    public int OooOoo0() {
        return this.OooOo0o.OooOo();
    }

    @InterfaceC1485da
    public final String OooOooO() {
        if (this.OooOoO == -2 || OooOoo() <= this.OooOoO) {
            return NumberFormat.getInstance(this.OooOo0o.OooOoO()).format(OooOoo());
        }
        Context context = this.OooOOoo.get();
        return context == null ? "" : String.format(this.OooOo0o.OooOoO(), context.getString(C1293ak.OooOOO0.o0000Oo0), Integer.valueOf(this.OooOoO), Oooo0o);
    }

    @InterfaceC0711Ka
    public final String OooOooo() {
        Context context;
        if (this.OooOo0o.OooOOoo() == 0 || (context = this.OooOOoo.get()) == null) {
            return null;
        }
        return (this.OooOoO == -2 || OooOoo() <= this.OooOoO) ? context.getResources().getQuantityString(this.OooOo0o.OooOOoo(), OooOoo(), Integer.valueOf(OooOoo())) : context.getString(this.OooOo0o.OooOOOo(), Integer.valueOf(this.OooOoO));
    }

    @InterfaceC5553yi
    public int Oooo() {
        return this.OooOo0o.OooOooo();
    }

    @InterfaceC0711Ka
    public final String Oooo0() {
        String strOooo00o = Oooo00o();
        int iOooOoOO = OooOoOO();
        if (iOooOoOO == -2 || strOooo00o == null || strOooo00o.length() <= iOooOoOO) {
            return strOooo00o;
        }
        Context context = this.OooOOoo.get();
        if (context == null) {
            return "";
        }
        return String.format(context.getString(C1293ak.OooOOO0.Ooooo00), strOooo00o.substring(0, iOooOoOO - 1), "…");
    }

    public final float Oooo000(View view, float f) {
        if (!(view.getParent() instanceof View)) {
            return 0.0f;
        }
        return ((this.OooOo + this.OooOoo0) - (((View) view.getParent()).getWidth() - view.getX())) + f;
    }

    @InterfaceC1485da
    public C4348oo0oOOo.OooO00o Oooo00O() {
        return this.OooOo0o.OooOoOO();
    }

    @InterfaceC0711Ka
    public String Oooo00o() {
        return this.OooOo0o.OooOoo0();
    }

    @InterfaceC0711Ka
    public final CharSequence Oooo0O0() {
        CharSequence charSequenceOooOOo0 = this.OooOo0o.OooOOo0();
        return charSequenceOooOOo0 != null ? charSequenceOooOOo0 : Oooo00o();
    }

    public final float Oooo0OO(View view, float f) {
        return (this.OooOoO0 - this.OooOoo) + view.getY() + f;
    }

    public final int Oooo0o() {
        int iOooOooo = this.OooOo0o.OooOooo();
        if (OoooO0()) {
            iOooOooo = this.OooOo0o.OooOooO();
            Context context = this.OooOOoo.get();
            if (context != null) {
                iOooOooo = C2399o00O0oOo.OooO0OO(iOooOooo, iOooOooo - this.OooOo0o.OooOo0O(), C2399o00O0oOo.OooO0O0(0.0f, 1.0f, 0.3f, 1.0f, C1795i5.OooO0o(context) - 1.0f));
            }
        }
        if (this.OooOo0o.OooOO0O == 0) {
            iOooOooo -= Math.round(this.OooOoo);
        }
        return iOooOooo + this.OooOo0o.OooO0o0();
    }

    public final int Oooo0o0() {
        int iOooOo00 = OoooO0() ? this.OooOo0o.OooOo00() : this.OooOo0o.OooOo0();
        if (this.OooOo0o.OooOO0O == 1) {
            iOooOo00 += OoooO0() ? this.OooOo0o.OooOO0 : this.OooOo0o.OooO;
        }
        return iOooOo00 + this.OooOo0o.OooO0Oo();
    }

    public int Oooo0oO() {
        return this.OooOo0o.OooOooo();
    }

    @InterfaceC5553yi
    public int Oooo0oo() {
        return this.OooOo0o.OooOooO();
    }

    public boolean OoooO() {
        return this.OooOo0o.Oooo00O();
    }

    public final boolean OoooO0() {
        return OoooO() || OoooO0O();
    }

    @InterfaceC5553yi
    public int OoooO00() {
        return this.OooOo0o.OooOOO0();
    }

    public boolean OoooO0O() {
        return !this.OooOo0o.Oooo00O() && this.OooOo0o.Oooo000();
    }

    public final boolean OoooOO0() {
        FrameLayout frameLayoutOooOOoo = OooOOoo();
        return frameLayoutOooOOoo != null && frameLayoutOooOOoo.getId() == C1293ak.C1297OooO0oo.o00O0oo0;
    }

    public final void OoooOOO() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.OooOo0o.OooO0oO());
        if (this.OooOo00.OooOoO() != colorStateListValueOf) {
            this.OooOo00.o00o0O(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public final void OoooOOo() {
        this.OooOo0.OooOOO0(true);
        OoooOoO();
        o0000O00();
        invalidateSelf();
    }

    public final void OoooOo0() {
        WeakReference<View> weakReference = this.OooOooO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.OooOooO.get();
        WeakReference<FrameLayout> weakReference2 = this.OooOooo;
        o0000(view, weakReference2 != null ? weakReference2.get() : null);
    }

    public final void OoooOoO() {
        Context context = this.OooOOoo.get();
        if (context == null) {
            return;
        }
        this.OooOo00.setShapeAppearanceModel(C0668Iq.OooO0O0(context, OoooO0() ? this.OooOo0o.OooOOOO() : this.OooOo0o.OooOO0O(), OoooO0() ? this.OooOo0o.OooOOO() : this.OooOo0o.OooOO0()).OooOOO0());
        invalidateSelf();
    }

    public final void OoooOoo() {
        C4991py c4991py;
        Context context = this.OooOOoo.get();
        if (context == null || this.OooOo0.OooO0o0() == (c4991py = new C4991py(context, this.OooOo0o.OooOoo()))) {
            return;
        }
        this.OooOo0.OooOO0o(c4991py, context);
        Ooooo00();
        o0000O00();
        invalidateSelf();
    }

    public final void Ooooo00() {
        this.OooOo0.OooO0oO().setColor(this.OooOo0o.OooOO0o());
        invalidateSelf();
    }

    public final void Ooooo0o() {
        o0000oo();
        this.OooOo0.OooOOO0(true);
        o0000O00();
        invalidateSelf();
    }

    public final void OooooO0() {
        if (OoooO()) {
            return;
        }
        OoooOOo();
    }

    public final void OooooOO() {
        OoooOOo();
    }

    public final void OooooOo() {
        boolean zOooo0 = this.OooOo0o.Oooo0();
        setVisible(zOooo0, false);
        if (!C2671o0O0oOoO.OooO00o || OooOOoo() == null || zOooo0) {
            return;
        }
        ((ViewGroup) OooOOoo().getParent()).invalidate();
    }

    public void Oooooo(int i) {
        this.OooOo0o.Oooo0OO(i);
        o0000O00();
    }

    public final void Oooooo0() {
        OoooOoO();
        OoooOoo();
        Ooooo0o();
        OoooOOo();
        o000oOoO();
        OoooOOO();
        Ooooo00();
        OoooOo0();
        o0000O00();
        OooooOo();
    }

    public void OoooooO(@InterfaceC5553yi int i) {
        this.OooOo0o.Oooo0o0(i);
        o0000O00();
    }

    public void Ooooooo(boolean z) {
        if (this.OooOo0o.Oooo00o() == z) {
            return;
        }
        this.OooOo0o.Oooo0oO(z);
        WeakReference<View> weakReference = this.OooOooO;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        OooO0O0(this.OooOooO.get());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.OooOo00.draw(canvas);
        if (OoooO0()) {
            OooO(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.OooOo0o.OooO0o();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooOo0O.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooOo0O.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public void o0000(@InterfaceC1485da View view, @InterfaceC0711Ka FrameLayout frameLayout) {
        this.OooOooO = new WeakReference<>(view);
        boolean z = C2671o0O0oOoO.OooO00o;
        if (z && frameLayout == null) {
            o00000o0(view);
        } else {
            this.OooOooo = new WeakReference<>(frameLayout);
        }
        if (!z) {
            o0000Ooo(view);
        }
        o0000O00();
        invalidateSelf();
    }

    public void o00000(int i) {
        o00000O(i);
        o00000O0(i);
    }

    public void o000000(int i) {
        int iMax = Math.max(0, i);
        if (this.OooOo0o.OooOoO0() != iMax) {
            this.OooOo0o.Oooooo0(iMax);
            OooooO0();
        }
    }

    public void o000000O(@InterfaceC0711Ka String str) {
        if (TextUtils.equals(this.OooOo0o.OooOoo0(), str)) {
            return;
        }
        this.OooOo0o.OoooooO(str);
        OooooOO();
    }

    public void o000000o(@InterfaceC5439ww int i) {
        this.OooOo0o.Ooooooo(i);
        OoooOoo();
    }

    public void o00000O(@InterfaceC5553yi int i) {
        this.OooOo0o.ooOO(i);
        o0000O00();
    }

    public void o00000O0(@InterfaceC5553yi int i) {
        this.OooOo0o.o0OoOo0(i);
        o0000O00();
    }

    public void o00000OO(@InterfaceC5553yi int i) {
        if (i != this.OooOo0o.OooOOO0()) {
            this.OooOo0o.OoooOO0(i);
            o0000O00();
        }
    }

    public void o00000Oo(boolean z) {
        this.OooOo0o.o00O0O(z);
        OooooOo();
    }

    public final void o00000o0(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != C1293ak.C1297OooO0oo.o00O0oo0) {
            WeakReference<FrameLayout> weakReference = this.OooOooo;
            if (weakReference == null || weakReference.get() != viewGroup) {
                o0000Ooo(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(C1293ak.C1297OooO0oo.o00O0oo0);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.OooOooo = new WeakReference<>(frameLayout);
                frameLayout.post(new OooO00o(view, frameLayout));
            }
        }
    }

    public void o00000oO(@InterfaceC1485da View view) {
        o0000(view, null);
    }

    @Deprecated
    public void o00000oo(@InterfaceC1485da View view, @InterfaceC0711Ka ViewGroup viewGroup) {
        if (!(viewGroup instanceof FrameLayout)) {
            throw new IllegalArgumentException("customBadgeParent must be a FrameLayout");
        }
        o0000(view, (FrameLayout) viewGroup);
    }

    public final void o0000O00() {
        Context context = this.OooOOoo.get();
        WeakReference<View> weakReference = this.OooOooO;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.OooOo0O);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.OooOooo;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || C2671o0O0oOoO.OooO00o) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        OooO0OO(rect2, view);
        C2671o0O0oOoO.OooOOOO(this.OooOo0O, this.OooOo, this.OooOoO0, this.OooOoo0, this.OooOoo);
        float f = this.OooOoOO;
        if (f != -1.0f) {
            this.OooOo00.ooOO(f);
        }
        if (rect.equals(this.OooOo0O)) {
            return;
        }
        this.OooOo00.setBounds(this.OooOo0O);
    }

    public final void o0000oo() {
        this.OooOoO = OooOoOO() != -2 ? ((int) Math.pow(10.0d, ((double) OooOoOO()) - 1.0d)) - 1 : OooOoo0();
    }

    public void o000OOo(int i) {
        if (this.OooOo0o.OooOo() != i) {
            this.OooOo0o.OooooOo(i);
            Ooooo0o();
        }
    }

    public final void o000oOoO() {
        this.OooOo0.OooO0oO().setAlpha(getAlpha());
        invalidateSelf();
    }

    public void o00O0O(@InterfaceC1485da Locale locale) {
        if (locale.equals(this.OooOo0o.OooOoO())) {
            return;
        }
        this.OooOo0o.Oooooo(locale);
        invalidateSelf();
    }

    public void o00Oo0(@InterfaceC3158oO0000O int i) {
        if (this.OooOo0.OooO0oO().getColor() != i) {
            this.OooOo0o.OoooO(i);
            Ooooo00();
        }
    }

    public void o00Ooo(@InterfaceC5439ww int i) {
        this.OooOo0o.OoooOOO(i);
        OoooOoO();
    }

    public void o00o0O(@InterfaceC5439ww int i) {
        this.OooOo0o.o000oOoO(i);
        OoooOoO();
    }

    public void o00oO0O(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOo0o.OoooOo0(charSequence);
    }

    public void o00oO0o(@InterfaceC1513dw int i) {
        this.OooOo0o.OoooOOo(i);
    }

    public void o00ooo(@InterfaceC5439ww int i) {
        this.OooOo0o.OoooO0O(i);
        OoooOoO();
    }

    public void o0O0O00(int i) {
        if (this.OooOo0o.OooOo0o() != i) {
            this.OooOo0o.OooooOO(i);
            Ooooo0o();
        }
    }

    public void o0OO00O(@InterfaceC5553yi int i) {
        if (i != this.OooOo0o.OooO()) {
            this.OooOo0o.OoooO00(i);
            o0000O00();
        }
    }

    public void o0OOO0o(@InterfaceC5553yi int i) {
        this.OooOo0o.Ooooo00(i);
        o0000O00();
    }

    public void o0Oo0oo(@InterfaceC5553yi int i) {
        this.OooOo0o.Ooooo0o(i);
        o0000O00();
    }

    public void o0OoOo0(@InterfaceC3158oO0000O int i) {
        this.OooOo0o.Oooo0oo(i);
        OoooOOO();
    }

    public void o0ooOO0(CharSequence charSequence) {
        this.OooOo0o.OoooOoO(charSequence);
    }

    public void o0ooOOo(@InterfaceC2063lg int i) {
        this.OooOo0o.OoooOoo(i);
    }

    public void o0ooOoO(int i) {
        o0Oo0oo(i);
        o0OOO0o(i);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.C5383vy.OooO0O0
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void oo000o(@InterfaceC5439ww int i) {
        this.OooOo0o.OoooO0(i);
        OoooOoO();
    }

    public void oo0o0Oo(@InterfaceC5553yi int i) {
        this.OooOo0o.OooooO0(i);
        o0000O00();
    }

    public void ooOO(int i) {
        if (i != 8388691) {
        }
        if (this.OooOo0o.OooO0oo() != i) {
            this.OooOo0o.Oooo(i);
            OoooOo0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.OooOo0o.Oooo0o(i);
        o000oOoO();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
