package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.ninja.engine.oo00o00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4161oo00o00O {
    public static final K<String, Typeface> OooO00o = new K<>(16);
    public static final ExecutorService OooO0O0 = C0958Pl.OooO00o("fonts-androidx", 10, 10000);
    public static final Object OooO0OO = new Object();

    @InterfaceC4385oo0ooo("LOCK")
    public static final C1714gt<String, ArrayList<InterfaceC3798oOo00oO0<C4163OooO0o0>>> OooO0Oo = new C1714gt<>();

    /* JADX INFO: renamed from: com.ninja.engine.oo00o00O$OooO00o */
    public class OooO00o implements Callable<C4163OooO0o0> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ Context OooO0O0;
        public final /* synthetic */ C4153oo00Ooo OooO0OO;
        public final /* synthetic */ int OooO0Oo;

        public OooO00o(String str, Context context, C4153oo00Ooo c4153oo00Ooo, int i) {
            this.OooO00o = str;
            this.OooO0O0 = context;
            this.OooO0OO = c4153oo00Ooo;
            this.OooO0Oo = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C4163OooO0o0 call() {
            return C4161oo00o00O.OooO0OO(this.OooO00o, this.OooO0O0, C5272uC.OooO00o(new Object[]{this.OooO0OO}), this.OooO0Oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00o00O$OooO0O0 */
    public class OooO0O0 implements InterfaceC3798oOo00oO0<C4163OooO0o0> {
        public final /* synthetic */ C2882o0o000oO OooOOoo;

        public OooO0O0(C2882o0o000oO c2882o0o000oO) {
            this.OooOOoo = c2882o0o000oO;
        }

        @Override // com.ninja.engine.InterfaceC3798oOo00oO0
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void accept(C4163OooO0o0 c4163OooO0o0) {
            if (c4163OooO0o0 == null) {
                c4163OooO0o0 = new C4163OooO0o0(-3);
            }
            this.OooOOoo.OooO0O0(c4163OooO0o0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00o00O$OooO0OO */
    public class OooO0OO implements Callable<C4163OooO0o0> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ Context OooO0O0;
        public final /* synthetic */ List OooO0OO;
        public final /* synthetic */ int OooO0Oo;

        public OooO0OO(String str, Context context, List list, int i) {
            this.OooO00o = str;
            this.OooO0O0 = context;
            this.OooO0OO = list;
            this.OooO0Oo = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C4163OooO0o0 call() {
            try {
                return C4161oo00o00O.OooO0OO(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
            } catch (Throwable unused) {
                return new C4163OooO0o0(-3);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00o00O$OooO0Oo, reason: case insensitive filesystem */
    public class C4162OooO0Oo implements InterfaceC3798oOo00oO0<C4163OooO0o0> {
        public final /* synthetic */ String OooOOoo;

        public C4162OooO0Oo(String str) {
            this.OooOOoo = str;
        }

        @Override // com.ninja.engine.InterfaceC3798oOo00oO0
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void accept(C4163OooO0o0 c4163OooO0o0) {
            synchronized (C4161oo00o00O.OooO0OO) {
                try {
                    C1714gt<String, ArrayList<InterfaceC3798oOo00oO0<C4163OooO0o0>>> c1714gt = C4161oo00o00O.OooO0Oo;
                    ArrayList<InterfaceC3798oOo00oO0<C4163OooO0o0>> arrayList = c1714gt.get(this.OooOOoo);
                    if (arrayList == null) {
                        return;
                    }
                    c1714gt.remove(this.OooOOoo);
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList.get(i).accept(c4163OooO0o0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00o00O$OooO0o0, reason: case insensitive filesystem */
    public static final class C4163OooO0o0 {
        public final Typeface OooO00o;
        public final int OooO0O0;

        public C4163OooO0o0(int i) {
            this.OooO00o = null;
            this.OooO0O0 = i;
        }

        @SuppressLint({"WrongConstant"})
        public boolean OooO00o() {
            return this.OooO0O0 == 0;
        }

        @SuppressLint({"WrongConstant"})
        public C4163OooO0o0(@InterfaceC1485da Typeface typeface) {
            this.OooO00o = typeface;
            this.OooO0O0 = 0;
        }
    }

    public static String OooO00o(@InterfaceC1485da List<C4153oo00Ooo> list, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(list.get(i2).OooO0Oo());
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    @SuppressLint({"WrongConstant"})
    public static int OooO0O0(@InterfaceC1485da C4173oo00oOOO.OooO0O0 oooO0O0) {
        int i = 1;
        if (oooO0O0.OooO0o0() != 0) {
            return oooO0O0.OooO0o0() != 1 ? -3 : -2;
        }
        C4173oo00oOOO.OooO0OO[] oooO0OOArrOooO0OO = oooO0O0.OooO0OO();
        if (oooO0OOArrOooO0OO != null && oooO0OOArrOooO0OO.length != 0) {
            i = 0;
            for (C4173oo00oOOO.OooO0OO oooO0OO : oooO0OOArrOooO0OO) {
                int iOooO0O0 = oooO0OO.OooO0O0();
                if (iOooO0O0 != 0) {
                    if (iOooO0O0 < 0) {
                        return -3;
                    }
                    return iOooO0O0;
                }
            }
        }
        return i;
    }

    @InterfaceC1485da
    public static C4163OooO0o0 OooO0OO(@InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da List<C4153oo00Ooo> list, int i) {
        C5396wA.OooO0OO("getFontSync");
        try {
            K<String, Typeface> k = OooO00o;
            Typeface typefaceOooO0o = k.OooO0o(str);
            if (typefaceOooO0o != null) {
                C4163OooO0o0 c4163OooO0o0 = new C4163OooO0o0(typefaceOooO0o);
                C5396wA.OooO0o();
                return c4163OooO0o0;
            }
            try {
                C4173oo00oOOO.OooO0O0 oooO0O0OooO0o = C4154oo00Ooo0.OooO0o(context, list, null);
                int iOooO0O0 = OooO0O0(oooO0O0OooO0o);
                if (iOooO0O0 != 0) {
                    C4163OooO0o0 c4163OooO0o1 = new C4163OooO0o0(iOooO0O0);
                    C5396wA.OooO0o();
                    return c4163OooO0o1;
                }
                Typeface typefaceOooO0Oo = (!oooO0O0OooO0o.OooO0o() || Build.VERSION.SDK_INT < 29) ? C5338vC.OooO0Oo(context, null, oooO0O0OooO0o.OooO0OO(), i) : C5338vC.OooO0o0(context, null, oooO0O0OooO0o.OooO0Oo(), i);
                if (typefaceOooO0Oo == null) {
                    C4163OooO0o0 c4163OooO0o2 = new C4163OooO0o0(-3);
                    C5396wA.OooO0o();
                    return c4163OooO0o2;
                }
                k.OooOO0(str, typefaceOooO0Oo);
                C4163OooO0o0 c4163OooO0o3 = new C4163OooO0o0(typefaceOooO0Oo);
                C5396wA.OooO0o();
                return c4163OooO0o3;
            } catch (PackageManager.NameNotFoundException unused) {
                C4163OooO0o0 c4163OooO0o4 = new C4163OooO0o0(-1);
                C5396wA.OooO0o();
                return c4163OooO0o4;
            }
        } catch (Throwable th) {
            C5396wA.OooO0o();
            throw th;
        }
    }

    public static Typeface OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da List<C4153oo00Ooo> list, int i, @InterfaceC0711Ka Executor executor, @InterfaceC1485da C2882o0o000oO c2882o0o000oO) {
        String strOooO00o = OooO00o(list, i);
        Typeface typefaceOooO0o = OooO00o.OooO0o(strOooO00o);
        if (typefaceOooO0o != null) {
            c2882o0o000oO.OooO0O0(new C4163OooO0o0(typefaceOooO0o));
            return typefaceOooO0o;
        }
        OooO0O0 oooO0O0 = new OooO0O0(c2882o0o000oO);
        synchronized (OooO0OO) {
            try {
                C1714gt<String, ArrayList<InterfaceC3798oOo00oO0<C4163OooO0o0>>> c1714gt = OooO0Oo;
                ArrayList<InterfaceC3798oOo00oO0<C4163OooO0o0>> arrayList = c1714gt.get(strOooO00o);
                if (arrayList != null) {
                    arrayList.add(oooO0O0);
                    return null;
                }
                ArrayList<InterfaceC3798oOo00oO0<C4163OooO0o0>> arrayList2 = new ArrayList<>();
                arrayList2.add(oooO0O0);
                c1714gt.put(strOooO00o, arrayList2);
                OooO0OO oooO0OO = new OooO0OO(strOooO00o, context, list, i);
                if (executor == null) {
                    executor = OooO0O0;
                }
                C0958Pl.OooO0OO(executor, oooO0OO, new C4162OooO0Oo(strOooO00o));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void OooO0o() {
        OooO00o.OooO0Oo();
    }

    public static Typeface OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, @InterfaceC1485da C2882o0o000oO c2882o0o000oO, int i, int i2) {
        String strOooO00o = OooO00o(C5272uC.OooO00o(new Object[]{c4153oo00Ooo}), i);
        Typeface typefaceOooO0o = OooO00o.OooO0o(strOooO00o);
        if (typefaceOooO0o != null) {
            c2882o0o000oO.OooO0O0(new C4163OooO0o0(typefaceOooO0o));
            return typefaceOooO0o;
        }
        if (i2 == -1) {
            C4163OooO0o0 c4163OooO0o0OooO0OO = OooO0OO(strOooO00o, context, C5272uC.OooO00o(new Object[]{c4153oo00Ooo}), i);
            c2882o0o000oO.OooO0O0(c4163OooO0o0OooO0OO);
            return c4163OooO0o0OooO0OO.OooO00o;
        }
        try {
            C4163OooO0o0 c4163OooO0o0 = (C4163OooO0o0) C0958Pl.OooO0Oo(OooO0O0, new OooO00o(strOooO00o, context, c4153oo00Ooo, i), i2);
            c2882o0o000oO.OooO0O0(c4163OooO0o0);
            return c4163OooO0o0.OooO00o;
        } catch (InterruptedException unused) {
            c2882o0o000oO.OooO0O0(new C4163OooO0o0(-3));
            return null;
        }
    }
}
