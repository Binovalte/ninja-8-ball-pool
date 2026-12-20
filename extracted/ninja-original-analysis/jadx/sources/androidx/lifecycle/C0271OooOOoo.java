package androidx.lifecycle;

import android.os.Bundle;
import com.ninja.engine.AbstractC3378oO0o0o0;
import com.ninja.engine.C1637fo;
import com.ninja.engine.C1709go;
import com.ninja.engine.C1906jl;
import com.ninja.engine.C4625ooOo0oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.GG;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4234oo0OO00;
import com.ninja.engine.InterfaceC4816oooOoo0;
import com.ninja.engine.InterfaceC4821oooOooO0;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O000OO0O;

/* JADX INFO: renamed from: androidx.lifecycle.OooOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,225:1\n1#2:226\n31#3:227\n63#3,2:228\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n*L\n109#1:227\n110#1:228,2\n*E\n"})
@InterfaceC4821oooOooO0(name = "SavedStateHandleSupport")
public final class C0271OooOOoo {

    @InterfaceC1993ka
    public static final String OooO00o = "androidx.lifecycle.internal.SavedStateHandlesVM";

    @InterfaceC1993ka
    public static final String OooO0O0 = "androidx.lifecycle.internal.SavedStateHandlesProvider";

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final AbstractC3378oO0o0o0.OooO0O0<InterfaceC1909jo> OooO0OO = new OooO0O0();

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final AbstractC3378oO0o0o0.OooO0O0<GG> OooO0Oo = new OooO0OO();

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final AbstractC3378oO0o0o0.OooO0O0<Bundle> OooO0o0 = new OooO00o();

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOoo$OooO00o */
    public static final class OooO00o implements AbstractC3378oO0o0o0.OooO0O0<Bundle> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOoo$OooO0O0 */
    public static final class OooO0O0 implements AbstractC3378oO0o0o0.OooO0O0<InterfaceC1909jo> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOoo$OooO0OO */
    public static final class OooO0OO implements AbstractC3378oO0o0o0.OooO0O0<GG> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOoo$OooO0Oo, reason: case insensitive filesystem */
    public static final class C0272OooO0Oo extends O000OO0O implements InterfaceC4234oo0OO00<AbstractC3378oO0o0o0, C1709go> {
        public static final C0272OooO0Oo OooOo00 = new C0272OooO0Oo();

        public C0272OooO0Oo() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C1709go OooOoO(@InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
            C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "$this$initializer");
            return new C1709go();
        }
    }

    @InterfaceC1993ka
    @InterfaceC5202t0
    public static final C0269OooOOo OooO00o(@InterfaceC1993ka AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
        C4897ooooo0.OooOOOo(abstractC3378oO0o0o0, "<this>");
        InterfaceC1909jo interfaceC1909jo = (InterfaceC1909jo) abstractC3378oO0o0o0.OooO00o(OooO0OO);
        if (interfaceC1909jo == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        GG gg = (GG) abstractC3378oO0o0o0.OooO00o(OooO0Oo);
        if (gg == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC3378oO0o0o0.OooO00o(OooO0o0);
        String str = (String) abstractC3378oO0o0o0.OooO00o(C0274OooOo0O.OooO0OO.OooO0Oo);
        if (str != null) {
            return OooO0O0(interfaceC1909jo, gg, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    public static final C0269OooOOo OooO0O0(InterfaceC1909jo interfaceC1909jo, GG gg, String str, Bundle bundle) {
        C1637fo c1637foOooO0Oo = OooO0Oo(interfaceC1909jo);
        C1709go c1709goOooO0o0 = OooO0o0(gg);
        C0269OooOOo c0269OooOOo = c1709goOooO0o0.OooO0oO().get(str);
        if (c0269OooOOo != null) {
            return c0269OooOOo;
        }
        C0269OooOOo c0269OooOOoOooO00o = C0269OooOOo.OooO0o.OooO00o(c1637foOooO0Oo.OooO0O0(str), bundle);
        c1709goOooO0o0.OooO0oO().put(str, c0269OooOOoOooO00o);
        return c0269OooOOoOooO00o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5202t0
    public static final <T extends InterfaceC1909jo & GG> void OooO0OO(@InterfaceC1993ka T t) {
        C4897ooooo0.OooOOOo(t, "<this>");
        AbstractC0265OooO0oo.OooO0O0 OooO0O1 = t.OooO00o().OooO0O0();
        if (OooO0O1 != AbstractC0265OooO0oo.OooO0O0.INITIALIZED && OooO0O1 != AbstractC0265OooO0oo.OooO0O0.CREATED) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (t.OooOo().OooO0OO(OooO0O0) == null) {
            C1637fo c1637fo = new C1637fo(t.OooOo(), t);
            t.OooOo().OooOO0(OooO0O0, c1637fo);
            t.OooO00o().OooO00o(new SavedStateHandleAttacher(c1637fo));
        }
    }

    @InterfaceC1993ka
    public static final C1637fo OooO0Oo(@InterfaceC1993ka InterfaceC1909jo interfaceC1909jo) {
        C4897ooooo0.OooOOOo(interfaceC1909jo, "<this>");
        androidx.savedstate.OooO00o.OooO0OO OooO0OO2 = interfaceC1909jo.OooOo().OooO0OO(OooO0O0);
        C1637fo c1637fo = OooO0OO2 instanceof C1637fo ? (C1637fo) OooO0OO2 : null;
        if (c1637fo != null) {
            return c1637fo;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    @InterfaceC1993ka
    public static final C1709go OooO0o0(@InterfaceC1993ka GG gg) {
        C4897ooooo0.OooOOOo(gg, "<this>");
        C4625ooOo0oo c4625ooOo0oo = new C4625ooOo0oo();
        c4625ooOo0oo.OooO00o(C1906jl.OooO0Oo(C1709go.class), C0272OooO0Oo.OooOo00);
        return (C1709go) new C0274OooOo0O(gg, c4625ooOo0oo.OooO0O0()).OooO0O0(OooO00o, C1709go.class);
    }
}
