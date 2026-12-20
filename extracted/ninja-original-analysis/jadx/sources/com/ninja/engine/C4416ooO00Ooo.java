package com.ninja.engine;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.ninja.engine.ooO00Ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4416ooO00Ooo {
    public static final long OooO00o = 4611686018427387903L;

    @InterfaceC0687Ja
    @InterfaceC4816oooOoo0
    public static final AbstractC4450ooO0OOoO OooO0O0;

    @InterfaceC0687Ja
    private static volatile Choreographer choreographer;

    /* JADX INFO: renamed from: com.ninja.engine.ooO00Ooo$OooO00o */
    public static final class OooO00o implements Runnable {
        public final /* synthetic */ InterfaceC2898o0o00o00 OooOOoo;

        public OooO00o(InterfaceC2898o0o00o00 interfaceC2898o0o00o00) {
            this.OooOOoo = interfaceC2898o0o00o00;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4416ooO00Ooo.OooOO0o(this.OooOOoo);
        }
    }

    static {
        Object objOooO0O0;
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(new C4414ooO00O0O(OooO0Oo(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
        OooO0O0 = (AbstractC4450ooO0OOoO) (C1241Zm.OooO(objOooO0O0) ? null : objOooO0O0);
    }

    @PH
    @InterfaceC1993ka
    public static final Handler OooO0Oo(@InterfaceC1993ka Looper looper, boolean z) throws IllegalAccessException, InvocationTargetException {
        if (!z) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        if (objInvoke != null) {
            return (Handler) objInvoke;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
    }

    @InterfaceC4821oooOooO0(name = InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public static final AbstractC4450ooO0OOoO OooO0o(@InterfaceC1993ka Handler handler) {
        return OooO0oo(handler, null, 1, null);
    }

    @InterfaceC0687Ja
    public static final Object OooO0o0(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super Long> interfaceC3787oOo00OOO) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 != null) {
            C2897o0o00o0 c2897o0o00o0 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
            c2897o0o00o0.OoooO();
            OooOO0(choreographer2, c2897o0o00o0);
            Object objOooOoO = c2897o0o00o0.OooOoO();
            if (objOooOoO == C4721oooO00O0.OooOO0o()) {
                C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
            }
            return objOooOoO;
        }
        C2897o0o00o0 c2897o0o00o1 = new C2897o0o00o0(C4711oooO00.OooO0o0(interfaceC3787oOo00OOO), 1);
        c2897o0o00o1.OoooO();
        C3564oOOO00Oo.OooO0o0().o0000OOo(C3750oOOooOo.OooOOoo, new OooO00o(c2897o0o00o1));
        Object objOooOoO2 = c2897o0o00o1.OooOoO();
        if (objOooOoO2 == C4721oooO00O0.OooOO0o()) {
            C3773oOo000OO.OooO0OO(interfaceC3787oOo00OOO);
        }
        return objOooOoO2;
    }

    @InterfaceC4821oooOooO0(name = InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public static final AbstractC4450ooO0OOoO OooO0oO(@InterfaceC1993ka Handler handler, @InterfaceC0687Ja String str) {
        return new C4414ooO00O0O(handler, str);
    }

    public static /* synthetic */ AbstractC4450ooO0OOoO OooO0oo(Handler handler, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return OooO0oO(handler, str);
    }

    public static final void OooOO0(Choreographer choreographer2, final InterfaceC2898o0o00o00<? super Long> interfaceC2898o0o00o00) {
        choreographer2.postFrameCallback(new Choreographer.FrameCallback() { // from class: com.ninja.engine.ooO00O0o
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                C4416ooO00Ooo.OooOO0O(interfaceC2898o0o00o00, j);
            }
        });
    }

    public static final void OooOO0O(InterfaceC2898o0o00o00 interfaceC2898o0o00o00, long j) {
        interfaceC2898o0o00o00.Oooooo0(C3564oOOO00Oo.OooO0o0(), Long.valueOf(j));
    }

    public static final void OooOO0o(InterfaceC2898o0o00o00<? super Long> interfaceC2898o0o00o00) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            C4897ooooo0.OooOOO0(choreographer2);
            choreographer = choreographer2;
        }
        OooOO0(choreographer2, interfaceC2898o0o00o00);
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Use Dispatchers.Main instead")
    public static /* synthetic */ void OooO() {
    }
}
