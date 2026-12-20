package com.ninja.engine;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.tt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5252tt<R> implements InterfaceC0751Ll, InterfaceC0531Dt, InterfaceC5624zm {
    public static final String Oooo000 = "Glide";

    @InterfaceC0711Ka
    public final Object OooO;
    public int OooO00o;

    @InterfaceC0711Ka
    public final String OooO0O0;
    public final AbstractC2079lv OooO0OO;
    public final Object OooO0Oo;
    public final InterfaceC0849Ol OooO0o;

    @InterfaceC0711Ka
    public final InterfaceC1008Rl<R> OooO0o0;
    public final Context OooO0oO;
    public final com.bumptech.glide.OooO0OO OooO0oo;
    public final Class<R> OooOO0;
    public final AbstractC2771o0OOooO0<?> OooOO0O;
    public final int OooOO0o;
    public final EnumC0594Gh OooOOO;
    public final int OooOOO0;
    public final Nx<R> OooOOOO;

    @InterfaceC0711Ka
    public final List<InterfaceC1008Rl<R>> OooOOOo;
    public final Executor OooOOo;
    public final InterfaceC2037lB<? super R> OooOOo0;

    @InterfaceC4385oo0ooo("requestLock")
    public InterfaceC5371vm<R> OooOOoo;

    @InterfaceC4385oo0ooo("requestLock")
    @InterfaceC0711Ka
    public Drawable OooOo;

    @InterfaceC4385oo0ooo("requestLock")
    public long OooOo0;

    @InterfaceC4385oo0ooo("requestLock")
    public C3784oOo00OO.C3785OooO0Oo OooOo00;
    public volatile C3784oOo00OO OooOo0O;

    @InterfaceC4385oo0ooo("requestLock")
    public OooO00o OooOo0o;

    @InterfaceC4385oo0ooo("requestLock")
    @InterfaceC0711Ka
    public Drawable OooOoO;

    @InterfaceC4385oo0ooo("requestLock")
    @InterfaceC0711Ka
    public Drawable OooOoO0;

    @InterfaceC4385oo0ooo("requestLock")
    public int OooOoOO;

    @InterfaceC4385oo0ooo("requestLock")
    public boolean OooOoo;

    @InterfaceC4385oo0ooo("requestLock")
    public int OooOoo0;

    @InterfaceC0711Ka
    public RuntimeException OooOooO;
    public static final String OooOooo = "GlideRequest";
    public static final boolean Oooo00O = Log.isLoggable(OooOooo, 2);

    /* JADX INFO: renamed from: com.ninja.engine.tt$OooO00o */
    public enum OooO00o {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public C5252tt(Context context, com.bumptech.glide.OooO0OO oooO0OO, @InterfaceC1485da Object obj, @InterfaceC0711Ka Object obj2, Class<R> cls, AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, int i, int i2, EnumC0594Gh enumC0594Gh, Nx<R> nx, @InterfaceC0711Ka InterfaceC1008Rl<R> interfaceC1008Rl, @InterfaceC0711Ka List<InterfaceC1008Rl<R>> list, InterfaceC0849Ol interfaceC0849Ol, C3784oOo00OO c3784oOo00OO, InterfaceC2037lB<? super R> interfaceC2037lB, Executor executor) {
        this.OooO0O0 = Oooo00O ? String.valueOf(super.hashCode()) : null;
        this.OooO0OO = AbstractC2079lv.OooO00o();
        this.OooO0Oo = obj;
        this.OooO0oO = context;
        this.OooO0oo = oooO0OO;
        this.OooO = obj2;
        this.OooOO0 = cls;
        this.OooOO0O = abstractC2771o0OOooO0;
        this.OooOO0o = i;
        this.OooOOO0 = i2;
        this.OooOOO = enumC0594Gh;
        this.OooOOOO = nx;
        this.OooO0o0 = interfaceC1008Rl;
        this.OooOOOo = list;
        this.OooO0o = interfaceC0849Ol;
        this.OooOo0O = c3784oOo00OO;
        this.OooOOo0 = interfaceC2037lB;
        this.OooOOo = executor;
        this.OooOo0o = OooO00o.PENDING;
        if (this.OooOooO == null && oooO0OO.OooO0oO().OooO0O0(com.bumptech.glide.OooO0O0.C0348OooO0Oo.class)) {
            this.OooOooO = new RuntimeException("Glide request origin trace");
        }
    }

    public static int OooOo0o(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    public static <R> C5252tt<R> OooOoO(Context context, com.bumptech.glide.OooO0OO oooO0OO, Object obj, Object obj2, Class<R> cls, AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0, int i, int i2, EnumC0594Gh enumC0594Gh, Nx<R> nx, InterfaceC1008Rl<R> interfaceC1008Rl, @InterfaceC0711Ka List<InterfaceC1008Rl<R>> list, InterfaceC0849Ol interfaceC0849Ol, C3784oOo00OO c3784oOo00OO, InterfaceC2037lB<? super R> interfaceC2037lB, Executor executor) {
        return new C5252tt<>(context, oooO0OO, obj, obj2, cls, abstractC2771o0OOooO0, i, i2, enumC0594Gh, nx, interfaceC1008Rl, list, interfaceC0849Ol, c3784oOo00OO, interfaceC2037lB, executor);
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooO() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0o;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO0oo(this);
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooO00o() {
        boolean z;
        synchronized (this.OooO0Oo) {
            z = this.OooOo0o == OooO00o.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ninja.engine.InterfaceC5624zm
    public void OooO0O0(InterfaceC5371vm<?> interfaceC5371vm, EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        this.OooO0OO.OooO0OO();
        InterfaceC5371vm<?> interfaceC5371vm2 = null;
        try {
            synchronized (this.OooO0Oo) {
                try {
                    this.OooOo00 = null;
                    if (interfaceC5371vm == null) {
                        OooO0OO(new C4316oo0o0OO0("Expected to receive a Resource<R> with an object of " + this.OooOO0 + " inside, but instead got null."));
                        return;
                    }
                    Object obj = interfaceC5371vm.get();
                    try {
                        if (obj != null && this.OooOO0.isAssignableFrom(obj.getClass())) {
                            if (OooOOO()) {
                                OooOoo0(interfaceC5371vm, obj, enumC3413oO0oOo, z);
                                return;
                            }
                            this.OooOOoo = null;
                            this.OooOo0o = OooO00o.COMPLETE;
                            C4331oo0o0oOO.OooO0oO(OooOooo, this.OooO00o);
                            this.OooOo0O.OooOO0o(interfaceC5371vm);
                            return;
                        }
                        this.OooOOoo = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.OooOO0);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(interfaceC5371vm);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        OooO0OO(new C4316oo0o0OO0(sb.toString()));
                        this.OooOo0O.OooOO0o(interfaceC5371vm);
                    } catch (Throwable th) {
                        interfaceC5371vm2 = interfaceC5371vm;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (interfaceC5371vm2 != null) {
                this.OooOo0O.OooOO0o(interfaceC5371vm2);
            }
            throw th3;
        }
    }

    @Override // com.ninja.engine.InterfaceC5624zm
    public void OooO0OO(C4316oo0o0OO0 c4316oo0o0OO0) {
        OooOoOO(c4316oo0o0OO0, 5);
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooO0Oo(InterfaceC0751Ll interfaceC0751Ll) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        AbstractC2771o0OOooO0<?> abstractC2771o0OOooO0;
        EnumC0594Gh enumC0594Gh;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        AbstractC2771o0OOooO0<?> abstractC2771o0OOooO1;
        EnumC0594Gh enumC0594Gh2;
        int size2;
        if (!(interfaceC0751Ll instanceof C5252tt)) {
            return false;
        }
        synchronized (this.OooO0Oo) {
            try {
                i = this.OooOO0o;
                i2 = this.OooOOO0;
                obj = this.OooO;
                cls = this.OooOO0;
                abstractC2771o0OOooO0 = this.OooOO0O;
                enumC0594Gh = this.OooOOO;
                List<InterfaceC1008Rl<R>> list = this.OooOOOo;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        C5252tt c5252tt = (C5252tt) interfaceC0751Ll;
        synchronized (c5252tt.OooO0Oo) {
            try {
                i3 = c5252tt.OooOO0o;
                i4 = c5252tt.OooOOO0;
                obj2 = c5252tt.OooO;
                cls2 = c5252tt.OooOO0;
                abstractC2771o0OOooO1 = c5252tt.OooOO0O;
                enumC0594Gh2 = c5252tt.OooOOO;
                List<InterfaceC1008Rl<R>> list2 = c5252tt.OooOOOo;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i == i3 && i2 == i4 && C1465dF.OooO0Oo(obj, obj2) && cls.equals(cls2) && C1465dF.OooO0OO(abstractC2771o0OOooO0, abstractC2771o0OOooO1) && enumC0594Gh == enumC0594Gh2 && size == size2;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void OooO0o() {
        synchronized (this.OooO0Oo) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0531Dt
    public void OooO0o0(int i, int i2) throws Throwable {
        Object obj;
        this.OooO0OO.OooO0OO();
        Object obj2 = this.OooO0Oo;
        synchronized (obj2) {
            try {
                try {
                    boolean z = Oooo00O;
                    if (z) {
                        OooOo0O("Got onSizeReady in " + C4699ooo00O0.OooO00o(this.OooOo0));
                    }
                    if (this.OooOo0o == OooO00o.WAITING_FOR_SIZE) {
                        OooO00o oooO00o = OooO00o.RUNNING;
                        this.OooOo0o = oooO00o;
                        float fOoooOoo = this.OooOO0O.OoooOoo();
                        this.OooOoOO = OooOo0o(i, fOoooOoo);
                        this.OooOoo0 = OooOo0o(i2, fOoooOoo);
                        if (z) {
                            OooOo0O("finished setup for calling load in " + C4699ooo00O0.OooO00o(this.OooOo0));
                        }
                        obj = obj2;
                        try {
                            this.OooOo00 = this.OooOo0O.OooO0oO(this.OooO0oo, this.OooO, this.OooOO0O.OoooOoO(), this.OooOoOO, this.OooOoo0, this.OooOO0O.OoooOo0(), this.OooOO0, this.OooOOO, this.OooOO0O.Oooo0o(), this.OooOO0O.Ooooo0o(), this.OooOO0O.o00ooo(), this.OooOO0O.ooOO(), this.OooOO0O.OoooO0O(), this.OooOO0O.Ooooooo(), this.OooOO0O.OooooOO(), this.OooOO0O.OooooO0(), this.OooOO0O.OoooO0(), this, this.OooOOo);
                            if (this.OooOo0o != oooO00o) {
                                this.OooOo00 = null;
                            }
                            if (z) {
                                OooOo0O("finished onSizeReady in " + C4699ooo00O0.OooO00o(this.OooOo0));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC5624zm
    public Object OooO0oO() {
        this.OooO0OO.OooO0OO();
        return this.OooO0Oo;
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final void OooO0oo() {
        if (this.OooOoo) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooOO0() {
        boolean z;
        synchronized (this.OooO0Oo) {
            z = this.OooOo0o == OooO00o.CLEARED;
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void OooOO0O() {
        synchronized (this.OooO0Oo) {
            try {
                OooO0oo();
                this.OooO0OO.OooO0OO();
                this.OooOo0 = C4699ooo00O0.OooO0O0();
                Object obj = this.OooO;
                if (obj == null) {
                    if (C1465dF.OooOo(this.OooOO0o, this.OooOOO0)) {
                        this.OooOoOO = this.OooOO0o;
                        this.OooOoo0 = this.OooOOO0;
                    }
                    OooOoOO(new C4316oo0o0OO0("Received null model"), OooOOo() == null ? 5 : 3);
                    return;
                }
                OooO00o oooO00o = this.OooOo0o;
                OooO00o oooO00o2 = OooO00o.RUNNING;
                if (oooO00o == oooO00o2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (oooO00o == OooO00o.COMPLETE) {
                    OooO0O0(this.OooOOoo, EnumC3413oO0oOo.MEMORY_CACHE, false);
                    return;
                }
                OooOOOo(obj);
                this.OooO00o = C4331oo0o0oOO.OooO0O0(OooOooo);
                OooO00o oooO00o3 = OooO00o.WAITING_FOR_SIZE;
                this.OooOo0o = oooO00o3;
                if (C1465dF.OooOo(this.OooOO0o, this.OooOOO0)) {
                    OooO0o0(this.OooOO0o, this.OooOOO0);
                } else {
                    this.OooOOOO.OooOOo(this);
                }
                OooO00o oooO00o4 = this.OooOo0o;
                if ((oooO00o4 == oooO00o2 || oooO00o4 == oooO00o3) && OooOOO0()) {
                    this.OooOOOO.OooOOo0(OooOOoo());
                }
                if (Oooo00O) {
                    OooOo0O("finished run method in " + C4699ooo00O0.OooO00o(this.OooOo0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooOO0o() {
        boolean z;
        synchronized (this.OooO0Oo) {
            z = this.OooOo0o == OooO00o.COMPLETE;
        }
        return z;
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooOOO() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0o;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO0oO(this);
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooOOO0() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0o;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO(this);
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final void OooOOOO() {
        OooO0oo();
        this.OooO0OO.OooO0OO();
        this.OooOOOO.OooO0oo(this);
        C3784oOo00OO.C3785OooO0Oo c3785OooO0Oo = this.OooOo00;
        if (c3785OooO0Oo != null) {
            c3785OooO0Oo.OooO00o();
            this.OooOo00 = null;
        }
    }

    public final void OooOOOo(Object obj) {
        List<InterfaceC1008Rl<R>> list = this.OooOOOo;
        if (list == null) {
            return;
        }
        for (InterfaceC1008Rl<R> interfaceC1008Rl : list) {
            if (interfaceC1008Rl instanceof AbstractC3867oOoOo) {
                ((AbstractC3867oOoOo) interfaceC1008Rl).OooO0O0(obj);
            }
        }
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final Drawable OooOOo() {
        if (this.OooOoO == null) {
            Drawable drawableOooo = this.OooOO0O.Oooo();
            this.OooOoO = drawableOooo;
            if (drawableOooo == null && this.OooOO0O.OoooO00() > 0) {
                this.OooOoO = OooOo0(this.OooOO0O.OoooO00());
            }
        }
        return this.OooOoO;
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final Drawable OooOOo0() {
        if (this.OooOo == null) {
            Drawable drawableOooo0oo = this.OooOO0O.Oooo0oo();
            this.OooOo = drawableOooo0oo;
            if (drawableOooo0oo == null && this.OooOO0O.Oooo0oO() > 0) {
                this.OooOo = OooOo0(this.OooOO0O.Oooo0oO());
            }
        }
        return this.OooOo;
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final Drawable OooOOoo() {
        if (this.OooOoO0 == null) {
            Drawable drawableO000oOoO = this.OooOO0O.o000oOoO();
            this.OooOoO0 = drawableO000oOoO;
            if (drawableO000oOoO == null && this.OooOO0O.OoooOOO() > 0) {
                this.OooOoO0 = OooOo0(this.OooOO0O.OoooOOO());
            }
        }
        return this.OooOoO0;
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final void OooOo() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0o;
        if (interfaceC0849Ol != null) {
            interfaceC0849Ol.OooO0O0(this);
        }
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final Drawable OooOo0(@InterfaceC3612oOOOo00 int i) {
        return C3608oOOOOooO.OooO00o(this.OooO0oO, i, this.OooOO0O.Ooooo00() != null ? this.OooOO0O.Ooooo00() : this.OooO0oO.getTheme());
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooOo00() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0o;
        return interfaceC0849Ol == null || !interfaceC0849Ol.OooO0o0().OooO00o();
    }

    public final void OooOo0O(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" this: ");
        sb.append(this.OooO0O0);
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final void OooOoO0() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0o;
        if (interfaceC0849Ol != null) {
            interfaceC0849Ol.OooO0OO(this);
        }
    }

    public final void OooOoOO(C4316oo0o0OO0 c4316oo0o0OO0, int i) {
        boolean zOooO00o;
        this.OooO0OO.OooO0OO();
        synchronized (this.OooO0Oo) {
            try {
                c4316oo0o0OO0.OooOO0o(this.OooOooO);
                int iOooO0oo = this.OooO0oo.OooO0oo();
                if (iOooO0oo <= i) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Load failed for [");
                    sb.append(this.OooO);
                    sb.append("] with dimensions [");
                    sb.append(this.OooOoOO);
                    sb.append("x");
                    sb.append(this.OooOoo0);
                    sb.append("]");
                    if (iOooO0oo <= 4) {
                        c4316oo0o0OO0.OooO0oo("Glide");
                    }
                }
                this.OooOo00 = null;
                this.OooOo0o = OooO00o.FAILED;
                OooOo();
                boolean z = true;
                this.OooOoo = true;
                try {
                    List<InterfaceC1008Rl<R>> list = this.OooOOOo;
                    if (list != null) {
                        Iterator<InterfaceC1008Rl<R>> it = list.iterator();
                        zOooO00o = false;
                        while (it.hasNext()) {
                            zOooO00o |= it.next().OooO00o(c4316oo0o0OO0, this.OooO, this.OooOOOO, OooOo00());
                        }
                    } else {
                        zOooO00o = false;
                    }
                    InterfaceC1008Rl<R> interfaceC1008Rl = this.OooO0o0;
                    if (interfaceC1008Rl == null || !interfaceC1008Rl.OooO00o(c4316oo0o0OO0, this.OooO, this.OooOOOO, OooOo00())) {
                        z = false;
                    }
                    if (!(zOooO00o | z)) {
                        OooOoo();
                    }
                    this.OooOoo = false;
                    C4331oo0o0oOO.OooO0oO(OooOooo, this.OooO00o);
                } catch (Throwable th) {
                    this.OooOoo = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final void OooOoo() {
        if (OooOOO0()) {
            Drawable drawableOooOOo = this.OooO == null ? OooOOo() : null;
            if (drawableOooOOo == null) {
                drawableOooOOo = OooOOo0();
            }
            if (drawableOooOOo == null) {
                drawableOooOOo = OooOOoo();
            }
            this.OooOOOO.OooOO0o(drawableOooOOo);
        }
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final void OooOoo0(InterfaceC5371vm<R> interfaceC5371vm, R r, EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        boolean zOooO0OO;
        boolean zOooOo00 = OooOo00();
        this.OooOo0o = OooO00o.COMPLETE;
        this.OooOOoo = interfaceC5371vm;
        if (this.OooO0oo.OooO0oo() <= 3) {
            StringBuilder sb = new StringBuilder();
            sb.append("Finished loading ");
            sb.append(r.getClass().getSimpleName());
            sb.append(" from ");
            sb.append(enumC3413oO0oOo);
            sb.append(" for ");
            sb.append(this.OooO);
            sb.append(" with size [");
            sb.append(this.OooOoOO);
            sb.append("x");
            sb.append(this.OooOoo0);
            sb.append("] in ");
            sb.append(C4699ooo00O0.OooO00o(this.OooOo0));
            sb.append(" ms");
        }
        OooOoO0();
        boolean z2 = true;
        this.OooOoo = true;
        try {
            List<InterfaceC1008Rl<R>> list = this.OooOOOo;
            if (list != null) {
                zOooO0OO = false;
                for (InterfaceC1008Rl<R> interfaceC1008Rl : list) {
                    boolean zOooO0Oo = zOooO0OO | interfaceC1008Rl.OooO0Oo(r, this.OooO, this.OooOOOO, enumC3413oO0oOo, zOooOo00);
                    zOooO0OO = interfaceC1008Rl instanceof AbstractC3867oOoOo ? ((AbstractC3867oOoOo) interfaceC1008Rl).OooO0OO(r, this.OooO, this.OooOOOO, enumC3413oO0oOo, zOooOo00, z) | zOooO0Oo : zOooO0Oo;
                }
            } else {
                zOooO0OO = false;
            }
            InterfaceC1008Rl<R> interfaceC1008Rl2 = this.OooO0o0;
            if (interfaceC1008Rl2 == null || !interfaceC1008Rl2.OooO0Oo(r, this.OooO, this.OooOOOO, enumC3413oO0oOo, zOooOo00)) {
                z2 = false;
            }
            if (!(zOooO0OO | z2)) {
                this.OooOOOO.OooOO0O(r, this.OooOOo0.OooO00o(enumC3413oO0oOo, zOooOo00));
            }
            this.OooOoo = false;
            C4331oo0o0oOO.OooO0oO(OooOooo, this.OooO00o);
        } catch (Throwable th) {
            this.OooOoo = false;
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void clear() {
        synchronized (this.OooO0Oo) {
            try {
                OooO0oo();
                this.OooO0OO.OooO0OO();
                OooO00o oooO00o = this.OooOo0o;
                OooO00o oooO00o2 = OooO00o.CLEARED;
                if (oooO00o == oooO00o2) {
                    return;
                }
                OooOOOO();
                InterfaceC5371vm<R> interfaceC5371vm = this.OooOOoo;
                if (interfaceC5371vm != null) {
                    this.OooOOoo = null;
                } else {
                    interfaceC5371vm = null;
                }
                if (OooO()) {
                    this.OooOOOO.OooOo00(OooOOoo());
                }
                C4331oo0o0oOO.OooO0oO(OooOooo, this.OooO00o);
                this.OooOo0o = oooO00o2;
                if (interfaceC5371vm != null) {
                    this.OooOo0O.OooOO0o(interfaceC5371vm);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean isRunning() {
        boolean z;
        synchronized (this.OooO0Oo) {
            try {
                OooO00o oooO00o = this.OooOo0o;
                z = oooO00o == OooO00o.RUNNING || oooO00o == OooO00o.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.OooO0Oo) {
            obj = this.OooO;
            cls = this.OooOO0;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
