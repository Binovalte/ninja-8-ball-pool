package com.app.framework.fake.service;

import android.net.wifi.WifiInfo;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.InterfaceC2718o0OOO0;
import com.ninja.engine.InterfaceC4007oOooooo0;
import com.ninja.engine.O00OOOO;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class IWifiManagerProxy extends BinderInvocationStub {
    public static final String TAG = "IWifiManagerProxy";

    @ProxyMethod("getConnectionInfo")
    public static class GetConnectionInfo extends MethodHook {
        public static String intIP2StringIP(int i) {
            return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
        }

        public static int ip2Int(String str) {
            String[] strArrSplit = str.split("\\.");
            int i = 0;
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                i |= Integer.parseInt(strArrSplit[i2]) << (i2 * 8);
            }
            return i;
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            WifiInfo wifiInfo = (WifiInfo) method.invoke(obj, objArr);
            ((InterfaceC2718o0OOO0) C2762o0OOoOO.create(InterfaceC2718o0OOO0.class, wifiInfo, false))._set_mBSSID("ac:62:5a:82:65:c4");
            ((InterfaceC2718o0OOO0) C2762o0OOoOO.create(InterfaceC2718o0OOO0.class, wifiInfo, false))._set_mMacAddress("ac:62:5a:82:65:c4");
            ((InterfaceC2718o0OOO0) C2762o0OOoOO.create(InterfaceC2718o0OOO0.class, wifiInfo, false))._set_mWifiSsid(((O00OOOO) C2762o0OOoOO.create(O00OOOO.class, null, false)).createFromAsciiEncoded("BlackBox_Wifi"));
            return wifiInfo;
        }
    }

    public IWifiManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("wifi"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC4007oOooooo0) C2762o0OOoOO.create(InterfaceC4007oOooooo0.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("wifi"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("wifi");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
