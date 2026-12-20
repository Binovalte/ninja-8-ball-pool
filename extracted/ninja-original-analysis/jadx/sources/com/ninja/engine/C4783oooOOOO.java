package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oooOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4783oooOOOO implements QB {
    public final C3244oO00oOOo OooOOoo;

    public C4783oooOOOO(C3244oO00oOOo c3244oO00oOOo) {
        this.OooOOoo = c3244oO00oOOo;
    }

    public PB<?> OooO00o(C3244oO00oOOo c3244oO00oOOo, C4386oo0ooo0 c4386oo0ooo0, C1391cC<?> c1391cC, InterfaceC4784oooOOOO0 interfaceC4784oooOOOO0) {
        PB<?> ib;
        Object objOooO00o = c3244oO00oOOo.OooO00o(C1391cC.OooO0O0(interfaceC4784oooOOOO0.value())).OooO00o();
        if (objOooO00o instanceof PB) {
            ib = (PB) objOooO00o;
        } else if (objOooO00o instanceof QB) {
            ib = ((QB) objOooO00o).OooO0OO(c4386oo0ooo0, c1391cC);
        } else {
            boolean z = objOooO00o instanceof InterfaceC4801oooOo;
            if (!z && !(objOooO00o instanceof InterfaceC4788oooOOOoO)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objOooO00o.getClass().getName() + " as a @JsonAdapter for " + c1391cC.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            ib = new IB<>(z ? (InterfaceC4801oooOo) objOooO00o : null, objOooO00o instanceof InterfaceC4788oooOOOoO ? (InterfaceC4788oooOOOoO) objOooO00o : null, c4386oo0ooo0, c1391cC, null);
        }
        return (ib == null || !interfaceC4784oooOOOO0.nullSafe()) ? ib : ib.OooO0Oo();
    }

    @Override // com.ninja.engine.QB
    public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
        InterfaceC4784oooOOOO0 interfaceC4784oooOOOO0 = (InterfaceC4784oooOOOO0) c1391cC.OooO0o().getAnnotation(InterfaceC4784oooOOOO0.class);
        if (interfaceC4784oooOOOO0 == null) {
            return null;
        }
        return (PB<T>) OooO00o(this.OooOOoo, c4386oo0ooo0, c1391cC, interfaceC4784oooOOOO0);
    }
}
