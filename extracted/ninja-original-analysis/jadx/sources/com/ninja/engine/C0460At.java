package com.ninja.engine;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.ninja.engine.At, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
public class C0460At implements P {
    public static final Bitmap.Config[] OooO;
    public static final int OooO0Oo = 8;
    public static final Bitmap.Config[] OooO0o;
    public static final Bitmap.Config[] OooO0o0;
    public static final Bitmap.Config[] OooO0oO;
    public static final Bitmap.Config[] OooO0oo;
    public final OooO0OO OooO00o = new OooO0OO();
    public final C4707ooo0oooO<OooO0O0, Bitmap> OooO0O0 = new C4707ooo0oooO<>();
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> OooO0OO = new HashMap();

    /* JADX INFO: renamed from: com.ninja.engine.At$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            OooO00o = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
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
                OooO00o[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.At$OooO0O0 */
    @PH
    public static final class OooO0O0 implements InterfaceC5365vg {
        public final OooO0OO OooO00o;
        public int OooO0O0;
        public Bitmap.Config OooO0OO;

        public OooO0O0(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO;
        }

        @Override // com.ninja.engine.InterfaceC5365vg
        public void OooO00o() {
            this.OooO00o.OooO0OO(this);
        }

        public void OooO0O0(int i, Bitmap.Config config) {
            this.OooO0O0 = i;
            this.OooO0OO = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof OooO0O0)) {
                return false;
            }
            OooO0O0 oooO0O0 = (OooO0O0) obj;
            return this.OooO0O0 == oooO0O0.OooO0O0 && C1465dF.OooO0o0(this.OooO0OO, oooO0O0.OooO0OO);
        }

        public int hashCode() {
            int i = this.OooO0O0 * 31;
            Bitmap.Config config = this.OooO0OO;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C0460At.OooO0oo(this.OooO0O0, this.OooO0OO);
        }

        @PH
        public OooO0O0(OooO0OO oooO0OO, int i, Bitmap.Config config) {
            this(oooO0OO);
            OooO0O0(i, config);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.At$OooO0OO */
    @PH
    public static class OooO0OO extends AbstractC4374oo0ooO<OooO0O0> {
        @Override // com.ninja.engine.AbstractC4374oo0ooO
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public OooO0O0 OooO00o() {
            return new OooO0O0(this);
        }

        public OooO0O0 OooO0o0(int i, Bitmap.Config config) {
            OooO0O0 OooO0O0 = OooO0O0();
            OooO0O0.OooO0O0(i, config);
            return OooO0O0;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        OooO0o0 = configArr;
        OooO0o = configArr;
        OooO0oO = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        OooO0oo = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        OooO = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static Bitmap.Config[] OooO(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return OooO0o;
        }
        int i = OooO00o.OooO00o[config.ordinal()];
        if (i == 1) {
            return OooO0o0;
        }
        if (i == 2) {
            return OooO0oO;
        }
        if (i != 3) {
            return i != 4 ? new Bitmap.Config[]{config} : OooO;
        }
        return OooO0oo;
    }

    public static String OooO0oo(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + C5333v7.OooO0Oo;
    }

    @Override // com.ninja.engine.P
    public String OooO00o(int i, int i2, Bitmap.Config config) {
        return OooO0oo(C1465dF.OooO0oo(i, i2, config), config);
    }

    @Override // com.ninja.engine.P
    public int OooO0O0(Bitmap bitmap) {
        return C1465dF.OooO(bitmap);
    }

    @Override // com.ninja.engine.P
    public String OooO0OO(Bitmap bitmap) {
        return OooO0oo(C1465dF.OooO(bitmap), bitmap.getConfig());
    }

    @Override // com.ninja.engine.P
    public void OooO0Oo(Bitmap bitmap) {
        OooO0O0 OooO0o1 = this.OooO00o.OooO0o0(C1465dF.OooO(bitmap), bitmap.getConfig());
        this.OooO0O0.OooO0Oo(OooO0o1, bitmap);
        NavigableMap<Integer, Integer> navigableMapOooOO0 = OooOO0(bitmap.getConfig());
        Integer num = navigableMapOooOO0.get(Integer.valueOf(OooO0o1.OooO0O0));
        navigableMapOooOO0.put(Integer.valueOf(OooO0o1.OooO0O0), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // com.ninja.engine.P
    @InterfaceC0711Ka
    public Bitmap OooO0o(int i, int i2, Bitmap.Config config) {
        OooO0O0 oooO0O0OooO0oO = OooO0oO(C1465dF.OooO0oo(i, i2, config), config);
        Bitmap bitmapOooO00o = this.OooO0O0.OooO00o(oooO0O0OooO0oO);
        if (bitmapOooO00o != null) {
            OooO0o0(Integer.valueOf(oooO0O0OooO0oO.OooO0O0), bitmapOooO00o);
            bitmapOooO00o.reconfigure(i, i2, config);
        }
        return bitmapOooO00o;
    }

    public final void OooO0o0(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapOooOO0 = OooOO0(bitmap.getConfig());
        Integer num2 = navigableMapOooOO0.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapOooOO0.remove(num);
                return;
            } else {
                navigableMapOooOO0.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + OooO0OO(bitmap) + ", this: " + this);
    }

    public final OooO0O0 OooO0oO(int i, Bitmap.Config config) {
        OooO0O0 OooO0o1 = this.OooO00o.OooO0o0(i, config);
        for (Bitmap.Config config2 : OooO(config)) {
            Integer numCeilingKey = OooOO0(config2).ceilingKey(Integer.valueOf(i));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i * 8) {
                if (numCeilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return OooO0o1;
                        }
                    } else if (config2.equals(config)) {
                        return OooO0o1;
                    }
                }
                this.OooO00o.OooO0OO(OooO0o1);
                return this.OooO00o.OooO0o0(numCeilingKey.intValue(), config2);
            }
        }
        return OooO0o1;
    }

    public final NavigableMap<Integer, Integer> OooOO0(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.OooO0OO.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.OooO0OO.put(config, treeMap);
        return treeMap;
    }

    @Override // com.ninja.engine.P
    @InterfaceC0711Ka
    public Bitmap removeLast() {
        Bitmap bitmapOooO0o = this.OooO0O0.OooO0o();
        if (bitmapOooO0o != null) {
            OooO0o0(Integer.valueOf(C1465dF.OooO(bitmapOooO0o)), bitmapOooO0o);
        }
        return bitmapOooO0o;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.OooO0O0);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.OooO0OO.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.OooO0OO.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
