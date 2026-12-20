package com.app.framework.utils.compat;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Process;
import com.app.framework.BlackBoxCore;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.HO;
import com.ninja.engine.InterfaceC1274aM;
import com.ninja.engine.InterfaceC1684gU;
import com.ninja.engine.WS;
import com.ninja.engine.ZM;

/* JADX INFO: loaded from: classes.dex */
public class ContextCompat {
    public static final String TAG = "ContextCompat";

    public static void fix(Context context) {
        if (context == null) {
            return;
        }
        int i = 0;
        while (context instanceof ContextWrapper) {
            try {
                context = ((ContextWrapper) context).getBaseContext();
                i++;
                if (i >= 10) {
                    return;
                }
            } catch (Exception e) {
                e.getMessage();
                e.printStackTrace();
                return;
            }
        }
        if (context == null) {
            return;
        }
        ((ZM) C2762o0OOoOO.create(ZM.class, context, false))._set_mPackageManager(null);
        try {
            context.getPackageManager();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        ((ZM) C2762o0OOoOO.create(ZM.class, context, false))._set_mBasePackageName(BlackBoxCore.getHostPkg());
        ((HO) C2762o0OOoOO.create(HO.class, context, false))._set_mOpPackageName(BlackBoxCore.getHostPkg());
        try {
            ((InterfaceC1274aM) C2762o0OOoOO.create(InterfaceC1274aM.class, context.getContentResolver(), false))._set_mPackageName(BlackBoxCore.getHostPkg());
        } catch (Exception e2) {
            e2.getMessage();
        }
        if (BuildCompat.isS()) {
            try {
                fixAttributionSourceState(((ZM) C2762o0OOoOO.create(ZM.class, context, false)).getAttributionSource(), Process.myUid());
            } catch (Exception e3) {
                e3.getMessage();
            }
        }
    }

    public static void fixAttributionSourceState(Object obj, int i) {
        if (obj == null || ((WS) C2762o0OOoOO.create(WS.class, obj, false))._check_mAttributionSourceState() == null) {
            return;
        }
        InterfaceC1684gU interfaceC1684gU = (InterfaceC1684gU) C2762o0OOoOO.create(InterfaceC1684gU.class, ((WS) C2762o0OOoOO.create(WS.class, obj, false)).mAttributionSourceState(), false);
        interfaceC1684gU._set_packageName(BlackBoxCore.getHostPkg());
        interfaceC1684gU._set_uid(Integer.valueOf(i));
        fixAttributionSourceState(((WS) C2762o0OOoOO.create(WS.class, obj, false)).getNext(), i);
    }
}
