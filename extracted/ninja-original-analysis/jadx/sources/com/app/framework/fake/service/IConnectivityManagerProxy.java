package com.app.framework.fake.service;

import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import com.app.framework.fake.hook.BinderInvocationStub;
import com.app.framework.fake.hook.MethodHook;
import com.app.framework.fake.hook.ProxyMethod;
import com.app.framework.fake.hook.ScanClass;
import com.ninja.engine.AbstractC4265oo0Oo00O;
import com.ninja.engine.C2762o0OOoOO;
import com.ninja.engine.C4525ooOO0oOO;
import com.ninja.engine.C4526ooOO0oOo;
import com.ninja.engine.InterfaceC0868OooO0oo;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ScanClass({VpnCommonProxy.class})
public class IConnectivityManagerProxy extends BinderInvocationStub {
    public static final String TAG = "IConnectivityManagerProxy";

    @ProxyMethod("addDefaultNetworkActiveListener")
    public static class AddDefaultNetworkActiveListener extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return 0;
            }
        }
    }

    @ProxyMethod("getActiveNetwork")
    public static class GetActiveNetwork extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return (Network) Network.class.getConstructor(Integer.TYPE).newInstance(1);
            } catch (Exception unused) {
                try {
                    try {
                        Constructor declaredConstructor = Network.class.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        return (Network) declaredConstructor.newInstance(null);
                    } catch (Exception unused2) {
                        return method.invoke(obj, objArr);
                    }
                } catch (Exception e) {
                    e.getMessage();
                    return method.invoke(obj, objArr);
                }
            }
        }
    }

    @ProxyMethod("getActiveNetworkInfoForUid")
    public static class GetActiveNetworkInfoForUid extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getAllNetworkInfo")
    public static class GetAllNetworkInfo extends MethodHook {
        private Object createNetworkInfoArray() {
            try {
                return IConnectivityManagerProxy.createNetworkInfoArray();
            } catch (Exception e) {
                e.getMessage();
                return new Object[0];
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createNetworkInfoArray();
            } catch (Exception e) {
                e.getMessage();
                return createNetworkInfoArray();
            }
        }
    }

    @ProxyMethod("getDnsServers")
    public static class GetDnsServers extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(InetAddress.getByName("8.8.8.8"));
                arrayList.add(InetAddress.getByName("8.8.4.4"));
                return arrayList;
            } catch (Exception e) {
                e.getMessage();
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getLinkProperties")
    public static class GetLinkProperties extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objCreateLinkProperties = IConnectivityManagerProxy.createLinkProperties();
                return objCreateLinkProperties != null ? objCreateLinkProperties : method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getNetworkCapabilities")
    public static class GetNetworkCapabilities extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objCreateNetworkCapabilities = IConnectivityManagerProxy.createNetworkCapabilities();
                return objCreateNetworkCapabilities != null ? objCreateNetworkCapabilities : method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return method.invoke(obj, objArr);
            }
        }
    }

    @ProxyMethod("getNetworkForType")
    public static class GetNetworkForType extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                if (objInvoke != null) {
                    return objInvoke;
                }
                try {
                    try {
                        return (Network) Network.class.getConstructor(Integer.TYPE).newInstance(1);
                    } catch (Exception unused) {
                        Constructor declaredConstructor = Network.class.getDeclaredConstructor(null);
                        declaredConstructor.setAccessible(true);
                        return (Network) declaredConstructor.newInstance(null);
                    }
                } catch (Exception unused2) {
                    return null;
                }
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfo extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            }
        }
    }

    @ProxyMethod("getNetworkInfoForUid")
    public static class GetNetworkInfoForUid extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Throwable th) {
                th.getMessage();
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithInt extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithNetwork extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString10 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString11 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString12 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString13 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString14 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString15 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString16 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString17 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString18 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString19 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString2 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString3 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString4 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString5 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString6 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString7 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString8 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getNetworkInfo")
    public static class GetNetworkInfoWithString9 extends MethodHook {
        private Object createBasicNetworkInfo() {
            try {
                return IConnectivityManagerProxy.createNetworkInfo(1, 0, "WIFI", "");
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createBasicNetworkInfo();
            } catch (Exception e) {
                e.getMessage();
                return createBasicNetworkInfo();
            }
        }
    }

    @ProxyMethod("getPrivateDnsServerName")
    public static class GetPrivateDnsServerName extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return null;
        }
    }

    @ProxyMethod("isActiveNetworkMetered")
    public static class IsActiveNetworkMetered extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : Boolean.FALSE;
            } catch (Exception e) {
                e.getMessage();
                return Boolean.FALSE;
            }
        }
    }

    @ProxyMethod("isNetworkValidated")
    public static class IsNetworkValidated extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.TRUE;
        }
    }

    @ProxyMethod("isPrivateDnsActive")
    public static class IsPrivateDnsActive extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            return Boolean.FALSE;
        }
    }

    @ProxyMethod("registerDefaultNetworkCallback")
    public static class RegisterDefaultNetworkCallback extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return 0;
            }
        }
    }

    @ProxyMethod("registerNetworkCallback")
    public static class RegisterNetworkCallback extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return 0;
            }
        }
    }

    @ProxyMethod("registerNetworkCallback")
    public static class RegisterNetworkCallbackWithRequest extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return 0;
            }
        }
    }

    @ProxyMethod("removeDefaultNetworkActiveListener")
    public static class RemoveDefaultNetworkActiveListener extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return 0;
            }
        }
    }

    @ProxyMethod("requestNetwork")
    public static class RequestNetwork extends MethodHook {
        private Object createMockNetworkRequestResult() {
            try {
                Class.forName("android.net.NetworkRequest");
                return null;
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                Object objInvoke = method.invoke(obj, objArr);
                return objInvoke != null ? objInvoke : createMockNetworkRequestResult();
            } catch (Exception e) {
                e.getMessage();
                return createMockNetworkRequestResult();
            }
        }
    }

    @ProxyMethod("unregisterNetworkCallback")
    public static class UnregisterNetworkCallback extends MethodHook {
        @Override // com.app.framework.fake.hook.MethodHook
        public Object hook(Object obj, Method method, Object[] objArr) {
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                e.getMessage();
                return 0;
            }
        }
    }

    public IConnectivityManagerProxy() {
        super(AbstractC4265oo0Oo00O.OooO00o().getService("connectivity"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createLinkProperties() {
        try {
            Constructor<?> declaredConstructor = Class.forName("android.net.LinkProperties").getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(null);
            ArrayList arrayList = new ArrayList();
            try {
                arrayList.add(InetAddress.getByName("8.8.8.8"));
                arrayList.add(InetAddress.getByName("8.8.4.4"));
                objNewInstance.getClass().getMethod("setDnsServers", List.class).invoke(objNewInstance, arrayList);
            } catch (Exception e) {
                e.getMessage();
            }
            return objNewInstance;
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createNetworkCapabilities() {
        try {
            Constructor<?> declaredConstructor = Class.forName("android.net.NetworkCapabilities").getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(null);
            try {
                Method method = objNewInstance.getClass().getMethod("addTransportType", Integer.TYPE);
                method.invoke(objNewInstance, 1);
                method.invoke(objNewInstance, 0);
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                Method method2 = objNewInstance.getClass().getMethod("addCapability", Integer.TYPE);
                method2.invoke(objNewInstance, 12);
                method2.invoke(objNewInstance, 16);
                method2.invoke(objNewInstance, 14);
                method2.invoke(objNewInstance, 13);
                method2.invoke(objNewInstance, 15);
                method2.invoke(objNewInstance, 20);
            } catch (Exception e2) {
                e2.getMessage();
            }
            return objNewInstance;
        } catch (Exception e3) {
            e3.getMessage();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createNetworkInfo(int i, int i2, String str, String str2) {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                C4526ooOO0oOo.OooO00o();
                NetworkInfo networkInfoOooO00o = C4525ooOO0oOO.OooO00o(i, i2, str, str2);
                networkInfoOooO00o.setDetailedState(NetworkInfo.DetailedState.CONNECTED, null, null);
                return networkInfoOooO00o;
            }
            try {
                Class<?> cls = Class.forName("android.net.NetworkInfo");
                Class<?> cls2 = Integer.TYPE;
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(cls2, cls2, String.class, String.class);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(Integer.valueOf(i), Integer.valueOf(i2), str, str2);
                cls.getDeclaredMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class).invoke(objNewInstance, NetworkInfo.DetailedState.CONNECTED, null, null);
                return objNewInstance;
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object createNetworkInfoArray() {
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                C4526ooOO0oOo.OooO00o();
                NetworkInfo networkInfoOooO00o = C4525ooOO0oOO.OooO00o(1, 0, "WIFI", "");
                NetworkInfo.DetailedState detailedState = NetworkInfo.DetailedState.CONNECTED;
                networkInfoOooO00o.setDetailedState(detailedState, null, null);
                C4526ooOO0oOo.OooO00o();
                NetworkInfo networkInfoOooO00o2 = C4525ooOO0oOO.OooO00o(0, 0, "MOBILE", "");
                networkInfoOooO00o2.setDetailedState(detailedState, null, null);
                return new NetworkInfo[]{networkInfoOooO00o, networkInfoOooO00o2};
            }
            try {
                Class<?> cls = Class.forName("android.net.NetworkInfo");
                Class<?> cls2 = Integer.TYPE;
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(cls2, cls2, String.class, String.class);
                declaredConstructor.setAccessible(true);
                Object objNewInstance = declaredConstructor.newInstance(1, 0, "WIFI", "");
                Method declaredMethod = cls.getDeclaredMethod("setDetailedState", NetworkInfo.DetailedState.class, String.class, String.class);
                NetworkInfo.DetailedState detailedState2 = NetworkInfo.DetailedState.CONNECTED;
                declaredMethod.invoke(objNewInstance, detailedState2, null, null);
                Object objNewInstance2 = declaredConstructor.newInstance(0, 0, "MOBILE", "");
                declaredMethod.invoke(objNewInstance2, detailedState2, null, null);
                Object[] objArr = (Object[]) Array.newInstance(cls, 2);
                Array.set(objArr, 0, objNewInstance);
                Array.set(objArr, 1, objNewInstance2);
                return objArr;
            } catch (Exception e) {
                e.getMessage();
                return new Object[0];
            }
        } catch (Exception e2) {
            e2.getMessage();
            return new Object[0];
        }
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public Object getWho() {
        return ((InterfaceC0868OooO0oo) C2762o0OOoOO.create(InterfaceC0868OooO0oo.class, null, false)).asInterface(AbstractC4265oo0Oo00O.OooO00o().getService("connectivity"));
    }

    @Override // com.app.framework.fake.hook.ClassInvocationStub
    public void inject(Object obj, Object obj2) {
        replaceSystemService("connectivity");
    }

    @Override // com.app.framework.fake.hook.IInjectHook
    public boolean isBadEnv() {
        return false;
    }
}
