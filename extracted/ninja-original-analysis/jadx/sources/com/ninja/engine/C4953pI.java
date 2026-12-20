package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.pI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4953pI extends Drawable implements C5344vI.OooO0O0, Animatable, InterfaceC2679o0O0ooO {
    public static final int OooOooO = -1;
    public static final int OooOooo = 0;
    public static final int Oooo000 = 119;
    public final OooO00o OooOOoo;
    public int OooOo;
    public boolean OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public boolean OooOoO;
    public int OooOoO0;
    public Paint OooOoOO;
    public List<InterfaceC2679o0O0ooO.OooO00o> OooOoo;
    public Rect OooOoo0;

    /* JADX INFO: renamed from: com.ninja.engine.pI$OooO00o */
    public static class OooO00o extends Drawable.ConstantState {
        public final InterfaceC2734o0OOOo0 OooO00o;
        public final C5344vI OooO0O0;

        public OooO00o(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, C5344vI c5344vI) {
            this.OooO00o = interfaceC2734o0OOOo0;
            this.OooO0O0 = c5344vI;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C4953pI(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    public C4953pI(Context context, C2108mI c2108mI, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, EA<Bitmap> ea, int i, int i2, Bitmap bitmap) {
        this(new OooO00o(interfaceC2734o0OOOo0, new C5344vI(com.bumptech.glide.OooO00o.OooO0o0(context), c2108mI, i, i2, ea, bitmap)));
    }

    public int OooO() {
        return this.OooOOoo.OooO0O0.OooO0o();
    }

    @Override // com.ninja.engine.C5344vI.OooO0O0
    public void OooO00o() {
        if (OooO0o0() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (OooOO0() == OooO() - 1) {
            this.OooOo++;
        }
        int i = this.OooOoO0;
        if (i == -1 || this.OooOo < i) {
            return;
        }
        stop();
        OooOOo0();
    }

    @Override // com.ninja.engine.InterfaceC2679o0O0ooO
    public boolean OooO0O0(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        List<InterfaceC2679o0O0ooO.OooO00o> list = this.OooOoo;
        if (list == null || oooO00o == null) {
            return false;
        }
        return list.remove(oooO00o);
    }

    @Override // com.ninja.engine.InterfaceC2679o0O0ooO
    public void OooO0OO() {
        List<InterfaceC2679o0O0ooO.OooO00o> list = this.OooOoo;
        if (list != null) {
            list.clear();
        }
    }

    @Override // com.ninja.engine.InterfaceC2679o0O0ooO
    public void OooO0Oo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        if (oooO00o == null) {
            return;
        }
        if (this.OooOoo == null) {
            this.OooOoo = new ArrayList();
        }
        this.OooOoo.add(oooO00o);
    }

    public ByteBuffer OooO0o() {
        return this.OooOOoo.OooO0O0.OooO0O0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable.Callback OooO0o0() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    public final Rect OooO0oO() {
        if (this.OooOoo0 == null) {
            this.OooOoo0 = new Rect();
        }
        return this.OooOoo0;
    }

    public Bitmap OooO0oo() {
        return this.OooOOoo.OooO0O0.OooO0o0();
    }

    public int OooOO0() {
        return this.OooOOoo.OooO0O0.OooO0Oo();
    }

    public EA<Bitmap> OooOO0O() {
        return this.OooOOoo.OooO0O0.OooO0oo();
    }

    public int OooOO0o() {
        return this.OooOOoo.OooO0O0.OooOO0();
    }

    public final Paint OooOOO() {
        if (this.OooOoOO == null) {
            this.OooOoOO = new Paint(2);
        }
        return this.OooOoOO;
    }

    public int OooOOO0() {
        return this.OooOoO0;
    }

    public int OooOOOO() {
        return this.OooOOoo.OooO0O0.OooOO0o();
    }

    public boolean OooOOOo() {
        return this.OooOo0O;
    }

    public void OooOOo() {
        this.OooOo0O = true;
        this.OooOOoo.OooO0O0.OooO00o();
    }

    public final void OooOOo0() {
        List<InterfaceC2679o0O0ooO.OooO00o> list = this.OooOoo;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.OooOoo.get(i).OooO0O0(this);
            }
        }
    }

    public final void OooOOoo() {
        this.OooOo = 0;
    }

    public final void OooOo() {
        C1760hh.OooO0O0(!this.OooOo0O, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.OooOOoo.OooO0O0.OooO0o() != 1) {
            if (this.OooOo00) {
                return;
            }
            this.OooOo00 = true;
            this.OooOOoo.OooO0O0.OooOo0O(this);
        }
        invalidateSelf();
    }

    public void OooOo00(EA<Bitmap> ea, Bitmap bitmap) {
        this.OooOOoo.OooO0O0.OooOOo0(ea, bitmap);
    }

    public void OooOo0O(int i) {
        if (i <= 0 && i != -1 && i != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to LOOP_FOREVER, or equal to LOOP_INTRINSIC");
        }
        if (i != 0) {
            this.OooOoO0 = i;
        } else {
            int iOooOO0 = this.OooOOoo.OooO0O0.OooOO0();
            this.OooOoO0 = iOooOO0 != 0 ? iOooOO0 : -1;
        }
    }

    public void OooOo0o() {
        C1760hh.OooO0O0(!this.OooOo00, "You cannot restart a currently running animation.");
        this.OooOOoo.OooO0O0.OooOOo();
        start();
    }

    public final void OooOoO0() {
        this.OooOo00 = false;
        this.OooOOoo.OooO0O0.OooOo0o(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (OooOOOo()) {
            return;
        }
        if (this.OooOoO) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), OooO0oO());
            this.OooOoO = false;
        }
        canvas.drawBitmap(this.OooOOoo.OooO0O0.OooO0OO(), (Rect) null, OooO0oO(), OooOOO());
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.OooOOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooOOoo.OooO0O0.OooO();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooOOoo.OooO0O0.OooOOO0();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.OooOo00;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.OooOoO = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        OooOOO().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        OooOOO().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C1760hh.OooO0O0(!this.OooOo0O, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.OooOo0o = z;
        if (!z) {
            OooOoO0();
        } else if (this.OooOo0) {
            OooOo();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.OooOo0 = true;
        OooOOoo();
        if (this.OooOo0o) {
            OooOo();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.OooOo0 = false;
        OooOoO0();
    }

    public C4953pI(OooO00o oooO00o) {
        this.OooOoO0 = -1;
        this.OooOo0o = true;
        this.OooOOoo = (OooO00o) C1760hh.OooO0o0(oooO00o);
        OooOo0O(0);
    }

    @PH
    public C4953pI(C5344vI c5344vI, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, Paint paint) {
        this(new OooO00o(interfaceC2734o0OOOo0, c5344vI));
        this.OooOoOO = paint;
    }

    public void OooOo0(boolean z) {
    }
}
