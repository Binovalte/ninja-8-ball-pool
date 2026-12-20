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

/* JADX INFO: renamed from: com.ninja.engine.oo0o00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4304oo0o00O0 extends Drawable implements C4309oo0o00oo.OooO0O0, Animatable, InterfaceC2679o0O0ooO {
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

    /* JADX INFO: renamed from: com.ninja.engine.oo0o00O0$OooO00o */
    public static final class OooO00o extends Drawable.ConstantState {

        @PH
        public final C4309oo0o00oo OooO00o;

        public OooO00o(C4309oo0o00oo c4309oo0o00oo) {
            this.OooO00o = c4309oo0o00oo;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable() {
            return new C4304oo0o00O0(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @InterfaceC1485da
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }
    }

    @Deprecated
    public C4304oo0o00O0(Context context, InterfaceC4298oo0o00 interfaceC4298oo0o00, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, EA<Bitmap> ea, int i, int i2, Bitmap bitmap) {
        this(context, interfaceC4298oo0o00, ea, i, i2, bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback OooO0o0() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect OooO0oO() {
        if (this.OooOoo0 == null) {
            this.OooOoo0 = new Rect();
        }
        return this.OooOoo0;
    }

    private Paint OooOO0o() {
        if (this.OooOoOO == null) {
            this.OooOoOO = new Paint(2);
        }
        return this.OooOoOO;
    }

    private void OooOOOO() {
        List<InterfaceC2679o0O0ooO.OooO00o> list = this.OooOoo;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.OooOoo.get(i).OooO0O0(this);
            }
        }
    }

    private void OooOOo0() {
        this.OooOo = 0;
    }

    private void OooOo0O() {
        C1760hh.OooO0O0(!this.OooOo0O, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.OooOOoo.OooO00o.OooO0o() != 1) {
            if (this.OooOo00) {
                return;
            }
            this.OooOo00 = true;
            this.OooOOoo.OooO00o.OooOo0O(this);
        }
        invalidateSelf();
    }

    private void OooOo0o() {
        this.OooOo00 = false;
        this.OooOOoo.OooO00o.OooOo0o(this);
    }

    public int OooO() {
        return this.OooOOoo.OooO00o.OooO0o();
    }

    @Override // com.ninja.engine.C4309oo0o00oo.OooO0O0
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
        OooOOOO();
        stop();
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
        return this.OooOOoo.OooO00o.OooO0O0();
    }

    public Bitmap OooO0oo() {
        return this.OooOOoo.OooO00o.OooO0o0();
    }

    public int OooOO0() {
        return this.OooOOoo.OooO00o.OooO0Oo();
    }

    public EA<Bitmap> OooOO0O() {
        return this.OooOOoo.OooO00o.OooO0oo();
    }

    public boolean OooOOO() {
        return this.OooOo0O;
    }

    public int OooOOO0() {
        return this.OooOOoo.OooO00o.OooOO0o();
    }

    public void OooOOOo() {
        this.OooOo0O = true;
        this.OooOOoo.OooO00o.OooO00o();
    }

    public void OooOOo(EA<Bitmap> ea, Bitmap bitmap) {
        this.OooOOoo.OooO00o.OooOOo0(ea, bitmap);
    }

    public void OooOOoo(boolean z) {
        this.OooOo00 = z;
    }

    public void OooOo0() {
        C1760hh.OooO0O0(!this.OooOo00, "You cannot restart a currently running animation.");
        this.OooOOoo.OooO00o.OooOOo();
        start();
    }

    public void OooOo00(int i) {
        if (i <= 0 && i != -1 && i != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC");
        }
        if (i != 0) {
            this.OooOoO0 = i;
        } else {
            int iOooOO0 = this.OooOOoo.OooO00o.OooOO0();
            this.OooOoO0 = iOooOO0 != 0 ? iOooOO0 : -1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@InterfaceC1485da Canvas canvas) {
        if (this.OooOo0O) {
            return;
        }
        if (this.OooOoO) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), OooO0oO());
            this.OooOoO = false;
        }
        canvas.drawBitmap(this.OooOOoo.OooO00o.OooO0OO(), (Rect) null, OooO0oO(), OooOO0o());
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.OooOOoo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.OooOOoo.OooO00o.OooO();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.OooOOoo.OooO00o.OooOOO0();
    }

    @Override // android.graphics.drawable.Drawable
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
        OooOO0o().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        OooOO0o().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        C1760hh.OooO0O0(!this.OooOo0O, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.OooOo0o = z;
        if (!z) {
            OooOo0o();
        } else if (this.OooOo0) {
            OooOo0O();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.OooOo0 = true;
        OooOOo0();
        if (this.OooOo0o) {
            OooOo0O();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.OooOo0 = false;
        OooOo0o();
    }

    public C4304oo0o00O0(Context context, InterfaceC4298oo0o00 interfaceC4298oo0o00, EA<Bitmap> ea, int i, int i2, Bitmap bitmap) {
        this(new OooO00o(new C4309oo0o00oo(com.bumptech.glide.OooO00o.OooO0o0(context), interfaceC4298oo0o00, i, i2, ea, bitmap)));
    }

    public C4304oo0o00O0(OooO00o oooO00o) {
        this.OooOo0o = true;
        this.OooOoO0 = -1;
        this.OooOOoo = (OooO00o) C1760hh.OooO0o0(oooO00o);
    }

    @PH
    public C4304oo0o00O0(C4309oo0o00oo c4309oo0o00oo, Paint paint) {
        this(new OooO00o(c4309oo0o00oo));
        this.OooOoOO = paint;
    }
}
