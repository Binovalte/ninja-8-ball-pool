package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
public final class RB<T> extends PB<T> {
    public final C4386oo0ooo0 OooO00o;
    public final PB<T> OooO0O0;
    public final Type OooO0OO;

    public RB(C4386oo0ooo0 c4386oo0ooo0, PB<T> pb, Type type) {
        this.OooO00o = c4386oo0ooo0;
        this.OooO0O0 = pb;
        this.OooO0OO = type;
    }

    @Override // com.ninja.engine.PB
    public void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException {
        PB<T> pbOooOOOo = this.OooO0O0;
        Type typeOooOO0 = OooOO0(this.OooO0OO, t);
        if (typeOooOO0 != this.OooO0OO) {
            pbOooOOOo = this.OooO00o.OooOOOo(C1391cC.OooO0OO(typeOooOO0));
            if (pbOooOOOo instanceof C2069ll.OooO0O0) {
                PB<T> pb = this.OooO0O0;
                if (!(pb instanceof C2069ll.OooO0O0)) {
                    pbOooOOOo = pb;
                }
            }
        }
        pbOooOOOo.OooO(c4811oooOoOOo, t);
    }

    @Override // com.ninja.engine.PB
    public T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
        return this.OooO0O0.OooO0o0(c4797oooOOoo);
    }

    public final Type OooOO0(Type type, Object obj) {
        if (obj != null) {
            return (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type;
        }
        return type;
    }
}
