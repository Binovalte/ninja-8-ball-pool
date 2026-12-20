package com.ninja.engine;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oOO0000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC3459oOO0000<R> implements InterfaceC3416oO0oOo0O.OooO00o, Runnable, Comparable<RunnableC3459oOO0000<?>>, C3899oOoo00.OooO0o {
    public static final String OoooOo0 = "DecodeJob";
    public final InterfaceC3461OooO0o0 OooOo0O;
    public final C0447Ag.OooO00o<RunnableC3459oOO0000<?>> OooOo0o;
    public com.bumptech.glide.OooO0OO OooOoO;
    public InterfaceC4889ooooOoO OooOoOO;
    public C3793oOo00o OooOoo;
    public EnumC0594Gh OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public InterfaceC4889ooooOoO Oooo;
    public int Oooo0;
    public AbstractC3541oOO0oo0o Oooo000;
    public C0466Bc Oooo00O;
    public OooO0O0<R> Oooo00o;
    public EnumC3463OooO0oo Oooo0O0;
    public EnumC3462OooO0oO Oooo0OO;
    public boolean Oooo0o;
    public long Oooo0o0;
    public Object Oooo0oO;
    public Thread Oooo0oo;
    public InterfaceC3414oO0oOo0<?> OoooO;
    public Object OoooO0;
    public InterfaceC4889ooooOoO OoooO00;
    public EnumC3413oO0oOo OoooO0O;
    public volatile InterfaceC3416oO0oOo0O OoooOO0;
    public volatile boolean OoooOOO;
    public boolean OoooOOo;
    public volatile boolean o000oOoO;
    public final C3153oO<R> OooOOoo = new C3153oO<>();
    public final List<Throwable> OooOo00 = new ArrayList();
    public final AbstractC2079lv OooOo0 = AbstractC2079lv.OooO00o();
    public final C3460OooO0Oo<?> OooOo = new C3460OooO0Oo<>();
    public final OooO0o OooOoO0 = new OooO0o();

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;
        public static final /* synthetic */ int[] OooO0O0;
        public static final /* synthetic */ int[] OooO0OO;

        static {
            int[] iArr = new int[EnumC3764oOOooooO.values().length];
            OooO0OO = iArr;
            try {
                iArr[EnumC3764oOOooooO.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO0OO[EnumC3764oOOooooO.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC3463OooO0oo.values().length];
            OooO0O0 = iArr2;
            try {
                iArr2[EnumC3463OooO0oo.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO0O0[EnumC3463OooO0oo.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO0O0[EnumC3463OooO0oo.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO0O0[EnumC3463OooO0oo.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO0O0[EnumC3463OooO0oo.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[EnumC3462OooO0oO.values().length];
            OooO00o = iArr3;
            try {
                iArr3[EnumC3462OooO0oO.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[EnumC3462OooO0oO.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OooO00o[EnumC3462OooO0oO.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO0O0 */
    public interface OooO0O0<R> {
        void OooO0O0(InterfaceC5371vm<R> interfaceC5371vm, EnumC3413oO0oOo enumC3413oO0oOo, boolean z);

        void OooO0OO(C4316oo0o0OO0 c4316oo0o0OO0);

        void OooO0Oo(RunnableC3459oOO0000<?> runnableC3459oOO0000);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO0OO */
    public final class OooO0OO<Z> implements oOO0000O.OooO00o<Z> {
        public final EnumC3413oO0oOo OooO00o;

        public OooO0OO(EnumC3413oO0oOo enumC3413oO0oOo) {
            this.OooO00o = enumC3413oO0oOo;
        }

        @Override // com.ninja.engine.oOO0000O.OooO00o
        @InterfaceC1485da
        public InterfaceC5371vm<Z> OooO00o(@InterfaceC1485da InterfaceC5371vm<Z> interfaceC5371vm) {
            return RunnableC3459oOO0000.this.OooOoO(this.OooO00o, interfaceC5371vm);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO0Oo, reason: case insensitive filesystem */
    public static class C3460OooO0Oo<Z> {
        public InterfaceC4889ooooOoO OooO00o;
        public InterfaceC0557Em<Z> OooO0O0;
        public C3772oOo000O0<Z> OooO0OO;

        public void OooO00o() {
            this.OooO00o = null;
            this.OooO0O0 = null;
            this.OooO0OO = null;
        }

        public void OooO0O0(InterfaceC3461OooO0o0 interfaceC3461OooO0o0, C0466Bc c0466Bc) {
            C4331oo0o0oOO.OooO00o("DecodeJob.encode");
            try {
                interfaceC3461OooO0o0.OooO00o().OooO0O0(this.OooO00o, new C3415oO0oOo00(this.OooO0O0, this.OooO0OO, c0466Bc));
            } finally {
                this.OooO0OO.OooO0oo();
                C4331oo0o0oOO.OooO0o();
            }
        }

        public boolean OooO0OO() {
            return this.OooO0OO != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <X> void OooO0Oo(InterfaceC4889ooooOoO interfaceC4889ooooOoO, InterfaceC0557Em<X> interfaceC0557Em, C3772oOo000O0<X> c3772oOo000O0) {
            this.OooO00o = interfaceC4889ooooOoO;
            this.OooO0O0 = interfaceC0557Em;
            this.OooO0OO = c3772oOo000O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO0o */
    public static class OooO0o {
        public boolean OooO00o;
        public boolean OooO0O0;
        public boolean OooO0OO;

        public final boolean OooO00o(boolean z) {
            return (this.OooO0OO || z || this.OooO0O0) && this.OooO00o;
        }

        public synchronized boolean OooO0O0() {
            this.OooO0O0 = true;
            return OooO00o(false);
        }

        public synchronized boolean OooO0OO() {
            this.OooO0OO = true;
            return OooO00o(false);
        }

        public synchronized boolean OooO0Oo(boolean z) {
            this.OooO00o = true;
            return OooO00o(z);
        }

        public synchronized void OooO0o0() {
            this.OooO0O0 = false;
            this.OooO00o = false;
            this.OooO0OO = false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC3461OooO0o0 {
        InterfaceC3538oOO0oo0 OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO0oO, reason: case insensitive filesystem */
    public enum EnumC3462OooO0oO {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0000$OooO0oo, reason: case insensitive filesystem */
    public enum EnumC3463OooO0oo {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public RunnableC3459oOO0000(InterfaceC3461OooO0o0 interfaceC3461OooO0o0, C0447Ag.OooO00o<RunnableC3459oOO0000<?>> oooO00o) {
        this.OooOo0O = interfaceC3461OooO0o0;
        this.OooOo0o = oooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O.OooO00o
    public void OooO0OO(InterfaceC4889ooooOoO interfaceC4889ooooOoO, Exception exc, InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0, EnumC3413oO0oOo enumC3413oO0oOo) {
        interfaceC3414oO0oOo0.OooO0O0();
        C4316oo0o0OO0 c4316oo0o0OO0 = new C4316oo0o0OO0("Fetching data failed", exc);
        c4316oo0o0OO0.OooOO0O(interfaceC4889ooooOoO, enumC3413oO0oOo, interfaceC3414oO0oOo0.OooO00o());
        this.OooOo00.add(c4316oo0o0OO0);
        if (Thread.currentThread() != this.Oooo0oo) {
            OooOoo(EnumC3462OooO0oO.SWITCH_TO_SOURCE_SERVICE);
        } else {
            OooOooO();
        }
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O.OooO00o
    public void OooO0Oo() {
        OooOoo(EnumC3462OooO0oO.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // com.ninja.engine.C3899oOoo00.OooO0o
    @InterfaceC1485da
    public AbstractC2079lv OooO0o() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O.OooO00o
    public void OooO0o0(InterfaceC4889ooooOoO interfaceC4889ooooOoO, Object obj, InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0, EnumC3413oO0oOo enumC3413oO0oOo, InterfaceC4889ooooOoO interfaceC4889ooooOoO2) {
        this.Oooo = interfaceC4889ooooOoO;
        this.OoooO0 = obj;
        this.OoooO = interfaceC3414oO0oOo0;
        this.OoooO0O = enumC3413oO0oOo;
        this.OoooO00 = interfaceC4889ooooOoO2;
        this.OoooOOo = interfaceC4889ooooOoO != this.OooOOoo.OooO0OO().get(0);
        if (Thread.currentThread() != this.Oooo0oo) {
            OooOoo(EnumC3462OooO0oO.DECODE_DATA);
            return;
        }
        C4331oo0o0oOO.OooO00o("DecodeJob.decodeFromRetrievedData");
        try {
            OooOOO0();
        } finally {
            C4331oo0o0oOO.OooO0o();
        }
    }

    public void OooO0oo() {
        this.OoooOOO = true;
        InterfaceC3416oO0oOo0O interfaceC3416oO0oOo0O = this.OoooOO0;
        if (interfaceC3416oO0oOo0O != null) {
            interfaceC3416oO0oOo0O.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
    public int compareTo(@InterfaceC1485da RunnableC3459oOO0000<?> runnableC3459oOO0000) {
        int iOooOOo0 = OooOOo0() - runnableC3459oOO0000.OooOOo0();
        return iOooOOo0 == 0 ? this.Oooo0 - runnableC3459oOO0000.Oooo0 : iOooOOo0;
    }

    public final <Data> InterfaceC5371vm<R> OooOO0O(InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0, Data data, EnumC3413oO0oOo enumC3413oO0oOo) throws C4316oo0o0OO0 {
        if (data == null) {
            interfaceC3414oO0oOo0.OooO0O0();
            return null;
        }
        try {
            long jOooO0O0 = C4699ooo00O0.OooO0O0();
            InterfaceC5371vm<R> interfaceC5371vmOooOO0o = OooOO0o(data, enumC3413oO0oOo);
            if (Log.isLoggable(OoooOo0, 2)) {
                OooOOoo("Decoded result " + interfaceC5371vmOooOO0o, jOooO0O0);
            }
            return interfaceC5371vmOooOO0o;
        } finally {
            interfaceC3414oO0oOo0.OooO0O0();
        }
    }

    public final <Data> InterfaceC5371vm<R> OooOO0o(Data data, EnumC3413oO0oOo enumC3413oO0oOo) throws C4316oo0o0OO0 {
        return OooOooo(data, enumC3413oO0oOo, this.OooOOoo.OooO0oo(data.getClass()));
    }

    public final InterfaceC3416oO0oOo0O OooOOO() {
        int i = OooO00o.OooO0O0[this.Oooo0O0.ordinal()];
        if (i == 1) {
            return new C5491xm(this.OooOOoo, this);
        }
        if (i == 2) {
            return new C3411oO0oOOoO(this.OooOOoo, this);
        }
        if (i == 3) {
            return new C1643fu(this.OooOOoo, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.Oooo0O0);
    }

    public final void OooOOO0() {
        InterfaceC5371vm<R> interfaceC5371vmOooOO0O;
        if (Log.isLoggable(OoooOo0, 2)) {
            OooOo00("Retrieved data", this.Oooo0o0, "data: " + this.OoooO0 + ", cache key: " + this.Oooo + ", fetcher: " + this.OoooO);
        }
        try {
            interfaceC5371vmOooOO0O = OooOO0O(this.OoooO, this.OoooO0, this.OoooO0O);
        } catch (C4316oo0o0OO0 e) {
            e.OooOO0(this.OoooO00, this.OoooO0O);
            this.OooOo00.add(e);
            interfaceC5371vmOooOO0O = null;
        }
        if (interfaceC5371vmOooOO0O != null) {
            OooOo0O(interfaceC5371vmOooOO0O, this.OoooO0O, this.OoooOOo);
        } else {
            OooOooO();
        }
    }

    public final EnumC3463OooO0oo OooOOOO(EnumC3463OooO0oo enumC3463OooO0oo) {
        int i = OooO00o.OooO0O0[enumC3463OooO0oo.ordinal()];
        if (i == 1) {
            return this.Oooo000.OooO00o() ? EnumC3463OooO0oo.DATA_CACHE : OooOOOO(EnumC3463OooO0oo.DATA_CACHE);
        }
        if (i == 2) {
            return this.Oooo0o ? EnumC3463OooO0oo.FINISHED : EnumC3463OooO0oo.SOURCE;
        }
        if (i == 3 || i == 4) {
            return EnumC3463OooO0oo.FINISHED;
        }
        if (i == 5) {
            return this.Oooo000.OooO0O0() ? EnumC3463OooO0oo.RESOURCE_CACHE : OooOOOO(EnumC3463OooO0oo.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC3463OooO0oo);
    }

    @InterfaceC1485da
    public final C0466Bc OooOOOo(EnumC3413oO0oOo enumC3413oO0oOo) {
        C0466Bc c0466Bc = this.Oooo00O;
        if (Build.VERSION.SDK_INT < 26) {
            return c0466Bc;
        }
        boolean z = enumC3413oO0oOo == EnumC3413oO0oOo.RESOURCE_DISK_CACHE || this.OooOOoo.OooOo();
        C5293uc<Boolean> c5293uc = C3587oOOOO.OooOO0O;
        Boolean bool = (Boolean) c0466Bc.OooO0OO(c5293uc);
        if (bool != null && (!bool.booleanValue() || z)) {
            return c0466Bc;
        }
        C0466Bc c0466Bc2 = new C0466Bc();
        c0466Bc2.OooO0Oo(this.Oooo00O);
        c0466Bc2.OooO0o(c5293uc, Boolean.valueOf(z));
        return c0466Bc2;
    }

    public RunnableC3459oOO0000<R> OooOOo(com.bumptech.glide.OooO0OO oooO0OO, Object obj, C3793oOo00o c3793oOo00o, InterfaceC4889ooooOoO interfaceC4889ooooOoO, int i, int i2, Class<?> cls, Class<R> cls2, EnumC0594Gh enumC0594Gh, AbstractC3541oOO0oo0o abstractC3541oOO0oo0o, Map<Class<?>, EA<?>> map, boolean z, boolean z2, boolean z3, C0466Bc c0466Bc, OooO0O0<R> oooO0O0, int i3) {
        this.OooOOoo.OooOo0O(oooO0OO, obj, interfaceC4889ooooOoO, i, i2, abstractC3541oOO0oo0o, cls, cls2, enumC0594Gh, c0466Bc, map, z, z2, this.OooOo0O);
        this.OooOoO = oooO0OO;
        this.OooOoOO = interfaceC4889ooooOoO;
        this.OooOoo0 = enumC0594Gh;
        this.OooOoo = c3793oOo00o;
        this.OooOooO = i;
        this.OooOooo = i2;
        this.Oooo000 = abstractC3541oOO0oo0o;
        this.Oooo0o = z3;
        this.Oooo00O = c0466Bc;
        this.Oooo00o = oooO0O0;
        this.Oooo0 = i3;
        this.Oooo0OO = EnumC3462OooO0oO.INITIALIZE;
        this.Oooo0oO = obj;
        return this;
    }

    public final int OooOOo0() {
        return this.OooOoo0.ordinal();
    }

    public final void OooOOoo(String str, long j) {
        OooOo00(str, j, null);
    }

    public final void OooOo() {
        if (this.OooOoO0.OooO0O0()) {
            OooOoo0();
        }
    }

    public final void OooOo0(InterfaceC5371vm<R> interfaceC5371vm, EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        Oooo00O();
        this.Oooo00o.OooO0O0(interfaceC5371vm, enumC3413oO0oOo, z);
    }

    public final void OooOo00(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(C4699ooo00O0.OooO00o(j));
        sb.append(", load key: ");
        sb.append(this.OooOoo);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooOo0O(InterfaceC5371vm<R> interfaceC5371vm, EnumC3413oO0oOo enumC3413oO0oOo, boolean z) {
        C3772oOo000O0 c3772oOo000O0;
        C4331oo0o0oOO.OooO00o("DecodeJob.notifyEncodeAndRelease");
        try {
            if (interfaceC5371vm instanceof InterfaceC4619ooOo0o) {
                ((InterfaceC4619ooOo0o) interfaceC5371vm).initialize();
            }
            if (this.OooOo.OooO0OO()) {
                interfaceC5371vm = C3772oOo000O0.OooO0o0(interfaceC5371vm);
                c3772oOo000O0 = interfaceC5371vm;
            } else {
                c3772oOo000O0 = 0;
            }
            OooOo0(interfaceC5371vm, enumC3413oO0oOo, z);
            this.Oooo0O0 = EnumC3463OooO0oo.ENCODE;
            try {
                if (this.OooOo.OooO0OO()) {
                    this.OooOo.OooO0O0(this.OooOo0O, this.Oooo00O);
                }
                if (c3772oOo000O0 != 0) {
                    c3772oOo000O0.OooO0oo();
                }
                OooOo();
                C4331oo0o0oOO.OooO0o();
            } catch (Throwable th) {
                if (c3772oOo000O0 != 0) {
                    c3772oOo000O0.OooO0oo();
                }
                throw th;
            }
        } catch (Throwable th2) {
            C4331oo0o0oOO.OooO0o();
            throw th2;
        }
    }

    public final void OooOo0o() {
        Oooo00O();
        this.Oooo00o.OooO0OO(new C4316oo0o0OO0("Failed to load resource", new ArrayList(this.OooOo00)));
        OooOoO0();
    }

    @InterfaceC1485da
    public <Z> InterfaceC5371vm<Z> OooOoO(EnumC3413oO0oOo enumC3413oO0oOo, @InterfaceC1485da InterfaceC5371vm<Z> interfaceC5371vm) {
        InterfaceC5371vm<Z> interfaceC5371vmOooO00o;
        EA<Z> ea;
        EnumC3764oOOooooO enumC3764oOOooooOOooO00o;
        InterfaceC4889ooooOoO c3412oO0oOOoo;
        Class<?> cls = interfaceC5371vm.get().getClass();
        InterfaceC0557Em<Z> interfaceC0557EmOooOOO = null;
        if (enumC3413oO0oOo != EnumC3413oO0oOo.RESOURCE_DISK_CACHE) {
            EA<Z> eaOooOOoo = this.OooOOoo.OooOOoo(cls);
            ea = eaOooOOoo;
            interfaceC5371vmOooO00o = eaOooOOoo.OooO00o(this.OooOoO, interfaceC5371vm, this.OooOooO, this.OooOooo);
        } else {
            interfaceC5371vmOooO00o = interfaceC5371vm;
            ea = null;
        }
        if (!interfaceC5371vm.equals(interfaceC5371vmOooO00o)) {
            interfaceC5371vm.OooO00o();
        }
        if (this.OooOOoo.OooOo0o(interfaceC5371vmOooO00o)) {
            interfaceC0557EmOooOOO = this.OooOOoo.OooOOO(interfaceC5371vmOooO00o);
            enumC3764oOOooooOOooO00o = interfaceC0557EmOooOOO.OooO00o(this.Oooo00O);
        } else {
            enumC3764oOOooooOOooO00o = EnumC3764oOOooooO.NONE;
        }
        InterfaceC0557Em interfaceC0557Em = interfaceC0557EmOooOOO;
        if (!this.Oooo000.OooO0Oo(!this.OooOOoo.OooOoO0(this.Oooo), enumC3413oO0oOo, enumC3764oOOooooOOooO00o)) {
            return interfaceC5371vmOooO00o;
        }
        if (interfaceC0557Em == null) {
            throw new C5302ul.C5303OooO0Oo(interfaceC5371vmOooO00o.get().getClass());
        }
        int i = OooO00o.OooO0OO[enumC3764oOOooooOOooO00o.ordinal()];
        if (i == 1) {
            c3412oO0oOOoo = new C3412oO0oOOoo(this.Oooo, this.OooOoOO);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + enumC3764oOOooooOOooO00o);
            }
            c3412oO0oOOoo = new C5565ym(this.OooOOoo.OooO0O0(), this.Oooo, this.OooOoOO, this.OooOooO, this.OooOooo, ea, cls, this.Oooo00O);
        }
        C3772oOo000O0 c3772oOo000O0OooO0o0 = C3772oOo000O0.OooO0o0(interfaceC5371vmOooO00o);
        this.OooOo.OooO0Oo(c3412oO0oOOoo, interfaceC0557Em, c3772oOo000O0OooO0o0);
        return c3772oOo000O0OooO0o0;
    }

    public final void OooOoO0() {
        if (this.OooOoO0.OooO0OO()) {
            OooOoo0();
        }
    }

    public void OooOoOO(boolean z) {
        if (this.OooOoO0.OooO0Oo(z)) {
            OooOoo0();
        }
    }

    public final void OooOoo(EnumC3462OooO0oO enumC3462OooO0oO) {
        this.Oooo0OO = enumC3462OooO0oO;
        this.Oooo00o.OooO0Oo(this);
    }

    public final void OooOoo0() {
        this.OooOoO0.OooO0o0();
        this.OooOo.OooO00o();
        this.OooOOoo.OooO00o();
        this.o000oOoO = false;
        this.OooOoO = null;
        this.OooOoOO = null;
        this.Oooo00O = null;
        this.OooOoo0 = null;
        this.OooOoo = null;
        this.Oooo00o = null;
        this.Oooo0O0 = null;
        this.OoooOO0 = null;
        this.Oooo0oo = null;
        this.Oooo = null;
        this.OoooO0 = null;
        this.OoooO0O = null;
        this.OoooO = null;
        this.Oooo0o0 = 0L;
        this.OoooOOO = false;
        this.Oooo0oO = null;
        this.OooOo00.clear();
        this.OooOo0o.OooO00o(this);
    }

    public final void OooOooO() {
        this.Oooo0oo = Thread.currentThread();
        this.Oooo0o0 = C4699ooo00O0.OooO0O0();
        boolean zOooO00o = false;
        while (!this.OoooOOO && this.OoooOO0 != null && !(zOooO00o = this.OoooOO0.OooO00o())) {
            this.Oooo0O0 = OooOOOO(this.Oooo0O0);
            this.OoooOO0 = OooOOO();
            if (this.Oooo0O0 == EnumC3463OooO0oo.SOURCE) {
                OooOoo(EnumC3462OooO0oO.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.Oooo0O0 == EnumC3463OooO0oo.FINISHED || this.OoooOOO) && !zOooO00o) {
            OooOo0o();
        }
    }

    public final <Data, ResourceType> InterfaceC5371vm<R> OooOooo(Data data, EnumC3413oO0oOo enumC3413oO0oOo, O0oOOO<Data, ResourceType, R> o0oOOO) throws C4316oo0o0OO0 {
        C0466Bc c0466BcOooOOOo = OooOOOo(enumC3413oO0oOo);
        com.bumptech.glide.load.data.OooO00o<Data> oooO00oOooOO0o = this.OooOoO.OooO().OooOO0o(data);
        try {
            return o0oOOO.OooO0O0(oooO00oOooOO0o, c0466BcOooOOOo, this.OooOooO, this.OooOooo, new OooO0OO(enumC3413oO0oOo));
        } finally {
            oooO00oOooOO0o.OooO0O0();
        }
    }

    public final void Oooo000() {
        int i = OooO00o.OooO00o[this.Oooo0OO.ordinal()];
        if (i == 1) {
            this.Oooo0O0 = OooOOOO(EnumC3463OooO0oo.INITIALIZE);
            this.OoooOO0 = OooOOO();
        } else if (i != 2) {
            if (i == 3) {
                OooOOO0();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.Oooo0OO);
        }
        OooOooO();
    }

    public final void Oooo00O() {
        Throwable th;
        this.OooOo0.OooO0OO();
        if (!this.o000oOoO) {
            this.o000oOoO = true;
            return;
        }
        if (this.OooOo00.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.OooOo00;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    public boolean Oooo00o() {
        EnumC3463OooO0oo enumC3463OooO0ooOooOOOO = OooOOOO(EnumC3463OooO0oo.INITIALIZE);
        return enumC3463OooO0ooOooOOOO == EnumC3463OooO0oo.RESOURCE_CACHE || enumC3463OooO0ooOooOOOO == EnumC3463OooO0oo.DATA_CACHE;
    }

    @Override // java.lang.Runnable
    public void run() {
        C4331oo0o0oOO.OooO0Oo("DecodeJob#run(reason=%s, model=%s)", this.Oooo0OO, this.Oooo0oO);
        InterfaceC3414oO0oOo0<?> interfaceC3414oO0oOo0 = this.OoooO;
        try {
            try {
                if (this.OoooOOO) {
                    OooOo0o();
                    if (interfaceC3414oO0oOo0 != null) {
                        interfaceC3414oO0oOo0.OooO0O0();
                    }
                    C4331oo0o0oOO.OooO0o();
                    return;
                }
                Oooo000();
                if (interfaceC3414oO0oOo0 != null) {
                    interfaceC3414oO0oOo0.OooO0O0();
                }
                C4331oo0o0oOO.OooO0o();
            } catch (Throwable th) {
                if (interfaceC3414oO0oOo0 != null) {
                    interfaceC3414oO0oOo0.OooO0O0();
                }
                C4331oo0o0oOO.OooO0o();
                throw th;
            }
        } catch (C2878o0o000OO e) {
            throw e;
        } catch (Throwable th2) {
            if (Log.isLoggable(OoooOo0, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("DecodeJob threw unexpectedly, isCancelled: ");
                sb.append(this.OoooOOO);
                sb.append(", stage: ");
                sb.append(this.Oooo0O0);
            }
            if (this.Oooo0O0 != EnumC3463OooO0oo.ENCODE) {
                this.OooOo00.add(th2);
                OooOo0o();
            }
            if (!this.OoooOOO) {
                throw th2;
            }
            throw th2;
        }
    }
}
