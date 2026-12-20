package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class OooO0o {

    @InterfaceC1485da
    public final CopyOnWriteArrayList<OooO00o> OooO00o = new CopyOnWriteArrayList<>();

    @InterfaceC1485da
    public final FragmentManager OooO0O0;

    public static final class OooO00o {

        @InterfaceC1485da
        public final FragmentManager.OooOOO0 OooO00o;
        public final boolean OooO0O0;

        public OooO00o(@InterfaceC1485da FragmentManager.OooOOO0 oooOOO0, boolean z) {
            this.OooO00o = oooOOO0;
            this.OooO0O0 = z;
        }
    }

    public OooO0o(@InterfaceC1485da FragmentManager fragmentManager) {
        this.OooO0O0 = fragmentManager;
    }

    public void OooO(@InterfaceC1485da Fragment fragment, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO(this.OooO0O0, fragment);
            }
        }
    }

    public void OooO00o(@InterfaceC1485da Fragment fragment, @InterfaceC0711Ka Bundle bundle, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO00o(fragment, bundle, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO00o(this.OooO0O0, fragment, bundle);
            }
        }
    }

    public void OooO0O0(@InterfaceC1485da Fragment fragment, boolean z) {
        Context contextOooOOO0 = this.OooO0O0.o00000OO().OooOOO0();
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO0O0(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO0O0(this.OooO0O0, fragment, contextOooOOO0);
            }
        }
    }

    public void OooO0OO(@InterfaceC1485da Fragment fragment, @InterfaceC0711Ka Bundle bundle, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO0OO(fragment, bundle, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO0OO(this.OooO0O0, fragment, bundle);
            }
        }
    }

    public void OooO0Oo(@InterfaceC1485da Fragment fragment, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO0Oo(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO0Oo(this.OooO0O0, fragment);
            }
        }
    }

    public void OooO0o(@InterfaceC1485da Fragment fragment, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO0o(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO0o(this.OooO0O0, fragment);
            }
        }
    }

    public void OooO0o0(@InterfaceC1485da Fragment fragment, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO0o0(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO0o0(this.OooO0O0, fragment);
            }
        }
    }

    public void OooO0oO(@InterfaceC1485da Fragment fragment, boolean z) {
        Context contextOooOOO0 = this.OooO0O0.o00000OO().OooOOO0();
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO0oO(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO0oO(this.OooO0O0, fragment, contextOooOOO0);
            }
        }
    }

    public void OooO0oo(@InterfaceC1485da Fragment fragment, @InterfaceC0711Ka Bundle bundle, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooO0oo(fragment, bundle, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooO0oo(this.OooO0O0, fragment, bundle);
            }
        }
    }

    public void OooOO0(@InterfaceC1485da Fragment fragment, @InterfaceC1485da Bundle bundle, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooOO0(fragment, bundle, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooOO0(this.OooO0O0, fragment, bundle);
            }
        }
    }

    public void OooOO0O(@InterfaceC1485da Fragment fragment, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooOO0O(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooOO0O(this.OooO0O0, fragment);
            }
        }
    }

    public void OooOO0o(@InterfaceC1485da Fragment fragment, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooOO0o(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooOO0o(this.OooO0O0, fragment);
            }
        }
    }

    public void OooOOO(@InterfaceC1485da Fragment fragment, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooOOO(fragment, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooOOO(this.OooO0O0, fragment);
            }
        }
    }

    public void OooOOO0(@InterfaceC1485da Fragment fragment, @InterfaceC1485da View view, @InterfaceC0711Ka Bundle bundle, boolean z) {
        Fragment fragmentO0000Ooo = this.OooO0O0.o0000Ooo();
        if (fragmentO0000Ooo != null) {
            fragmentO0000Ooo.Oooo0o().o00000o0().OooOOO0(fragment, view, bundle, true);
        }
        for (OooO00o oooO00o : this.OooO00o) {
            if (!z || oooO00o.OooO0O0) {
                oooO00o.OooO00o.OooOOO0(this.OooO0O0, fragment, view, bundle);
            }
        }
    }

    public void OooOOOO(@InterfaceC1485da FragmentManager.OooOOO0 oooOOO0, boolean z) {
        this.OooO00o.add(new OooO00o(oooOOO0, z));
    }

    public void OooOOOo(@InterfaceC1485da FragmentManager.OooOOO0 oooOOO0) {
        synchronized (this.OooO00o) {
            try {
                int size = this.OooO00o.size();
                for (int i = 0; i < size; i++) {
                    if (this.OooO00o.get(i).OooO00o == oooOOO0) {
                        this.OooO00o.remove(i);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
