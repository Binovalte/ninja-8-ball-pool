package com.app.framework.utils;

import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.ninja.engine.C1438ct;
import com.ninja.engine.C1508dt;
import com.ninja.engine.C1584et;
import com.ninja.engine.C1642ft;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class SigningInfoCompat {
    private static final int SIGNATURE_SCHEME_JAR = 1;
    private static final String[] SIGNING_DETAILS_CLASSES = {"android.content.pm.SigningDetails", "android.content.pm.PackageParser$SigningDetails"};
    private static final String TAG = "SigningInfoCompat";
    private static volatile boolean sResolved;
    private static volatile Class<?> sSigningDetailsClass;

    public static SigningInfo create(Signature[] signatureArr) {
        Object objCreateSigningDetails;
        if (signatureArr == null || signatureArr.length == 0 || (objCreateSigningDetails = createSigningDetails(signatureArr)) == null) {
            return null;
        }
        return wrapInSigningInfo(objCreateSigningDetails);
    }

    private static Object createSigningDetails(Signature[] signatureArr) {
        Class<?> clsSigningDetailsClass = signingDetailsClass();
        if (clsSigningDetailsClass == null) {
            return null;
        }
        try {
            Constructor<?> declaredConstructor = clsSigningDetailsClass.getDeclaredConstructor(Signature[].class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(signatureArr, 1);
        } catch (Throwable th) {
            th.toString();
            return null;
        }
    }

    public static boolean isAvailable() {
        return signingDetailsClass() != null;
    }

    private static Class<?> signingDetailsClass() {
        if (sResolved) {
            return sSigningDetailsClass;
        }
        synchronized (SigningInfoCompat.class) {
            if (!sResolved) {
                for (String str : SIGNING_DETAILS_CLASSES) {
                    try {
                        Class<?> cls = Class.forName(str);
                        cls.getDeclaredConstructor(Signature[].class, Integer.TYPE);
                        sSigningDetailsClass = cls;
                        break;
                    } catch (Throwable unused) {
                    }
                }
                sResolved = true;
            }
        }
        return sSigningDetailsClass;
    }

    private static SigningInfo wrapInSigningInfo(Object obj) {
        try {
            try {
                Constructor declaredConstructor = C1438ct.OooO00o().getDeclaredConstructor(obj.getClass());
                declaredConstructor.setAccessible(true);
                return C1508dt.OooO00o(declaredConstructor.newInstance(obj));
            } catch (Throwable unused) {
                C1642ft.OooO00o();
                SigningInfo signingInfoOooO00o = C1584et.OooO00o();
                Field declaredField = C1438ct.OooO00o().getDeclaredField("mSigningDetails");
                declaredField.setAccessible(true);
                declaredField.set(signingInfoOooO00o, obj);
                return signingInfoOooO00o;
            }
        } catch (Throwable th) {
            th.toString();
            return null;
        }
    }
}
