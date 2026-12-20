package androidx.lifecycle;

import android.os.Bundle;
import com.ninja.engine.AbstractC5596zG;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5090ra;
import com.ninja.engine.ExecutorServiceC4317oo0o0OOO;
import com.ninja.engine.FG;
import com.ninja.engine.GG;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1909jo;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.O0O000O;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    @InterfaceC1993ka
    public static final LegacySavedStateHandleController OooO00o = new LegacySavedStateHandleController();

    @InterfaceC1993ka
    public static final String OooO0O0 = "androidx.lifecycle.savedstate.vm.tag";

    public static final class OooO00o implements androidx.savedstate.OooO00o.InterfaceC0034OooO00o {
        @Override // androidx.savedstate.OooO00o.InterfaceC0034OooO00o
        public void OooO00o(@InterfaceC1993ka InterfaceC1909jo interfaceC1909jo) {
            C4897ooooo0.OooOOOo(interfaceC1909jo, "owner");
            if (!(interfaceC1909jo instanceof GG)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
            }
            FG fgOooOo00 = ((GG) interfaceC1909jo).OooOo00();
            androidx.savedstate.OooO00o oooO00oOooOo = interfaceC1909jo.OooOo();
            Iterator<String> it = fgOooOo00.OooO0OO().iterator();
            while (it.hasNext()) {
                AbstractC5596zG abstractC5596zGOooO0O0 = fgOooOo00.OooO0O0(it.next());
                C4897ooooo0.OooOOO0(abstractC5596zGOooO0O0);
                LegacySavedStateHandleController.OooO00o(abstractC5596zGOooO0O0, oooO00oOooOo, interfaceC1909jo.OooO00o());
            }
            if (!fgOooOo00.OooO0OO().isEmpty()) {
                oooO00oOooOo.OooOO0O(OooO00o.class);
            }
        }
    }

    @InterfaceC4832oooo000O
    public static final void OooO00o(@InterfaceC1993ka AbstractC5596zG abstractC5596zG, @InterfaceC1993ka androidx.savedstate.OooO00o oooO00o, @InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo) {
        C4897ooooo0.OooOOOo(abstractC5596zG, "viewModel");
        C4897ooooo0.OooOOOo(oooO00o, "registry");
        C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) abstractC5596zG.OooO0Oo("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.getIsAttached()) {
            return;
        }
        savedStateHandleController.OooO0o0(oooO00o, abstractC0265OooO0oo);
        OooO00o.OooO0OO(oooO00o, abstractC0265OooO0oo);
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final SavedStateHandleController OooO0O0(@InterfaceC1993ka androidx.savedstate.OooO00o oooO00o, @InterfaceC1993ka AbstractC0265OooO0oo abstractC0265OooO0oo, @InterfaceC0687Ja String str, @InterfaceC0687Ja Bundle bundle) {
        C4897ooooo0.OooOOOo(oooO00o, "registry");
        C4897ooooo0.OooOOOo(abstractC0265OooO0oo, "lifecycle");
        C4897ooooo0.OooOOO0(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C0269OooOOo.OooO0o.OooO00o(oooO00o.OooO0O0(str), bundle));
        savedStateHandleController.OooO0o0(oooO00o, abstractC0265OooO0oo);
        OooO00o.OooO0OO(oooO00o, abstractC0265OooO0oo);
        return savedStateHandleController;
    }

    public final void OooO0OO(final androidx.savedstate.OooO00o oooO00o, final AbstractC0265OooO0oo abstractC0265OooO0oo) {
        AbstractC0265OooO0oo.OooO0O0 OooO0O1 = abstractC0265OooO0oo.OooO0O0();
        if (OooO0O1 == AbstractC0265OooO0oo.OooO0O0.INITIALIZED || OooO0O1.OooO0Oo(AbstractC0265OooO0oo.OooO0O0.STARTED)) {
            oooO00o.OooOO0O(OooO00o.class);
        } else {
            abstractC0265OooO0oo.OooO00o(new OooOO0O() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.OooOO0O
                public void OooO0Oo(@InterfaceC1993ka O0O000O source, @InterfaceC1993ka AbstractC0265OooO0oo.OooO00o event) {
                    C4897ooooo0.OooOOOo(source, ExecutorServiceC4317oo0o0OOO.OooOo00);
                    C4897ooooo0.OooOOOo(event, C5090ra.o00000O);
                    if (event == AbstractC0265OooO0oo.OooO00o.ON_START) {
                        abstractC0265OooO0oo.OooO0Oo(this);
                        oooO00o.OooOO0O(LegacySavedStateHandleController.OooO00o.class);
                    }
                }
            });
        }
    }
}
