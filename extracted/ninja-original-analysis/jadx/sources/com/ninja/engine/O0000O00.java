package com.ninja.engine;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class O0000O00 {
    public static InterfaceC5385w OooO = null;
    public static boolean OooO00o = false;
    public static final String OooO0O0 = "LOTTIE";
    public static final int OooO0OO = 20;
    public static boolean OooO0Oo = false;
    public static long[] OooO0o;
    public static String[] OooO0o0;
    public static int OooO0oO;
    public static int OooO0oo;
    public static InterfaceC5324v OooOO0;
    public static volatile C9 OooOO0O;
    public static volatile B9 OooOO0o;

    public class OooO00o implements InterfaceC5324v {
        public final /* synthetic */ Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.InterfaceC5324v
        @InterfaceC1485da
        public File OooO00o() {
            return new File(this.OooO00o.getCacheDir(), "lottie_network_cache");
        }
    }

    public static void OooO00o(String str) {
        if (OooO0Oo) {
            int i = OooO0oO;
            if (i == 20) {
                OooO0oo++;
                return;
            }
            OooO0o0[i] = str;
            OooO0o[i] = System.nanoTime();
            C5590zA.OooO0O0(str);
            OooO0oO++;
        }
    }

    public static float OooO0O0(String str) {
        int i = OooO0oo;
        if (i > 0) {
            OooO0oo = i - 1;
            return 0.0f;
        }
        if (!OooO0Oo) {
            return 0.0f;
        }
        int i2 = OooO0oO - 1;
        OooO0oO = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(OooO0o0[i2])) {
            C5590zA.OooO0Oo();
            return (System.nanoTime() - OooO0o[OooO0oO]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + OooO0o0[OooO0oO] + ".");
    }

    @InterfaceC1485da
    public static B9 OooO0OO(@InterfaceC1485da Context context) {
        B9 b9 = OooOO0o;
        if (b9 == null) {
            synchronized (B9.class) {
                try {
                    b9 = OooOO0o;
                    if (b9 == null) {
                        InterfaceC5324v oooO00o = OooOO0;
                        if (oooO00o == null) {
                            oooO00o = new OooO00o(context);
                        }
                        b9 = new B9(oooO00o);
                        OooOO0o = b9;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b9;
    }

    @InterfaceC1485da
    public static C9 OooO0Oo(@InterfaceC1485da Context context) {
        C9 c9 = OooOO0O;
        if (c9 == null) {
            synchronized (C9.class) {
                try {
                    c9 = OooOO0O;
                    if (c9 == null) {
                        B9 b9OooO0OO = OooO0OO(context);
                        InterfaceC5385w c3480oOO00o00 = OooO;
                        if (c3480oOO00o00 == null) {
                            c3480oOO00o00 = new C3480oOO00o00();
                        }
                        c9 = new C9(b9OooO0OO, c3480oOO00o00);
                        OooOO0O = c9;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c9;
    }

    public static void OooO0o(InterfaceC5385w interfaceC5385w) {
        OooO = interfaceC5385w;
    }

    public static void OooO0o0(InterfaceC5324v interfaceC5324v) {
        OooOO0 = interfaceC5324v;
    }

    public static void OooO0oO(boolean z) {
        if (OooO0Oo == z) {
            return;
        }
        OooO0Oo = z;
        if (z) {
            OooO0o0 = new String[20];
            OooO0o = new long[20];
        }
    }
}
