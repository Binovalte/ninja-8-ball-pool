package com.ninja.engine;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class I implements InterfaceC2734o0OOOo0 {
    public static final String OooOO0O = "LruBitmapPool";
    public static final Bitmap.Config OooOO0o = Bitmap.Config.ARGB_8888;
    public int OooO;
    public final P OooO00o;
    public final Set<Bitmap.Config> OooO0O0;
    public final long OooO0OO;
    public final OooO00o OooO0Oo;
    public long OooO0o;
    public long OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public int OooOO0;

    public interface OooO00o {
        void OooO00o(Bitmap bitmap);

        void OooO0O0(Bitmap bitmap);
    }

    public static class OooO0OO implements OooO00o {
        public final Set<Bitmap> OooO00o = Collections.synchronizedSet(new HashSet());

        @Override // com.ninja.engine.I.OooO00o
        public void OooO00o(Bitmap bitmap) {
            if (!this.OooO00o.contains(bitmap)) {
                throw new IllegalStateException("Cannot remove bitmap not in tracker");
            }
            this.OooO00o.remove(bitmap);
        }

        @Override // com.ninja.engine.I.OooO00o
        public void OooO0O0(Bitmap bitmap) {
            if (!this.OooO00o.contains(bitmap)) {
                this.OooO00o.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }
    }

    public I(long j) {
        this(j, OooOOOo(), OooOOOO());
    }

    @InterfaceC1485da
    public static Bitmap OooO(int i, int i2, @InterfaceC0711Ka Bitmap.Config config) {
        if (config == null) {
            config = OooOO0o;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @TargetApi(26)
    public static void OooO0oo(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @TargetApi(26)
    public static Set<Bitmap.Config> OooOOOO() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public static P OooOOOo() {
        return new C0460At();
    }

    @TargetApi(19)
    public static void OooOOoo(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    public static void OooOo0(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        OooOOoo(bitmap);
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    @SuppressLint({"InlinedApi"})
    public void OooO00o(int i) {
        if (Log.isLoggable(OooOO0O, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("trimMemory, level=");
            sb.append(i);
        }
        if (i >= 40 || (Build.VERSION.SDK_INT >= 23 && i >= 20)) {
            OooO0O0();
        } else if (i >= 20 || i == 15) {
            OooOo0O(OooO0o0() / 2);
        }
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public void OooO0O0() {
        Log.isLoggable(OooOO0O, 3);
        OooOo0O(0L);
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public synchronized void OooO0OO(float f) {
        this.OooO0o0 = Math.round(this.OooO0OO * f);
        OooOO0o();
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public synchronized void OooO0Oo(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.OooO00o.OooO0O0(bitmap) <= this.OooO0o0 && this.OooO0O0.contains(bitmap.getConfig())) {
                int iOooO0O0 = this.OooO00o.OooO0O0(bitmap);
                this.OooO00o.OooO0Oo(bitmap);
                this.OooO0Oo.OooO0O0(bitmap);
                this.OooO++;
                this.OooO0o += (long) iOooO0O0;
                if (Log.isLoggable(OooOO0O, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Put bitmap in pool=");
                    sb.append(this.OooO00o.OooO0OO(bitmap));
                }
                OooOO0();
                OooOO0o();
                return;
            }
            if (Log.isLoggable(OooOO0O, 2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Reject bitmap from pool, bitmap: ");
                sb2.append(this.OooO00o.OooO0OO(bitmap));
                sb2.append(", is mutable: ");
                sb2.append(bitmap.isMutable());
                sb2.append(", is allowed config: ");
                sb2.append(this.OooO0O0.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    @InterfaceC1485da
    public Bitmap OooO0o(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapOooOOo0 = OooOOo0(i, i2, config);
        if (bitmapOooOOo0 == null) {
            return OooO(i, i2, config);
        }
        bitmapOooOOo0.eraseColor(0);
        return bitmapOooOOo0;
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    public long OooO0o0() {
        return this.OooO0o0;
    }

    @Override // com.ninja.engine.InterfaceC2734o0OOOo0
    @InterfaceC1485da
    public Bitmap OooO0oO(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapOooOOo0 = OooOOo0(i, i2, config);
        return bitmapOooOOo0 == null ? OooO(i, i2, config) : bitmapOooOOo0;
    }

    public final void OooOO0() {
        if (Log.isLoggable(OooOO0O, 2)) {
            OooOO0O();
        }
    }

    public final void OooOO0O() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hits=");
        sb.append(this.OooO0oO);
        sb.append(", misses=");
        sb.append(this.OooO0oo);
        sb.append(", puts=");
        sb.append(this.OooO);
        sb.append(", evictions=");
        sb.append(this.OooOO0);
        sb.append(", currentSize=");
        sb.append(this.OooO0o);
        sb.append(", maxSize=");
        sb.append(this.OooO0o0);
        sb.append("\nStrategy=");
        sb.append(this.OooO00o);
    }

    public final void OooOO0o() {
        OooOo0O(this.OooO0o0);
    }

    public long OooOOO() {
        return this.OooO0o;
    }

    public long OooOOO0() {
        return this.OooOO0;
    }

    public long OooOOo() {
        return this.OooO0oO;
    }

    @InterfaceC0711Ka
    public final synchronized Bitmap OooOOo0(int i, int i2, @InterfaceC0711Ka Bitmap.Config config) {
        Bitmap bitmapOooO0o;
        try {
            OooO0oo(config);
            bitmapOooO0o = this.OooO00o.OooO0o(i, i2, config != null ? config : OooOO0o);
            if (bitmapOooO0o == null) {
                if (Log.isLoggable(OooOO0O, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Missing bitmap=");
                    sb.append(this.OooO00o.OooO00o(i, i2, config));
                }
                this.OooO0oo++;
            } else {
                this.OooO0oO++;
                this.OooO0o -= (long) this.OooO00o.OooO0O0(bitmapOooO0o);
                this.OooO0Oo.OooO00o(bitmapOooO0o);
                OooOo0(bitmapOooO0o);
            }
            if (Log.isLoggable(OooOO0O, 2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Get bitmap=");
                sb2.append(this.OooO00o.OooO00o(i, i2, config));
            }
            OooOO0();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapOooO0o;
    }

    public long OooOo00() {
        return this.OooO0oo;
    }

    public final synchronized void OooOo0O(long j) {
        while (this.OooO0o > j) {
            try {
                Bitmap bitmapRemoveLast = this.OooO00o.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable(OooOO0O, 5)) {
                        OooOO0O();
                    }
                    this.OooO0o = 0L;
                    return;
                }
                this.OooO0Oo.OooO00o(bitmapRemoveLast);
                this.OooO0o -= (long) this.OooO00o.OooO0O0(bitmapRemoveLast);
                this.OooOO0++;
                if (Log.isLoggable(OooOO0O, 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Evicting bitmap=");
                    sb.append(this.OooO00o.OooO0OO(bitmapRemoveLast));
                }
                OooOO0();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public I(long j, P p, Set<Bitmap.Config> set) {
        this.OooO0OO = j;
        this.OooO0o0 = j;
        this.OooO00o = p;
        this.OooO0O0 = set;
        this.OooO0Oo = new OooO0O0();
    }

    public I(long j, Set<Bitmap.Config> set) {
        this(j, OooOOOo(), set);
    }

    public static final class OooO0O0 implements OooO00o {
        @Override // com.ninja.engine.I.OooO00o
        public void OooO00o(Bitmap bitmap) {
        }

        @Override // com.ninja.engine.I.OooO00o
        public void OooO0O0(Bitmap bitmap) {
        }
    }
}
