package com.ninja.engine;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.oo00oOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4173oo00oOOO {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final String OooO00o = "font_results";

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final int OooO0O0 = -1;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final int OooO0OO = -2;

    /* JADX INFO: renamed from: com.ninja.engine.oo00oOOO$OooO00o */
    public static final class OooO00o implements BaseColumns {
        public static final int OooO = 2;
        public static final String OooO00o = "file_id";
        public static final String OooO0O0 = "font_ttc_index";
        public static final String OooO0OO = "font_variation_settings";
        public static final String OooO0Oo = "font_weight";
        public static final String OooO0o = "result_code";
        public static final String OooO0o0 = "font_italic";
        public static final int OooO0oO = 0;
        public static final int OooO0oo = 1;
        public static final int OooOO0 = 3;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oOOO$OooO0O0 */
    public static class OooO0O0 {
        public static final int OooO0OO = 0;
        public static final int OooO0Oo = 1;
        public static final int OooO0o0 = 2;
        public final int OooO00o;
        public final List<OooO0OO[]> OooO0O0;

        public OooO0O0(int i, @InterfaceC1485da List<OooO0OO[]> list) {
            this.OooO00o = i;
            this.OooO0O0 = list;
        }

        public static OooO0O0 OooO00o(int i, @InterfaceC0711Ka List<OooO0OO[]> list) {
            return new OooO0O0(i, list);
        }

        public static OooO0O0 OooO0O0(int i, @InterfaceC0711Ka OooO0OO[] oooO0OOArr) {
            return new OooO0O0(i, oooO0OOArr);
        }

        public OooO0OO[] OooO0OO() {
            return this.OooO0O0.get(0);
        }

        @InterfaceC1485da
        public List<OooO0OO[]> OooO0Oo() {
            return this.OooO0O0;
        }

        public boolean OooO0o() {
            return this.OooO0O0.size() > 1;
        }

        public int OooO0o0() {
            return this.OooO00o;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public OooO0O0(int i, @InterfaceC0711Ka OooO0OO[] oooO0OOArr) {
            this.OooO00o = i;
            this.OooO0O0 = Collections.singletonList(oooO0OOArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oOOO$OooO0OO */
    public static class OooO0OO {
        public final Uri OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;
        public final boolean OooO0Oo;
        public final int OooO0o0;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public OooO0OO(@InterfaceC1485da Uri uri, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 1, to = 1000) int i2, boolean z, int i3) {
            this.OooO00o = (Uri) C1827ih.OooOO0o(uri);
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = z;
            this.OooO0o0 = i3;
        }

        public static OooO0OO OooO00o(@InterfaceC1485da Uri uri, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 1, to = 1000) int i2, boolean z, int i3) {
            return new OooO0OO(uri, i, i2, z, i3);
        }

        public int OooO0O0() {
            return this.OooO0o0;
        }

        @InterfaceC4663ooOoOooO(from = 0)
        public int OooO0OO() {
            return this.OooO0O0;
        }

        @InterfaceC1485da
        public Uri OooO0Oo() {
            return this.OooO00o;
        }

        public boolean OooO0o() {
            return this.OooO0Oo;
        }

        @InterfaceC4663ooOoOooO(from = 1, to = 1000)
        public int OooO0o0() {
            return this.OooO0OO;
        }
    }

    @Deprecated
    public static void OooO(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, @InterfaceC1485da C4174OooO0Oo c4174OooO0Oo, @InterfaceC1485da Handler handler) {
        C2882o0o000oO c2882o0o000oO = new C2882o0o000oO(c4174OooO0Oo);
        C4161oo00o00O.OooO0Oo(context.getApplicationContext(), C5272uC.OooO00o(new Object[]{c4153oo00Ooo}), 0, C0958Pl.OooO0O0(handler), c2882o0o000oO);
    }

    @InterfaceC0711Ka
    public static Typeface OooO00o(@InterfaceC1485da Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da OooO0OO[] oooO0OOArr) {
        return C5338vC.OooO0Oo(context, cancellationSignal, oooO0OOArr, 0);
    }

    @InterfaceC1485da
    public static OooO0O0 OooO0O0(@InterfaceC1485da Context context, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo) throws PackageManager.NameNotFoundException {
        return C4154oo00Ooo0.OooO0o(context, C5272uC.OooO00o(new Object[]{c4153oo00Ooo}), cancellationSignal);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Typeface OooO0OO(Context context, C4153oo00Ooo c4153oo00Ooo, @InterfaceC0711Ka C0752Lm.OooO0o oooO0o, @InterfaceC0711Ka Handler handler, boolean z, int i, int i2) {
        C5338vC.OooO00o oooO00o = new C5338vC.OooO00o(oooO0o);
        return OooO0oO(context, C5272uC.OooO00o(new Object[]{c4153oo00Ooo}), i2, z, i, C0752Lm.OooO0o.OooO0o0(handler), oooO00o);
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    @Deprecated
    public static ProviderInfo OooO0Oo(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, @InterfaceC0711Ka Resources resources) throws PackageManager.NameNotFoundException {
        return C4154oo00Ooo0.OooO0oO(packageManager, c4153oo00Ooo, resources);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public static Typeface OooO0o(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, int i, boolean z, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC1485da Handler handler, @InterfaceC1485da C4174OooO0Oo c4174OooO0Oo) {
        return OooO0oO(context, C5272uC.OooO00o(new Object[]{c4153oo00Ooo}), i, z, i2, handler, c4174OooO0Oo);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Map<Uri, ByteBuffer> OooO0o0(Context context, OooO0OO[] oooO0OOArr, CancellationSignal cancellationSignal) {
        return CC.OooO0oo(context, oooO0OOArr, cancellationSignal);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public static Typeface OooO0oO(@InterfaceC1485da Context context, @InterfaceC1485da List<C4153oo00Ooo> list, int i, boolean z, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC1485da Handler handler, @InterfaceC1485da C4174OooO0Oo c4174OooO0Oo) {
        C2882o0o000oO c2882o0o000oO = new C2882o0o000oO(c4174OooO0Oo, C0958Pl.OooO0O0(handler));
        if (!z) {
            return C4161oo00o00O.OooO0Oo(context, list, i, null, c2882o0o000oO);
        }
        if (list.size() <= 1) {
            return C4161oo00o00O.OooO0o0(context, list.get(0), c2882o0o000oO, i, i2);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static void OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, int i, @InterfaceC0711Ka Executor executor, @InterfaceC1485da Executor executor2, @InterfaceC1485da C4174OooO0Oo c4174OooO0Oo) {
        C4161oo00o00O.OooO0Oo(context.getApplicationContext(), C5272uC.OooO00o(new Object[]{c4153oo00Ooo}), i, executor, new C2882o0o000oO(c4174OooO0Oo, executor2));
    }

    public static void OooOO0(@InterfaceC1485da Context context, @InterfaceC1485da List<C4153oo00Ooo> list, int i, @InterfaceC0711Ka Executor executor, @InterfaceC1485da Executor executor2, @InterfaceC1485da C4174OooO0Oo c4174OooO0Oo) {
        C4161oo00o00O.OooO0Oo(context.getApplicationContext(), list, i, executor, new C2882o0o000oO(c4174OooO0Oo, executor2));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static void OooOO0O() {
        C4161oo00o00O.OooO0o();
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public static void OooOO0o() {
        C4161oo00o00O.OooO0o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00oOOO$OooO0Oo, reason: case insensitive filesystem */
    public static class C4174OooO0Oo {
        public static final int OooO = 3;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static final int OooO00o = 0;
        public static final int OooO0O0 = 0;
        public static final int OooO0OO = -1;
        public static final int OooO0Oo = -2;
        public static final int OooO0o = -4;
        public static final int OooO0o0 = -3;
        public static final int OooO0oO = 1;
        public static final int OooO0oo = 2;

        /* JADX INFO: renamed from: com.ninja.engine.oo00oOOO$OooO0Oo$OooO00o */
        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OooO00o {
        }

        public void OooO00o(int i) {
        }

        public void OooO0O0(Typeface typeface) {
        }
    }
}
