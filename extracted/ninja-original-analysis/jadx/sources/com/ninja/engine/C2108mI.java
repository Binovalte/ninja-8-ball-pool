package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.bumptech.glide.integration.webp.WebpFrame;
import com.bumptech.glide.integration.webp.WebpImage;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.mI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2108mI implements InterfaceC4298oo0o00 {
    public static final String OooOOoo = "WebpDecoder";
    public static final int OooOo00 = 5;
    public int OooO;
    public ByteBuffer OooO0o;
    public WebpImage OooO0oO;
    public final InterfaceC4298oo0o00.OooO00o OooO0oo;
    public final int[] OooOO0;
    public final C5278uI[] OooOO0O;
    public int OooOO0o;
    public int OooOOO;
    public int OooOOO0;
    public final Paint OooOOOO;
    public C5220tI OooOOOo;
    public final LruCache<Integer, Bitmap> OooOOo;
    public Bitmap.Config OooOOo0;

    /* JADX INFO: renamed from: com.ninja.engine.mI$OooO00o */
    public class OooO00o extends LruCache<Integer, Bitmap> {
        public OooO00o(int i) {
            super(i);
        }

        @Override // android.util.LruCache
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null) {
                C2108mI.this.OooO0oo.OooO0OO(bitmap);
            }
        }
    }

    public C2108mI(InterfaceC4298oo0o00.OooO00o oooO00o, WebpImage webpImage, ByteBuffer byteBuffer, int i) {
        this(oooO00o, webpImage, byteBuffer, i, C5220tI.OooO0OO);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooO(Bitmap.Config config) {
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            this.OooOOo0 = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config2);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO00o() {
        return this.OooO0oO.getHeight();
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO0O0() {
        return this.OooO0oO.getWidth();
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public Bitmap OooO0OO() {
        Bitmap bitmap;
        int iOooOOO = OooOOO();
        Bitmap bitmapOooO00o = this.OooO0oo.OooO00o(this.OooOOO, this.OooOOO0, Bitmap.Config.ARGB_8888);
        bitmapOooO00o.eraseColor(0);
        if (Build.VERSION.SDK_INT >= 24) {
            bitmapOooO00o.setDensity(DisplayMetrics.DENSITY_DEVICE_STABLE);
        }
        Canvas canvas = new Canvas(bitmapOooO00o);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!this.OooOOOo.OooO0o0() && (bitmap = this.OooOOo.get(Integer.valueOf(iOooOOO))) != null) {
            if (Log.isLoggable(OooOOoo, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("hit frame bitmap from memory cache, frameNumber=");
                sb.append(iOooOOO);
            }
            bitmap.setDensity(canvas.getDensity());
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return bitmapOooO00o;
        }
        int iOooOoOO = !OooOoO(iOooOOO) ? OooOoOO(iOooOOO - 1, canvas) : iOooOOO;
        if (Log.isLoggable(OooOOoo, 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("frameNumber=");
            sb2.append(iOooOOO);
            sb2.append(", nextIndex=");
            sb2.append(iOooOoOO);
        }
        while (iOooOoOO < iOooOOO) {
            C5278uI c5278uI = this.OooOO0O[iOooOoOO];
            if (!c5278uI.OooO0oO) {
                OooOo0o(canvas, c5278uI);
            }
            OooOoo0(iOooOoOO, canvas);
            if (Log.isLoggable(OooOOoo, 3)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("renderFrame, index=");
                sb3.append(iOooOoOO);
                sb3.append(", blend=");
                sb3.append(c5278uI.OooO0oO);
                sb3.append(", dispose=");
                sb3.append(c5278uI.OooO0oo);
            }
            if (c5278uI.OooO0oo) {
                OooOo0o(canvas, c5278uI);
            }
            iOooOoOO++;
        }
        C5278uI c5278uI2 = this.OooOO0O[iOooOOO];
        if (!c5278uI2.OooO0oO) {
            OooOo0o(canvas, c5278uI2);
        }
        OooOoo0(iOooOOO, canvas);
        if (Log.isLoggable(OooOOoo, 3)) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("renderFrame, index=");
            sb4.append(iOooOOO);
            sb4.append(", blend=");
            sb4.append(c5278uI2.OooO0oO);
            sb4.append(", dispose=");
            sb4.append(c5278uI2.OooO0oo);
        }
        OooOo0O(iOooOOO, bitmapOooO00o);
        return bitmapOooO00o;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooO0Oo() {
        this.OooO = (this.OooO + 1) % this.OooO0oO.getFrameCount();
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO0o() {
        int i;
        if (this.OooOO0.length == 0 || (i = this.OooO) < 0) {
            return 0;
        }
        return OooOO0(i);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooO0o0() {
        return this.OooO0oO.getFrameCount();
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooO0oO(C4313oo0o0O00 c4313oo0o0O00, ByteBuffer byteBuffer) {
        OooO0oo(c4313oo0o0O00, byteBuffer, 1);
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooO0oo(C4313oo0o0O00 c4313oo0o0O00, ByteBuffer byteBuffer, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
        int iHighestOneBit = Integer.highestOneBit(i);
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.OooO0o = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.OooOO0o = iHighestOneBit;
        this.OooOOO = this.OooO0oO.getWidth() / iHighestOneBit;
        this.OooOOO0 = this.OooO0oO.getHeight() / iHighestOneBit;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOO0(int i) {
        if (i >= 0) {
            int[] iArr = this.OooOO0;
            if (i < iArr.length) {
                return iArr[i];
            }
        }
        return -1;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooOO0O(C4313oo0o0O00 c4313oo0o0O00, byte[] bArr) {
        OooO0oO(c4313oo0o0O00, ByteBuffer.wrap(bArr));
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public ByteBuffer OooOO0o() {
        return this.OooO0o;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOO() {
        return this.OooO;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void OooOOO0() {
        this.OooO = -1;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOOO() {
        return this.OooO0oO.getLoopCount();
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOOo() {
        return 0;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOo() {
        return this.OooO0oO.getSizeInBytes();
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOo0(InputStream inputStream, int i) {
        return 0;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int OooOOoo() {
        if (this.OooO0oO.getLoopCount() == 0) {
            return 0;
        }
        return this.OooO0oO.getLoopCount();
    }

    public C5220tI OooOo() {
        return this.OooOOOo;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    @Deprecated
    public int OooOo00() {
        return this.OooO0oO.getLoopCount();
    }

    public final void OooOo0O(int i, Bitmap bitmap) {
        this.OooOOo.remove(Integer.valueOf(i));
        Bitmap bitmapOooO00o = this.OooO0oo.OooO00o(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        bitmapOooO00o.eraseColor(0);
        bitmapOooO00o.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(bitmapOooO00o);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.OooOOo.put(Integer.valueOf(i), bitmapOooO00o);
    }

    public final void OooOo0o(Canvas canvas, C5278uI c5278uI) {
        int i = c5278uI.OooO0O0;
        int i2 = this.OooOO0o;
        int i3 = c5278uI.OooO0OO;
        canvas.drawRect(i / i2, i3 / i2, (i + c5278uI.OooO0Oo) / i2, (i3 + c5278uI.OooO0o0) / i2, this.OooOOOO);
    }

    public final boolean OooOoO(int i) {
        if (i == 0) {
            return true;
        }
        C5278uI[] c5278uIArr = this.OooOO0O;
        C5278uI c5278uI = c5278uIArr[i];
        C5278uI c5278uI2 = c5278uIArr[i - 1];
        if (c5278uI.OooO0oO || !OooOoO0(c5278uI)) {
            return c5278uI2.OooO0oo && OooOoO0(c5278uI2);
        }
        return true;
    }

    public final boolean OooOoO0(C5278uI c5278uI) {
        return c5278uI.OooO0O0 == 0 && c5278uI.OooO0OO == 0 && c5278uI.OooO0Oo == this.OooO0oO.getWidth() && c5278uI.OooO0o0 == this.OooO0oO.getHeight();
    }

    public final int OooOoOO(int i, Canvas canvas) {
        while (i >= 0) {
            C5278uI c5278uI = this.OooOO0O[i];
            if (c5278uI.OooO0oo && OooOoO0(c5278uI)) {
                return i + 1;
            }
            Bitmap bitmap = this.OooOOo.get(Integer.valueOf(i));
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.setDensity(canvas.getDensity());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (c5278uI.OooO0oo) {
                    OooOo0o(canvas, c5278uI);
                }
                return i + 1;
            }
            if (OooOoO(i)) {
                return i;
            }
            i--;
        }
        return 0;
    }

    public final void OooOoo0(int i, Canvas canvas) {
        C5278uI c5278uI = this.OooOO0O[i];
        int i2 = c5278uI.OooO0Oo;
        int i3 = this.OooOO0o;
        int i4 = i2 / i3;
        int i5 = c5278uI.OooO0o0 / i3;
        int i6 = c5278uI.OooO0O0 / i3;
        int i7 = c5278uI.OooO0OO / i3;
        if (i4 == 0 || i5 == 0) {
            return;
        }
        WebpFrame frame = this.OooO0oO.getFrame(i);
        try {
            try {
                Bitmap bitmapOooO00o = this.OooO0oo.OooO00o(i4, i5, this.OooOOo0);
                bitmapOooO00o.eraseColor(0);
                bitmapOooO00o.setDensity(canvas.getDensity());
                frame.renderFrame(i4, i5, bitmapOooO00o);
                canvas.drawBitmap(bitmapOooO00o, i6, i7, (Paint) null);
                this.OooO0oo.OooO0OO(bitmapOooO00o);
            } catch (IllegalArgumentException | IllegalStateException unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("Rendering of frame failed. Frame number: ");
                sb.append(i);
            }
        } finally {
            frame.dispose();
        }
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public void clear() {
        this.OooO0oO.dispose();
        this.OooO0oO = null;
        this.OooOOo.evictAll();
        this.OooO0o = null;
    }

    @Override // com.ninja.engine.InterfaceC4298oo0o00
    public int read(byte[] bArr) {
        return 0;
    }

    public C2108mI(InterfaceC4298oo0o00.OooO00o oooO00o, WebpImage webpImage, ByteBuffer byteBuffer, int i, C5220tI c5220tI) {
        this.OooO = -1;
        this.OooOOo0 = Bitmap.Config.ARGB_8888;
        this.OooO0oo = oooO00o;
        this.OooO0oO = webpImage;
        this.OooOO0 = webpImage.getFrameDurations();
        this.OooOO0O = new C5278uI[webpImage.getFrameCount()];
        for (int i2 = 0; i2 < this.OooO0oO.getFrameCount(); i2++) {
            this.OooOO0O[i2] = this.OooO0oO.getFrameInfo(i2);
            if (Log.isLoggable(OooOOoo, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("mFrameInfos: ");
                sb.append(this.OooOO0O[i2].toString());
            }
        }
        this.OooOOOo = c5220tI;
        Paint paint = new Paint();
        this.OooOOOO = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.OooOOo = new OooO00o(this.OooOOOo.OooO00o() ? webpImage.getFrameCount() : Math.max(5, this.OooOOOo.OooO0Oo()));
        OooO0oo(new C4313oo0o0O00(), byteBuffer, i);
    }
}
