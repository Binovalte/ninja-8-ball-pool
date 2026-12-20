package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ninja.engine.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1649g {
    public static final Map<String, D<C1517e>> OooO00o = new HashMap();
    public static final byte[] OooO0O0 = {80, 75, 3, 4};

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO */
    public class OooO implements Callable<C<C1517e>> {
        public final /* synthetic */ AbstractC4798oooOOoo0 OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, String str) {
            this.OooO00o = abstractC4798oooOOoo0;
            this.OooO0O0 = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1649g.OooOOO(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO00o */
    public class OooO00o implements InterfaceC5201t<C1517e> {
        public final /* synthetic */ String OooO00o;

        public OooO00o(String str) {
            this.OooO00o = str;
        }

        @Override // com.ninja.engine.InterfaceC5201t
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void onResult(C1517e c1517e) {
            C1649g.OooO00o.remove(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO0O0 */
    public class OooO0O0 implements InterfaceC5201t<Throwable> {
        public final /* synthetic */ String OooO00o;

        public OooO0O0(String str) {
            this.OooO00o = str;
        }

        @Override // com.ninja.engine.InterfaceC5201t
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            C1649g.OooO00o.remove(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO0OO */
    public class OooO0OO implements Callable<C<C1517e>> {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ String OooO0OO;

        public OooO0OO(Context context, String str, String str2) {
            this.OooO00o = context;
            this.OooO0O0 = str;
            this.OooO0OO = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            C<C1517e> cOooO0OO = O0000O00.OooO0Oo(this.OooO00o).OooO0OO(this.OooO0O0, this.OooO0OO);
            if (this.OooO0OO != null && cOooO0OO.OooO0O0() != null) {
                C1591f.OooO0OO().OooO0Oo(this.OooO0OO, cOooO0OO.OooO0O0());
            }
            return cOooO0OO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO0Oo, reason: case insensitive filesystem */
    public class CallableC1650OooO0Oo implements Callable<C<C1517e>> {
        public final /* synthetic */ Context OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ String OooO0OO;

        public CallableC1650OooO0Oo(Context context, String str, String str2) {
            this.OooO00o = context;
            this.OooO0O0 = str;
            this.OooO0OO = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1649g.OooO0oo(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO0o */
    public class OooO0o implements Callable<C<C1517e>> {
        public final /* synthetic */ InputStream OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooO0o(InputStream inputStream, String str) {
            this.OooO00o = inputStream;
            this.OooO0O0 = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1649g.OooOO0O(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO0o0, reason: case insensitive filesystem */
    public class CallableC1651OooO0o0 implements Callable<C<C1517e>> {
        public final /* synthetic */ WeakReference OooO00o;
        public final /* synthetic */ Context OooO0O0;
        public final /* synthetic */ int OooO0OO;
        public final /* synthetic */ String OooO0Oo;

        public CallableC1651OooO0o0(WeakReference weakReference, Context context, int i, String str) {
            this.OooO00o = weakReference;
            this.OooO0O0 = context;
            this.OooO0OO = i;
            this.OooO0Oo = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            Context context = (Context) this.OooO00o.get();
            if (context == null) {
                context = this.OooO0O0;
            }
            return C1649g.OooOo0O(context, this.OooO0OO, this.OooO0Oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO0oO, reason: case insensitive filesystem */
    public class CallableC1652OooO0oO implements Callable<C<C1517e>> {
        public final /* synthetic */ JSONObject OooO00o;
        public final /* synthetic */ String OooO0O0;

        public CallableC1652OooO0oO(JSONObject jSONObject, String str) {
            this.OooO00o = jSONObject;
            this.OooO0O0 = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1649g.OooOOo(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooO0oo, reason: case insensitive filesystem */
    public class CallableC1653OooO0oo implements Callable<C<C1517e>> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ String OooO0O0;

        public CallableC1653OooO0oo(String str, String str2) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1649g.OooOOo0(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooOO0 */
    public class OooOO0 implements Callable<C<C1517e>> {
        public final /* synthetic */ ZipInputStream OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooOO0(ZipInputStream zipInputStream, String str) {
            this.OooO00o = zipInputStream;
            this.OooO0O0 = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return C1649g.OooOoo0(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.g$OooOO0O */
    public class OooOO0O implements Callable<C<C1517e>> {
        public final /* synthetic */ C1517e OooO00o;

        public OooOO0O(C1517e c1517e) {
            this.OooO00o = c1517e;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C<C1517e> call() {
            return new C<>(this.OooO00o);
        }
    }

    @Deprecated
    public static D<C1517e> OooO(JSONObject jSONObject, @InterfaceC0711Ka String str) {
        return OooO0O0(str, new CallableC1652OooO0oO(jSONObject, str));
    }

    public static D<C1517e> OooO0O0(@InterfaceC0711Ka String str, Callable<C<C1517e>> callable) {
        C1517e c1517eOooO0O0 = str == null ? null : C1591f.OooO0OO().OooO0O0(str);
        if (c1517eOooO0O0 != null) {
            return new D<>(new OooOO0O(c1517eOooO0O0));
        }
        if (str != null) {
            Map<String, D<C1517e>> map = OooO00o;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        D<C1517e> d = new D<>(callable);
        if (str != null) {
            d.OooO0o(new OooO00o(str));
            d.OooO0o0(new OooO0O0(str));
            OooO00o.put(str, d);
        }
        return d;
    }

    public static void OooO0OO(Context context) {
        OooO00o.clear();
        C1591f.OooO0OO().OooO00o();
        O0000O00.OooO0OO(context).OooO00o();
    }

    @InterfaceC0711Ka
    public static C2156n OooO0Oo(C1517e c1517e, String str) {
        for (C2156n c2156n : c1517e.OooO().values()) {
            if (c2156n.OooO0OO().equals(str)) {
                return c2156n;
            }
        }
        return null;
    }

    public static D<C1517e> OooO0o(Context context, String str, @InterfaceC0711Ka String str2) {
        return OooO0O0(str2, new CallableC1650OooO0Oo(context.getApplicationContext(), str, str2));
    }

    public static D<C1517e> OooO0o0(Context context, String str) {
        return OooO0o(context, str, "asset_" + str);
    }

    @InterfaceC1612fK
    public static C<C1517e> OooO0oO(Context context, String str) {
        return OooO0oo(context, str, "asset_" + str);
    }

    @InterfaceC1612fK
    public static C<C1517e> OooO0oo(Context context, String str, @InterfaceC0711Ka String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return OooOO0O(context.getAssets().open(str), str2);
            }
            return OooOoo0(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new C<>((Throwable) e);
        }
    }

    public static D<C1517e> OooOO0(InputStream inputStream, @InterfaceC0711Ka String str) {
        return OooO0O0(str, new OooO0o(inputStream, str));
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOO0O(InputStream inputStream, @InterfaceC0711Ka String str) {
        return OooOO0o(inputStream, str, true);
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOO0o(InputStream inputStream, @InterfaceC0711Ka String str, boolean z) {
        try {
            return OooOOO(AbstractC4798oooOOoo0.OooOoO0(C0544Eb.OooO0Oo(C0544Eb.OooOO0o(inputStream))), str);
        } finally {
            if (z) {
                C1862jF.OooO0OO(inputStream);
            }
        }
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOOO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, @InterfaceC0711Ka String str) {
        return OooOOOO(abstractC4798oooOOoo0, str, true);
    }

    public static D<C1517e> OooOOO0(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, @InterfaceC0711Ka String str) {
        return OooO0O0(str, new OooO(abstractC4798oooOOoo0, str));
    }

    public static C<C1517e> OooOOOO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, @InterfaceC0711Ka String str, boolean z) {
        try {
            C1517e c1517eOooO00o = C1721h.OooO00o(abstractC4798oooOOoo0);
            if (str != null) {
                C1591f.OooO0OO().OooO0Oo(str, c1517eOooO00o);
            }
            return new C<>(c1517eOooO00o);
        } catch (Exception e) {
            return new C<>((Throwable) e);
        } finally {
            if (z) {
                C1862jF.OooO0OO(abstractC4798oooOOoo0);
            }
        }
    }

    public static D<C1517e> OooOOOo(String str, @InterfaceC0711Ka String str2) {
        return OooO0O0(str2, new CallableC1653OooO0oo(str, str2));
    }

    @InterfaceC1612fK
    @Deprecated
    public static C<C1517e> OooOOo(JSONObject jSONObject, @InterfaceC0711Ka String str) {
        return OooOOo0(jSONObject.toString(), str);
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOOo0(String str, @InterfaceC0711Ka String str2) {
        return OooOOO(AbstractC4798oooOOoo0.OooOoO0(C0544Eb.OooO0Oo(C0544Eb.OooOO0o(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    public static D<C1517e> OooOOoo(Context context, @InterfaceC0598Gk int i) {
        return OooOo00(context, i, Oooo000(context, i));
    }

    public static D<C1517e> OooOo(Context context, String str, @InterfaceC0711Ka String str2) {
        return OooO0O0(str2, new OooO0OO(context, str, str2));
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOo0(Context context, @InterfaceC0598Gk int i) {
        return OooOo0O(context, i, Oooo000(context, i));
    }

    public static D<C1517e> OooOo00(Context context, @InterfaceC0598Gk int i, @InterfaceC0711Ka String str) {
        return OooO0O0(str, new CallableC1651OooO0o0(new WeakReference(context), context.getApplicationContext(), i, str));
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOo0O(Context context, @InterfaceC0598Gk int i, @InterfaceC0711Ka String str) {
        try {
            InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0OOooO0Oo = C0544Eb.OooO0Oo(C0544Eb.OooOO0o(context.getResources().openRawResource(i)));
            return OooOooo(interfaceC2799o0Oo0o0OOooO0Oo).booleanValue() ? OooOoo0(new ZipInputStream(interfaceC2799o0Oo0o0OOooO0Oo.o0000OOO()), str) : OooOO0O(interfaceC2799o0Oo0o0OOooO0Oo.o0000OOO(), str);
        } catch (Resources.NotFoundException e) {
            return new C<>((Throwable) e);
        }
    }

    public static D<C1517e> OooOo0o(Context context, String str) {
        return OooOo(context, str, "url_" + str);
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOoO(Context context, String str, @InterfaceC0711Ka String str2) {
        C<C1517e> cOooO0OO = O0000O00.OooO0Oo(context).OooO0OO(str, str2);
        if (str2 != null && cOooO0OO.OooO0O0() != null) {
            C1591f.OooO0OO().OooO0Oo(str2, cOooO0OO.OooO0O0());
        }
        return cOooO0OO;
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOoO0(Context context, String str) {
        return OooOoO(context, str, str);
    }

    public static D<C1517e> OooOoOO(ZipInputStream zipInputStream, @InterfaceC0711Ka String str) {
        return OooO0O0(str, new OooOO0(zipInputStream, str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019 A[Catch: IOException -> 0x001d, TryCatch #0 {IOException -> 0x001d, blocks: (B:3:0x0005, B:5:0x000d, B:7:0x0019, B:25:0x0084, B:10:0x0020, B:13:0x002d, B:15:0x0039, B:16:0x0052, B:18:0x005a, B:20:0x0062, B:22:0x006a, B:24:0x0072), top: B:49:0x0005 }] */
    @InterfaceC1612fK
    public static C<C1517e> OooOoo(ZipInputStream zipInputStream, @InterfaceC0711Ka String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            C1517e c1517eOooO0O0 = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX") || nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    c1517eOooO0O0 = OooOOOO(AbstractC4798oooOOoo0.OooOoO0(C0544Eb.OooO0Oo(C0544Eb.OooOO0o(zipInputStream))), null, false).OooO0O0();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (c1517eOooO0O0 == null) {
                return new C<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C2156n c2156nOooO0Oo = OooO0Oo(c1517eOooO0O0, (String) entry.getKey());
                if (c2156nOooO0Oo != null) {
                    c2156nOooO0Oo.OooO0oo(C1862jF.OooOOO0((Bitmap) entry.getValue(), c2156nOooO0Oo.OooO0o(), c2156nOooO0Oo.OooO0Oo()));
                }
            }
            for (Map.Entry<String, C2156n> entry2 : c1517eOooO0O0.OooO().entrySet()) {
                if (entry2.getValue().OooO00o() == null) {
                    return new C<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().OooO0OO()));
                }
            }
            if (str != null) {
                C1591f.OooO0OO().OooO0Oo(str, c1517eOooO0O0);
            }
            return new C<>(c1517eOooO0O0);
        } catch (IOException e) {
            return new C<>((Throwable) e);
        }
    }

    @InterfaceC1612fK
    public static C<C1517e> OooOoo0(ZipInputStream zipInputStream, @InterfaceC0711Ka String str) {
        try {
            return OooOoo(zipInputStream, str);
        } finally {
            C1862jF.OooO0OO(zipInputStream);
        }
    }

    public static boolean OooOooO(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static Boolean OooOooo(InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0O) {
        try {
            InterfaceC2799o0Oo0o0O interfaceC2799o0Oo0o0OO0000O00 = interfaceC2799o0Oo0o0O.o0000O00();
            for (byte b : OooO0O0) {
                if (interfaceC2799o0Oo0o0OO0000O00.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            interfaceC2799o0Oo0o0OO0000O00.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            C3487oOO00oo0.OooO0OO("Failed to check zip file header", e);
            return Boolean.FALSE;
        }
    }

    public static String Oooo000(Context context, @InterfaceC0598Gk int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(OooOooO(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static void Oooo00O(int i) {
        C1591f.OooO0OO().OooO0o0(i);
    }
}
