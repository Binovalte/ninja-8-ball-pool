package com.app.framework.proxy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.app.framework.BlackBoxCore;
import com.app.framework.entity.am.PendingResultData;
import com.app.framework.proxy.record.ProxyBroadcastRecord;

/* JADX INFO: loaded from: classes.dex */
public class ProxyBroadcastReceiver extends BroadcastReceiver {
    public static final String TAG = "ProxyBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        intent.setExtrasClassLoader(context.getClassLoader());
        ProxyBroadcastRecord proxyBroadcastRecordCreate = ProxyBroadcastRecord.create(intent);
        if (proxyBroadcastRecordCreate.mIntent == null) {
            return;
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        try {
            BlackBoxCore.getBActivityManager().scheduleBroadcastReceiver(proxyBroadcastRecordCreate.mIntent, new PendingResultData(pendingResultGoAsync), proxyBroadcastRecordCreate.mUserId);
        } catch (RemoteException unused) {
            pendingResultGoAsync.finish();
        }
    }
}
