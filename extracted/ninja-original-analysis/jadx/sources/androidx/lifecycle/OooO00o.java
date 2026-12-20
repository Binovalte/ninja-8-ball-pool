package androidx.lifecycle;

import android.os.Bundle;
import com.ninja.engine.AbstractC3378oO0o0o0;
import com.ninja.engine.AbstractC5596zG;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC1993ka;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooO00o extends C0274OooOo0O.C0275OooO0Oo implements C0274OooOo0O.OooO0O0 {

    @InterfaceC1993ka
    public static final String OooO0o = "androidx.lifecycle.savedstate.vm.tag";

    @InterfaceC1993ka
    public static final C0014OooO00o OooO0o0 = new C0014OooO00o(null);

    @InterfaceC0687Ja
    public androidx.savedstate.OooO00o OooO0O0;

    @InterfaceC0687Ja
    public AbstractC0265OooO0oo OooO0OO;

    @InterfaceC0687Ja
    public Bundle OooO0Oo;

    /* JADX INFO: renamed from: androidx.lifecycle.OooO00o$OooO00o, reason: collision with other inner class name */
    public static final class C0014OooO00o {
        public C0014OooO00o() {
        }

        public /* synthetic */ C0014OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public OooO00o() {
    }

    private final <T extends AbstractC5596zG> T OooO0Oo(String str, Class<T> cls) {
        androidx.savedstate.OooO00o oooO00o = this.OooO0O0;
        C4897ooooo0.OooOOO0(oooO00o);
        AbstractC0265OooO0oo abstractC0265OooO0oo = this.OooO0OO;
        C4897ooooo0.OooOOO0(abstractC0265OooO0oo);
        SavedStateHandleController savedStateHandleControllerOooO0O0 = LegacySavedStateHandleController.OooO0O0(oooO00o, abstractC0265OooO0oo, str, this.OooO0Oo);
        T t = (T) OooO0o0(str, cls, savedStateHandleControllerOooO0O0.getHandle());
        t.OooO0o("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerOooO0O0);
        return t;
    }

    @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
    @InterfaceC1993ka
    public <T extends AbstractC5596zG> T OooO00o(@InterfaceC1993ka Class<T> cls) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (this.OooO0OO != null) {
            return (T) OooO0Oo(canonicalName, cls);
        }
        throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
    @InterfaceC1993ka
    public <T extends AbstractC5596zG> T OooO0O0(@InterfaceC1993ka Class<T> cls, @InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
        C4897ooooo0.OooOOOo(cls, "modelClass");
        C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "extras");
        String str = (String) abstractC3378oO0o0o0.OooO00o(C0274OooOo0O.OooO0OO.OooO0Oo);
        if (str != null) {
            return this.OooO0O0 != null ? (T) OooO0Oo(str, cls) : (T) OooO0o0(str, cls, C0271OooOOoo.OooO00o(abstractC3378oO0o0o0));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.C0274OooOo0O.C0275OooO0Oo
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void OooO0OO(@InterfaceC1993ka AbstractC5596zG abstractC5596zG) {
        C4897ooooo0.OooOOOo(abstractC5596zG, "viewModel");
        androidx.savedstate.OooO00o oooO00o = this.OooO0O0;
        if (oooO00o != null) {
            C4897ooooo0.OooOOO0(oooO00o);
            AbstractC0265OooO0oo abstractC0265OooO0oo = this.OooO0OO;
            C4897ooooo0.OooOOO0(abstractC0265OooO0oo);
            LegacySavedStateHandleController.OooO00o(abstractC5596zG, oooO00o, abstractC0265OooO0oo);
        }
    }

    @InterfaceC1993ka
    public abstract <T extends AbstractC5596zG> T OooO0o0(@InterfaceC1993ka String str, @InterfaceC1993ka Class<T> cls, @InterfaceC1993ka C0269OooOOo c0269OooOOo);

    public OooO00o(@InterfaceC1993ka InterfaceC1909jo interfaceC1909jo, @InterfaceC0687Ja Bundle bundle) {
        C4897ooooo0.OooOOOo(interfaceC1909jo, "owner");
        this.OooO0O0 = interfaceC1909jo.OooOo();
        this.OooO0OO = interfaceC1909jo.OooO00o();
        this.OooO0Oo = bundle;
    }
}
