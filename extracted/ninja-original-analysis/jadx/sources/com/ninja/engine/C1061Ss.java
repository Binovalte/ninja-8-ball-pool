package com.ninja.engine;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.core.graphics.drawable.IconCompat;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.Ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1061Ss {
    public static final String OooO = "android.intent.extra.shortcut.ID";
    public static final int OooO00o = 1;
    public static final int OooO0O0 = 2;
    public static final int OooO0OO = 4;
    public static final int OooO0Oo = 8;

    @PH
    public static final String OooO0o = "com.android.launcher.permission.INSTALL_SHORTCUT";

    @PH
    public static final String OooO0o0 = "com.android.launcher.action.INSTALL_SHORTCUT";
    public static final int OooO0oO = 96;
    public static final int OooO0oo = 48;
    public static volatile AbstractC5251ts<?> OooOO0 = null;
    public static volatile List<AbstractC0562Er> OooOO0O = null;
    public static final String OooOO0o = "androidx.core.content.pm.SHORTCUT_LISTENER";
    public static final String OooOOO0 = "androidx.core.content.pm.shortcut_listener_impl";

    /* JADX INFO: renamed from: com.ninja.engine.Ss$OooO00o */
    public class OooO00o extends BroadcastReceiver {
        public final /* synthetic */ IntentSender OooO00o;

        public OooO00o(IntentSender intentSender) {
            this.OooO00o = intentSender;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                this.OooO00o.sendIntent(context, 0, null, null, null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ss$OooO0O0 */
    @InterfaceC1300am(25)
    public static class OooO0O0 {
        public static String OooO00o(@InterfaceC1485da List<ShortcutInfo> list) {
            int rank = -1;
            String id = null;
            for (ShortcutInfo shortcutInfo : list) {
                if (shortcutInfo.getRank() > rank) {
                    id = shortcutInfo.getId();
                    rank = shortcutInfo.getRank();
                }
            }
            return id;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ss$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    public static int OooO(@InterfaceC1485da Context context) {
        C1827ih.OooOO0o(context);
        return Build.VERSION.SDK_INT >= 25 ? C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).getIconMaxHeight() : OooO0oo(context, false);
    }

    public static boolean OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da List<C1246Zr> list) {
        List<C1246Zr> listOooOo0o = OooOo0o(list, 1);
        int i = Build.VERSION.SDK_INT;
        if (i <= 29) {
            OooO0OO(context, listOooOo0o);
        }
        if (i >= 25) {
            ArrayList arrayList = new ArrayList();
            Iterator<C1246Zr> it = listOooOo0o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Oooo00o());
            }
            if (!C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).addDynamicShortcuts(arrayList)) {
                return false;
            }
        }
        OooOOOO(context).OooO00o(listOooOo0o);
        Iterator<AbstractC0562Er> it2 = OooOOO(context).iterator();
        while (it2.hasNext()) {
            it2.next().OooO0O0(list);
        }
        return true;
    }

    @PH
    public static boolean OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da C1246Zr c1246Zr) {
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat = c1246Zr.OooO;
        if (iconCompat == null) {
            return false;
        }
        int i = iconCompat.OooO00o;
        if (i != 6 && i != 4) {
            return true;
        }
        InputStream inputStreamOooOoO0 = iconCompat.OooOoO0(context);
        if (inputStreamOooOoO0 == null || (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOooOoO0)) == null) {
            return false;
        }
        c1246Zr.OooO = i == 6 ? IconCompat.OooOO0(bitmapDecodeStream) : IconCompat.OooOOO0(bitmapDecodeStream);
        return true;
    }

    @PH
    public static void OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da List<C1246Zr> list) {
        for (C1246Zr c1246Zr : new ArrayList(list)) {
            if (!OooO0O0(context, c1246Zr)) {
                list.remove(c1246Zr);
            }
        }
    }

    @InterfaceC1485da
    public static Intent OooO0Oo(@InterfaceC1485da Context context, @InterfaceC1485da C1246Zr c1246Zr) {
        Intent intentCreateShortcutResultIntent = Build.VERSION.SDK_INT >= 26 ? C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).createShortcutResultIntent(c1246Zr.Oooo00o()) : null;
        if (intentCreateShortcutResultIntent == null) {
            intentCreateShortcutResultIntent = new Intent();
        }
        return c1246Zr.OooO00o(intentCreateShortcutResultIntent);
    }

    public static void OooO0o(@InterfaceC1485da Context context, @InterfaceC1485da List<C1246Zr> list) {
        List<C1246Zr> listOooOo0o = OooOo0o(list, 1);
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<C1246Zr> it = listOooOo0o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().OooO0O0);
            }
            C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).enableShortcuts(arrayList);
        }
        OooOOOO(context).OooO00o(listOooOo0o);
        Iterator<AbstractC0562Er> it2 = OooOOO(context).iterator();
        while (it2.hasNext()) {
            it2.next().OooO0O0(list);
        }
    }

    public static void OooO0o0(@InterfaceC1485da Context context, @InterfaceC1485da List<String> list, @InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 25) {
            C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).disableShortcuts(list, charSequence);
        }
        OooOOOO(context).OooO0Oo(list);
        Iterator<AbstractC0562Er> it = OooOOO(context).iterator();
        while (it.hasNext()) {
            it.next().OooO0OO(list);
        }
    }

    @InterfaceC1485da
    public static List<C1246Zr> OooO0oO(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT < 25) {
            try {
                return OooOOOO(context).OooO0O0();
            } catch (Exception unused) {
                return new ArrayList();
            }
        }
        List dynamicShortcuts = C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).getDynamicShortcuts();
        ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
        Iterator it = dynamicShortcuts.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1246Zr.OooO0O0(context, C0704Jr.OooO00o(it.next())).OooO0OO());
        }
        return arrayList;
    }

    public static int OooO0oo(@InterfaceC1485da Context context, boolean z) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService(androidx.appcompat.widget.OooO0O0.OooOOo);
        int iMax = Math.max(1, activityManager == null || activityManager.isLowRamDevice() ? 48 : 96);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) (iMax * ((z ? displayMetrics.xdpi : displayMetrics.ydpi) / 160.0f));
    }

    public static int OooOO0(@InterfaceC1485da Context context) {
        C1827ih.OooOO0o(context);
        return Build.VERSION.SDK_INT >= 25 ? C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).getIconMaxWidth() : OooO0oo(context, true);
    }

    public static int OooOO0O(@InterfaceC1485da Context context) {
        C1827ih.OooOO0o(context);
        if (Build.VERSION.SDK_INT >= 25) {
            return C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).getMaxShortcutCountPerActivity();
        }
        return 5;
    }

    @PH
    public static List<AbstractC0562Er> OooOO0o() {
        return OooOO0O;
    }

    public static List<AbstractC0562Er> OooOOO(Context context) {
        Bundle bundle;
        String string;
        if (OooOO0O == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent(OooOO0o);
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString(OooOOO0)) != null) {
                    try {
                        arrayList.add((AbstractC0562Er) Class.forName(string, false, C1061Ss.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context));
                    } catch (Exception unused) {
                    }
                }
            }
            if (OooOO0O == null) {
                OooOO0O = arrayList;
            }
        }
        return OooOO0O;
    }

    public static String OooOOO0(@InterfaceC1485da List<C1246Zr> list) {
        int iOooOo0O = -1;
        String strOooOO0O = null;
        for (C1246Zr c1246Zr : list) {
            if (c1246Zr.OooOo0O() > iOooOo0O) {
                strOooOO0O = c1246Zr.OooOO0O();
                iOooOo0O = c1246Zr.OooOo0O();
            }
        }
        return strOooOO0O;
    }

    public static AbstractC5251ts<?> OooOOOO(Context context) {
        if (OooOO0 == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    OooOO0 = (AbstractC5251ts) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, C1061Ss.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
                } catch (Exception unused) {
                }
            }
            if (OooOO0 == null) {
                OooOO0 = new AbstractC5251ts.OooO00o();
            }
        }
        return OooOO0;
    }

    @InterfaceC1485da
    public static List<C1246Zr> OooOOOo(@InterfaceC1485da Context context, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            return C1246Zr.OooO0OO(context, C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).getShortcuts(i));
        }
        if (i2 < 25) {
            if ((i & 2) != 0) {
                try {
                    return OooOOOO(context).OooO0O0();
                } catch (Exception unused) {
                }
            }
            return Collections.emptyList();
        }
        ShortcutManager shortcutManagerOooO00o = C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o()));
        ArrayList arrayList = new ArrayList();
        if ((i & 1) != 0) {
            arrayList.addAll(shortcutManagerOooO00o.getManifestShortcuts());
        }
        if ((i & 2) != 0) {
            arrayList.addAll(shortcutManagerOooO00o.getDynamicShortcuts());
        }
        if ((i & 4) != 0) {
            arrayList.addAll(shortcutManagerOooO00o.getPinnedShortcuts());
        }
        return C1246Zr.OooO0OO(context, arrayList);
    }

    public static boolean OooOOo(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).isRequestPinShortcutSupported();
        }
        if (C3284oO0O0oO.OooO00o(context, OooO0o) != 0) {
            return false;
        }
        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(new Intent(OooO0o0), 0).iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.permission;
            if (TextUtils.isEmpty(str) || OooO0o.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean OooOOo0(@InterfaceC1485da Context context) {
        C1827ih.OooOO0o(context);
        if (Build.VERSION.SDK_INT >= 25) {
            return C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).isRateLimitingActive();
        }
        return OooOOOo(context, 3).size() == OooOO0O(context);
    }

    public static boolean OooOOoo(@InterfaceC1485da Context context, @InterfaceC1485da C1246Zr c1246Zr) {
        C1827ih.OooOO0o(context);
        C1827ih.OooOO0o(c1246Zr);
        int i = Build.VERSION.SDK_INT;
        if (i <= 32 && c1246Zr.OooOooo(1)) {
            Iterator<AbstractC0562Er> it = OooOOO(context).iterator();
            while (it.hasNext()) {
                it.next().OooO0O0(Collections.singletonList(c1246Zr));
            }
            return true;
        }
        int iOooOO0O = OooOO0O(context);
        if (iOooOO0O == 0) {
            return false;
        }
        if (i <= 29) {
            OooO0O0(context, c1246Zr);
        }
        if (i >= 30) {
            C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).pushDynamicShortcut(c1246Zr.Oooo00o());
        } else if (i >= 25) {
            ShortcutManager shortcutManagerOooO00o = C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o()));
            if (shortcutManagerOooO00o.isRateLimitingActive()) {
                return false;
            }
            List dynamicShortcuts = shortcutManagerOooO00o.getDynamicShortcuts();
            if (dynamicShortcuts.size() >= iOooOO0O) {
                shortcutManagerOooO00o.removeDynamicShortcuts(Arrays.asList(OooO0O0.OooO00o(dynamicShortcuts)));
            }
            shortcutManagerOooO00o.addDynamicShortcuts(Arrays.asList(c1246Zr.Oooo00o()));
        }
        AbstractC5251ts<?> abstractC5251tsOooOOOO = OooOOOO(context);
        try {
            List<C1246Zr> listOooO0O0 = abstractC5251tsOooOOOO.OooO0O0();
            if (listOooO0O0.size() >= iOooOO0O) {
                abstractC5251tsOooOOOO.OooO0Oo(Arrays.asList(OooOOO0(listOooO0O0)));
            }
            abstractC5251tsOooOOOO.OooO00o(Arrays.asList(c1246Zr));
            return true;
        } catch (Exception unused) {
            return false;
        } finally {
            Iterator<AbstractC0562Er> it2 = OooOOO(context).iterator();
            while (it2.hasNext()) {
                it2.next().OooO0O0(Collections.singletonList(c1246Zr));
            }
            OooOo(context, c1246Zr.OooOO0O());
        }
    }

    public static void OooOo(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
        C1827ih.OooOO0o(context);
        C1827ih.OooOO0o(str);
        if (Build.VERSION.SDK_INT >= 25) {
            C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).reportShortcutUsed(str);
        }
        Iterator<AbstractC0562Er> it = OooOOO(context).iterator();
        while (it.hasNext()) {
            it.next().OooO0o0(Collections.singletonList(str));
        }
    }

    public static void OooOo0(@InterfaceC1485da Context context, @InterfaceC1485da List<String> list) {
        if (Build.VERSION.SDK_INT >= 25) {
            C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).removeDynamicShortcuts(list);
        }
        OooOOOO(context).OooO0Oo(list);
        Iterator<AbstractC0562Er> it = OooOOO(context).iterator();
        while (it.hasNext()) {
            it.next().OooO0OO(list);
        }
    }

    public static void OooOo00(@InterfaceC1485da Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).removeAllDynamicShortcuts();
        }
        OooOOOO(context).OooO0OO();
        Iterator<AbstractC0562Er> it = OooOOO(context).iterator();
        while (it.hasNext()) {
            it.next().OooO00o();
        }
    }

    public static void OooOo0O(@InterfaceC1485da Context context, @InterfaceC1485da List<String> list) {
        if (Build.VERSION.SDK_INT < 30) {
            OooOo0(context, list);
            return;
        }
        C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).removeLongLivedShortcuts(list);
        OooOOOO(context).OooO0Oo(list);
        Iterator<AbstractC0562Er> it = OooOOO(context).iterator();
        while (it.hasNext()) {
            it.next().OooO0OO(list);
        }
    }

    @InterfaceC1485da
    public static List<C1246Zr> OooOo0o(@InterfaceC1485da List<C1246Zr> list, int i) {
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT > 32) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        for (C1246Zr c1246Zr : list) {
            if (c1246Zr.OooOooo(i)) {
                arrayList.remove(c1246Zr);
            }
        }
        return arrayList;
    }

    public static boolean OooOoO(@InterfaceC1485da Context context, @InterfaceC1485da List<C1246Zr> list) {
        C1827ih.OooOO0o(context);
        C1827ih.OooOO0o(list);
        List<C1246Zr> listOooOo0o = OooOo0o(list, 1);
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList(listOooOo0o.size());
            Iterator<C1246Zr> it = listOooOo0o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Oooo00o());
            }
            if (!C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).setDynamicShortcuts(arrayList)) {
                return false;
            }
        }
        OooOOOO(context).OooO0OO();
        OooOOOO(context).OooO00o(listOooOo0o);
        for (AbstractC0562Er abstractC0562Er : OooOOO(context)) {
            abstractC0562Er.OooO00o();
            abstractC0562Er.OooO0O0(list);
        }
        return true;
    }

    public static boolean OooOoO0(@InterfaceC1485da Context context, @InterfaceC1485da C1246Zr c1246Zr, @InterfaceC0711Ka IntentSender intentSender) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 32 && c1246Zr.OooOooo(1)) {
            return false;
        }
        if (i >= 26) {
            return C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).requestPinShortcut(c1246Zr.Oooo00o(), intentSender);
        }
        if (!OooOOo(context)) {
            return false;
        }
        Intent intentOooO00o = c1246Zr.OooO00o(new Intent(OooO0o0));
        if (intentSender == null) {
            context.sendBroadcast(intentOooO00o);
            return true;
        }
        context.sendOrderedBroadcast(intentOooO00o, null, new OooO00o(intentSender), null, -1, null, null);
        return true;
    }

    @PH
    public static void OooOoOO(List<AbstractC0562Er> list) {
        OooOO0O = list;
    }

    public static boolean OooOoo(@InterfaceC1485da Context context, @InterfaceC1485da List<C1246Zr> list) {
        List<C1246Zr> listOooOo0o = OooOo0o(list, 1);
        int i = Build.VERSION.SDK_INT;
        if (i <= 29) {
            OooO0OO(context, listOooOo0o);
        }
        if (i >= 25) {
            ArrayList arrayList = new ArrayList();
            Iterator<C1246Zr> it = listOooOo0o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().Oooo00o());
            }
            if (!C0730Ks.OooO00o(context.getSystemService(C5311us.OooO00o())).updateShortcuts(arrayList)) {
                return false;
            }
        }
        OooOOOO(context).OooO00o(listOooOo0o);
        Iterator<AbstractC0562Er> it2 = OooOOO(context).iterator();
        while (it2.hasNext()) {
            it2.next().OooO0Oo(list);
        }
        return true;
    }

    @PH
    public static void OooOoo0(AbstractC5251ts<Void> abstractC5251ts) {
        OooOO0 = abstractC5251ts;
    }
}
