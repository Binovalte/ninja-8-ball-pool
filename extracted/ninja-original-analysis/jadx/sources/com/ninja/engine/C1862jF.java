package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.ninja.engine.jF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1862jF {
    public static final int OooO00o = 1000000000;
    public static final ThreadLocal<PathMeasure> OooO0O0 = new OooO00o();
    public static final ThreadLocal<Path> OooO0OO = new OooO0O0();
    public static final ThreadLocal<Path> OooO0Oo = new OooO0OO();
    public static final ThreadLocal<float[]> OooO0o0 = new C1863OooO0Oo();
    public static final float OooO0o = (float) (Math.sqrt(2.0d) / 2.0d);
    public static float OooO0oO = -1.0f;

    /* JADX INFO: renamed from: com.ninja.engine.jF$OooO00o */
    public class OooO00o extends ThreadLocal<PathMeasure> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jF$OooO0O0 */
    public class OooO0O0 extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jF$OooO0OO */
    public class OooO0OO extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.jF$OooO0Oo, reason: case insensitive filesystem */
    public class C1863OooO0Oo extends ThreadLocal<float[]> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    public static int OooO(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (527 * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    public static void OooO00o(Path path, float f, float f2, float f3) {
        O0000O00.OooO00o("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = OooO0O0.get();
        Path path2 = OooO0OO.get();
        Path path3 = OooO0Oo.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            O0000O00.OooO0O0("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            O0000O00.OooO0O0("applyTrimPathIfNeeded");
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float fMin = Math.min(f4, f5) + f6;
        float fMax = Math.max(f4, f5) + f6;
        if (fMin >= length && fMax >= length) {
            fMin = A6.OooO0oO(fMin, length);
            fMax = A6.OooO0oO(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = A6.OooO0oO(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = A6.OooO0oO(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
        } else {
            if (fMin >= fMax) {
                fMin -= length;
            }
            path2.reset();
            pathMeasure.getSegment(fMin, fMax, path2, true);
            if (fMax > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            } else {
                if (fMin < 0.0f) {
                    path3.reset();
                    pathMeasure.getSegment(fMin + length, length, path3, true);
                }
                path.set(path2);
            }
            path2.addPath(path3);
            path.set(path2);
        }
        O0000O00.OooO0O0("applyTrimPathIfNeeded");
    }

    public static void OooO0O0(Path path, @InterfaceC0711Ka KB kb) {
        if (kb == null || kb.OooOO0O()) {
            return;
        }
        OooO00o(path, ((C4044oo0000OO) kb.OooO()).OooOOOo() / 100.0f, ((C4044oo0000OO) kb.OooO0o0()).OooOOOo() / 100.0f, ((C4044oo0000OO) kb.OooO0oo()).OooOOOo() / 360.0f);
    }

    public static void OooO0OO(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static Path OooO0Oo(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        }
        return path;
    }

    public static float OooO0o(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static float OooO0o0() {
        if (OooO0oO == -1.0f) {
            OooO0oO = Resources.getSystem().getDisplayMetrics().density;
        }
        return OooO0oO;
    }

    public static float OooO0oO(Matrix matrix) {
        float[] fArr = OooO0o0.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = OooO0o;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static boolean OooO0oo(Matrix matrix) {
        float[] fArr = OooO0o0.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static boolean OooOO0(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    public static boolean OooOO0O(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static Bitmap OooOO0o(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) rectF.right, (int) rectF.bottom, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        O000o0oO o000o0oO = new O000o0oO();
        o000o0oO.setAntiAlias(true);
        o000o0oO.setColor(-16776961);
        canvas.drawPath(path, o000o0oO);
        return bitmapCreateBitmap;
    }

    public static void OooOOO(Canvas canvas, RectF rectF, Paint paint) {
        OooOOOO(canvas, rectF, paint, 31);
    }

    public static Bitmap OooOOO0(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static void OooOOOO(Canvas canvas, RectF rectF, Paint paint, int i) {
        O0000O00.OooO00o("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        O0000O00.OooO0O0("Utils#saveLayer");
    }
}
