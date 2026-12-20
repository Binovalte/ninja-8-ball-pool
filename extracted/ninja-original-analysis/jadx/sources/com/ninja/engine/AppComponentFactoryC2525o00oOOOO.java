package com.ninja.engine;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import androidx.core.app.CoreComponentFactory;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.ninja.engine.o00oOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(28)
public class AppComponentFactoryC2525o00oOOOO extends AppComponentFactory {
    @InterfaceC1485da
    public Activity OooO00o(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        try {
            return (Activity) Class.forName(str, false, classLoader).asSubclass(Activity.class).getDeclaredConstructor(null).newInstance(null);
        } catch (NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Couldn't call constructor", e);
        }
    }

    @InterfaceC1485da
    public Application OooO0O0(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        try {
            return (Application) Class.forName(str, false, classLoader).asSubclass(Application.class).getDeclaredConstructor(null).newInstance(null);
        } catch (NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Couldn't call constructor", e);
        }
    }

    @InterfaceC1485da
    public ContentProvider OooO0OO(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        try {
            return (ContentProvider) Class.forName(str, false, classLoader).asSubclass(ContentProvider.class).getDeclaredConstructor(null).newInstance(null);
        } catch (NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Couldn't call constructor", e);
        }
    }

    @InterfaceC1485da
    public BroadcastReceiver OooO0Oo(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        try {
            return (BroadcastReceiver) Class.forName(str, false, classLoader).asSubclass(BroadcastReceiver.class).getDeclaredConstructor(null).newInstance(null);
        } catch (NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Couldn't call constructor", e);
        }
    }

    @InterfaceC1485da
    public Service OooO0o0(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        try {
            return (Service) Class.forName(str, false, classLoader).asSubclass(Service.class).getDeclaredConstructor(null).newInstance(null);
        } catch (NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException("Couldn't call constructor", e);
        }
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public final Activity instantiateActivity(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (Activity) CoreComponentFactory.OooO00o(OooO00o(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public final Application instantiateApplication(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (Application) CoreComponentFactory.OooO00o(OooO0O0(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public final ContentProvider instantiateProvider(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (ContentProvider) CoreComponentFactory.OooO00o(OooO0OO(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public final BroadcastReceiver instantiateReceiver(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (BroadcastReceiver) CoreComponentFactory.OooO00o(OooO0Oo(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public final Service instantiateService(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (Service) CoreComponentFactory.OooO00o(OooO0o0(classLoader, str, intent));
    }
}
