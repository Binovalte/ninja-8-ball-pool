package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import com.ninja.engine.AbstractC3378oO0o0o0;
import com.ninja.engine.AbstractC5596zG;
import com.ninja.engine.C1167Xf;
import com.ninja.engine.C2009ko;
import com.ninja.engine.C2354o000oooO;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC1993ka;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class OooOo00 extends C0274OooOo0O.C0275OooO0Oo implements C0274OooOo0O.OooO0O0 {

    @InterfaceC0687Ja
    public Application OooO0O0;

    @InterfaceC1993ka
    public final C0274OooOo0O.OooO0O0 OooO0OO;

    @InterfaceC0687Ja
    public Bundle OooO0Oo;

    @InterfaceC0687Ja
    public androidx.savedstate.OooO00o OooO0o;

    @InterfaceC0687Ja
    public AbstractC0265OooO0oo OooO0o0;

    public OooOo00() {
        this.OooO0OO = new C0274OooOo0O.OooO00o();
    }

    @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
    @InterfaceC1993ka
    public <T extends AbstractC5596zG> T OooO00o(@InterfaceC1993ka Class<T> cls) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) OooO0Oo(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
    @InterfaceC1993ka
    public <T extends AbstractC5596zG> T OooO0O0(@InterfaceC1993ka Class<T> cls, @InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "extras");
        String str = (String) abstractC3378oO0o0o0.OooO00o(C0274OooOo0O.OooO0OO.OooO0Oo);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (abstractC3378oO0o0o0.OooO00o(C0271OooOOoo.OooO0OO) == null || abstractC3378oO0o0o0.OooO00o(C0271OooOOoo.OooO0Oo) == null) {
            if (this.OooO0o0 != null) {
                return (T) OooO0Oo(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) abstractC3378oO0o0o0.OooO00o(C0274OooOo0O.OooO00o.OooO);
        boolean zIsAssignableFrom = C2354o000oooO.class.isAssignableFrom(cls);
        Constructor constructorOooO0OO = C2009ko.OooO0OO(cls, (!zIsAssignableFrom || application == null) ? C2009ko.OooO0O0 : C2009ko.OooO00o);
        if (constructorOooO0OO == null) {
            return (T) this.OooO0OO.OooO0O0(cls, abstractC3378oO0o0o0);
        }
        return (!zIsAssignableFrom || application == null) ? (T) C2009ko.OooO0Oo(cls, constructorOooO0OO, C0271OooOOoo.OooO00o(abstractC3378oO0o0o0)) : (T) C2009ko.OooO0Oo(cls, constructorOooO0OO, application, C0271OooOOoo.OooO00o(abstractC3378oO0o0o0));
    }

    @Override // androidx.lifecycle.C0274OooOo0O.C0275OooO0Oo
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooO0OO(@InterfaceC1993ka AbstractC5596zG abstractC5596zG) {
        C4897ooooo0.OooOOOo(abstractC5596zG, "viewModel");
        if (this.OooO0o0 != null) {
            androidx.savedstate.OooO00o oooO00o = this.OooO0o;
            C4897ooooo0.OooOOO0(oooO00o);
            AbstractC0265OooO0oo abstractC0265OooO0oo = this.OooO0o0;
            C4897ooooo0.OooOOO0(abstractC0265OooO0oo);
            LegacySavedStateHandleController.OooO00o(abstractC5596zG, oooO00o, abstractC0265OooO0oo);
        }
    }

    @InterfaceC1993ka
    public final <T extends AbstractC5596zG> T OooO0Oo(@InterfaceC1993ka String str, @InterfaceC1993ka Class<T> cls) {
        T t;
        Application application;
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(cls, "modelClass");
        AbstractC0265OooO0oo abstractC0265OooO0oo = this.OooO0o0;
        if (abstractC0265OooO0oo == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = C2354o000oooO.class.isAssignableFrom(cls);
        Constructor constructorOooO0OO = C2009ko.OooO0OO(cls, (!zIsAssignableFrom || this.OooO0O0 == null) ? C2009ko.OooO0O0 : C2009ko.OooO00o);
        if (constructorOooO0OO == null) {
            return this.OooO0O0 != null ? (T) this.OooO0OO.OooO00o(cls) : (T) C0274OooOo0O.OooO0OO.OooO0O0.OooO00o().OooO00o(cls);
        }
        androidx.savedstate.OooO00o oooO00o = this.OooO0o;
        C4897ooooo0.OooOOO0(oooO00o);
        SavedStateHandleController savedStateHandleControllerOooO0O0 = LegacySavedStateHandleController.OooO0O0(oooO00o, abstractC0265OooO0oo, str, this.OooO0Oo);
        if (!zIsAssignableFrom || (application = this.OooO0O0) == null) {
            t = (T) C2009ko.OooO0Oo(cls, constructorOooO0OO, savedStateHandleControllerOooO0O0.getHandle());
        } else {
            C4897ooooo0.OooOOO0(application);
            t = (T) C2009ko.OooO0Oo(cls, constructorOooO0OO, application, savedStateHandleControllerOooO0O0.getHandle());
        }
        t.OooO0o("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerOooO0O0);
        return t;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OooOo00(@InterfaceC0687Ja Application application, @InterfaceC1993ka InterfaceC1909jo interfaceC1909jo) {
        this(application, interfaceC1909jo, null);
        C4897ooooo0.OooOOOo(interfaceC1909jo, "owner");
    }

    @SuppressLint({"LambdaLast"})
    public OooOo00(@InterfaceC0687Ja Application application, @InterfaceC1993ka InterfaceC1909jo interfaceC1909jo, @InterfaceC0687Ja Bundle bundle) {
        C4897ooooo0.OooOOOo(interfaceC1909jo, "owner");
        this.OooO0o = interfaceC1909jo.OooOo();
        this.OooO0o0 = interfaceC1909jo.OooO00o();
        this.OooO0Oo = bundle;
        this.OooO0O0 = application;
        this.OooO0OO = application != null ? C0274OooOo0O.OooO00o.OooO0o.OooO0O0(application) : new C0274OooOo0O.OooO00o();
    }
}
