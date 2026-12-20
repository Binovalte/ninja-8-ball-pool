package com.ninja.engine;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;

/* JADX INFO: renamed from: com.ninja.engine.oOOOOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3604oOOOOoOO extends Drawable implements Drawable.Callback {
    public static final boolean OooOooo = false;
    public static final String Oooo000 = "DrawableContainerCompat";
    public static final boolean Oooo00O = true;
    public AbstractC3605OooO0Oo OooOOoo;
    public boolean OooOo;
    public Drawable OooOo0;
    public Rect OooOo00;
    public Drawable OooOo0O;
    public boolean OooOoO;
    public Runnable OooOoOO;
    public long OooOoo;
    public long OooOoo0;
    public OooO0OO OooOooO;
    public int OooOo0o = 255;
    public int OooOoO0 = -1;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOoOO$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3604oOOOOoOO.this.OooO00o(true);
            C3604oOOOOoOO.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOoOO$OooO0O0 */
    @InterfaceC1300am(21)
    public static class OooO0O0 {
        public static boolean OooO00o(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void OooO0O0(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources OooO0OO(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOoOO$OooO0Oo, reason: case insensitive filesystem */
    public static abstract class AbstractC3605OooO0Oo extends Drawable.ConstantState {
        public boolean OooO;
        public final C3604oOOOOoOO OooO00o;
        public Resources OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public SparseArray<Drawable.ConstantState> OooO0o;
        public int OooO0o0;
        public Drawable[] OooO0oO;
        public int OooO0oo;
        public boolean OooOO0;
        public Rect OooOO0O;
        public boolean OooOO0o;
        public int OooOOO;
        public boolean OooOOO0;
        public int OooOOOO;
        public int OooOOOo;
        public boolean OooOOo;
        public int OooOOo0;
        public int OooOOoo;
        public boolean OooOo;
        public boolean OooOo0;
        public boolean OooOo00;
        public boolean OooOo0O;
        public boolean OooOo0o;
        public int OooOoO;
        public boolean OooOoO0;
        public int OooOoOO;
        public boolean OooOoo;
        public int OooOoo0;
        public ColorFilter OooOooO;
        public boolean OooOooo;
        public boolean Oooo0;
        public ColorStateList Oooo000;
        public PorterDuff.Mode Oooo00O;
        public boolean Oooo00o;

        public AbstractC3605OooO0Oo(AbstractC3605OooO0Oo abstractC3605OooO0Oo, C3604oOOOOoOO c3604oOOOOoOO, Resources resources) {
            this.OooO = false;
            this.OooOO0o = false;
            this.OooOo = true;
            this.OooOoOO = 0;
            this.OooOoo0 = 0;
            this.OooO00o = c3604oOOOOoOO;
            this.OooO0O0 = resources != null ? resources : abstractC3605OooO0Oo != null ? abstractC3605OooO0Oo.OooO0O0 : null;
            int iOooO0oO = C3604oOOOOoOO.OooO0oO(resources, abstractC3605OooO0Oo != null ? abstractC3605OooO0Oo.OooO0OO : 0);
            this.OooO0OO = iOooO0oO;
            if (abstractC3605OooO0Oo == null) {
                this.OooO0oO = new Drawable[10];
                this.OooO0oo = 0;
                return;
            }
            this.OooO0Oo = abstractC3605OooO0Oo.OooO0Oo;
            this.OooO0o0 = abstractC3605OooO0Oo.OooO0o0;
            this.OooOo0O = true;
            this.OooOo0o = true;
            this.OooO = abstractC3605OooO0Oo.OooO;
            this.OooOO0o = abstractC3605OooO0Oo.OooOO0o;
            this.OooOo = abstractC3605OooO0Oo.OooOo;
            this.OooOoO0 = abstractC3605OooO0Oo.OooOoO0;
            this.OooOoO = abstractC3605OooO0Oo.OooOoO;
            this.OooOoOO = abstractC3605OooO0Oo.OooOoOO;
            this.OooOoo0 = abstractC3605OooO0Oo.OooOoo0;
            this.OooOoo = abstractC3605OooO0Oo.OooOoo;
            this.OooOooO = abstractC3605OooO0Oo.OooOooO;
            this.OooOooo = abstractC3605OooO0Oo.OooOooo;
            this.Oooo000 = abstractC3605OooO0Oo.Oooo000;
            this.Oooo00O = abstractC3605OooO0Oo.Oooo00O;
            this.Oooo00o = abstractC3605OooO0Oo.Oooo00o;
            this.Oooo0 = abstractC3605OooO0Oo.Oooo0;
            if (abstractC3605OooO0Oo.OooO0OO == iOooO0oO) {
                if (abstractC3605OooO0Oo.OooOO0) {
                    this.OooOO0O = abstractC3605OooO0Oo.OooOO0O != null ? new Rect(abstractC3605OooO0Oo.OooOO0O) : null;
                    this.OooOO0 = true;
                }
                if (abstractC3605OooO0Oo.OooOOO0) {
                    this.OooOOO = abstractC3605OooO0Oo.OooOOO;
                    this.OooOOOO = abstractC3605OooO0Oo.OooOOOO;
                    this.OooOOOo = abstractC3605OooO0Oo.OooOOOo;
                    this.OooOOo0 = abstractC3605OooO0Oo.OooOOo0;
                    this.OooOOO0 = true;
                }
            }
            if (abstractC3605OooO0Oo.OooOOo) {
                this.OooOOoo = abstractC3605OooO0Oo.OooOOoo;
                this.OooOOo = true;
            }
            if (abstractC3605OooO0Oo.OooOo00) {
                this.OooOo0 = abstractC3605OooO0Oo.OooOo0;
                this.OooOo00 = true;
            }
            Drawable[] drawableArr = abstractC3605OooO0Oo.OooO0oO;
            this.OooO0oO = new Drawable[drawableArr.length];
            this.OooO0oo = abstractC3605OooO0Oo.OooO0oo;
            SparseArray<Drawable.ConstantState> sparseArray = abstractC3605OooO0Oo.OooO0o;
            this.OooO0o = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.OooO0oo);
            int i = this.OooO0oo;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.OooO0o.put(i2, constantState);
                    } else {
                        this.OooO0oO[i2] = drawableArr[i2];
                    }
                }
            }
        }

        public final int OooO() {
            return this.OooO0oo;
        }

        public final int OooO00o(Drawable drawable) {
            int i = this.OooO0oo;
            if (i >= this.OooO0oO.length) {
                OooOOo(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.OooO00o);
            this.OooO0oO[i] = drawable;
            this.OooO0oo++;
            this.OooO0o0 = drawable.getChangingConfigurations() | this.OooO0o0;
            OooOOoo();
            this.OooOO0O = null;
            this.OooOO0 = false;
            this.OooOOO0 = false;
            this.OooOo0O = false;
            return i;
        }

        @InterfaceC1300am(21)
        public final void OooO0O0(Resources.Theme theme) {
            if (theme != null) {
                OooO0o();
                int i = this.OooO0oo;
                Drawable[] drawableArr = this.OooO0oO;
                for (int i2 = 0; i2 < i; i2++) {
                    Drawable drawable = drawableArr[i2];
                    if (drawable != null && C3603oOOOOoO.OooO0O0(drawable)) {
                        C3603oOOOOoO.OooO00o(drawableArr[i2], theme);
                        this.OooO0o0 |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                OooOoo(OooO0O0.OooO0OO(theme));
            }
        }

        public boolean OooO0OO() {
            if (this.OooOo0O) {
                return this.OooOo0o;
            }
            OooO0o();
            this.OooOo0O = true;
            int i = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.OooOo0o = false;
                    return false;
                }
            }
            this.OooOo0o = true;
            return true;
        }

        public final void OooO0Oo() {
            this.OooOoO0 = false;
        }

        public final void OooO0o() {
            SparseArray<Drawable.ConstantState> sparseArray = this.OooO0o;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.OooO0oO[this.OooO0o.keyAt(i)] = OooOo0o(this.OooO0o.valueAt(i).newDrawable(this.OooO0O0));
                }
                this.OooO0o = null;
            }
        }

        public void OooO0o0() {
            this.OooOOO0 = true;
            OooO0o();
            int i = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            this.OooOOOO = -1;
            this.OooOOO = -1;
            this.OooOOo0 = 0;
            this.OooOOOo = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.OooOOO) {
                    this.OooOOO = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.OooOOOO) {
                    this.OooOOOO = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.OooOOOo) {
                    this.OooOOOo = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.OooOOo0) {
                    this.OooOOo0 = minimumHeight;
                }
            }
        }

        public final int OooO0oO() {
            return this.OooO0oO.length;
        }

        public final Drawable OooO0oo(int i) {
            int iIndexOfKey;
            Drawable drawable = this.OooO0oO[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.OooO0o;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable drawableOooOo0o = OooOo0o(this.OooO0o.valueAt(iIndexOfKey).newDrawable(this.OooO0O0));
            this.OooO0oO[i] = drawableOooOo0o;
            this.OooO0o.removeAt(iIndexOfKey);
            if (this.OooO0o.size() == 0) {
                this.OooO0o = null;
            }
            return drawableOooOo0o;
        }

        public final int OooOO0() {
            if (!this.OooOOO0) {
                OooO0o0();
            }
            return this.OooOOOO;
        }

        public final int OooOO0O() {
            if (!this.OooOOO0) {
                OooO0o0();
            }
            return this.OooOOo0;
        }

        public final int OooOO0o() {
            if (!this.OooOOO0) {
                OooO0o0();
            }
            return this.OooOOOo;
        }

        public final int OooOOO() {
            if (!this.OooOOO0) {
                OooO0o0();
            }
            return this.OooOOO;
        }

        public final Rect OooOOO0() {
            Rect rect = null;
            if (this.OooO) {
                return null;
            }
            Rect rect2 = this.OooOO0O;
            if (rect2 != null || this.OooOO0) {
                return rect2;
            }
            OooO0o();
            Rect rect3 = new Rect();
            int i = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i3 = rect3.left;
                    if (i3 > rect.left) {
                        rect.left = i3;
                    }
                    int i4 = rect3.top;
                    if (i4 > rect.top) {
                        rect.top = i4;
                    }
                    int i5 = rect3.right;
                    if (i5 > rect.right) {
                        rect.right = i5;
                    }
                    int i6 = rect3.bottom;
                    if (i6 > rect.bottom) {
                        rect.bottom = i6;
                    }
                }
            }
            this.OooOO0 = true;
            this.OooOO0O = rect;
            return rect;
        }

        public final int OooOOOO() {
            return this.OooOoOO;
        }

        public final int OooOOOo() {
            return this.OooOoo0;
        }

        public void OooOOo(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            Drawable[] drawableArr2 = this.OooO0oO;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i);
            }
            this.OooO0oO = drawableArr;
        }

        public final int OooOOo0() {
            if (this.OooOOo) {
                return this.OooOOoo;
            }
            OooO0o();
            int i = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.OooOOoo = opacity;
            this.OooOOo = true;
            return opacity;
        }

        public void OooOOoo() {
            this.OooOOo = false;
            this.OooOo00 = false;
        }

        public final void OooOo(boolean z) {
            this.OooOO0o = z;
        }

        public final boolean OooOo0() {
            if (this.OooOo00) {
                return this.OooOo0;
            }
            OooO0o();
            int i = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            boolean z = false;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].isStateful()) {
                    z = true;
                    break;
                }
            }
            this.OooOo0 = z;
            this.OooOo00 = true;
            return z;
        }

        public final boolean OooOo00() {
            return this.OooOO0o;
        }

        public void OooOo0O() {
            int i = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.OooOoO0 = true;
        }

        public final Drawable OooOo0o(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                C3603oOOOOoO.OooOOO0(drawable, this.OooOoO);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.OooO00o);
            return drawableMutate;
        }

        public final void OooOoO(int i) {
            this.OooOoo0 = i;
        }

        public final void OooOoO0(int i) {
            this.OooOoOO = i;
        }

        public final boolean OooOoOO(int i, int i2) {
            int i3 = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable != null) {
                    boolean zOooOOO0 = Build.VERSION.SDK_INT >= 23 ? C3603oOOOOoO.OooOOO0(drawable, i) : false;
                    if (i4 == i2) {
                        z = zOooOOO0;
                    }
                }
            }
            this.OooOoO = i;
            return z;
        }

        public final void OooOoo(Resources resources) {
            if (resources != null) {
                this.OooO0O0 = resources;
                int iOooO0oO = C3604oOOOOoOO.OooO0oO(resources, this.OooO0OO);
                int i = this.OooO0OO;
                this.OooO0OO = iOooO0oO;
                if (i != iOooO0oO) {
                    this.OooOOO0 = false;
                    this.OooOO0 = false;
                }
            }
        }

        public final void OooOoo0(boolean z) {
            this.OooO = z;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1300am(21)
        public boolean canApplyTheme() {
            int i = this.OooO0oo;
            Drawable[] drawableArr = this.OooO0oO;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.OooO0o.get(i2);
                    if (constantState != null && OooO0O0.OooO00o(constantState)) {
                        return true;
                    }
                } else if (C3603oOOOOoO.OooO0O0(drawable)) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.OooO0Oo | this.OooO0o0;
        }
    }

    public static int OooO0oO(@InterfaceC0711Ka Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }

    public void OooO(AbstractC3605OooO0Oo abstractC3605OooO0Oo) {
        this.OooOOoo = abstractC3605OooO0Oo;
        int i = this.OooOoO0;
        if (i >= 0) {
            Drawable drawableOooO0oo = abstractC3605OooO0Oo.OooO0oo(i);
            this.OooOo0 = drawableOooO0oo;
            if (drawableOooO0oo != null) {
                OooO0o0(drawableOooO0oo);
            }
        }
        this.OooOo0O = null;
    }

    public void OooO00o(boolean z) {
        boolean z2;
        boolean z3 = true;
        this.OooOo = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            long j = this.OooOoo0;
            if (j == 0) {
                z2 = false;
            } else if (j <= jUptimeMillis) {
                drawable.setAlpha(this.OooOo0o);
                this.OooOoo0 = 0L;
                z2 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j - jUptimeMillis) * 255)) / this.OooOOoo.OooOoOO)) * this.OooOo0o) / 255);
                z2 = true;
            }
        } else {
            this.OooOoo0 = 0L;
            z2 = false;
        }
        Drawable drawable2 = this.OooOo0O;
        if (drawable2 != null) {
            long j2 = this.OooOoo;
            if (j2 == 0) {
                z3 = z2;
            } else if (j2 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.OooOo0O = null;
                this.OooOoo = 0L;
                z3 = z2;
            } else {
                drawable2.setAlpha(((((int) ((j2 - jUptimeMillis) * 255)) / this.OooOOoo.OooOoo0) * this.OooOo0o) / 255);
            }
        } else {
            this.OooOoo = 0L;
            z3 = z2;
        }
        if (z && z3) {
            scheduleSelf(this.OooOoOO, jUptimeMillis + 16);
        }
    }

    public void OooO0O0() {
        this.OooOOoo.OooO0Oo();
        this.OooOoO = false;
    }

    public AbstractC3605OooO0Oo OooO0OO() {
        return this.OooOOoo;
    }

    public int OooO0Oo() {
        return this.OooOoO0;
    }

    public final boolean OooO0o() {
        return isAutoMirrored() && C3603oOOOOoO.OooO0o(this) == 1;
    }

    public final void OooO0o0(Drawable drawable) {
        if (this.OooOooO == null) {
            this.OooOooO = new OooO0OO();
        }
        drawable.setCallback(this.OooOooO.OooO0O0(drawable.getCallback()));
        try {
            if (this.OooOOoo.OooOoOO <= 0 && this.OooOo) {
                drawable.setAlpha(this.OooOo0o);
            }
            AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
            if (abstractC3605OooO0Oo.OooOooo) {
                drawable.setColorFilter(abstractC3605OooO0Oo.OooOooO);
            } else {
                if (abstractC3605OooO0Oo.Oooo00o) {
                    C3603oOOOOoO.OooOOOO(drawable, abstractC3605OooO0Oo.Oooo000);
                }
                AbstractC3605OooO0Oo abstractC3605OooO0Oo2 = this.OooOOoo;
                if (abstractC3605OooO0Oo2.Oooo0) {
                    C3603oOOOOoO.OooOOOo(drawable, abstractC3605OooO0Oo2.Oooo00O);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.OooOOoo.OooOo);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                C3603oOOOOoO.OooOOO0(drawable, C3603oOOOOoO.OooO0o(this));
            }
            C3603oOOOOoO.OooOO0(drawable, this.OooOOoo.OooOoo);
            Rect rect = this.OooOo00;
            if (rect != null) {
                C3603oOOOOoO.OooOO0o(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.OooOooO.OooO00o());
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    public boolean OooO0oo(int i) {
        if (i == this.OooOoO0) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.OooOOoo.OooOoo0 > 0) {
            Drawable drawable = this.OooOo0O;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.OooOo0;
            if (drawable2 != null) {
                this.OooOo0O = drawable2;
                this.OooOoo = ((long) this.OooOOoo.OooOoo0) + jUptimeMillis;
            } else {
                this.OooOo0O = null;
                this.OooOoo = 0L;
            }
        } else {
            Drawable drawable3 = this.OooOo0;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i >= 0) {
            AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
            if (i < abstractC3605OooO0Oo.OooO0oo) {
                Drawable drawableOooO0oo = abstractC3605OooO0Oo.OooO0oo(i);
                this.OooOo0 = drawableOooO0oo;
                this.OooOoO0 = i;
                if (drawableOooO0oo != null) {
                    int i2 = this.OooOOoo.OooOoOO;
                    if (i2 > 0) {
                        this.OooOoo0 = jUptimeMillis + ((long) i2);
                    }
                    OooO0o0(drawableOooO0oo);
                }
            } else {
                this.OooOo0 = null;
                this.OooOoO0 = -1;
            }
        } else {
            this.OooOo0 = null;
            this.OooOoO0 = -1;
        }
        if (this.OooOoo0 != 0 || this.OooOoo != 0) {
            Runnable runnable = this.OooOoOO;
            if (runnable == null) {
                this.OooOoOO = new OooO00o();
            } else {
                unscheduleSelf(runnable);
            }
            OooO00o(true);
        }
        invalidateSelf();
        return true;
    }

    public void OooOO0(int i) {
        OooO0oo(i);
    }

    public void OooOO0O(int i) {
        this.OooOOoo.OooOoOO = i;
    }

    public void OooOO0o(int i) {
        this.OooOOoo.OooOoo0 = i;
    }

    public final void OooOOO0(Resources resources) {
        this.OooOOoo.OooOoo(resources);
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1300am(21)
    public void applyTheme(@InterfaceC1485da Resources.Theme theme) {
        this.OooOOoo.OooO0O0(theme);
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1300am(21)
    public boolean canApplyTheme() {
        return this.OooOOoo.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.OooOo0O;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.OooOo0o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.OooOOoo.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.OooOOoo.OooO0OO()) {
            return null;
        }
        this.OooOOoo.OooO0Oo = getChangingConfigurations();
        return this.OooOOoo;
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1485da
    public Drawable getCurrent() {
        return this.OooOo0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(@InterfaceC1485da Rect rect) {
        Rect rect2 = this.OooOo00;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.OooOOoo.OooOo00()) {
            return this.OooOOoo.OooOO0();
        }
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.OooOOoo.OooOo00()) {
            return this.OooOOoo.OooOOO();
        }
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.OooOOoo.OooOo00()) {
            return this.OooOOoo.OooOO0O();
        }
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.OooOOoo.OooOo00()) {
            return this.OooOOoo.OooOO0o();
        }
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.OooOo0;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.OooOOoo.OooOOo0();
    }

    @Override // android.graphics.drawable.Drawable
    @InterfaceC1300am(21)
    public void getOutline(@InterfaceC1485da Outline outline) {
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            OooO0O0.OooO0O0(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@InterfaceC1485da Rect rect) {
        boolean padding;
        Rect rectOooOOO0 = this.OooOOoo.OooOOO0();
        if (rectOooOOO0 != null) {
            rect.set(rectOooOOO0);
            padding = (rectOooOOO0.right | ((rectOooOOO0.left | rectOooOOO0.top) | rectOooOOO0.bottom)) != 0;
        } else {
            Drawable drawable = this.OooOo0;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (OooO0o()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@InterfaceC1485da Drawable drawable) {
        AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
        if (abstractC3605OooO0Oo != null) {
            abstractC3605OooO0Oo.OooOOoo();
        }
        if (drawable != this.OooOo0 || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.OooOOoo.OooOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.OooOOoo.OooOo0();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.OooOo0O;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.OooOo0O = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.OooOo0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.OooOo) {
                this.OooOo0.setAlpha(this.OooOo0o);
            }
        }
        if (this.OooOoo != 0) {
            this.OooOoo = 0L;
            z = true;
        }
        if (this.OooOoo0 != 0) {
            this.OooOoo0 = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.OooOoO && super.mutate() == this) {
            AbstractC3605OooO0Oo abstractC3605OooO0OoOooO0OO = OooO0OO();
            abstractC3605OooO0OoOooO0OO.OooOo0O();
            OooO(abstractC3605OooO0OoOooO0OO);
            this.OooOoO = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.OooOo0;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.OooOOoo.OooOoOO(i, OooO0Oo());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.OooOo0;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@InterfaceC1485da int[] iArr) {
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.OooOo0;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable, long j) {
        if (drawable != this.OooOo0 || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.OooOo && this.OooOo0o == i) {
            return;
        }
        this.OooOo = true;
        this.OooOo0o = i;
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            if (this.OooOoo0 == 0) {
                drawable.setAlpha(i);
            } else {
                OooO00o(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
        if (abstractC3605OooO0Oo.OooOoo != z) {
            abstractC3605OooO0Oo.OooOoo = z;
            Drawable drawable = this.OooOo0;
            if (drawable != null) {
                C3603oOOOOoO.OooOO0(drawable, z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
        abstractC3605OooO0Oo.OooOooo = true;
        if (abstractC3605OooO0Oo.OooOooO != colorFilter) {
            abstractC3605OooO0Oo.OooOooO = colorFilter;
            Drawable drawable = this.OooOo0;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
        if (abstractC3605OooO0Oo.OooOo != z) {
            abstractC3605OooO0Oo.OooOo = z;
            Drawable drawable = this.OooOo0;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            C3603oOOOOoO.OooOO0O(drawable, f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.OooOo00;
        if (rect == null) {
            this.OooOo00 = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.OooOo0;
        if (drawable != null) {
            C3603oOOOOoO.OooOO0o(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@InterfaceC3158oO0000O int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
        abstractC3605OooO0Oo.Oooo00o = true;
        if (abstractC3605OooO0Oo.Oooo000 != colorStateList) {
            abstractC3605OooO0Oo.Oooo000 = colorStateList;
            C3603oOOOOoO.OooOOOO(this.OooOo0, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@InterfaceC1485da PorterDuff.Mode mode) {
        AbstractC3605OooO0Oo abstractC3605OooO0Oo = this.OooOOoo;
        abstractC3605OooO0Oo.Oooo0 = true;
        if (abstractC3605OooO0Oo.Oooo00O != mode) {
            abstractC3605OooO0Oo.Oooo00O = mode;
            C3603oOOOOoO.OooOOOo(this.OooOo0, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.OooOo0O;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.OooOo0;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable) {
        if (drawable != this.OooOo0 || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOOoOO$OooO0OO */
    public static class OooO0OO implements Drawable.Callback {
        public Drawable.Callback OooOOoo;

        public Drawable.Callback OooO00o() {
            Drawable.Callback callback = this.OooOOoo;
            this.OooOOoo = null;
            return callback;
        }

        public OooO0OO OooO0O0(Drawable.Callback callback) {
            this.OooOOoo = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable, long j) {
            Drawable.Callback callback = this.OooOOoo;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@InterfaceC1485da Drawable drawable, @InterfaceC1485da Runnable runnable) {
            Drawable.Callback callback = this.OooOOoo;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@InterfaceC1485da Drawable drawable) {
        }
    }
}
