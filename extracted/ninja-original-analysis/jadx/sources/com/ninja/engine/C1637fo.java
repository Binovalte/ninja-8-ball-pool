package com.ninja.engine;

import android.os.Bundle;
import androidx.lifecycle.C0269OooOOo;
import androidx.lifecycle.C0271OooOOoo;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.fo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n215#2,2:226\n1#3:228\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandlesProvider\n*L\n146#1:226,2\n*E\n"})
public final class C1637fo implements androidx.savedstate.OooO00o.OooO0OO {

    @InterfaceC1993ka
    public final androidx.savedstate.OooO00o OooO00o;
    public boolean OooO0O0;

    @InterfaceC0687Ja
    public Bundle OooO0OO;

    @InterfaceC1993ka
    public final O00O0O0 OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.fo$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<C1709go> {
        public final /* synthetic */ GG OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(GG gg) {
            super(0);
            this.OooOo00 = gg;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C1709go OooOO0O() {
            return C0271OooOOoo.OooO0o0(this.OooOo00);
        }
    }

    public C1637fo(@InterfaceC1993ka androidx.savedstate.OooO00o oooO00o, @InterfaceC1993ka GG gg) {
        C4897ooooo0.OooOOOo(oooO00o, "savedStateRegistry");
        C4897ooooo0.OooOOOo(gg, "viewModelStoreOwner");
        this.OooO00o = oooO00o;
        this.OooO0Oo = O00Oo000.OooO00o(new OooO00o(gg));
    }

    @Override // androidx.savedstate.OooO00o.OooO0OO
    @InterfaceC1993ka
    public Bundle OooO00o() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.OooO0OO;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry<String, C0269OooOOo> entry : OooO0OO().OooO0oO().entrySet()) {
            String key = entry.getKey();
            Bundle bundleOooO00o = entry.getValue().OooOOOO().OooO00o();
            if (!C4897ooooo0.OooO0oO(bundleOooO00o, Bundle.EMPTY)) {
                bundle.putBundle(key, bundleOooO00o);
            }
        }
        this.OooO0O0 = false;
        return bundle;
    }

    @InterfaceC0687Ja
    public final Bundle OooO0O0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        OooO0Oo();
        Bundle bundle = this.OooO0OO;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.OooO0OO;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.OooO0OO;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.OooO0OO = null;
        }
        return bundle2;
    }

    public final C1709go OooO0OO() {
        return (C1709go) this.OooO0Oo.getValue();
    }

    public final void OooO0Oo() {
        if (this.OooO0O0) {
            return;
        }
        Bundle bundleOooO0O0 = this.OooO00o.OooO0O0(C0271OooOOoo.OooO0O0);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.OooO0OO;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleOooO0O0 != null) {
            bundle.putAll(bundleOooO0O0);
        }
        this.OooO0OO = bundle;
        this.OooO0O0 = true;
        OooO0OO();
    }
}
