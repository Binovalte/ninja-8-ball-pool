package com.app.framework.utils;

import android.content.Context;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class QQUtils {
    public static void hackLog(Context context) {
        try {
            Field declaredField = context.getClassLoader().loadClass("com.tencent.qphone.base.util.QLog").getDeclaredField("UIN_REPORTLOG_LEVEL");
            declaredField.setAccessible(true);
            declaredField.set(null, 1000);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
