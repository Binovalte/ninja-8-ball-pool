package com.ninja.engine;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3836oOoOOO0 {
    public static final int OooO00o = OooO0o(Throwable.class, -1);

    @InterfaceC1993ka
    public static final AbstractC3380oO0o0o0O OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOO0$OooO00o */
    public static final class OooO00o<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C3187oO00O0o.OooOO0o(Integer.valueOf(((Constructor) t2).getParameterTypes().length), Integer.valueOf(((Constructor) t).getParameterTypes().length));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOO0$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00 {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Void OooOoO(@InterfaceC1993ka Throwable th) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOO0$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(Constructor constructor) {
            super(1);
            this.OooOo00 = constructor;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Throwable OooOoO(@InterfaceC1993ka Throwable th) {
            Object objOooO0O0;
            try {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                Object objNewInstance = this.OooOo00.newInstance(th.getMessage(), th);
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                objOooO0O0 = C1241Zm.OooO0O0((Throwable) objNewInstance);
                if (C1241Zm.OooO(objOooO0O0)) {
                    objOooO0O0 = null;
                }
                return (Throwable) objOooO0O0;
            } catch (Throwable th2) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th2));
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOO0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3837OooO0Oo extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3837OooO0Oo(Constructor constructor) {
            super(1);
            this.OooOo00 = constructor;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Throwable OooOoO(@InterfaceC1993ka Throwable th) {
            Object objOooO0O0;
            try {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                Object objNewInstance = this.OooOo00.newInstance(th);
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                objOooO0O0 = C1241Zm.OooO0O0((Throwable) objNewInstance);
                if (C1241Zm.OooO(objOooO0O0)) {
                    objOooO0O0 = null;
                }
                return (Throwable) objOooO0O0;
            } catch (Throwable th2) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th2));
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOO0$OooO0o */
    public static final class OooO0o extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0o(Constructor constructor) {
            super(1);
            this.OooOo00 = constructor;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Throwable OooOoO(@InterfaceC1993ka Throwable th) {
            Object objOooO0O0;
            try {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                Object objNewInstance = this.OooOo00.newInstance(null);
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                Throwable th2 = (Throwable) objNewInstance;
                th2.initCause(th);
                objOooO0O0 = C1241Zm.OooO0O0(th2);
                return (Throwable) (C1241Zm.OooO(objOooO0O0) ? null : objOooO0O0);
            } catch (Throwable th3) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th3));
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOO0$OooO0o0, reason: case insensitive filesystem */
    public static final class C3838OooO0o0 extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, Throwable> {
        public final /* synthetic */ Constructor OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3838OooO0o0(Constructor constructor) {
            super(1);
            this.OooOo00 = constructor;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Throwable OooOoO(@InterfaceC1993ka Throwable th) {
            Object objOooO0O0;
            try {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                Object objNewInstance = this.OooOo00.newInstance(th.getMessage());
                if (objNewInstance == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                Throwable th2 = (Throwable) objNewInstance;
                th2.initCause(th);
                objOooO0O0 = C1241Zm.OooO0O0(th2);
                if (C1241Zm.OooO(objOooO0O0)) {
                    objOooO0O0 = null;
                }
                return (Throwable) objOooO0O0;
            } catch (Throwable th3) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th3));
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOO0$OooO0oO, reason: case insensitive filesystem */
    public static final class C3839OooO0oO extends O000OO0O implements InterfaceC4234oo0OO00<Throwable, Throwable> {
        public final /* synthetic */ InterfaceC4234oo0OO00<Throwable, Throwable> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3839OooO0oO(InterfaceC4234oo0OO00<? super Throwable, ? extends Throwable> interfaceC4234oo0OO00) {
            super(1);
            this.OooOo00 = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Throwable OooOoO(@InterfaceC1993ka Throwable th) {
            Object objOooO0O0;
            InterfaceC4234oo0OO00<Throwable, Throwable> interfaceC4234oo0OO00 = this.OooOo00;
            try {
                C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(interfaceC4234oo0OO00.OooOoO(th));
            } catch (Throwable th2) {
                C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
                objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th2));
            }
            if (C1241Zm.OooO(objOooO0O0)) {
                objOooO0O0 = null;
            }
            return (Throwable) objOooO0O0;
        }
    }

    static {
        AbstractC3380oO0o0o0O abstractC3380oO0o0o0O;
        try {
            abstractC3380oO0o0o0O = C3930oOoo0o0o.OooO00o() ? C1977kI.OooO00o : C3067o0ooO00.OooO00o;
        } catch (Throwable unused) {
            abstractC3380oO0o0o0O = C1977kI.OooO00o;
        }
        OooO0O0 = abstractC3380oO0o0o0O;
    }

    public static final <E extends Throwable> InterfaceC4234oo0OO00<Throwable, Throwable> OooO0O0(Class<E> cls) {
        OooO0O0 oooO0O0 = OooO0O0.OooOo00;
        if (OooO00o != OooO0o(cls, 0)) {
            return oooO0O0;
        }
        Iterator it = C2585o0O000o.oo00o00O(cls.getConstructors(), new OooO00o()).iterator();
        while (it.hasNext()) {
            InterfaceC4234oo0OO00<Throwable, Throwable> interfaceC4234oo0OO00OooO0OO = OooO0OO((Constructor) it.next());
            if (interfaceC4234oo0OO00OooO0OO != null) {
                return interfaceC4234oo0OO00OooO0OO;
            }
        }
        return oooO0O0;
    }

    public static final InterfaceC4234oo0OO00<Throwable, Throwable> OooO0OO(Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new OooO0o(constructor);
        }
        if (length != 1) {
            if (length == 2 && C4897ooooo0.OooO0oO(parameterTypes[0], String.class) && C4897ooooo0.OooO0oO(parameterTypes[1], Throwable.class)) {
                return new OooO0OO(constructor);
            }
            return null;
        }
        Class<?> cls = parameterTypes[0];
        if (C4897ooooo0.OooO0oO(cls, Throwable.class)) {
            return new C3837OooO0Oo(constructor);
        }
        if (C4897ooooo0.OooO0oO(cls, String.class)) {
            return new C3838OooO0o0(constructor);
        }
        return null;
    }

    public static final int OooO0Oo(Class<?> cls, int i) {
        do {
            int i2 = 0;
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i2++;
                }
            }
            i += i2;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i;
    }

    public static final int OooO0o(Class<?> cls, int i) {
        Object objOooO0O0;
        C4812oooOoOo.OooO(cls);
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(Integer.valueOf(OooO0o0(cls, 0, 1, null)));
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
        Integer numValueOf = Integer.valueOf(i);
        if (C1241Zm.OooO(objOooO0O0)) {
            objOooO0O0 = numValueOf;
        }
        return ((Number) objOooO0O0).intValue();
    }

    public static /* synthetic */ int OooO0o0(Class cls, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return OooO0Oo(cls, i);
    }

    public static final InterfaceC4234oo0OO00<Throwable, Throwable> OooO0oO(InterfaceC4234oo0OO00<? super Throwable, ? extends Throwable> interfaceC4234oo0OO00) {
        return new C3839OooO0oO(interfaceC4234oo0OO00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0687Ja
    public static final <E extends Throwable> E OooO0oo(@InterfaceC1993ka E e) {
        Object objOooO0O0;
        if (!(e instanceof InterfaceC3315oO0OOoO)) {
            return (E) OooO0O0.OooO00o(e.getClass()).OooOoO(e);
        }
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(((InterfaceC3315oO0OOoO) e).OooO00o());
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
        if (C1241Zm.OooO(objOooO0O0)) {
            objOooO0O0 = null;
        }
        return (E) objOooO0O0;
    }
}
