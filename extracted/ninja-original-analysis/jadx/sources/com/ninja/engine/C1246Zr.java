package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.UserHandle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Zr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1246Zr {
    public static final String OooOoo = "extraPersonCount";
    public static final String OooOooO = "extraPerson_";
    public static final String OooOooo = "extraLocusId";
    public static final String Oooo000 = "extraLongLived";
    public static final String Oooo00O = "extraSliceUri";
    public static final int Oooo00o = 1;
    public IconCompat OooO;
    public Context OooO00o;
    public String OooO0O0;
    public String OooO0OO;
    public Intent[] OooO0Oo;
    public CharSequence OooO0o;
    public ComponentName OooO0o0;
    public CharSequence OooO0oO;
    public CharSequence OooO0oo;
    public boolean OooOO0;
    public C1167Xf[] OooOO0O;
    public Set<String> OooOO0o;
    public boolean OooOOO;

    @InterfaceC0711Ka
    public OOO00O OooOOO0;
    public int OooOOOO;
    public PersistableBundle OooOOOo;
    public long OooOOo;
    public Bundle OooOOo0;
    public UserHandle OooOOoo;
    public boolean OooOo;
    public boolean OooOo0;
    public boolean OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0 = true;
    public int OooOoOO;
    public int OooOoo0;

    /* JADX INFO: renamed from: com.ninja.engine.Zr$OooO00o */
    @InterfaceC1300am(33)
    public static class OooO00o {
        public static void OooO00o(@InterfaceC1485da ShortcutInfo.Builder builder, int i) {
            builder.setExcludedFromSurfaces(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Zr$OooO0O0 */
    public static class OooO0O0 {
        public final C1246Zr OooO00o;
        public boolean OooO0O0;
        public Set<String> OooO0OO;
        public Map<String, Map<String, List<String>>> OooO0Oo;
        public Uri OooO0o0;

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1300am(25)
        public OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da ShortcutInfo shortcutInfo) {
            C1246Zr c1246Zr = new C1246Zr();
            this.OooO00o = c1246Zr;
            c1246Zr.OooO00o = context;
            c1246Zr.OooO0O0 = shortcutInfo.getId();
            c1246Zr.OooO0OO = shortcutInfo.getPackage();
            Intent[] intents = shortcutInfo.getIntents();
            c1246Zr.OooO0Oo = (Intent[]) Arrays.copyOf(intents, intents.length);
            c1246Zr.OooO0o0 = shortcutInfo.getActivity();
            c1246Zr.OooO0o = shortcutInfo.getShortLabel();
            c1246Zr.OooO0oO = shortcutInfo.getLongLabel();
            c1246Zr.OooO0oo = shortcutInfo.getDisabledMessage();
            int i = Build.VERSION.SDK_INT;
            c1246Zr.OooOoOO = i >= 28 ? shortcutInfo.getDisabledReason() : shortcutInfo.isEnabled() ? 0 : 3;
            c1246Zr.OooOO0o = shortcutInfo.getCategories();
            c1246Zr.OooOO0O = C1246Zr.OooOo0(shortcutInfo.getExtras());
            c1246Zr.OooOOoo = shortcutInfo.getUserHandle();
            c1246Zr.OooOOo = shortcutInfo.getLastChangedTimestamp();
            if (i >= 30) {
                c1246Zr.OooOo00 = shortcutInfo.isCached();
            }
            c1246Zr.OooOo0 = shortcutInfo.isDynamic();
            c1246Zr.OooOo0O = shortcutInfo.isPinned();
            c1246Zr.OooOo0o = shortcutInfo.isDeclaredInManifest();
            c1246Zr.OooOo = shortcutInfo.isImmutable();
            c1246Zr.OooOoO0 = shortcutInfo.isEnabled();
            c1246Zr.OooOoO = shortcutInfo.hasKeyFieldsOnly();
            c1246Zr.OooOOO0 = C1246Zr.OooOOOo(shortcutInfo);
            c1246Zr.OooOOOO = shortcutInfo.getRank();
            c1246Zr.OooOOOo = shortcutInfo.getExtras();
        }

        @InterfaceC1485da
        public OooO0O0 OooO(@InterfaceC1485da PersistableBundle persistableBundle) {
            this.OooO00o.OooOOOo = persistableBundle;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"MissingGetterMatchingBuilder"})
        public OooO0O0 OooO00o(@InterfaceC1485da String str) {
            if (this.OooO0OO == null) {
                this.OooO0OO = new HashSet();
            }
            this.OooO0OO.add(str);
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"MissingGetterMatchingBuilder"})
        public OooO0O0 OooO0O0(@InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da List<String> list) {
            OooO00o(str);
            if (!list.isEmpty()) {
                if (this.OooO0Oo == null) {
                    this.OooO0Oo = new HashMap();
                }
                if (this.OooO0Oo.get(str) == null) {
                    this.OooO0Oo.put(str, new HashMap());
                }
                this.OooO0Oo.get(str).put(str2, list);
            }
            return this;
        }

        @InterfaceC1485da
        public C1246Zr OooO0OO() {
            if (TextUtils.isEmpty(this.OooO00o.OooO0o)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            C1246Zr c1246Zr = this.OooO00o;
            Intent[] intentArr = c1246Zr.OooO0Oo;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.OooO0O0) {
                if (c1246Zr.OooOOO0 == null) {
                    c1246Zr.OooOOO0 = new OOO00O(c1246Zr.OooO0O0);
                }
                this.OooO00o.OooOOO = true;
            }
            if (this.OooO0OO != null) {
                C1246Zr c1246Zr2 = this.OooO00o;
                if (c1246Zr2.OooOO0o == null) {
                    c1246Zr2.OooOO0o = new HashSet();
                }
                this.OooO00o.OooOO0o.addAll(this.OooO0OO);
            }
            if (this.OooO0Oo != null) {
                C1246Zr c1246Zr3 = this.OooO00o;
                if (c1246Zr3.OooOOOo == null) {
                    c1246Zr3.OooOOOo = new PersistableBundle();
                }
                for (String str : this.OooO0Oo.keySet()) {
                    Map<String, List<String>> map = this.OooO0Oo.get(str);
                    this.OooO00o.OooOOOo.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : map.keySet()) {
                        List<String> list = map.get(str2);
                        this.OooO00o.OooOOOo.putStringArray(str + "/" + str2, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.OooO0o0 != null) {
                C1246Zr c1246Zr4 = this.OooO00o;
                if (c1246Zr4.OooOOOo == null) {
                    c1246Zr4.OooOOOo = new PersistableBundle();
                }
                this.OooO00o.OooOOOo.putString(C1246Zr.Oooo00O, HE.OooO00o(this.OooO0o0));
            }
            return this.OooO00o;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0Oo(@InterfaceC1485da ComponentName componentName) {
            this.OooO00o.OooO0o0 = componentName;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0o(@InterfaceC1485da Set<String> set) {
            C2578o00ooooo c2578o00ooooo = new C2578o00ooooo();
            c2578o00ooooo.addAll(set);
            this.OooO00o.OooOO0o = c2578o00ooooo;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0o0() {
            this.OooO00o.OooOO0 = true;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0oO(@InterfaceC1485da CharSequence charSequence) {
            this.OooO00o.OooO0oo = charSequence;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0oo(int i) {
            this.OooO00o.OooOoo0 = i;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOO0(IconCompat iconCompat) {
            this.OooO00o.OooO = iconCompat;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOO0O(@InterfaceC1485da Intent intent) {
            return OooOO0o(new Intent[]{intent});
        }

        @InterfaceC1485da
        public OooO0O0 OooOO0o(@InterfaceC1485da Intent[] intentArr) {
            this.OooO00o.OooO0Oo = intentArr;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOOO(@InterfaceC0711Ka OOO00O ooo00o) {
            this.OooO00o.OooOOO0 = ooo00o;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOOO0() {
            this.OooO0O0 = true;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOOOO(@InterfaceC1485da CharSequence charSequence) {
            this.OooO00o.OooO0oO = charSequence;
            return this;
        }

        @InterfaceC1485da
        @Deprecated
        public OooO0O0 OooOOOo() {
            this.OooO00o.OooOOO = true;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOOo(@InterfaceC1485da C1167Xf c1167Xf) {
            return OooOOoo(new C1167Xf[]{c1167Xf});
        }

        @InterfaceC1485da
        public OooO0O0 OooOOo0(boolean z) {
            this.OooO00o.OooOOO = z;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOOoo(@InterfaceC1485da C1167Xf[] c1167XfArr) {
            this.OooO00o.OooOO0O = c1167XfArr;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOo0(@InterfaceC1485da CharSequence charSequence) {
            this.OooO00o.OooO0o = charSequence;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooOo00(int i) {
            this.OooO00o.OooOOOO = i;
            return this;
        }

        @InterfaceC1485da
        @SuppressLint({"MissingGetterMatchingBuilder"})
        public OooO0O0 OooOo0O(@InterfaceC1485da Uri uri) {
            this.OooO0o0 = uri;
            return this;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        @InterfaceC1485da
        public OooO0O0 OooOo0o(@InterfaceC1485da Bundle bundle) {
            this.OooO00o.OooOOo0 = (Bundle) C1827ih.OooOO0o(bundle);
            return this;
        }

        public OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da String str) {
            C1246Zr c1246Zr = new C1246Zr();
            this.OooO00o = c1246Zr;
            c1246Zr.OooO00o = context;
            c1246Zr.OooO0O0 = str;
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public OooO0O0(@InterfaceC1485da C1246Zr c1246Zr) {
            C1246Zr c1246Zr2 = new C1246Zr();
            this.OooO00o = c1246Zr2;
            c1246Zr2.OooO00o = c1246Zr.OooO00o;
            c1246Zr2.OooO0O0 = c1246Zr.OooO0O0;
            c1246Zr2.OooO0OO = c1246Zr.OooO0OO;
            Intent[] intentArr = c1246Zr.OooO0Oo;
            c1246Zr2.OooO0Oo = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
            c1246Zr2.OooO0o0 = c1246Zr.OooO0o0;
            c1246Zr2.OooO0o = c1246Zr.OooO0o;
            c1246Zr2.OooO0oO = c1246Zr.OooO0oO;
            c1246Zr2.OooO0oo = c1246Zr.OooO0oo;
            c1246Zr2.OooOoOO = c1246Zr.OooOoOO;
            c1246Zr2.OooO = c1246Zr.OooO;
            c1246Zr2.OooOO0 = c1246Zr.OooOO0;
            c1246Zr2.OooOOoo = c1246Zr.OooOOoo;
            c1246Zr2.OooOOo = c1246Zr.OooOOo;
            c1246Zr2.OooOo00 = c1246Zr.OooOo00;
            c1246Zr2.OooOo0 = c1246Zr.OooOo0;
            c1246Zr2.OooOo0O = c1246Zr.OooOo0O;
            c1246Zr2.OooOo0o = c1246Zr.OooOo0o;
            c1246Zr2.OooOo = c1246Zr.OooOo;
            c1246Zr2.OooOoO0 = c1246Zr.OooOoO0;
            c1246Zr2.OooOOO0 = c1246Zr.OooOOO0;
            c1246Zr2.OooOOO = c1246Zr.OooOOO;
            c1246Zr2.OooOoO = c1246Zr.OooOoO;
            c1246Zr2.OooOOOO = c1246Zr.OooOOOO;
            C1167Xf[] c1167XfArr = c1246Zr.OooOO0O;
            if (c1167XfArr != null) {
                c1246Zr2.OooOO0O = (C1167Xf[]) Arrays.copyOf(c1167XfArr, c1167XfArr.length);
            }
            if (c1246Zr.OooOO0o != null) {
                c1246Zr2.OooOO0o = new HashSet(c1246Zr.OooOO0o);
            }
            PersistableBundle persistableBundle = c1246Zr.OooOOOo;
            if (persistableBundle != null) {
                c1246Zr2.OooOOOo = persistableBundle;
            }
            c1246Zr2.OooOoo0 = c1246Zr.OooOoo0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Zr$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(25)
    public static List<C1246Zr> OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da List<ShortcutInfo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<ShortcutInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new OooO0O0(context, C0704Jr.OooO00o(it.next())).OooO0OO());
        }
        return arrayList;
    }

    @InterfaceC1300am(25)
    @InterfaceC0711Ka
    public static OOO00O OooOOOo(@InterfaceC1485da ShortcutInfo shortcutInfo) {
        if (Build.VERSION.SDK_INT < 29) {
            return OooOOo0(shortcutInfo.getExtras());
        }
        if (shortcutInfo.getLocusId() == null) {
            return null;
        }
        return OOO00O.OooO0Oo(shortcutInfo.getLocusId());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(25)
    @InterfaceC0711Ka
    public static OOO00O OooOOo0(@InterfaceC0711Ka PersistableBundle persistableBundle) {
        String string;
        if (persistableBundle == null || (string = persistableBundle.getString(OooOooo)) == null) {
            return null;
        }
        return new OOO00O(string);
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(25)
    public static boolean OooOOoo(@InterfaceC0711Ka PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(Oooo000)) {
            return false;
        }
        return persistableBundle.getBoolean(Oooo000);
    }

    @PH
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    @InterfaceC1300am(25)
    public static C1167Xf[] OooOo0(@InterfaceC1485da PersistableBundle persistableBundle) {
        if (persistableBundle == null || !persistableBundle.containsKey(OooOoo)) {
            return null;
        }
        int i = persistableBundle.getInt(OooOoo);
        C1167Xf[] c1167XfArr = new C1167Xf[i];
        int i2 = 0;
        while (i2 < i) {
            StringBuilder sb = new StringBuilder();
            sb.append(OooOooO);
            int i3 = i2 + 1;
            sb.append(i3);
            c1167XfArr[i2] = C1167Xf.OooO0OO(persistableBundle.getPersistableBundle(sb.toString()));
            i2 = i3;
        }
        return c1167XfArr;
    }

    @InterfaceC0711Ka
    public PersistableBundle OooO() {
        return this.OooOOOo;
    }

    public Intent OooO00o(Intent intent) {
        Intent[] intentArr = this.OooO0Oo;
        intent.putExtra("android.intent.extra.shortcut.INTENT", intentArr[intentArr.length - 1]).putExtra("android.intent.extra.shortcut.NAME", this.OooO0o.toString());
        if (this.OooO != null) {
            Drawable activityIcon = null;
            if (this.OooOO0) {
                PackageManager packageManager = this.OooO00o.getPackageManager();
                ComponentName componentName = this.OooO0o0;
                if (componentName != null) {
                    try {
                        activityIcon = packageManager.getActivityIcon(componentName);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                if (activityIcon == null) {
                    activityIcon = this.OooO00o.getApplicationInfo().loadIcon(packageManager);
                }
            }
            this.OooO.OooO0OO(intent, activityIcon, this.OooO00o);
        }
        return intent;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1300am(22)
    public final PersistableBundle OooO0O0() {
        if (this.OooOOOo == null) {
            this.OooOOOo = new PersistableBundle();
        }
        C1167Xf[] c1167XfArr = this.OooOO0O;
        if (c1167XfArr != null && c1167XfArr.length > 0) {
            this.OooOOOo.putInt(OooOoo, c1167XfArr.length);
            int i = 0;
            while (i < this.OooOO0O.length) {
                PersistableBundle persistableBundle = this.OooOOOo;
                StringBuilder sb = new StringBuilder();
                sb.append(OooOooO);
                int i2 = i + 1;
                sb.append(i2);
                persistableBundle.putPersistableBundle(sb.toString(), this.OooOO0O[i].OooOOO());
                i = i2;
            }
        }
        OOO00O ooo00o = this.OooOOO0;
        if (ooo00o != null) {
            this.OooOOOo.putString(OooOooo, ooo00o.OooO00o());
        }
        this.OooOOOo.putBoolean(Oooo000, this.OooOOO);
        return this.OooOOOo;
    }

    @InterfaceC0711Ka
    public ComponentName OooO0Oo() {
        return this.OooO0o0;
    }

    @InterfaceC0711Ka
    public CharSequence OooO0o() {
        return this.OooO0oo;
    }

    @InterfaceC0711Ka
    public Set<String> OooO0o0() {
        return this.OooOO0o;
    }

    public int OooO0oO() {
        return this.OooOoOO;
    }

    public int OooO0oo() {
        return this.OooOoo0;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public IconCompat OooOO0() {
        return this.OooO;
    }

    @InterfaceC1485da
    public String OooOO0O() {
        return this.OooO0O0;
    }

    @InterfaceC1485da
    public Intent OooOO0o() {
        Intent[] intentArr = this.OooO0Oo;
        return intentArr[intentArr.length - 1];
    }

    public long OooOOO() {
        return this.OooOOo;
    }

    @InterfaceC1485da
    public Intent[] OooOOO0() {
        Intent[] intentArr = this.OooO0Oo;
        return (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
    }

    @InterfaceC0711Ka
    public OOO00O OooOOOO() {
        return this.OooOOO0;
    }

    @InterfaceC0711Ka
    public CharSequence OooOOo() {
        return this.OooO0oO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public Bundle OooOo() {
        return this.OooOOo0;
    }

    @InterfaceC1485da
    public String OooOo00() {
        return this.OooO0OO;
    }

    public int OooOo0O() {
        return this.OooOOOO;
    }

    @InterfaceC1485da
    public CharSequence OooOo0o() {
        return this.OooO0o;
    }

    public boolean OooOoO() {
        return this.OooOoO;
    }

    @InterfaceC0711Ka
    public UserHandle OooOoO0() {
        return this.OooOOoo;
    }

    public boolean OooOoOO() {
        return this.OooOo00;
    }

    public boolean OooOoo() {
        return this.OooOo0;
    }

    public boolean OooOoo0() {
        return this.OooOo0o;
    }

    public boolean OooOooO() {
        return this.OooOoO0;
    }

    public boolean OooOooo(int i) {
        return (i & this.OooOoo0) != 0;
    }

    public boolean Oooo000() {
        return this.OooOo;
    }

    public boolean Oooo00O() {
        return this.OooOo0O;
    }

    @InterfaceC1300am(25)
    public ShortcutInfo Oooo00o() {
        C0964Pr.OooO00o();
        ShortcutInfo.Builder intents = C0936Or.OooO00o(this.OooO00o, this.OooO0O0).setShortLabel(this.OooO0o).setIntents(this.OooO0Oo);
        IconCompat iconCompat = this.OooO;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.Oooo00O(this.OooO00o));
        }
        if (!TextUtils.isEmpty(this.OooO0oO)) {
            intents.setLongLabel(this.OooO0oO);
        }
        if (!TextUtils.isEmpty(this.OooO0oo)) {
            intents.setDisabledMessage(this.OooO0oo);
        }
        ComponentName componentName = this.OooO0o0;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.OooOO0o;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.OooOOOO);
        PersistableBundle persistableBundle = this.OooOOOo;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C1167Xf[] c1167XfArr = this.OooOO0O;
            if (c1167XfArr != null && c1167XfArr.length > 0) {
                int length = c1167XfArr.length;
                Person[] personArr = new Person[length];
                for (int i = 0; i < length; i++) {
                    personArr[i] = this.OooOO0O[i].OooOO0O();
                }
                intents.setPersons(personArr);
            }
            OOO00O ooo00o = this.OooOOO0;
            if (ooo00o != null) {
                intents.setLocusId(ooo00o.OooO0OO());
            }
            intents.setLongLived(this.OooOOO);
        } else {
            intents.setExtras(OooO0O0());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            OooO00o.OooO00o(intents, this.OooOoo0);
        }
        return intents.build();
    }
}
