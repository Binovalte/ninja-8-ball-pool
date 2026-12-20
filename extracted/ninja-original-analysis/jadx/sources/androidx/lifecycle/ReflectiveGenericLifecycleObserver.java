package androidx.lifecycle;

import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.O0O000O;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements OooOO0O {
    public final Object OooOOoo;
    public final OooO0O0.OooO00o OooOo00;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.OooOOoo = obj;
        this.OooOo00 = OooO0O0.OooO0OO.OooO0OO(obj.getClass());
    }

    @Override // androidx.lifecycle.OooOO0O
    public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
        this.OooOo00.OooO00o(o0o000o, oooO00o, this.OooOOoo);
    }
}
