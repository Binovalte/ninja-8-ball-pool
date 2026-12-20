package androidx.core.app;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@InterfaceC1300am(api = 28)
public class CoreComponentFactory extends AppComponentFactory {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public interface OooO00o {
        Object OooO00o();
    }

    public static <T> T OooO00o(T t) {
        T t2;
        return (!(t instanceof OooO00o) || (t2 = (T) ((OooO00o) t).OooO00o()) == null) ? t : t2;
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public Activity instantiateActivity(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (Activity) OooO00o(super.instantiateActivity(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public Application instantiateApplication(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (Application) OooO00o(super.instantiateApplication(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public ContentProvider instantiateProvider(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (ContentProvider) OooO00o(super.instantiateProvider(classLoader, str));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public BroadcastReceiver instantiateReceiver(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (BroadcastReceiver) OooO00o(super.instantiateReceiver(classLoader, str, intent));
    }

    @Override // android.app.AppComponentFactory
    @InterfaceC1485da
    public Service instantiateService(@InterfaceC1485da ClassLoader classLoader, @InterfaceC1485da String str, @InterfaceC0711Ka Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        return (Service) OooO00o(super.instantiateService(classLoader, str, intent));
    }
}
