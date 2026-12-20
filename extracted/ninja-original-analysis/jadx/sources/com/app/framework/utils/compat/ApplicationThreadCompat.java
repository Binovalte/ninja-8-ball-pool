package com.app.framework.utils.compat;

import android.os.IBinder;
import android.os.IInterface;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC4010oR;
import com.ninja.engine.InterfaceC5018qK;

/* JADX INFO: loaded from: classes.dex */
public class ApplicationThreadCompat {
    public static IInterface asInterface(IBinder iBinder) {
        return BuildCompat.isOreo() ? ((InterfaceC5018qK) C2762o0OOoOO.create(InterfaceC5018qK.class, null, false)).asInterface(iBinder) : ((InterfaceC4010oR) C2762o0OOoOO.create(InterfaceC4010oR.class, null, false)).asInterface(iBinder);
    }
}
