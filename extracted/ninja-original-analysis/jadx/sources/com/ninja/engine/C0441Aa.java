package com.ninja.engine;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.Aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0441Aa {
    public static final String OooO = "dataOnlyRemoteInputs";
    public static final String OooO00o = "NotificationCompat";
    public static final String OooO0O0 = "android.support.dataRemoteInputs";
    public static final String OooO0OO = "android.support.allowGeneratedReplies";
    public static final String OooO0Oo = "icon";
    public static final String OooO0o = "actionIntent";
    public static final String OooO0o0 = "title";
    public static final String OooO0oO = "extras";
    public static final String OooO0oo = "remoteInputs";
    public static final String OooOO0 = "resultKey";
    public static final String OooOO0O = "label";
    public static final String OooOO0o = "choices";
    public static final String OooOOO = "allowedDataTypes";
    public static final String OooOOO0 = "allowFreeFormInput";
    public static final String OooOOOO = "semanticAction";
    public static final String OooOOOo = "showsUserInterface";
    public static Field OooOOo;
    public static boolean OooOOoo;
    public static Field OooOo;
    public static Field OooOo0;
    public static Field OooOo0O;
    public static Field OooOo0o;
    public static boolean OooOoO0;
    public static final Object OooOOo0 = new Object();
    public static final Object OooOo00 = new Object();

    public static Bundle[] OooO(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
            return (Bundle[]) parcelableArray;
        }
        Bundle[] bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
        bundle.putParcelableArray(str, bundleArr);
        return bundleArr;
    }

    public static SparseArray<Bundle> OooO00o(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    public static boolean OooO0O0() {
        if (OooOoO0) {
            return false;
        }
        try {
            if (OooOo0 == null) {
                Class<?> cls = Class.forName("android.app.Notification$Action");
                OooOo0O = cls.getDeclaredField("icon");
                OooOo0o = cls.getDeclaredField(OooO0o0);
                OooOo = cls.getDeclaredField(OooO0o);
                Field declaredField = Notification.class.getDeclaredField(C5090ra.C5111OooOoOO.OooOoO0);
                OooOo0 = declaredField;
                declaredField.setAccessible(true);
            }
        } catch (ClassNotFoundException | NoSuchFieldException unused) {
            OooOoO0 = true;
        }
        return true ^ OooOoO0;
    }

    public static C5561yl OooO0OO(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(OooOOO);
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next());
            }
        }
        return new C5561yl(bundle.getString(OooOO0), bundle.getCharSequence(OooOO0O), bundle.getCharSequenceArray(OooOO0o), bundle.getBoolean(OooOOO0), 0, bundle.getBundle("extras"), hashSet);
    }

    public static C5561yl[] OooO0Oo(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        C5561yl[] c5561ylArr = new C5561yl[bundleArr.length];
        for (int i = 0; i < bundleArr.length; i++) {
            c5561ylArr[i] = OooO0OO(bundleArr[i]);
        }
        return c5561ylArr;
    }

    public static int OooO0o(Notification notification) {
        int length;
        synchronized (OooOo00) {
            try {
                Object[] objArrOooO0oo = OooO0oo(notification);
                length = objArrOooO0oo != null ? objArrOooO0oo.length : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return length;
    }

    public static C5090ra.OooO0O0 OooO0o0(Notification notification, int i) {
        SparseArray sparseParcelableArray;
        synchronized (OooOo00) {
            try {
                try {
                    Object[] objArrOooO0oo = OooO0oo(notification);
                    if (objArrOooO0oo != null) {
                        Object obj = objArrOooO0oo[i];
                        Bundle bundleOooOO0O = OooOO0O(notification);
                        return OooOO0o(OooOo0O.getInt(obj), (CharSequence) OooOo0o.get(obj), (PendingIntent) OooOo.get(obj), (bundleOooOO0O == null || (sparseParcelableArray = bundleOooOO0O.getSparseParcelableArray(C5611za.OooO0o0)) == null) ? null : (Bundle) sparseParcelableArray.get(i));
                    }
                } catch (IllegalAccessException unused) {
                    OooOoO0 = true;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static C5090ra.OooO0O0 OooO0oO(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("extras");
        return new C5090ra.OooO0O0(bundle.getInt("icon"), bundle.getCharSequence(OooO0o0), (PendingIntent) bundle.getParcelable(OooO0o), bundle.getBundle("extras"), OooO0Oo(OooO(bundle, OooO0oo)), OooO0Oo(OooO(bundle, OooO)), bundle2 != null ? bundle2.getBoolean(OooO0OO, false) : false, bundle.getInt(OooOOOO), bundle.getBoolean(OooOOOo), false, false);
    }

    public static Object[] OooO0oo(Notification notification) {
        synchronized (OooOo00) {
            if (!OooO0O0()) {
                return null;
            }
            try {
                return (Object[]) OooOo0.get(notification);
            } catch (IllegalAccessException unused) {
                OooOoO0 = true;
                return null;
            }
        }
    }

    public static Bundle OooOO0(C5090ra.OooO0O0 oooO0O0) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatOooO0o = oooO0O0.OooO0o();
        bundle.putInt("icon", iconCompatOooO0o != null ? iconCompatOooO0o.OooOo00() : 0);
        bundle.putCharSequence(OooO0o0, oooO0O0.OooOO0());
        bundle.putParcelable(OooO0o, oooO0O0.OooO00o());
        Bundle bundle2 = oooO0O0.OooO0Oo() != null ? new Bundle(oooO0O0.OooO0Oo()) : new Bundle();
        bundle2.putBoolean(OooO0OO, oooO0O0.OooO0O0());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray(OooO0oo, OooOOO(oooO0O0.OooO0oO()));
        bundle.putBoolean(OooOOOo, oooO0O0.OooO());
        bundle.putInt(OooOOOO, oooO0O0.OooO0oo());
        return bundle;
    }

    public static Bundle OooOO0O(Notification notification) {
        synchronized (OooOOo0) {
            if (OooOOoo) {
                return null;
            }
            try {
                if (OooOOo == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        OooOOoo = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    OooOOo = declaredField;
                }
                Bundle bundle = (Bundle) OooOOo.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    OooOOo.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException | NoSuchFieldException unused) {
                OooOOoo = true;
                return null;
            }
        }
    }

    public static C5090ra.OooO0O0 OooOO0o(int i, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        C5561yl[] c5561ylArrOooO0Oo;
        C5561yl[] c5561ylArrOooO0Oo2;
        boolean z;
        if (bundle != null) {
            c5561ylArrOooO0Oo = OooO0Oo(OooO(bundle, C5611za.OooO0o));
            c5561ylArrOooO0Oo2 = OooO0Oo(OooO(bundle, OooO0O0));
            z = bundle.getBoolean(OooO0OO);
        } else {
            c5561ylArrOooO0Oo = null;
            c5561ylArrOooO0Oo2 = null;
            z = false;
        }
        return new C5090ra.OooO0O0(i, charSequence, pendingIntent, bundle, c5561ylArrOooO0Oo, c5561ylArrOooO0Oo2, z, 0, true, false, false);
    }

    public static Bundle[] OooOOO(C5561yl[] c5561ylArr) {
        if (c5561ylArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c5561ylArr.length];
        for (int i = 0; i < c5561ylArr.length; i++) {
            bundleArr[i] = OooOOO0(c5561ylArr[i]);
        }
        return bundleArr;
    }

    public static Bundle OooOOO0(C5561yl c5561yl) {
        Bundle bundle = new Bundle();
        bundle.putString(OooOO0, c5561yl.OooOOOO());
        bundle.putCharSequence(OooOO0O, c5561yl.OooOOO());
        bundle.putCharSequenceArray(OooOO0o, c5561yl.OooO0oo());
        bundle.putBoolean(OooOOO0, c5561yl.OooO0o());
        bundle.putBundle("extras", c5561yl.OooOOO0());
        Set<String> setOooO0oO = c5561yl.OooO0oO();
        if (setOooO0oO != null && !setOooO0oO.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setOooO0oO.size());
            Iterator<String> it = setOooO0oO.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList(OooOOO, arrayList);
        }
        return bundle;
    }

    public static Bundle OooOOOO(Notification.Builder builder, C5090ra.OooO0O0 oooO0O0) {
        IconCompat iconCompatOooO0o = oooO0O0.OooO0o();
        builder.addAction(iconCompatOooO0o != null ? iconCompatOooO0o.OooOo00() : 0, oooO0O0.OooOO0(), oooO0O0.OooO00o());
        Bundle bundle = new Bundle(oooO0O0.OooO0Oo());
        if (oooO0O0.OooO0oO() != null) {
            bundle.putParcelableArray(C5611za.OooO0o, OooOOO(oooO0O0.OooO0oO()));
        }
        if (oooO0O0.OooO0OO() != null) {
            bundle.putParcelableArray(OooO0O0, OooOOO(oooO0O0.OooO0OO()));
        }
        bundle.putBoolean(OooO0OO, oooO0O0.OooO0O0());
        return bundle;
    }
}
