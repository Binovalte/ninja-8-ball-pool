package com.ninja.engine;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.oo00Ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4154oo00Ooo0 {
    public static final K<C4155OooO0Oo, ProviderInfo> OooO00o = new K<>(2);
    public static final Comparator<byte[]> OooO0O0 = new Comparator() { // from class: com.ninja.engine.oo00OoO
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C4154oo00Ooo0.OooO0oo((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: renamed from: com.ninja.engine.oo00Ooo0$OooO00o */
    public interface OooO00o {
        Cursor OooO00o(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00Ooo0$OooO0O0 */
    public static class OooO0O0 implements OooO00o {
        public final ContentProviderClient OooO00o;

        public OooO0O0(Context context, Uri uri) {
            this.OooO00o = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // com.ninja.engine.C4154oo00Ooo0.OooO00o
        public Cursor OooO00o(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.OooO00o;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // com.ninja.engine.C4154oo00Ooo0.OooO00o
        public void close() {
            ContentProviderClient contentProviderClient = this.OooO00o;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00Ooo0$OooO0OO */
    @InterfaceC1300am(24)
    public static class OooO0OO implements OooO00o {
        public final ContentProviderClient OooO00o;

        public OooO0OO(Context context, Uri uri) {
            this.OooO00o = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // com.ninja.engine.C4154oo00Ooo0.OooO00o
        public Cursor OooO00o(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.OooO00o;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // com.ninja.engine.C4154oo00Ooo0.OooO00o
        public void close() {
            ContentProviderClient contentProviderClient = this.OooO00o;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00Ooo0$OooO0Oo, reason: case insensitive filesystem */
    public static class C4155OooO0Oo {
        public String OooO00o;
        public String OooO0O0;
        public List<List<byte[]>> OooO0OO;

        public C4155OooO0Oo(String str, String str2, List<List<byte[]>> list) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
            this.OooO0OO = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4155OooO0Oo)) {
                return false;
            }
            C4155OooO0Oo c4155OooO0Oo = (C4155OooO0Oo) obj;
            return Objects.equals(this.OooO00o, c4155OooO0Oo.OooO00o) && Objects.equals(this.OooO0O0, c4155OooO0Oo.OooO0O0) && Objects.equals(this.OooO0OO, c4155OooO0Oo.OooO0OO);
        }

        public int hashCode() {
            return Objects.hash(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    @PH
    @InterfaceC1485da
    public static C4173oo00oOOO.OooO0OO[] OooO(Context context, C4153oo00Ooo c4153oo00Ooo, String str, CancellationSignal cancellationSignal) {
        boolean z;
        C5396wA.OooO0OO("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            OooO00o OooO00o2 = C4152oo00OoOo.OooO00o(context, uriBuild);
            Cursor cursorOooO00o = null;
            try {
                String[] strArr = {"_id", C4173oo00oOOO.OooO00o.OooO00o, C4173oo00oOOO.OooO00o.OooO0O0, C4173oo00oOOO.OooO00o.OooO0OO, C4173oo00oOOO.OooO00o.OooO0Oo, C4173oo00oOOO.OooO00o.OooO0o0, C4173oo00oOOO.OooO00o.OooO0o};
                C5396wA.OooO0OO("ContentQueryWrapper.query");
                try {
                    cursorOooO00o = OooO00o2.OooO00o(uriBuild, strArr, "query = ?", new String[]{c4153oo00Ooo.OooO0oo()}, null, cancellationSignal);
                    C5396wA.OooO0o();
                    if (cursorOooO00o != null && cursorOooO00o.getCount() > 0) {
                        int columnIndex = cursorOooO00o.getColumnIndex(C4173oo00oOOO.OooO00o.OooO0o);
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursorOooO00o.getColumnIndex("_id");
                        int columnIndex3 = cursorOooO00o.getColumnIndex(C4173oo00oOOO.OooO00o.OooO00o);
                        int columnIndex4 = cursorOooO00o.getColumnIndex(C4173oo00oOOO.OooO00o.OooO0O0);
                        int columnIndex5 = cursorOooO00o.getColumnIndex(C4173oo00oOOO.OooO00o.OooO0Oo);
                        int columnIndex6 = cursorOooO00o.getColumnIndex(C4173oo00oOOO.OooO00o.OooO0o0);
                        while (cursorOooO00o.moveToNext()) {
                            int i = columnIndex != -1 ? cursorOooO00o.getInt(columnIndex) : 0;
                            int i2 = columnIndex4 != -1 ? cursorOooO00o.getInt(columnIndex4) : 0;
                            ArrayList arrayList3 = arrayList2;
                            Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorOooO00o.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorOooO00o.getLong(columnIndex3));
                            int i3 = columnIndex5 != -1 ? cursorOooO00o.getInt(columnIndex5) : 400;
                            if (columnIndex6 != -1) {
                                z = true;
                                if (cursorOooO00o.getInt(columnIndex6) != 1) {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            C4173oo00oOOO.OooO0OO oooO0OOOooO00o = C4173oo00oOOO.OooO0OO.OooO00o(uriWithAppendedId, i2, i3, z, i);
                            arrayList2 = arrayList3;
                            arrayList2.add(oooO0OOOooO00o);
                        }
                        arrayList = arrayList2;
                    }
                    if (cursorOooO00o != null) {
                        cursorOooO00o.close();
                    }
                    OooO00o2.close();
                    return (C4173oo00oOOO.OooO0OO[]) arrayList.toArray(new C4173oo00oOOO.OooO0OO[0]);
                } finally {
                    C5396wA.OooO0o();
                }
            } catch (Throwable th) {
                if (cursorOooO00o != null) {
                    cursorOooO00o.close();
                }
                OooO00o2.close();
                throw th;
            }
        } catch (Throwable th2) {
            C5396wA.OooO0o();
            throw th2;
        }
    }

    @PH
    public static void OooO0O0() {
        OooO00o.OooO0Oo();
    }

    public static List<byte[]> OooO0OO(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    public static boolean OooO0Oo(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    @InterfaceC1485da
    public static C4173oo00oOOO.OooO0O0 OooO0o(@InterfaceC1485da Context context, @InterfaceC1485da List<C4153oo00Ooo> list, @InterfaceC0711Ka CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        C5396wA.OooO0OO("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                C4153oo00Ooo c4153oo00Ooo = list.get(i);
                ProviderInfo providerInfoOooO0oO = OooO0oO(context.getPackageManager(), c4153oo00Ooo, context.getResources());
                if (providerInfoOooO0oO == null) {
                    return C4173oo00oOOO.OooO0O0.OooO0O0(1, null);
                }
                arrayList.add(OooO(context, c4153oo00Ooo, providerInfoOooO0oO.authority, cancellationSignal));
            }
            return C4173oo00oOOO.OooO0O0.OooO00o(0, arrayList);
        } finally {
            C5396wA.OooO0o();
        }
    }

    public static List<List<byte[]>> OooO0o0(C4153oo00Ooo c4153oo00Ooo, Resources resources) {
        return c4153oo00Ooo.OooO0O0() != null ? c4153oo00Ooo.OooO0O0() : C4167oo00oO0O.OooO0OO(resources, c4153oo00Ooo.OooO0OO());
    }

    @PH
    @InterfaceC0711Ka
    public static ProviderInfo OooO0oO(@InterfaceC1485da PackageManager packageManager, @InterfaceC1485da C4153oo00Ooo c4153oo00Ooo, @InterfaceC0711Ka Resources resources) throws PackageManager.NameNotFoundException {
        C5396wA.OooO0OO("FontProvider.getProvider");
        try {
            List<List<byte[]>> listOooO0o0 = OooO0o0(c4153oo00Ooo, resources);
            C4155OooO0Oo c4155OooO0Oo = new C4155OooO0Oo(c4153oo00Ooo.OooO0o(), c4153oo00Ooo.OooO0oO(), listOooO0o0);
            ProviderInfo providerInfoOooO0o = OooO00o.OooO0o(c4155OooO0Oo);
            if (providerInfoOooO0o != null) {
                C5396wA.OooO0o();
                return providerInfoOooO0o;
            }
            String strOooO0o = c4153oo00Ooo.OooO0o();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strOooO0o, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strOooO0o);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(c4153oo00Ooo.OooO0oO())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strOooO0o + ", but package was not " + c4153oo00Ooo.OooO0oO());
            }
            List<byte[]> listOooO0OO = OooO0OO(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listOooO0OO, OooO0O0);
            for (int i = 0; i < listOooO0o0.size(); i++) {
                ArrayList arrayList = new ArrayList(listOooO0o0.get(i));
                Collections.sort(arrayList, OooO0O0);
                if (OooO0Oo(listOooO0OO, arrayList)) {
                    OooO00o.OooOO0(c4155OooO0Oo, providerInfoResolveContentProvider);
                    C5396wA.OooO0o();
                    return providerInfoResolveContentProvider;
                }
            }
            C5396wA.OooO0o();
            return null;
        } catch (Throwable th) {
            C5396wA.OooO0o();
            throw th;
        }
    }

    public static /* synthetic */ int OooO0oo(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            byte b2 = bArr2[i];
            if (b != b2) {
                return b - b2;
            }
        }
        return 0;
    }
}
