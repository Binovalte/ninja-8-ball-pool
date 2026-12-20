package com.ninja.engine;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5561yl {
    public static final String OooO = "android.remoteinput.resultsData";
    public static final String OooO0oo = "android.remoteinput.results";
    public static final String OooOO0 = "android.remoteinput.dataTypeResultsData";
    public static final String OooOO0O = "android.remoteinput.resultsSource";
    public static final int OooOO0o = 0;
    public static final int OooOOO = 0;
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 1;
    public static final int OooOOOo = 2;
    public final String OooO00o;
    public final CharSequence OooO0O0;
    public final CharSequence[] OooO0OO;
    public final boolean OooO0Oo;
    public final Bundle OooO0o;
    public final int OooO0o0;
    public final Set<String> OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.yl$OooO00o */
    @InterfaceC1300am(20)
    public static class OooO00o {
        public static void OooO00o(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput OooO0O0(C5561yl c5561yl) {
            Set<String> setOooO0oO;
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(c5561yl.OooOOOO()).setLabel(c5561yl.OooOOO()).setChoices(c5561yl.OooO0oo()).setAllowFreeFormInput(c5561yl.OooO0o()).addExtras(c5561yl.OooOOO0());
            if (Build.VERSION.SDK_INT >= 26 && (setOooO0oO = c5561yl.OooO0oO()) != null) {
                Iterator<String> it = setOooO0oO.iterator();
                while (it.hasNext()) {
                    OooO0O0.OooO0Oo(builderAddExtras, it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                C5562OooO0Oo.OooO0O0(builderAddExtras, c5561yl.OooOO0O());
            }
            return builderAddExtras.build();
        }

        public static C5561yl OooO0OO(Object obj) {
            Set<String> setOooO0O0;
            RemoteInput remoteInput = (RemoteInput) obj;
            C5563OooO0o0 c5563OooO0o0OooO00o = new C5563OooO0o0(remoteInput.getResultKey()).OooO0oo(remoteInput.getLabel()).OooO0o(remoteInput.getChoices()).OooO0o0(remoteInput.getAllowFreeFormInput()).OooO00o(remoteInput.getExtras());
            if (Build.VERSION.SDK_INT >= 26 && (setOooO0O0 = OooO0O0.OooO0O0(remoteInput)) != null) {
                Iterator<String> it = setOooO0O0.iterator();
                while (it.hasNext()) {
                    c5563OooO0o0OooO00o.OooO0Oo(it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c5563OooO0o0OooO00o.OooO0oO(C5562OooO0Oo.OooO00o(remoteInput));
            }
            return c5563OooO0o0OooO00o.OooO0O0();
        }

        public static Bundle OooO0Oo(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.yl$OooO0O0 */
    @InterfaceC1300am(26)
    public static class OooO0O0 {
        public static void OooO00o(C5561yl c5561yl, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(C5561yl.OooO0OO(c5561yl), intent, map);
        }

        public static Set<String> OooO0O0(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        public static Map<String, Uri> OooO0OO(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        public static RemoteInput.Builder OooO0Oo(RemoteInput.Builder builder, String str, boolean z) {
            return builder.setAllowDataType(str, z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.yl$OooO0OO */
    @InterfaceC1300am(28)
    public static class OooO0OO {
        public static int OooO00o(Intent intent) {
            return RemoteInput.getResultsSource(intent);
        }

        public static void OooO0O0(Intent intent, int i) {
            RemoteInput.setResultsSource(intent, i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.yl$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(29)
    public static class C5562OooO0Oo {
        public static int OooO00o(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        public static RemoteInput.Builder OooO0O0(RemoteInput.Builder builder, int i) {
            return builder.setEditChoicesBeforeSending(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.yl$OooO0o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0o {
    }

    /* JADX INFO: renamed from: com.ninja.engine.yl$OooO0o0, reason: case insensitive filesystem */
    public static final class C5563OooO0o0 {
        public final String OooO00o;
        public CharSequence OooO0Oo;
        public CharSequence[] OooO0o0;
        public final Set<String> OooO0O0 = new HashSet();
        public final Bundle OooO0OO = new Bundle();
        public boolean OooO0o = true;
        public int OooO0oO = 0;

        public C5563OooO0o0(@InterfaceC1485da String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.OooO00o = str;
        }

        @InterfaceC1485da
        public C5563OooO0o0 OooO00o(@InterfaceC1485da Bundle bundle) {
            if (bundle != null) {
                this.OooO0OO.putAll(bundle);
            }
            return this;
        }

        @InterfaceC1485da
        public C5561yl OooO0O0() {
            return new C5561yl(this.OooO00o, this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0OO, this.OooO0O0);
        }

        @InterfaceC1485da
        public Bundle OooO0OO() {
            return this.OooO0OO;
        }

        @InterfaceC1485da
        public C5563OooO0o0 OooO0Oo(@InterfaceC1485da String str, boolean z) {
            if (z) {
                this.OooO0O0.add(str);
            } else {
                this.OooO0O0.remove(str);
            }
            return this;
        }

        @InterfaceC1485da
        public C5563OooO0o0 OooO0o(@InterfaceC0711Ka CharSequence[] charSequenceArr) {
            this.OooO0o0 = charSequenceArr;
            return this;
        }

        @InterfaceC1485da
        public C5563OooO0o0 OooO0o0(boolean z) {
            this.OooO0o = z;
            return this;
        }

        @InterfaceC1485da
        public C5563OooO0o0 OooO0oO(int i) {
            this.OooO0oO = i;
            return this;
        }

        @InterfaceC1485da
        public C5563OooO0o0 OooO0oo(@InterfaceC0711Ka CharSequence charSequence) {
            this.OooO0Oo = charSequence;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.yl$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC5564OooO0oO {
    }

    public C5561yl(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int i, Bundle bundle, Set<String> set) {
        this.OooO00o = str;
        this.OooO0O0 = charSequence;
        this.OooO0OO = charSequenceArr;
        this.OooO0Oo = z;
        this.OooO0o0 = i;
        this.OooO0o = bundle;
        this.OooO0oO = set;
        if (OooOO0O() == 2 && !OooO0o()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static Intent OooO(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        }
        ClipDescription description = clipData.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().contentEquals(OooO0oo)) {
            return clipData.getItemAt(0).getIntent();
        }
        return null;
    }

    public static void OooO00o(@InterfaceC1485da C5561yl c5561yl, @InterfaceC1485da Intent intent, @InterfaceC1485da Map<String, Uri> map) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO0O0.OooO00o(c5561yl, intent, map);
            return;
        }
        Intent intentOooO = OooO(intent);
        if (intentOooO == null) {
            intentOooO = new Intent();
        }
        for (Map.Entry<String, Uri> entry : map.entrySet()) {
            String key = entry.getKey();
            Uri value = entry.getValue();
            if (key != null) {
                Bundle bundleExtra = intentOooO.getBundleExtra(OooOO0o(key));
                if (bundleExtra == null) {
                    bundleExtra = new Bundle();
                }
                bundleExtra.putString(c5561yl.OooOOOO(), value.toString());
                intentOooO.putExtra(OooOO0o(key), bundleExtra);
            }
        }
        intent.setClipData(ClipData.newIntent(OooO0oo, intentOooO));
    }

    public static void OooO0O0(@InterfaceC1485da C5561yl[] c5561ylArr, @InterfaceC1485da Intent intent, @InterfaceC1485da Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO00o.OooO00o(OooO0Oo(c5561ylArr), intent, bundle);
            return;
        }
        Bundle bundleOooOOOo = OooOOOo(intent);
        int iOooOOo0 = OooOOo0(intent);
        if (bundleOooOOOo != null) {
            bundleOooOOOo.putAll(bundle);
            bundle = bundleOooOOOo;
        }
        for (C5561yl c5561yl : c5561ylArr) {
            Map<String, Uri> mapOooOO0 = OooOO0(intent, c5561yl.OooOOOO());
            OooO00o.OooO00o(OooO0Oo(new C5561yl[]{c5561yl}), intent, bundle);
            if (mapOooOO0 != null) {
                OooO00o(c5561yl, intent, mapOooOO0);
            }
        }
        OooOOoo(intent, iOooOOo0);
    }

    @InterfaceC1300am(20)
    public static RemoteInput OooO0OO(C5561yl c5561yl) {
        return OooO00o.OooO0O0(c5561yl);
    }

    @InterfaceC1300am(20)
    public static RemoteInput[] OooO0Oo(C5561yl[] c5561ylArr) {
        if (c5561ylArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[c5561ylArr.length];
        for (int i = 0; i < c5561ylArr.length; i++) {
            remoteInputArr[i] = OooO0OO(c5561ylArr[i]);
        }
        return remoteInputArr;
    }

    @InterfaceC1300am(20)
    public static C5561yl OooO0o0(RemoteInput remoteInput) {
        return OooO00o.OooO0OO(remoteInput);
    }

    @InterfaceC0711Ka
    public static Map<String, Uri> OooOO0(@InterfaceC1485da Intent intent, @InterfaceC1485da String str) {
        String string;
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO0O0.OooO0OO(intent, str);
        }
        Intent intentOooO = OooO(intent);
        if (intentOooO == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str2 : intentOooO.getExtras().keySet()) {
            if (str2.startsWith(OooOO0)) {
                String strSubstring = str2.substring(39);
                if (!strSubstring.isEmpty() && (string = intentOooO.getBundleExtra(str2).getString(str)) != null && !string.isEmpty()) {
                    map.put(strSubstring, Uri.parse(string));
                }
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static String OooOO0o(String str) {
        return OooOO0 + str;
    }

    @InterfaceC0711Ka
    public static Bundle OooOOOo(@InterfaceC1485da Intent intent) {
        return OooO00o.OooO0Oo(intent);
    }

    public static int OooOOo0(@InterfaceC1485da Intent intent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO0OO.OooO00o(intent);
        }
        Intent intentOooO = OooO(intent);
        if (intentOooO == null) {
            return 0;
        }
        return intentOooO.getExtras().getInt(OooOO0O, 0);
    }

    public static void OooOOoo(@InterfaceC1485da Intent intent, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            OooO0OO.OooO0O0(intent, i);
            return;
        }
        Intent intentOooO = OooO(intent);
        if (intentOooO == null) {
            intentOooO = new Intent();
        }
        intentOooO.putExtra(OooOO0O, i);
        intent.setClipData(ClipData.newIntent(OooO0oo, intentOooO));
    }

    public boolean OooO0o() {
        return this.OooO0Oo;
    }

    @InterfaceC0711Ka
    public Set<String> OooO0oO() {
        return this.OooO0oO;
    }

    @InterfaceC0711Ka
    public CharSequence[] OooO0oo() {
        return this.OooO0OO;
    }

    public int OooOO0O() {
        return this.OooO0o0;
    }

    @InterfaceC0711Ka
    public CharSequence OooOOO() {
        return this.OooO0O0;
    }

    @InterfaceC1485da
    public Bundle OooOOO0() {
        return this.OooO0o;
    }

    @InterfaceC1485da
    public String OooOOOO() {
        return this.OooO00o;
    }

    public boolean OooOOo() {
        return (OooO0o() || (OooO0oo() != null && OooO0oo().length != 0) || OooO0oO() == null || OooO0oO().isEmpty()) ? false : true;
    }
}
