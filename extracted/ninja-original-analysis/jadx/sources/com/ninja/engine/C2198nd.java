package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.util.AttributeSet;
import android.view.View;
import androidx.palette.graphics.Palette;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ninja.engine.nd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2198nd extends C2477o00o0 {
    public static final int Oooo0o = 5;
    public static final int Oooo0oO = 20;
    public static final int Oooo0oo = 257;
    public Bitmap OooOo;
    public Paint OooOo0O;
    public Bitmap OooOo0o;
    public Paint OooOoO;
    public int OooOoO0;
    public RectF OooOoOO;
    public Palette OooOoo;
    public int OooOoo0;
    public int OooOooO;
    public AsyncTask OooOooo;
    public OooO0O0 Oooo0;
    public int Oooo000;
    public int Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public Drawable Oooo0OO;
    public Palette.PaletteAsyncListener Oooo0o0;

    /* JADX INFO: renamed from: com.ninja.engine.nd$OooO00o */
    public class OooO00o implements Palette.PaletteAsyncListener {
        public OooO00o() {
        }

        public void OooO00o(@InterfaceC0711Ka Palette palette) {
            if (palette != null) {
                C2198nd.this.OooOoo = palette;
                if (C2198nd.this.OooOoo.getDominantSwatch() != null) {
                    C2198nd c2198nd = C2198nd.this;
                    c2198nd.OooOooO = c2198nd.OooOoo.getDominantSwatch().getRgb();
                    C2198nd.this.Oooo0.sendEmptyMessage(257);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nd$OooO0O0 */
    public static class OooO0O0 extends Handler {
        public final WeakReference<C2198nd> OooO00o;

        public OooO0O0(C2198nd c2198nd) {
            this.OooO00o = new WeakReference<>(c2198nd);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (this.OooO00o.get() != null) {
                C2198nd c2198nd = this.OooO00o.get();
                if (c2198nd.Oooo00O < 5) {
                    c2198nd.Oooo00O = 5;
                }
                if (c2198nd.Oooo00o < 5) {
                    c2198nd.Oooo00o = 5;
                }
                if (c2198nd.Oooo000 < 20) {
                    c2198nd.Oooo000 = 20;
                }
                c2198nd.OooOoO.setShadowLayer(c2198nd.Oooo000, c2198nd.Oooo00O, c2198nd.Oooo00o, c2198nd.OooOooO);
                c2198nd.invalidate();
            }
        }

        public /* synthetic */ OooO0O0(C2198nd c2198nd, OooO00o oooO00o) {
            this(c2198nd);
        }
    }

    public C2198nd(Context context) {
        super(context);
        this.OooOo0O = new Paint();
        this.OooOoO0 = 400;
        this.OooOoO = new Paint();
        this.OooOoo0 = 40;
        this.OooOooO = -1;
        this.Oooo0O0 = 0;
        this.Oooo0o0 = new OooO00o();
    }

    public final Bitmap OooOOOO(Bitmap bitmap, int i) {
        if (getWidth() <= 0 || getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, getWidth() - (this.OooOoo0 * 2), getHeight() - (this.OooOoo0 * 2), false);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i2 = this.OooOoo0;
        float f = i;
        canvas.drawRoundRect(new RectF(i2, i2, getWidth() - this.OooOoo0, getHeight() - this.OooOoo0), f, f, this.OooOo0O);
        this.OooOo0O.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        int i3 = this.OooOoo0;
        canvas.drawBitmap(bitmapCreateScaledBitmap, i3, i3, this.OooOo0O);
        this.OooOo0O.setXfermode(null);
        return bitmapCreateBitmap;
    }

    public final void OooOOOo(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        drawable.draw(canvas);
        this.OooOo0o = bitmapCreateBitmap;
    }

    public final void OooOOo(Bitmap bitmap) {
        if (bitmap != null) {
            this.OooOooo = Palette.from(bitmap).generate(this.Oooo0o0);
        }
    }

    public final void OooOOo0() {
        this.OooOo0O.setAntiAlias(true);
        this.OooOo0O.setDither(true);
        setLayerType(1, null);
        this.OooOoO.setAntiAlias(true);
        this.OooOoO.setDither(true);
        this.OooOoO.setShadowLayer(this.Oooo000, 5.0f, 5.0f, -3355444);
        this.Oooo0 = new OooO0O0(this, null);
        Drawable drawable = this.Oooo0OO;
        if (drawable != null) {
            OooOOOo(drawable);
            if (this.OooOooO != -1) {
                this.Oooo0.sendEmptyMessage(257);
            } else {
                OooOOo(this.OooOo0o);
            }
        }
    }

    public final int OooOOoo(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (mode != 0) {
                size = mode == Integer.MIN_VALUE ? this.OooOoO0 : i;
            } else if (this.OooOo == null) {
                size = 0;
            }
        }
        return size < i ? i : size;
    }

    public void OooOo() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getLightVibrantSwatch() == null) {
            return;
        }
        this.OooOooO = this.OooOoo.getLightVibrantSwatch().getRgb();
        this.Oooo0.sendEmptyMessage(257);
    }

    public void OooOo0() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getDarkVibrantSwatch() == null) {
            return;
        }
        this.OooOooO = this.OooOoo.getDarkVibrantSwatch().getRgb();
        this.Oooo0.sendEmptyMessage(257);
    }

    public void OooOo00() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getDarkMutedSwatch() == null) {
            return;
        }
        this.OooOooO = this.OooOoo.getDarkMutedSwatch().getRgb();
        this.Oooo0.sendEmptyMessage(257);
    }

    public void OooOo0O() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getDominantSwatch() == null) {
            return;
        }
        this.OooOooO = this.OooOoo.getDominantSwatch().getRgb();
        this.Oooo0.sendEmptyMessage(257);
    }

    public void OooOo0o() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getLightMutedSwatch() == null) {
            return;
        }
        this.OooOooO = this.OooOoo.getLightMutedSwatch().getRgb();
        this.Oooo0.sendEmptyMessage(257);
    }

    public void OooOoO(int i, int i2) {
        this.Oooo00O = i;
        this.Oooo00o = i2;
        this.Oooo0.sendEmptyMessage(257);
    }

    public void OooOoO0() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getMutedSwatch() == null) {
            return;
        }
        this.OooOooO = this.OooOoo.getMutedSwatch().getRgb();
        this.Oooo0.sendEmptyMessage(257);
    }

    public void OooOoOO() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getMutedSwatch() == null) {
            return;
        }
        this.OooOooO = this.OooOoo.getMutedSwatch().getRgb();
        this.Oooo0.sendEmptyMessage(257);
    }

    public int[] getDarkMutedColor() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getDarkMutedSwatch() == null) {
            return null;
        }
        return new int[]{this.OooOoo.getDarkMutedSwatch().getTitleTextColor(), this.OooOoo.getDarkMutedSwatch().getBodyTextColor(), this.OooOoo.getDarkMutedSwatch().getRgb()};
    }

    public int[] getDarkVibrantColor() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getDarkVibrantSwatch() == null) {
            return null;
        }
        return new int[]{this.OooOoo.getDarkVibrantSwatch().getTitleTextColor(), this.OooOoo.getDarkVibrantSwatch().getBodyTextColor(), this.OooOoo.getDarkVibrantSwatch().getRgb()};
    }

    public int[] getDominantColor() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getDominantSwatch() == null) {
            return null;
        }
        return new int[]{this.OooOoo.getDominantSwatch().getTitleTextColor(), this.OooOoo.getDominantSwatch().getBodyTextColor(), this.OooOoo.getDominantSwatch().getRgb()};
    }

    public int[] getLightMutedColor() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getLightMutedSwatch() == null) {
            return null;
        }
        return new int[]{this.OooOoo.getLightMutedSwatch().getTitleTextColor(), this.OooOoo.getLightMutedSwatch().getBodyTextColor(), this.OooOoo.getLightMutedSwatch().getRgb()};
    }

    public int[] getLightVibrantColor() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getLightVibrantSwatch() == null) {
            return null;
        }
        return new int[]{this.OooOoo.getLightVibrantSwatch().getTitleTextColor(), this.OooOoo.getLightVibrantSwatch().getBodyTextColor(), this.OooOoo.getLightVibrantSwatch().getRgb()};
    }

    public int[] getMutedColor() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getMutedSwatch() == null) {
            return null;
        }
        return new int[]{this.OooOoo.getMutedSwatch().getTitleTextColor(), this.OooOoo.getMutedSwatch().getBodyTextColor(), this.OooOoo.getMutedSwatch().getRgb()};
    }

    public int getRoundedRadius() {
        return this.Oooo0O0;
    }

    public int getShadowColor() {
        return this.OooOooO;
    }

    public int getShadowRadius() {
        return this.Oooo000;
    }

    public int[] getVibrantColor() {
        Palette palette = this.OooOoo;
        if (palette == null || palette.getVibrantSwatch() == null) {
            return null;
        }
        return new int[]{this.OooOoo.getVibrantSwatch().getTitleTextColor(), this.OooOoo.getVibrantSwatch().getBodyTextColor(), this.OooOoo.getVibrantSwatch().getRgb()};
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Oooo0.removeCallbacksAndMessages(null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.OooOo != null) {
            RectF rectF = this.OooOoOO;
            int i = this.Oooo0O0;
            canvas.drawRoundRect(rectF, i, i, this.OooOoO);
            canvas.drawBitmap(this.OooOo, 0.0f, 0.0f, (Paint) null);
        }
        if (this.OooOooO != -1) {
            this.OooOooo.cancel(true);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(OooOOoo(this.OooOoO0 + getPaddingLeft() + getPaddingRight(), i), OooOOoo(this.OooOoO0 + getPaddingTop() + getPaddingBottom(), i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        Bitmap bitmap;
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.OooOoo0;
        this.OooOoOO = new RectF(i5, i5, getWidth() - this.OooOoo0, getHeight() - this.OooOoo0);
        if (this.OooOo != null || (bitmap = this.OooOo0o) == null) {
            return;
        }
        this.OooOo = OooOOOO(bitmap, this.Oooo0O0);
        OooOOo(this.OooOo0o);
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        try {
            this.OooOo0o = bitmap;
            this.OooOo = OooOOOO(bitmap, this.Oooo0O0);
            OooOOo(bitmap);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageDrawable(@InterfaceC0711Ka Drawable drawable) {
        try {
            OooOOOo(drawable);
            this.OooOo = OooOOOO(this.OooOo0o, this.Oooo0O0);
            OooOOo(this.OooOo0o);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageResource(int i) {
        try {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), i);
            this.OooOo0o = bitmapDecodeResource;
            this.OooOo = OooOOOO(bitmapDecodeResource, this.Oooo0O0);
            OooOOo(this.OooOo0o);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ninja.engine.C2477o00o0, android.widget.ImageView
    public void setImageURI(@InterfaceC0711Ka Uri uri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContext().getContentResolver(), uri);
            this.OooOo0o = bitmap;
            this.OooOo = OooOOOO(bitmap, this.Oooo0O0);
            OooOOo(this.OooOo0o);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setRoundedRadius(int i) {
        Bitmap bitmap = this.OooOo0o;
        if (bitmap == null) {
            return;
        }
        this.Oooo0O0 = i;
        this.OooOo = OooOOOO(bitmap, i);
        this.Oooo0.sendEmptyMessage(257);
    }

    public void setShadowColor(int i) {
        this.OooOooO = i;
        this.Oooo0.sendEmptyMessage(257);
    }

    public void setShadowRadius(int i) {
        this.Oooo000 = i;
        this.Oooo0.sendEmptyMessage(257);
    }

    public C2198nd(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C2198nd(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0O = new Paint();
        this.OooOoO0 = 400;
        this.OooOoO = new Paint();
        this.OooOoo0 = 40;
        this.OooOooO = -1;
        this.Oooo0O0 = 0;
        this.Oooo0o0 = new OooO00o();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1424ck.C1429OooOO0o.o00ooo0);
        this.Oooo0OO = typedArrayObtainStyledAttributes.getDrawable(C1424ck.C1429OooOO0o.o00oooo0);
        this.Oooo000 = typedArrayObtainStyledAttributes.getInt(C1424ck.C1429OooOO0o.o00oooOo, this.Oooo000);
        this.OooOooO = typedArrayObtainStyledAttributes.getColor(C1424ck.C1429OooOO0o.o00oooOO, -1);
        this.Oooo00O = typedArrayObtainStyledAttributes.getInt(C1424ck.C1429OooOO0o.o00ooo0O, 5);
        this.Oooo00o = typedArrayObtainStyledAttributes.getInt(C1424ck.C1429OooOO0o.o00ooo0o, 5);
        this.Oooo0O0 = typedArrayObtainStyledAttributes.getInt(C1424ck.C1429OooOO0o.o00oooO, 0);
        typedArrayObtainStyledAttributes.recycle();
        OooOOo0();
    }
}
