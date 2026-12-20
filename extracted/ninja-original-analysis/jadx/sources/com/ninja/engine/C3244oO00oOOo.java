package com.ninja.engine;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: renamed from: com.ninja.engine.oO00oOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3244oO00oOOo {
    public final Map<Type, InterfaceC4649ooOoOOOo<?>> OooO00o;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO */
    public class OooO<T> implements InterfaceC1896jb<T> {
        public OooO() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO00o */
    public class OooO00o<T> implements InterfaceC1896jb<T> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO0O0 */
    public class OooO0O0<T> implements InterfaceC1896jb<T> {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO0OO */
    public class OooO0OO<T> implements InterfaceC1896jb<T> {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO0Oo, reason: case insensitive filesystem */
    public class C3245OooO0Oo<T> implements InterfaceC1896jb<T> {
        public C3245OooO0Oo() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new C2779o0Oo00O();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO0o */
    public class OooO0o<T> implements InterfaceC1896jb<T> {
        public final /* synthetic */ InterfaceC4649ooOoOOOo OooO00o;
        public final /* synthetic */ Type OooO0O0;

        public OooO0o(InterfaceC4649ooOoOOOo interfaceC4649ooOoOOOo, Type type) {
            this.OooO00o = interfaceC4649ooOoOOOo;
            this.OooO0O0 = type;
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) this.OooO00o.OooO00o(this.OooO0O0);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO0o0, reason: case insensitive filesystem */
    public class C3246OooO0o0<T> implements InterfaceC1896jb<T> {
        public final AbstractC5153sE OooO00o = AbstractC5153sE.OooO0O0();
        public final /* synthetic */ Class OooO0O0;
        public final /* synthetic */ Type OooO0OO;

        public C3246OooO0o0(Class cls, Type type) {
            this.OooO0O0 = cls;
            this.OooO0OO = type;
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            try {
                return (T) this.OooO00o.OooO0OO(this.OooO0O0);
            } catch (Exception e) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.OooO0OO + ". Register an InstanceCreator with Gson for this type may fix this problem.", e);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO0oO, reason: case insensitive filesystem */
    public class C3247OooO0oO<T> implements InterfaceC1896jb<T> {
        public final /* synthetic */ InterfaceC4649ooOoOOOo OooO00o;
        public final /* synthetic */ Type OooO0O0;

        public C3247OooO0oO(InterfaceC4649ooOoOOOo interfaceC4649ooOoOOOo, Type type) {
            this.OooO00o = interfaceC4649ooOoOOOo;
            this.OooO0O0 = type;
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) this.OooO00o.OooO00o(this.OooO0O0);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooO0oo, reason: case insensitive filesystem */
    public class C3248OooO0oo<T> implements InterfaceC1896jb<T> {
        public final /* synthetic */ Constructor OooO00o;

        public C3248OooO0oo(Constructor constructor) {
            this.OooO00o = constructor;
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            try {
                return (T) this.OooO00o.newInstance(null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.OooO00o + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.OooO00o + " with no args", e3.getTargetException());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooOO0 */
    public class OooOO0<T> implements InterfaceC1896jb<T> {
        public final /* synthetic */ Type OooO00o;

        public OooOO0(Type type) {
            this.OooO00o = type;
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            Type type = this.OooO00o;
            if (!(type instanceof ParameterizedType)) {
                throw new C4791oooOOo0("Invalid EnumSet type: " + this.OooO00o.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new C4791oooOOo0("Invalid EnumSet type: " + this.OooO00o.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooOO0O */
    public class OooOO0O<T> implements InterfaceC1896jb<T> {
        public OooOO0O() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooOO0o, reason: case insensitive filesystem */
    public class C3249OooOO0o<T> implements InterfaceC1896jb<T> {
        public C3249OooOO0o() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooOOO */
    public class OooOOO<T> implements InterfaceC1896jb<T> {
        public OooOOO() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oO00oOOo$OooOOO0 */
    public class OooOOO0<T> implements InterfaceC1896jb<T> {
        public OooOOO0() {
        }

        @Override // com.ninja.engine.InterfaceC1896jb
        public T OooO00o() {
            return (T) new ArrayList();
        }
    }

    public C3244oO00oOOo(Map<Type, InterfaceC4649ooOoOOOo<?>> map) {
        this.OooO00o = map;
    }

    public <T> InterfaceC1896jb<T> OooO00o(C1391cC<T> c1391cC) {
        Type typeOooO0oo = c1391cC.OooO0oo();
        Class<? super T> clsOooO0o = c1391cC.OooO0o();
        InterfaceC4649ooOoOOOo<?> interfaceC4649ooOoOOOo = this.OooO00o.get(typeOooO0oo);
        if (interfaceC4649ooOoOOOo != null) {
            return new OooO0o(interfaceC4649ooOoOOOo, typeOooO0oo);
        }
        InterfaceC4649ooOoOOOo<?> interfaceC4649ooOoOOOo2 = this.OooO00o.get(clsOooO0o);
        if (interfaceC4649ooOoOOOo2 != null) {
            return new C3247OooO0oO(interfaceC4649ooOoOOOo2, typeOooO0oo);
        }
        InterfaceC1896jb<T> interfaceC1896jbOooO0O0 = OooO0O0(clsOooO0o);
        if (interfaceC1896jbOooO0O0 != null) {
            return interfaceC1896jbOooO0O0;
        }
        InterfaceC1896jb<T> interfaceC1896jbOooO0OO = OooO0OO(typeOooO0oo, clsOooO0o);
        return interfaceC1896jbOooO0OO != null ? interfaceC1896jbOooO0OO : OooO0Oo(typeOooO0oo, clsOooO0o);
    }

    public final <T> InterfaceC1896jb<T> OooO0O0(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return new C3248OooO0oo(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final <T> InterfaceC1896jb<T> OooO0OO(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new OooO();
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new OooOO0(type);
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new OooOO0O();
            }
            return Queue.class.isAssignableFrom(cls) ? new C3249OooOO0o() : new OooOOO0();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new OooOOO();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new OooO00o();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new OooO0O0();
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C1391cC.OooO0OO(((ParameterizedType) type).getActualTypeArguments()[0]).OooO0o())) ? new C3245OooO0Oo() : new OooO0OO();
    }

    public final <T> InterfaceC1896jb<T> OooO0Oo(Type type, Class<? super T> cls) {
        return new C3246OooO0o0(cls, type);
    }

    public String toString() {
        return this.OooO00o.toString();
    }
}
