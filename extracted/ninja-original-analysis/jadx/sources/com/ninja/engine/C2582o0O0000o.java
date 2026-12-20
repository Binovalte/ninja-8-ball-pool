package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o0O0000o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2582o0O0000o<E> extends PB<Object> {
    public static final QB OooO0OO = new OooO00o();
    public final Class<E> OooO00o;
    public final PB<E> OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o0O0000o$OooO00o */
    public static class OooO00o implements QB {
        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            Type typeOooO0oo = c1391cC.OooO0oo();
            if (!(typeOooO0oo instanceof GenericArrayType) && (!(typeOooO0oo instanceof Class) || !((Class) typeOooO0oo).isArray())) {
                return null;
            }
            Type typeOooO0oO = C0860OooO0O0.OooO0oO(typeOooO0oo);
            return new C2582o0O0000o(c4386oo0ooo0, c4386oo0ooo0.OooOOOo(C1391cC.OooO0OO(typeOooO0oO)), C0860OooO0O0.OooOO0O(typeOooO0oO));
        }
    }

    public C2582o0O0000o(C4386oo0ooo0 c4386oo0ooo0, PB<E> pb, Class<E> cls) {
        this.OooO0O0 = new RB(c4386oo0ooo0, pb, cls);
        this.OooO00o = cls;
    }

    @Override // com.ninja.engine.PB
    public void OooO(C4811oooOoOOo c4811oooOoOOo, Object obj) throws IOException {
        if (obj == null) {
            c4811oooOoOOo.OooOoOO();
            return;
        }
        c4811oooOoOOo.OooO0OO();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.OooO0O0.OooO(c4811oooOoOOo, (E) Array.get(obj, i));
        }
        c4811oooOoOOo.OooO0oo();
    }

    @Override // com.ninja.engine.PB
    public Object OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
        if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
            c4797oooOOoo.o000oOoO();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c4797oooOOoo.OooO00o();
        while (c4797oooOOoo.OooOOO0()) {
            arrayList.add(this.OooO0O0.OooO0o0(c4797oooOOoo));
        }
        c4797oooOOoo.OooO0oo();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.OooO00o, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }
}
