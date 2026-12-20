package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.kE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1973kE<Model> implements G6<Model, Model> {
    public static final C1973kE<?> OooO00o = new C1973kE<>();

    @Deprecated
    public C1973kE() {
    }

    public static <T> C1973kE<T> OooO0OO() {
        return (C1973kE<T>) OooO00o;
    }

    @Override // com.ninja.engine.G6
    public boolean OooO00o(@InterfaceC1485da Model model) {
        return true;
    }

    @Override // com.ninja.engine.G6
    public G6.OooO00o<Model> OooO0O0(@InterfaceC1485da Model model, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(model), new OooO0O0(model));
    }

    /* JADX INFO: renamed from: com.ninja.engine.kE$OooO00o */
    public static class OooO00o<Model> implements H6<Model, Model> {
        public static final OooO00o<?> OooO00o = new OooO00o<>();

        @Deprecated
        public OooO00o() {
        }

        public static <T> OooO00o<T> OooO00o() {
            return (OooO00o<T>) OooO00o;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Model, Model> OooO0o0(B7 b7) {
            return C1973kE.OooO0OO();
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.kE$OooO0O0 */
    public static class OooO0O0<Model> implements InterfaceC3414oO0oOo0<Model> {
        public final Model OooOOoo;

        public OooO0O0(Model model) {
            this.OooOOoo = model;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<Model> OooO00o() {
            return (Class<Model>) this.OooOOoo.getClass();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super Model> oooO00o) {
            oooO00o.OooO0o0(this.OooOOoo);
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
        }
    }
}
