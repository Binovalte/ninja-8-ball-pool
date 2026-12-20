package com.app.framework.utils.compat;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.ninja.engine.AbstractC3690oOOo0o;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC5086rR;
import com.ninja.engine.InterfaceC5087rS;
import com.ninja.engine.InterfaceC5354vQ;
import com.ninja.engine.InterfaceC5533yN;

/* JADX INFO: loaded from: classes.dex */
public class ActivityManagerCompat {
    public static final int INTENT_SENDER_ACTIVITY = 2;
    public static final int INTENT_SENDER_ACTIVITY_RESULT = 3;
    public static final int INTENT_SENDER_BROADCAST = 1;
    public static final int INTENT_SENDER_SERVICE = 4;
    public static final int SERVICE_DONE_EXECUTING_ANON = 0;
    public static final int SERVICE_DONE_EXECUTING_START = 1;
    public static final int SERVICE_DONE_EXECUTING_STOP = 2;
    public static final int START_FLAG_DEBUG = 2;
    public static final int START_FLAG_NATIVE_DEBUGGING = 8;
    public static final int START_FLAG_TRACK_ALLOCATION = 4;
    public static final int USER_OP_SUCCESS = 0;

    public static boolean finishActivity(IBinder iBinder, int i, Intent intent) {
        return (Build.VERSION.SDK_INT >= 24 ? ((InterfaceC5087rS) C2762o0OOoOO.create(InterfaceC5087rS.class, AbstractC3690oOOo0o.OooO00o().getDefault(), false)).finishActivity(iBinder, i, intent, 0) : ((InterfaceC5086rR) C2762o0OOoOO.create(InterfaceC5086rR.class, AbstractC3690oOOo0o.OooO00o().getDefault(), false)).finishActivity(iBinder, i, intent, false)).booleanValue();
    }

    public static void setActivityOrientation(Activity activity, int i) {
        try {
            activity.setRequestedOrientation(i);
        } catch (Throwable th) {
            th.printStackTrace();
            Activity activityMParent = ((InterfaceC5533yN) C2762o0OOoOO.create(InterfaceC5533yN.class, activity, false)).mParent();
            while (true) {
                Activity activityMParent2 = ((InterfaceC5533yN) C2762o0OOoOO.create(InterfaceC5533yN.class, activityMParent, false)).mParent();
                if (activityMParent2 == null) {
                    try {
                        ((InterfaceC5354vQ) C2762o0OOoOO.create(InterfaceC5354vQ.class, AbstractC3690oOOo0o.OooO00o().getDefault(), false)).setRequestedOrientation(((InterfaceC5533yN) C2762o0OOoOO.create(InterfaceC5533yN.class, activityMParent, false)).mToken(), i);
                        return;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return;
                    }
                }
                activityMParent = activityMParent2;
            }
        }
    }
}
