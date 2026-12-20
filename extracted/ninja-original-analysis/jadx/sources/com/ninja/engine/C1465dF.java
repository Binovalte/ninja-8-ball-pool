package com.ninja.engine;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.dF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1465dF {
    public static final int OooO00o = 31;
    public static final int OooO0O0 = 17;
    public static final char[] OooO0OO = C4449ooO0OOo.OooO00o.toCharArray();
    public static final char[] OooO0Oo = new char[64];

    @InterfaceC0711Ka
    public static volatile Handler OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.dF$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            OooO00o = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @TargetApi(19)
    public static int OooO(@InterfaceC1485da Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    public static void OooO00o() {
        if (!OooOo0()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    public static void OooO0O0() {
        if (!OooOo0O()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    public static boolean OooO0OO(@InterfaceC0711Ka AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, @InterfaceC0711Ka AbstractC2771o0OOooO0<?> abstractC2771o0OOooO1) {
        if (abstractC2771o0OOooO0 == null) {
            return abstractC2771o0OOooO1 == null;
        }
        return abstractC2771o0OOooO0.Oooooo(abstractC2771o0OOooO1);
    }

    public static boolean OooO0Oo(@InterfaceC0711Ka Object obj, @InterfaceC0711Ka Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj instanceof E6 ? ((E6) obj).OooO00o(obj2) : obj.equals(obj2);
    }

    @InterfaceC1485da
    public static String OooO0o(@InterfaceC1485da byte[] bArr, @InterfaceC1485da char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = OooO0OO;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static boolean OooO0o0(@InterfaceC0711Ka Object obj, @InterfaceC0711Ka Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @InterfaceC1485da
    public static <T> Queue<T> OooO0oO(int i) {
        return new ArrayDeque(i);
    }

    public static int OooO0oo(int i, int i2, @InterfaceC0711Ka Bitmap.Config config) {
        return i * i2 * OooOO0(config);
    }

    public static int OooOO0(@InterfaceC0711Ka Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = OooO00o.OooO00o[config.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2 || i == 3) {
            return 2;
        }
        return i != 4 ? 4 : 8;
    }

    @Deprecated
    public static int OooOO0O(@InterfaceC1485da Bitmap bitmap) {
        return OooO(bitmap);
    }

    @InterfaceC1485da
    public static <T> List<T> OooOO0o(@InterfaceC1485da Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t : collection) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static int OooOOO(float f) {
        return OooOOOO(f, 17);
    }

    public static Handler OooOOO0() {
        if (OooO0o0 == null) {
            synchronized (C1465dF.class) {
                try {
                    if (OooO0o0 == null) {
                        OooO0o0 = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0o0;
    }

    public static int OooOOOO(float f, int i) {
        return OooOOo0(Float.floatToIntBits(f), i);
    }

    public static int OooOOOo(int i) {
        return OooOOo0(i, 17);
    }

    public static int OooOOo(@InterfaceC0711Ka Object obj, int i) {
        return OooOOo0(obj == null ? 0 : obj.hashCode(), i);
    }

    public static int OooOOo0(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static int OooOOoo(boolean z) {
        return OooOo00(z, 17);
    }

    public static boolean OooOo(int i, int i2) {
        return OooOo0o(i) && OooOo0o(i2);
    }

    public static boolean OooOo0() {
        return !OooOo0O();
    }

    public static int OooOo00(boolean z, int i) {
        return OooOOo0(z ? 1 : 0, i);
    }

    public static boolean OooOo0O() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean OooOo0o(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    public static void OooOoO(Runnable runnable) {
        OooOOO0().removeCallbacks(runnable);
    }

    public static void OooOoO0(Runnable runnable) {
        OooOOO0().post(runnable);
    }

    @InterfaceC1485da
    public static String OooOoOO(@InterfaceC1485da byte[] bArr) {
        String strOooO0o;
        char[] cArr = OooO0Oo;
        synchronized (cArr) {
            strOooO0o = OooO0o(bArr, cArr);
        }
        return strOooO0o;
    }
}
