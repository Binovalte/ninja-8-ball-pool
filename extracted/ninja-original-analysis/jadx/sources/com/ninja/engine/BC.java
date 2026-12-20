package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class BC {
    public static final String OooO0O0 = "TypefaceCompatBaseImpl";
    public static final int OooO0OO = 0;

    @SuppressLint({"BanConcurrentHashMap"})
    public ConcurrentHashMap<Long, C4167oo00oO0O.C4168OooO0Oo> OooO00o = new ConcurrentHashMap<>();

    public class OooO00o implements InterfaceC0463OooO0Oo<C4173oo00oOOO.OooO0OO> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.BC.InterfaceC0463OooO0Oo
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public int OooO00o(C4173oo00oOOO.OooO0OO oooO0OO) {
            return oooO0OO.OooO0o0();
        }

        @Override // com.ninja.engine.BC.InterfaceC0463OooO0Oo
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public boolean OooO0O0(C4173oo00oOOO.OooO0OO oooO0OO) {
            return oooO0OO.OooO0o();
        }
    }

    public class OooO0O0 implements InterfaceC0463OooO0Oo<C4167oo00oO0O.C4169OooO0o0> {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.BC.InterfaceC0463OooO0Oo
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public int OooO00o(C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0) {
            return c4169OooO0o0.OooO0o0();
        }

        @Override // com.ninja.engine.BC.InterfaceC0463OooO0Oo
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public boolean OooO0O0(C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0) {
            return c4169OooO0o0.OooO0o();
        }
    }

    public class OooO0OO implements InterfaceC0463OooO0Oo<C4167oo00oO0O.C4169OooO0o0> {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.BC.InterfaceC0463OooO0Oo
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public int OooO00o(C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0) {
            return c4169OooO0o0.OooO0o0();
        }

        @Override // com.ninja.engine.BC.InterfaceC0463OooO0Oo
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public boolean OooO0O0(C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0) {
            return c4169OooO0o0.OooO0o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.BC$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0463OooO0Oo<T> {
        int OooO00o(T t);

        boolean OooO0O0(T t);
    }

    public static <T> T OooOO0O(T[] tArr, int i, InterfaceC0463OooO0Oo<T> interfaceC0463OooO0Oo) {
        return (T) OooOO0o(tArr, (i & 1) == 0 ? 400 : InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0, (i & 2) != 0, interfaceC0463OooO0Oo);
    }

    public static <T> T OooOO0o(T[] tArr, int i, boolean z, InterfaceC0463OooO0Oo<T> interfaceC0463OooO0Oo) {
        T t = null;
        int i2 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(interfaceC0463OooO0Oo.OooO00o(t2) - i) * 2) + (interfaceC0463OooO0Oo.OooO0O0(t2) == z ? 0 : 1);
            if (t == null || i2 > iAbs) {
                t = t2;
                i2 = iAbs;
            }
        }
        return t;
    }

    public static long OooOOOO(@InterfaceC0711Ka Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return 0L;
        }
    }

    public final C4167oo00oO0O.C4169OooO0o0 OooO(C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, int i) {
        return (C4167oo00oO0O.C4169OooO0o0) OooOO0O(c4168OooO0Oo.OooO00o(), i, new OooO0O0());
    }

    public final void OooO00o(Typeface typeface, C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo) {
        long jOooOOOO = OooOOOO(typeface);
        if (jOooOOOO != 0) {
            this.OooO00o.put(Long.valueOf(jOooOOOO), c4168OooO0Oo);
        }
    }

    @InterfaceC0711Ka
    public Typeface OooO0O0(Context context, C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, Resources resources, int i) {
        C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0OooO = OooO(c4168OooO0Oo, i);
        if (c4169OooO0o0OooO == null) {
            return null;
        }
        Typeface typefaceOooO = C5338vC.OooO(context, resources, c4169OooO0o0OooO.OooO0O0(), c4169OooO0o0OooO.OooO00o(), 0, i);
        OooO00o(typefaceOooO, c4168OooO0Oo);
        return typefaceOooO;
    }

    @InterfaceC0711Ka
    public Typeface OooO0OO(Context context, C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, Resources resources, int i, boolean z) {
        C4167oo00oO0O.C4169OooO0o0 c4169OooO0o0OooOO0 = OooOO0(c4168OooO0Oo, i, z);
        if (c4169OooO0o0OooOO0 == null) {
            return null;
        }
        Typeface typefaceOooO = C5338vC.OooO(context, resources, c4169OooO0o0OooOO0.OooO0O0(), c4169OooO0o0OooOO0.OooO00o(), 0, 0);
        OooO00o(typefaceOooO, c4168OooO0Oo);
        return typefaceOooO;
    }

    @InterfaceC0711Ka
    public Typeface OooO0Oo(Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (oooO0OOArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(OooOOO0(oooO0OOArr, i).OooO0Oo());
            try {
                Typeface typefaceOooO0o = OooO0o(context, inputStreamOpenInputStream);
                CC.OooO00o(inputStreamOpenInputStream);
                return typefaceOooO0o;
            } catch (IOException unused) {
                CC.OooO00o(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                CC.OooO00o(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface OooO0o(Context context, InputStream inputStream) {
        File fileOooO0o0 = CC.OooO0o0(context);
        if (fileOooO0o0 == null) {
            return null;
        }
        try {
            if (CC.OooO0Oo(fileOooO0o0, inputStream)) {
                return Typeface.createFromFile(fileOooO0o0.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileOooO0o0.delete();
        }
    }

    @InterfaceC1300am(29)
    @InterfaceC0711Ka
    public Typeface OooO0o0(@InterfaceC1485da Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da List<C4173oo00oOOO.OooO0OO[]> list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    @InterfaceC0711Ka
    public Typeface OooO0oO(Context context, Resources resources, int i, String str, int i2) {
        File fileOooO0o0 = CC.OooO0o0(context);
        if (fileOooO0o0 == null) {
            return null;
        }
        try {
            if (CC.OooO0OO(fileOooO0o0, resources, i)) {
                return Typeface.createFromFile(fileOooO0o0.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileOooO0o0.delete();
        }
    }

    @InterfaceC1485da
    public Typeface OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface, int i, boolean z) {
        Typeface typefaceOooO00o;
        try {
            typefaceOooO00o = C5466xI.OooO00o(this, context, typeface, i, z);
        } catch (RuntimeException unused) {
            typefaceOooO00o = null;
        }
        return typefaceOooO00o == null ? typeface : typefaceOooO00o;
    }

    public final C4167oo00oO0O.C4169OooO0o0 OooOO0(C4167oo00oO0O.C4168OooO0Oo c4168OooO0Oo, int i, boolean z) {
        return (C4167oo00oO0O.C4169OooO0o0) OooOO0o(c4168OooO0Oo.OooO00o(), i, z, new OooO0OO());
    }

    @InterfaceC0711Ka
    public C4167oo00oO0O.C4168OooO0Oo OooOOO(Typeface typeface) {
        long jOooOOOO = OooOOOO(typeface);
        if (jOooOOOO == 0) {
            return null;
        }
        return this.OooO00o.get(Long.valueOf(jOooOOOO));
    }

    public C4173oo00oOOO.OooO0OO OooOOO0(C4173oo00oOOO.OooO0OO[] oooO0OOArr, int i) {
        return (C4173oo00oOOO.OooO0OO) OooOO0O(oooO0OOArr, i, new OooO00o());
    }
}
