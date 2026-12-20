package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.OooOO0O;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.O0O000O;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/savedstate/Recreator;", "Landroidx/lifecycle/OooOO0O;", "Lcom/ninja/engine/jo;", "owner", "<init>", "(Lcom/ninja/engine/jo;)V", "Lcom/ninja/engine/O0O000O;", ExecutorServiceC4317oo0o0OOO.OooOo00, "Landroidx/lifecycle/OooO0oo$OooO00o;", C5090ra.o00000O, "Lcom/ninja/engine/hE;", "OooO0Oo", "(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V", "", "className", "OooO0o0", "(Ljava/lang/String;)V", "OooOOoo", "Lcom/ninja/engine/jo;", "OooOo00", "OooO00o", "OooO0O0", "savedstate_release"}, k = 1, mv = {1, 8, 0})
public final class Recreator implements OooOO0O {

    @InterfaceC1993ka
    public static final String OooOo0 = "classes_to_restore";

    @InterfaceC1993ka
    public static final String OooOo0O = "androidx.savedstate.Restarter";

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final InterfaceC1909jo owner;

    public static final class OooO0O0 implements OooO00o.OooO0OO {

        @InterfaceC1993ka
        public final Set<String> OooO00o;

        public OooO0O0(@InterfaceC1993ka OooO00o oooO00o) {
            C4897ooooo0.OooOOOo(oooO00o, "registry");
            this.OooO00o = new LinkedHashSet();
            oooO00o.OooOO0(Recreator.OooOo0O, this);
        }

        @Override // androidx.savedstate.OooO00o.OooO0OO
        @InterfaceC1993ka
        public Bundle OooO00o() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(Recreator.OooOo0, new ArrayList<>(this.OooO00o));
            return bundle;
        }

        public final void OooO0O0(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "className");
            this.OooO00o.add(str);
        }
    }

    public Recreator(@InterfaceC1993ka InterfaceC1909jo interfaceC1909jo) {
        C4897ooooo0.OooOOOo(interfaceC1909jo, "owner");
        this.owner = interfaceC1909jo;
    }

    @Override // androidx.lifecycle.OooOO0O
    public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
        C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
        C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
        if (event != AbstractC0265OooO0oo.OooO00o.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.OooO00o().OooO0Oo(this);
        Bundle bundleOooO0O0 = this.owner.OooOo().OooO0O0(OooOo0O);
        if (bundleOooO0O0 == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleOooO0O0.getStringArrayList(OooOo0);
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            OooO0o0(it.next());
        }
    }

    public final void OooO0o0(String className) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(className, false, Recreator.class.getClassLoader()).asSubclass(OooO00o.InterfaceC0034OooO00o.class);
            C4897ooooo0.OooOOOO(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    C4897ooooo0.OooOOOO(objNewInstance, "{\n                constr…wInstance()\n            }");
                    ((OooO00o.InterfaceC0034OooO00o) objNewInstance).OooO00o(this.owner);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to instantiate " + className, e);
                }
            } catch (NoSuchMethodException e2) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
            }
        } catch (ClassNotFoundException e3) {
            throw new RuntimeException("Class " + className + " wasn't found", e3);
        }
    }
}
