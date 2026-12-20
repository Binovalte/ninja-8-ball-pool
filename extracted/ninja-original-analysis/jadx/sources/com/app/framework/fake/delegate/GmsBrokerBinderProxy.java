package com.app.framework.fake.delegate;

import android.app.Application;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.app.framework.BlackBoxCore;
import com.app.framework.app.BActivityThread;
import com.app.framework.fake.delegate.GmsBrokerBinderProxy;
import com.ninja.engine.C3819oOoO0oo;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.io.FileDescriptor;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes.dex */
public class GmsBrokerBinderProxy implements IBinder {
    private static final String[] BUNDLE_PACKAGE_KEYS = {"com.google.android.gms.games.key.gamePackageName", "com.google.android.gms.games.key.GAME_PACKAGE_NAME"};
    private static final String GMS_BROKER_DESCRIPTOR = "com.google.android.gms.common.internal.IGmsServiceBroker";
    private static final int SAFE_PARCEL_HEADER = -45243;
    private static final String TAG = "GmsBrokerProxy";
    private static volatile IBinder sLastGamesServiceBinder;
    private final String mGuestPackage;
    private final IBinder mReal;

    public static class FakeGamesServiceBinder extends Binder {
        private static final String FTAG = "FakeGamesSvc";
        private final String mDesc;

        public FakeGamesServiceBinder(String str) {
            this.mDesc = str;
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return this.mDesc;
        }

        @Override // android.os.Binder, android.os.IBinder
        public boolean isBinderAlive() {
            return true;
        }

        @Override // android.os.Binder, android.os.IBinder
        public void linkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) {
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, @InterfaceC1485da Parcel parcel, @InterfaceC0711Ka Parcel parcel2, int i2) {
            int i3;
            if (parcel2 == null) {
                return true;
            }
            parcel2.writeNoException();
            if (i == 5012) {
                parcel2.writeString("fakePlayerId");
                return true;
            }
            if (i != 12035) {
                i3 = i != 12036 ? 0 : 819200;
            } else {
                i3 = 3145728;
            }
            parcel2.writeInt(i3);
            return true;
        }

        @Override // android.os.Binder, android.os.IBinder
        public boolean pingBinder() {
            return true;
        }

        @Override // android.os.Binder, android.os.IBinder
        public IInterface queryLocalInterface(@InterfaceC1485da String str) {
            return null;
        }

        @Override // android.os.Binder, android.os.IBinder
        public boolean unlinkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) {
            return true;
        }
    }

    public static class LoggingServiceBinder extends Binder {
        private static final String LTAG = "GmsSvcProxy";
        private final String mDesc;
        private final IBinder mReal;

        public LoggingServiceBinder(IBinder iBinder, String str) {
            this.mReal = iBinder;
            this.mDesc = str == null ? C3819oOoO0oo.OooO00o : str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$onTransact$0(int i) {
            return (i >= 32 && i < 127) || i == 46;
        }

        private static int readSafeParcelStatusCode(Parcel parcel) {
            int i = -1;
            if (parcel.readInt() != GmsBrokerBinderProxy.SAFE_PARCEL_HEADER) {
                return -1;
            }
            int iDataPosition = parcel.dataPosition() + parcel.readInt();
            while (parcel.dataPosition() < iDataPosition) {
                int i2 = parcel.readInt();
                int i3 = i2 & 65535;
                int i4 = (i2 >>> 16) & 65535;
                if (i4 == 65535) {
                    i4 = parcel.readInt();
                }
                if (i3 == 1 && i4 == 4) {
                    i = parcel.readInt();
                } else {
                    parcel.setDataPosition(parcel.dataPosition() + i4);
                }
            }
            parcel.setDataPosition(iDataPosition);
            return i;
        }

        private static void writeSafeParcelGameRunToken(Parcel parcel, String str) {
            int iDataPosition = parcel.dataPosition();
            parcel.writeInt(GmsBrokerBinderProxy.SAFE_PARCEL_HEADER);
            parcel.writeInt(0);
            int iDataPosition2 = parcel.dataPosition();
            int iDataPosition3 = parcel.dataPosition();
            parcel.writeInt(-65535);
            parcel.writeInt(0);
            int iDataPosition4 = parcel.dataPosition();
            parcel.writeString(str);
            int iDataPosition5 = parcel.dataPosition();
            parcel.setDataPosition(iDataPosition3 + 4);
            parcel.writeInt(iDataPosition5 - iDataPosition4);
            parcel.setDataPosition(iDataPosition5);
            int iDataPosition6 = parcel.dataPosition();
            parcel.setDataPosition(iDataPosition + 4);
            parcel.writeInt(iDataPosition6 - iDataPosition2);
            parcel.setDataPosition(iDataPosition6);
        }

        private static void writeSafeParcelStatus(Parcel parcel, int i) {
            int iDataPosition = parcel.dataPosition();
            parcel.writeInt(GmsBrokerBinderProxy.SAFE_PARCEL_HEADER);
            parcel.writeInt(0);
            int iDataPosition2 = parcel.dataPosition();
            parcel.writeInt(262145);
            parcel.writeInt(i);
            int iDataPosition3 = parcel.dataPosition();
            parcel.setDataPosition(iDataPosition + 4);
            parcel.writeInt(iDataPosition3 - iDataPosition2);
            parcel.setDataPosition(iDataPosition3);
        }

        @Override // android.os.Binder, android.os.IBinder
        public String getInterfaceDescriptor() {
            return this.mDesc;
        }

        @Override // android.os.Binder, android.os.IBinder
        public boolean isBinderAlive() {
            return this.mReal.isBinderAlive();
        }

        @Override // android.os.Binder, android.os.IBinder
        public void linkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) {
            try {
                this.mReal.linkToDeath(deathRecipient, i);
            } catch (RemoteException unused) {
            }
        }

        /* JADX WARN: Code duplicated, block: B:107:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:89:0x0195 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:90:0x0196 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:91:0x0198  */
        @Override // android.os.Binder
        public boolean onTransact(int i, @InterfaceC1485da Parcel parcel, @InterfaceC0711Ka Parcel parcel2, int i2) {
            boolean z;
            String str;
            Parcel parcelObtain;
            String interfaceDescriptor;
            String str2 = this.mDesc;
            if (str2 != null && (str2.toLowerCase().contains("callback") || (this.mDesc.contains("IGamesConnectService") && i == 2))) {
                try {
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(0);
                    StringBuilder sb = new StringBuilder();
                    int iMin = Math.min(parcel.dataSize(), 400);
                    for (int i3 = 0; i3 < iMin; i3 += 4) {
                        parcel.setDataPosition(i3);
                        if (sb.length() > 0) {
                            sb.append(' ');
                        }
                        sb.append(String.format("%08x", Integer.valueOf(parcel.readInt())));
                    }
                    parcel.setDataPosition(0);
                    try {
                        parcel.readString();
                        int iDataSize = parcel.dataSize() - parcel.dataPosition();
                        StringBuilder sb2 = new StringBuilder();
                        for (int i4 = 0; i4 < Math.min(iDataSize, 40); i4 += 4) {
                            if (sb2.length() > 0) {
                                sb2.append(' ');
                            }
                            sb2.append(parcel.readInt());
                        }
                    } catch (Exception unused) {
                    }
                    parcel.setDataPosition(0);
                    for (int i5 = 0; i5 < parcel.dataSize() - 4; i5 += 4) {
                        try {
                            parcel.setDataPosition(i5);
                            int i6 = parcel.readInt();
                            if (i6 > 2 && i6 < 200 && (i6 * 2) + i5 + 4 + 2 <= parcel.dataSize()) {
                                try {
                                    parcel.setDataPosition(i5);
                                    String string = parcel.readString();
                                    if (string != null && string.length() > 2) {
                                        string.chars().allMatch(new IntPredicate() { // from class: com.app.framework.fake.delegate.OooO00o
                                            @Override // java.util.function.IntPredicate
                                            public final boolean test(int i7) {
                                                return GmsBrokerBinderProxy.LoggingServiceBinder.lambda$onTransact$0(i7);
                                            }
                                        });
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                        } catch (Exception unused3) {
                        }
                    }
                    parcel.setDataPosition(iDataPosition);
                } catch (Exception unused4) {
                }
            }
            String str3 = this.mDesc;
            if (str3 != null && str3.contains("IGamesConnectCallbacks") && i == 2) {
                try {
                    parcel.setDataPosition(0);
                    parcel.enforceInterface(this.mDesc);
                    if (parcel.readInt() == 0 || readSafeParcelStatusCode(parcel) == 0) {
                        z = false;
                    } else {
                        String str4 = "bb-grtoken-" + System.currentTimeMillis();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain2.writeInterfaceToken("com.google.android.gms.games.internal.connect.IGamesConnectCallbacks");
                            parcelObtain2.writeInt(1);
                            writeSafeParcelStatus(parcelObtain2, 0);
                            parcelObtain2.writeInt(1);
                            writeSafeParcelGameRunToken(parcelObtain2, str4);
                            parcelObtain2.setDataPosition(0);
                            this.mReal.transact(i, parcelObtain2, parcel2, i2);
                            try {
                                parcelObtain2.recycle();
                            } catch (Exception unused5) {
                            }
                            z = true;
                        } catch (Throwable th) {
                            parcelObtain2.recycle();
                            throw th;
                        }
                    }
                } catch (Exception unused6) {
                }
                parcel.setDataPosition(0);
            } else {
                z = false;
            }
            Parcel parcel3 = null;
            if (!z && (str = this.mDesc) != null && str.contains("IGamesConnectService") && i == 2) {
                try {
                    parcel.setDataPosition(0);
                    parcel.enforceInterface(this.mDesc);
                    int iDataPosition2 = parcel.dataPosition();
                    IBinder strongBinder = parcel.readStrongBinder();
                    int iDataPosition3 = parcel.dataPosition();
                    if (strongBinder != null) {
                        try {
                            interfaceDescriptor = strongBinder.getInterfaceDescriptor();
                        } catch (Exception unused7) {
                            interfaceDescriptor = null;
                        }
                        if (interfaceDescriptor == null) {
                            interfaceDescriptor = "games-auth-callback";
                        }
                        LoggingServiceBinder loggingServiceBinder = new LoggingServiceBinder(strongBinder, interfaceDescriptor);
                        parcelObtain = Parcel.obtain();
                        try {
                            parcelObtain.appendFrom(parcel, 0, iDataPosition2);
                            parcelObtain.writeStrongBinder(loggingServiceBinder);
                            int iDataSize2 = parcel.dataSize() - iDataPosition3;
                            if (iDataSize2 > 0) {
                                parcelObtain.appendFrom(parcel, iDataPosition3, iDataSize2);
                            }
                            parcelObtain.setDataPosition(0);
                        } catch (Exception unused8) {
                            if (parcelObtain != null) {
                                parcelObtain.recycle();
                            }
                            if (z) {
                                return true;
                            }
                            if (parcel3 != null) {
                                parcel = parcel3;
                            }
                            try {
                                try {
                                    parcel.setDataPosition(0);
                                    boolean zTransact = this.mReal.transact(i, parcel, parcel2, i2);
                                    if (parcel2 != null) {
                                        int iDataPosition4 = parcel2.dataPosition();
                                        try {
                                            parcel2.setDataPosition(0);
                                            parcel2.readInt();
                                        } catch (Exception unused9) {
                                        } finally {
                                            parcel2.setDataPosition(iDataPosition4);
                                        }
                                    }
                                    if (parcel3 != null) {
                                        parcel3.recycle();
                                    }
                                    return zTransact;
                                } catch (RemoteException e) {
                                    throw e;
                                }
                            } catch (Throwable th2) {
                                if (parcel3 != null) {
                                    parcel3.recycle();
                                }
                                throw th2;
                            }
                        }
                        parcel3 = parcelObtain;
                    }
                } catch (Exception unused10) {
                    parcelObtain = null;
                }
            }
            if (z) {
                return true;
            }
            if (parcel3 != null) {
                parcel = parcel3;
            }
            parcel.setDataPosition(0);
            boolean zTransact2 = this.mReal.transact(i, parcel, parcel2, i2);
            if (parcel2 != null && parcel2.dataSize() > 0) {
                int iDataPosition5 = parcel2.dataPosition();
                parcel2.setDataPosition(0);
                parcel2.readInt();
            }
            if (parcel3 != null) {
                parcel3.recycle();
            }
            return zTransact2;
        }

        @Override // android.os.Binder, android.os.IBinder
        public boolean pingBinder() {
            return this.mReal.pingBinder();
        }

        @Override // android.os.Binder, android.os.IBinder
        public IInterface queryLocalInterface(@InterfaceC1485da String str) {
            return null;
        }

        @Override // android.os.Binder, android.os.IBinder
        public boolean unlinkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) {
            return this.mReal.unlinkToDeath(deathRecipient, i);
        }
    }

    public GmsBrokerBinderProxy(IBinder iBinder, String str) {
        this.mReal = iBinder;
        this.mGuestPackage = str;
        BlackBoxCore.getHostPkg();
    }

    private IInterface createJavaLevelProxy() {
        Class<?> clsTryLoadClass;
        final Object objCreateRealBroker;
        Application application;
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            clsTryLoadClass = tryLoadClass(contextClassLoader, GMS_BROKER_DESCRIPTOR);
            if (clsTryLoadClass == null) {
                contextClassLoader = null;
            }
        } else {
            contextClassLoader = null;
            clsTryLoadClass = null;
        }
        if (clsTryLoadClass == null && (application = BActivityThread.getApplication()) != null) {
            ClassLoader classLoader = application.getClassLoader();
            Class<?> clsTryLoadClass2 = tryLoadClass(classLoader, GMS_BROKER_DESCRIPTOR);
            if (clsTryLoadClass2 != null) {
                contextClassLoader = classLoader;
            }
            clsTryLoadClass = clsTryLoadClass2;
        }
        if (clsTryLoadClass == null || contextClassLoader == null || (objCreateRealBroker = createRealBroker(contextClassLoader.loadClass("com.google.android.gms.common.internal.IGmsServiceBroker$Stub"), clsTryLoadClass, contextClassLoader)) == null) {
            return null;
        }
        final String hostPkg = BlackBoxCore.getHostPkg();
        final String str = this.mGuestPackage;
        return (IInterface) Proxy.newProxyInstance(contextClassLoader, new Class[]{clsTryLoadClass}, new InvocationHandler() { // from class: com.app.framework.fake.delegate.GmsBrokerBinderProxy.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws InvocationTargetException {
                Object obj2;
                Object obj3;
                if ("asBinder".equals(method.getName()) && (objArr == null || objArr.length == 0)) {
                    return GmsBrokerBinderProxy.this;
                }
                method.getName();
                boolean z = "getService".equals(method.getName()) && objArr != null && objArr.length >= 2;
                if (objArr != null) {
                    for (Object obj4 : objArr) {
                        if (obj4 != null && !(obj4 instanceof IBinder) && !(obj4 instanceof IInterface)) {
                            GmsBrokerBinderProxy.patchCallingPackage(obj4, str, hostPkg, method.getName());
                        }
                    }
                }
                if (z && (obj3 = objArr[1]) != null) {
                    GmsBrokerBinderProxy.dumpGetServiceRequest(obj3);
                }
                if (z && (obj2 = objArr[0]) != null) {
                    objArr[0] = GmsBrokerBinderProxy.wrapCallbackForLogging(obj2);
                }
                try {
                    return method.invoke(objCreateRealBroker, objArr);
                } catch (InvocationTargetException e) {
                    Throwable cause = e.getCause();
                    InvocationTargetException cause2 = e;
                    if (cause != null) {
                        cause2 = e.getCause();
                    }
                    if (z) {
                        cause2.getClass();
                        cause2.getMessage();
                    }
                    throw cause2;
                }
            }
        });
    }

    private Object createRealBroker(Class<?> cls, Class<?> cls2, ClassLoader classLoader) {
        Object objInstantiateProxy;
        Method methodFindAsInterfaceMethod = findAsInterfaceMethod(cls, cls2);
        if (methodFindAsInterfaceMethod != null) {
            try {
                Object objInvoke = methodFindAsInterfaceMethod.invoke(null, this.mReal);
                if (objInvoke != null) {
                    methodFindAsInterfaceMethod.getName();
                    return objInvoke;
                }
            } catch (Exception unused) {
            }
        }
        for (Class<?> cls3 : cls.getDeclaredClasses()) {
            if (cls2.isAssignableFrom(cls3) && (objInstantiateProxy = instantiateProxy(cls3)) != null) {
                cls3.getName();
                return objInstantiateProxy;
            }
        }
        String str = cls2.getPackage() != null ? cls2.getPackage().getName() + "." : "";
        String[] strArr = {"zz", "zz"};
        for (int i = 0; i < 2; i++) {
            String str2 = strArr[i];
            for (char c = 'a'; c <= 'z'; c = (char) (c + 1)) {
                Object objTryProxyClass = tryProxyClass(classLoader, str + str2 + c, cls2);
                if (objTryProxyClass != null) {
                    return objTryProxyClass;
                }
                for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
                    Object objTryProxyClass2 = tryProxyClass(classLoader, str + str2 + c + c2, cls2);
                    if (objTryProxyClass2 != null) {
                        return objTryProxyClass2;
                    }
                }
            }
        }
        for (Method method : cls.getDeclaredMethods()) {
            Modifier.isStatic(method.getModifiers());
            method.getReturnType().getSimpleName();
            method.getName();
            for (int i2 = 0; i2 < method.getParameterTypes().length; i2++) {
                method.getParameterTypes()[i2].getSimpleName();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void dumpGetServiceRequest(Object obj) {
        StringBuilder sb;
        String hexString;
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            if (obj2 instanceof IBinder) {
                                sb = new StringBuilder();
                                sb.append("IBinder@");
                                hexString = Integer.toHexString(System.identityHashCode(obj2));
                            } else if (obj2 instanceof Bundle) {
                                Bundle bundle = (Bundle) obj2;
                                sb = new StringBuilder("Bundle{");
                                for (String str : bundle.keySet()) {
                                    sb.append(str);
                                    sb.append("=");
                                    sb.append(bundle.get(str));
                                    sb.append(", ");
                                }
                                hexString = "}";
                            } else if (obj2.getClass().isArray()) {
                                sb = new StringBuilder();
                                sb.append(obj2.getClass().getComponentType().getSimpleName());
                                sb.append("[");
                                sb.append(Array.getLength(obj2));
                                hexString = "]";
                            } else {
                                String.valueOf(obj2);
                            }
                            sb.append(hexString);
                        }
                        field.getName();
                    }
                }
            }
            Field declaredField = obj.getClass().getDeclaredField("zzd");
            declaredField.setAccessible(true);
            declaredField.getInt(obj);
        } catch (NoSuchFieldException | Exception unused) {
        }
    }

    private static Method findAsInterfaceMethod(Class<?> cls, Class<?> cls2) {
        for (Method method : cls.getDeclaredMethods()) {
            if (Modifier.isStatic(method.getModifiers()) && method.getParameterTypes().length == 1 && method.getParameterTypes()[0] == IBinder.class) {
                Class<?> returnType = method.getReturnType();
                if (cls2.isAssignableFrom(returnType) || IInterface.class.isAssignableFrom(returnType)) {
                    method.setAccessible(true);
                    return method;
                }
            }
        }
        return null;
    }

    private Parcel fullScanAndRewrite(Parcel parcel, String str) {
        int iDataSize = parcel.dataSize();
        if (iDataSize < 20) {
            return null;
        }
        int length = this.mGuestPackage.length();
        int iPad4 = pad4((length + 1) * 2) + 4;
        int i = 0;
        while (true) {
            if (i + iPad4 > iDataSize) {
                i = -1;
                break;
            }
            parcel.setDataPosition(i);
            if (parcel.readInt() == length) {
                try {
                    parcel.setDataPosition(i);
                    if (this.mGuestPackage.equals(parcel.readString())) {
                        break;
                    }
                } catch (Exception unused) {
                    continue;
                }
            }
            i += 4;
        }
        if (i < 0) {
            hexDump(parcel, 0, 64);
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        if (i > 0) {
            parcelObtain.appendFrom(parcel, 0, i);
        }
        parcelObtain.writeString(str);
        int iDataPosition = parcelObtain.dataPosition() - i;
        if (iDataPosition < iPad4) {
            int i2 = (iPad4 - iDataPosition) / 4;
            for (int i3 = 0; i3 < i2; i3++) {
                parcelObtain.writeInt(0);
            }
        }
        int i4 = i + iPad4;
        int i5 = iDataSize - i4;
        if (i5 > 0) {
            parcelObtain.appendFrom(parcel, i4, i5);
        }
        parcelObtain.setDataPosition(0);
        return parcelObtain;
    }

    private static String hexDump(Parcel parcel, int i, int i2) {
        int iMin = Math.min(i2 + i, parcel.dataSize());
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i3 = i + 4;
            if (i3 > iMin) {
                return sb.toString();
            }
            parcel.setDataPosition(i);
            int i4 = parcel.readInt();
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(String.format("%08x", Integer.valueOf(i4)));
            i = i3;
        }
    }

    private Object instantiateProxy(Class<?> cls) {
        try {
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == IBinder.class) {
                    constructor.setAccessible(true);
                    return constructor.newInstance(this.mReal);
                }
            }
            return null;
        } catch (Exception unused) {
            cls.getName();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$wrapCallbackForLogging$0(IBinder iBinder, Object obj, Object obj2, Method method, Object[] objArr) throws Throwable {
        if ("asBinder".equals(method.getName())) {
            return iBinder;
        }
        try {
            return method.invoke(obj, objArr);
        } catch (InvocationTargetException e) {
            if (e.getCause() != null) {
                throw e.getCause();
            }
            throw e;
        }
    }

    private static int pad4(int i) {
        return (i + 3) & (-4);
    }

    private static void patchBundleExtras(Object obj, String str, String str2) {
        if (obj == null) {
            return;
        }
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) && Bundle.class.isAssignableFrom(field.getType())) {
                        field.setAccessible(true);
                        Bundle bundle = (Bundle) field.get(obj);
                        if (bundle != null) {
                            patchBundlePackageKeys(bundle, str, str2);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private static void patchBundlePackageKeys(Bundle bundle, String str, String str2) {
        for (String str3 : BUNDLE_PACKAGE_KEYS) {
            if (str.equals(bundle.getString(str3))) {
                bundle.putString(str3, str2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void patchCallingPackage(Object obj, String str, String str2, String str3) {
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    if (field.getType() == String.class) {
                        field.setAccessible(true);
                        if (str.equals(field.get(obj))) {
                            field.set(obj, str2);
                            field.getName();
                            return;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private Parcel rawScanAndRewrite(Parcel parcel, String str) {
        int i;
        int iDataPosition;
        int iDataSize = parcel.dataSize();
        Parcel parcelObtain = null;
        if (iDataSize < 20) {
            return null;
        }
        parcel.setDataPosition(0);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 4;
            try {
                i = -1;
                if (i3 > Math.min(iDataSize, 64)) {
                    iDataPosition = -1;
                    break;
                }
                parcel.setDataPosition(i2);
                if (parcel.readInt() == 56) {
                    parcel.setDataPosition(i2);
                    if (GMS_BROKER_DESCRIPTOR.equals(parcel.readString())) {
                        iDataPosition = parcel.dataPosition();
                        break;
                    }
                }
                i2 = i3;
            } catch (Exception unused) {
            }
        }
        if (iDataPosition < 0) {
            return null;
        }
        parcel.setDataPosition(iDataPosition);
        parcel.readStrongBinder();
        int iDataPosition2 = parcel.dataPosition();
        int length = this.mGuestPackage.length();
        int iPad4 = pad4((length + 1) * 2) + 4;
        for (int i4 = iDataPosition2; i4 + iPad4 <= iDataSize; i4 += 4) {
            parcel.setDataPosition(i4);
            if (parcel.readInt() == length) {
                parcel.dataPosition();
                try {
                    parcel.setDataPosition(i4);
                    if (this.mGuestPackage.equals(parcel.readString())) {
                        i = i4;
                        break;
                    }
                } catch (Exception unused2) {
                    continue;
                }
            }
        }
        if (i < 0) {
            hexDump(parcel, iDataPosition2, 64);
            return null;
        }
        pad4((str.length() + 1) * 2);
        parcelObtain = Parcel.obtain();
        if (i > 0) {
            parcelObtain.appendFrom(parcel, 0, i);
        }
        parcelObtain.writeString(str);
        int iDataPosition3 = parcelObtain.dataPosition() - i;
        if (iDataPosition3 < iPad4) {
            int i5 = (iPad4 - iDataPosition3) / 4;
            for (int i6 = 0; i6 < i5; i6++) {
                parcelObtain.writeInt(0);
            }
        }
        int i7 = i + iPad4;
        int i8 = iDataSize - i7;
        if (i8 > 0) {
            parcelObtain.appendFrom(parcel, i7, i8);
        }
        parcelObtain.setDataPosition(0);
        return parcelObtain;
    }

    private Parcel rewriteSafeParcelField4(Parcel parcel, String str) {
        int i;
        int iDataPosition;
        int i2;
        int i3;
        int i4;
        int iDataSize = parcel.dataSize();
        if (iDataSize < 20) {
            return null;
        }
        parcel.setDataPosition(0);
        int i5 = 0;
        while (true) {
            int i6 = i5 + 4;
            i = -1;
            try {
                if (i6 > Math.min(iDataSize, 64)) {
                    iDataPosition = -1;
                    break;
                }
                parcel.setDataPosition(i5);
                if (parcel.readInt() == 56) {
                    parcel.setDataPosition(i5);
                    if (GMS_BROKER_DESCRIPTOR.equals(parcel.readString())) {
                        iDataPosition = parcel.dataPosition();
                        break;
                    }
                    iDataPosition = -1;
                    break;
                }
                i5 = i6;
            } catch (Exception unused) {
            }
        }
        if (iDataPosition < 0) {
            hexDump(parcel, 0, 64);
            return null;
        }
        parcel.setDataPosition(iDataPosition);
        try {
            parcel.readStrongBinder();
            int iDataPosition2 = parcel.dataPosition();
            int i7 = iDataPosition2;
            while (true) {
                int i8 = i7 + 4;
                if (i8 > iDataSize) {
                    i7 = -1;
                    break;
                }
                parcel.setDataPosition(i7);
                if (parcel.readInt() == SAFE_PARCEL_HEADER) {
                    break;
                }
                i7 = i8;
            }
            if (i7 < 0) {
                hexDump(parcel, iDataPosition2, 64);
                return null;
            }
            int iDataPosition3 = parcel.dataPosition();
            int i9 = parcel.readInt();
            int iDataPosition4 = parcel.dataPosition();
            int i10 = iDataPosition4 + i9;
            if (i10 > iDataSize) {
                return null;
            }
            while (true) {
                if (iDataPosition4 + 4 <= i10) {
                    parcel.setDataPosition(iDataPosition4);
                    int i11 = parcel.readInt();
                    int i12 = i11 & 65535;
                    i3 = (i11 >>> 16) & 65535;
                    if (i3 != 65535) {
                        i4 = 4;
                    } else if (iDataPosition4 + 8 <= i10) {
                        i3 = parcel.readInt();
                        i4 = 8;
                    }
                    if (i12 == 4) {
                        i = iDataPosition4;
                        i2 = iDataPosition4 + i4;
                        break;
                    }
                    iDataPosition4 += i4 + i3;
                }
                i2 = -1;
                i3 = -1;
                i4 = 4;
                break;
            }
            if (i >= 0 && i2 >= 0) {
                parcel.setDataPosition(i2);
                try {
                    if (!this.mGuestPackage.equals(parcel.readString())) {
                        return null;
                    }
                    int iPad4 = pad4((str.length() + 1) * 2) + 4;
                    int i13 = ((iPad4 < 65535 ? 4 : 8) - i4) + (iPad4 - i3);
                    Parcel parcelObtain = Parcel.obtain();
                    if (i > 0) {
                        parcelObtain.appendFrom(parcel, 0, i);
                    }
                    if (iPad4 < 65535) {
                        iPad4 = (iPad4 << 16) | 4;
                    } else {
                        parcelObtain.writeInt(-65532);
                    }
                    parcelObtain.writeInt(iPad4);
                    parcelObtain.writeString(str);
                    int i14 = i2 + i3;
                    int i15 = iDataSize - i14;
                    if (i15 > 0) {
                        parcelObtain.appendFrom(parcel, i14, i15);
                    }
                    parcelObtain.setDataPosition(iDataPosition3);
                    parcelObtain.writeInt(i9 + i13);
                    parcelObtain.setDataPosition(0);
                    return parcelObtain;
                } catch (Exception unused2) {
                }
            }
            return null;
        } catch (Exception unused3) {
            return null;
        }
    }

    private static Class<?> tryLoadClass(ClassLoader classLoader, String str) {
        try {
            return classLoader.loadClass(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private Object tryProxyClass(ClassLoader classLoader, String str, Class<?> cls) {
        Class<?> clsTryLoadClass = tryLoadClass(classLoader, str);
        if (clsTryLoadClass == null || !cls.isAssignableFrom(clsTryLoadClass)) {
            return null;
        }
        return instantiateProxy(clsTryLoadClass);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object wrapCallbackForLogging(final Object obj) {
        try {
            final IBinder iBinderAsBinder = obj instanceof IInterface ? ((IInterface) obj).asBinder() : obj instanceof IBinder ? (IBinder) obj : (IBinder) obj.getClass().getMethod("asBinder", null).invoke(obj, null);
            if (iBinderAsBinder == null) {
                return obj;
            }
            final Binder binder = new Binder() { // from class: com.app.framework.fake.delegate.GmsBrokerBinderProxy.2
                @Override // android.os.Binder, android.os.IBinder
                public String getInterfaceDescriptor() {
                    try {
                        return iBinderAsBinder.getInterfaceDescriptor();
                    } catch (RemoteException unused) {
                        return "com.google.android.gms.common.internal.IGmsCallbacks";
                    }
                }

                /* JADX WARN: Code duplicated, block: B:44:0x00a9  */
                /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
                /* JADX WARN: Code duplicated, block: B:58:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // android.os.Binder
                public boolean onTransact(int i, @InterfaceC1485da Parcel parcel, @InterfaceC0711Ka Parcel parcel2, int i2) {
                    Parcel parcelObtain;
                    Parcel parcelObtain2;
                    String interfaceDescriptor;
                    if (i == 1 || i == 3) {
                        Parcel parcel3 = null;
                        try {
                            parcel.setDataPosition(0);
                            parcel.enforceInterface("com.google.android.gms.common.internal.IGmsCallbacks");
                            int i3 = parcel.readInt();
                            int iDataPosition = parcel.dataPosition();
                            IBinder strongBinder = parcel.readStrongBinder();
                            int iDataPosition2 = parcel.dataPosition();
                            if (strongBinder == null || i3 != 0) {
                                if (i3 != 0 && strongBinder == null) {
                                    FakeGamesServiceBinder fakeGamesServiceBinder = new FakeGamesServiceBinder("com.google.android.gms.games.internal.IGamesService");
                                    parcelObtain = Parcel.obtain();
                                    try {
                                        parcel.setDataPosition(0);
                                        parcel.enforceInterface("com.google.android.gms.common.internal.IGmsCallbacks");
                                        parcelObtain.appendFrom(parcel, 0, parcel.dataPosition());
                                        parcelObtain.writeInt(0);
                                        parcelObtain.writeStrongBinder(fakeGamesServiceBinder);
                                        parcel.readInt();
                                        parcel.readStrongBinder();
                                        int iDataPosition3 = parcel.dataPosition();
                                        int iDataSize = parcel.dataSize() - iDataPosition3;
                                        if (iDataSize > 0) {
                                            parcelObtain.appendFrom(parcel, iDataPosition3, iDataSize);
                                        }
                                        parcelObtain2 = parcelObtain;
                                    } catch (Exception e) {
                                        e = e;
                                        e.getMessage();
                                        if (parcelObtain != null) {
                                            parcelObtain.recycle();
                                        } else {
                                            parcel3 = parcelObtain;
                                        }
                                    }
                                }
                                if (parcel3 != null) {
                                    try {
                                        return iBinderAsBinder.transact(i, parcel3, parcel2, i2);
                                    } finally {
                                        parcel3.recycle();
                                    }
                                }
                            } else {
                                try {
                                    interfaceDescriptor = strongBinder.getInterfaceDescriptor();
                                } catch (Exception unused) {
                                    interfaceDescriptor = null;
                                }
                                LoggingServiceBinder loggingServiceBinder = new LoggingServiceBinder(strongBinder, interfaceDescriptor);
                                if (interfaceDescriptor != null && interfaceDescriptor.contains("games.internal.connect")) {
                                    GmsBrokerBinderProxy.sLastGamesServiceBinder = loggingServiceBinder;
                                }
                                parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain2.appendFrom(parcel, 0, iDataPosition);
                                    parcelObtain2.writeStrongBinder(loggingServiceBinder);
                                    int iDataSize2 = parcel.dataSize() - iDataPosition2;
                                    if (iDataSize2 > 0) {
                                        parcelObtain2.appendFrom(parcel, iDataPosition2, iDataSize2);
                                    }
                                } catch (Exception e2) {
                                    parcelObtain = parcelObtain2;
                                    e = e2;
                                    e.getMessage();
                                    if (parcelObtain != null) {
                                        parcelObtain.recycle();
                                    } else {
                                        parcel3 = parcelObtain;
                                    }
                                }
                            }
                            parcelObtain2.setDataPosition(0);
                            parcel3 = parcelObtain2;
                        } catch (Exception e3) {
                            e = e3;
                            parcelObtain = null;
                        }
                        if (parcel3 != null) {
                            return iBinderAsBinder.transact(i, parcel3, parcel2, i2);
                        }
                    }
                    parcel.setDataPosition(0);
                    return iBinderAsBinder.transact(i, parcel, parcel2, i2);
                }

                @Override // android.os.Binder, android.os.IBinder
                public IInterface queryLocalInterface(@InterfaceC1485da String str) {
                    return null;
                }
            };
            ClassLoader classLoader = obj.getClass().getClassLoader();
            Class<?>[] interfaces = obj.getClass().getInterfaces();
            if (interfaces.length == 0) {
                interfaces = obj.getClass().getSuperclass() != null ? obj.getClass().getSuperclass().getInterfaces() : new Class[0];
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls : interfaces) {
                if (IInterface.class.isAssignableFrom(cls)) {
                    arrayList.add(cls);
                }
            }
            if (arrayList.isEmpty()) {
                return obj;
            }
            Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, (Class[]) arrayList.toArray(new Class[0]), new InvocationHandler() { // from class: com.ninja.engine.oo0o0ooo
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj2, Method method, Object[] objArr) {
                    return GmsBrokerBinderProxy.lambda$wrapCallbackForLogging$0(binder, obj, obj2, method, objArr);
                }
            });
            objNewProxyInstance.getClass();
            return objNewProxyInstance;
        } catch (Exception e) {
            e.getMessage();
            return obj;
        }
    }

    @Override // android.os.IBinder
    public void dump(@InterfaceC1485da FileDescriptor fileDescriptor, @InterfaceC0711Ka String[] strArr) throws RemoteException {
        this.mReal.dump(fileDescriptor, strArr);
    }

    @Override // android.os.IBinder
    public void dumpAsync(@InterfaceC1485da FileDescriptor fileDescriptor, @InterfaceC0711Ka String[] strArr) throws RemoteException {
        this.mReal.dumpAsync(fileDescriptor, strArr);
    }

    @Override // android.os.IBinder
    @InterfaceC0711Ka
    public String getInterfaceDescriptor() {
        return this.mReal.getInterfaceDescriptor();
    }

    @Override // android.os.IBinder
    public boolean isBinderAlive() {
        return this.mReal.isBinderAlive();
    }

    @Override // android.os.IBinder
    public void linkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) throws RemoteException {
        this.mReal.linkToDeath(deathRecipient, i);
    }

    @Override // android.os.IBinder
    public boolean pingBinder() {
        return this.mReal.pingBinder();
    }

    @Override // android.os.IBinder
    @InterfaceC0711Ka
    public IInterface queryLocalInterface(@InterfaceC1485da String str) {
        if (!GMS_BROKER_DESCRIPTOR.equals(str)) {
            return null;
        }
        try {
            return createJavaLevelProxy();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.IBinder
    public boolean transact(int i, @InterfaceC1485da Parcel parcel, @InterfaceC0711Ka Parcel parcel2, int i2) {
        parcel.dataSize();
        String hostPkg = BlackBoxCore.getHostPkg();
        String str = this.mGuestPackage;
        if (str != null && hostPkg != null && !str.equals(hostPkg)) {
            try {
                Parcel parcelRewriteSafeParcelField4 = rewriteSafeParcelField4(parcel, hostPkg);
                if (parcelRewriteSafeParcelField4 == null) {
                    parcelRewriteSafeParcelField4 = rawScanAndRewrite(parcel, hostPkg);
                }
                if (parcelRewriteSafeParcelField4 == null) {
                    parcelRewriteSafeParcelField4 = fullScanAndRewrite(parcel, hostPkg);
                }
                if (parcelRewriteSafeParcelField4 != null) {
                    try {
                        return this.mReal.transact(i, parcelRewriteSafeParcelField4, parcel2, i2);
                    } finally {
                        parcelRewriteSafeParcelField4.recycle();
                    }
                }
                parcel.dataSize();
            } catch (Exception unused) {
            }
        }
        parcel.setDataPosition(0);
        return this.mReal.transact(i, parcel, parcel2, i2);
    }

    @Override // android.os.IBinder
    public boolean unlinkToDeath(@InterfaceC1485da IBinder.DeathRecipient deathRecipient, int i) {
        return this.mReal.unlinkToDeath(deathRecipient, i);
    }
}
