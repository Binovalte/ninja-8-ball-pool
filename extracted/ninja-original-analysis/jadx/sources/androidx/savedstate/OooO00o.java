package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.OooOO0O;
import com.ninja.engine.C1167Xf;
import com.ninja.engine.C1363bo;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O0O000O;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSavedStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateRegistry.kt\nandroidx/savedstate/SavedStateRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
@SuppressLint({"RestrictedApi"})
public final class OooO00o {

    @InterfaceC1993ka
    public static final OooO0O0 OooO0oO = new OooO0O0(null);

    @InterfaceC1993ka
    @Deprecated
    public static final String OooO0oo = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    public boolean OooO0O0;

    @InterfaceC0687Ja
    public Bundle OooO0OO;
    public boolean OooO0Oo;

    @InterfaceC0687Ja
    public Recreator.OooO0O0 OooO0o0;

    @InterfaceC1993ka
    public final C1363bo<String, OooO0OO> OooO00o = new C1363bo<>();
    public boolean OooO0o = true;

    /* JADX INFO: renamed from: androidx.savedstate.OooO00o$OooO00o, reason: collision with other inner class name */
    public interface InterfaceC0034OooO00o {
        void OooO00o(@InterfaceC1993ka InterfaceC1909jo interfaceC1909jo);
    }

    public static final class OooO0O0 {
        public OooO0O0() {
        }

        public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public interface OooO0OO {
        @InterfaceC1993ka
        Bundle OooO00o();
    }

    public static final void OooO0o(OooO00o oooO00o, O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o2) {
        boolean z;
        C4897ooooo0.OooOOOo(oooO00o, "this$0");
        C4897ooooo0.OooOOOo(o0o000o, "<anonymous parameter 0>");
        C4897ooooo0.OooOOOo(oooO00o2, C5090ra.o00000O);
        if (oooO00o2 == AbstractC0265OooO0oo.OooO00o.ON_START) {
            z = true;
        } else if (oooO00o2 != AbstractC0265OooO0oo.OooO00o.ON_STOP) {
            return;
        } else {
            z = false;
        }
        oooO00o.OooO0o = z;
    }

    @InterfaceC5202t0
    public final void OooO(@InterfaceC1993ka Bundle bundle) {
        C4897ooooo0.OooOOOo(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.OooO0OO;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C1363bo<String, OooO0OO>.C1364OooO0Oo c1364OooO0OoOooO0Oo = this.OooO00o.OooO0Oo();
        C4897ooooo0.OooOOOO(c1364OooO0OoOooO0Oo, "this.components.iteratorWithAdditions()");
        while (c1364OooO0OoOooO0Oo.hasNext()) {
            Map.Entry next = c1364OooO0OoOooO0Oo.next();
            bundle2.putBundle((String) next.getKey(), ((OooO0OO) next.getValue()).OooO00o());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle(OooO0oo, bundle2);
    }

    @InterfaceC0687Ja
    @InterfaceC5202t0
    public final Bundle OooO0O0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        if (!this.OooO0Oo) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.OooO0OO;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.OooO0OO;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.OooO0OO;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.OooO0OO = null;
        }
        return bundle2;
    }

    @InterfaceC0687Ja
    public final OooO0OO OooO0OO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        for (Map.Entry<String, OooO0OO> entry : this.OooO00o) {
            C4897ooooo0.OooOOOO(entry, "components");
            String key = entry.getKey();
            OooO0OO value = entry.getValue();
            if (C4897ooooo0.OooO0oO(key, str)) {
                return value;
            }
        }
        return null;
    }

    public final boolean OooO0Oo() {
        return this.OooO0o;
    }

    @InterfaceC5202t0
    public final boolean OooO0o0() {
        return this.OooO0Oo;
    }

    @InterfaceC5202t0
    public final void OooO0oO(@InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo) {
        C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "lifecycle");
        if (!(!this.OooO0O0)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        abstractC0265OooO0oo.OooO00o(new OooOO0O() { // from class: com.ninja.engine.ho
            @Override // androidx.lifecycle.OooOO0O
            public final void OooO0Oo(O0O000O o0o000o, AbstractC0265OooO0oo.OooO00o oooO00o) {
                androidx.savedstate.OooO00o.OooO0o(this.OooOOoo, o0o000o, oooO00o);
            }
        });
        this.OooO0O0 = true;
    }

    @InterfaceC5202t0
    public final void OooO0oo(@InterfaceC0687Ja Bundle bundle) {
        if (!this.OooO0O0) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!this.OooO0Oo)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        this.OooO0OO = bundle != null ? bundle.getBundle(OooO0oo) : null;
        this.OooO0Oo = true;
    }

    @InterfaceC5202t0
    public final void OooOO0(@InterfaceC1993ka String str, @InterfaceC1993ka OooO0OO oooO0OO) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(oooO0OO, "provider");
        if (this.OooO00o.OooO0oO(str, oooO0OO) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    @InterfaceC5202t0
    public final void OooOO0O(@InterfaceC1993ka Class<? extends InterfaceC0034OooO00o> cls) {
        C4897ooooo0.OooOOOo(cls, "clazz");
        if (!this.OooO0o) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        Recreator.OooO0O0 oooO0O0 = this.OooO0o0;
        if (oooO0O0 == null) {
            oooO0O0 = new Recreator.OooO0O0(this);
        }
        this.OooO0o0 = oooO0O0;
        try {
            cls.getDeclaredConstructor(null);
            Recreator.OooO0O0 oooO0O1 = this.OooO0o0;
            if (oooO0O1 != null) {
                String name = cls.getName();
                C4897ooooo0.OooOOOO(name, "clazz.name");
                oooO0O1.OooO0O0(name);
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public final void OooOO0o(boolean z) {
        this.OooO0o = z;
    }

    @InterfaceC5202t0
    public final void OooOOO0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        this.OooO00o.OooO0oo(str);
    }
}
