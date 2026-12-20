package com.ninja.engine;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1#2:231\n1549#3:232\n1620#3,3:233\n1549#3:236\n1620#3,3:237\n1549#3:240\n1620#3,3:241\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n*L\n69#1:232\n69#1:233,3\n71#1:236\n71#1:237,3\n77#1:240\n77#1:241,3\n*E\n"})
public final class JC {

    public /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC4878ooooOO0o.values().length];
            try {
                iArr[EnumC4878ooooOO0o.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4878ooooOO0o.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4878ooooOO0o.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            OooO00o = iArr;
        }
    }

    public /* synthetic */ class OooO0O0 extends C4260oo0OOooo implements InterfaceC4234oo0OO00<Class<?>, Class<?>> {
        public static final OooO0O0 OooOoo0 = new OooO0O0();

        public OooO0O0() {
            super(1, Class.class, "getComponentType", "getComponentType()Ljava/lang/Class;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final Class<?> OooOoO(@InterfaceC1993ka Class<?> cls) {
            C4897ooooo0.OooOOOo(cls, "p0");
            return cls.getComponentType();
        }
    }

    @InterfaceC4564ooOOOooo
    public static final Type OooO0OO(InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo, boolean z) {
        InterfaceC4851oooo0Ooo interfaceC4851oooo0OooOooooO0 = interfaceC4871ooooO0Oo.OooooO0();
        if (interfaceC4851oooo0OooOooooO0 instanceof InterfaceC4873ooooO0oO) {
            return new C1462dC((InterfaceC4873ooooO0oO) interfaceC4851oooo0OooOooooO0);
        }
        if (!(interfaceC4851oooo0OooOooooO0 instanceof InterfaceC4849oooo0Oo0)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC4871ooooO0Oo);
        }
        InterfaceC4849oooo0Oo0 interfaceC4849oooo0Oo0 = (InterfaceC4849oooo0Oo0) interfaceC4851oooo0OooOooooO0;
        Class clsOooO0oO = z ? C4812oooOoOo.OooO0oO(interfaceC4849oooo0Oo0) : C4812oooOoOo.OooO0Oo(interfaceC4849oooo0Oo0);
        List<C4876ooooOO0> listOoooOoo = interfaceC4871ooooO0Oo.OoooOoo();
        if (listOoooOoo.isEmpty()) {
            return clsOooO0oO;
        }
        if (!clsOooO0oO.isArray()) {
            return OooO0o0(clsOooO0oO, listOoooOoo);
        }
        if (clsOooO0oO.getComponentType().isPrimitive()) {
            return clsOooO0oO;
        }
        C4876ooooOO0 c4876ooooOO0 = (C4876ooooOO0) C3124o0ooooo0.o00oO0(listOoooOoo);
        if (c4876ooooOO0 == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC4871ooooO0Oo);
        }
        EnumC4878ooooOO0o enumC4878ooooOO0oOooO00o = c4876ooooOO0.OooO00o();
        InterfaceC4871ooooO0Oo interfaceC4871ooooO0OoOooO0O0 = c4876ooooOO0.OooO0O0();
        int i = enumC4878ooooOO0oOooO00o == null ? -1 : OooO00o.OooO00o[enumC4878ooooOO0oOooO00o.ordinal()];
        if (i == -1 || i == 1) {
            return clsOooO0oO;
        }
        if (i != 2 && i != 3) {
            throw new Y9();
        }
        C4897ooooo0.OooOOO0(interfaceC4871ooooO0OoOooO0O0);
        Type typeOooO0Oo = OooO0Oo(interfaceC4871ooooO0OoOooO0O0, false, 1, null);
        return typeOooO0Oo instanceof Class ? clsOooO0oO : new C4285oo0OoOoo(typeOooO0Oo);
    }

    public static /* synthetic */ Type OooO0Oo(InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return OooO0OO(interfaceC4871ooooO0Oo, z);
    }

    @InterfaceC1993ka
    public static final Type OooO0o(@InterfaceC1993ka InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        Type typeOooo0oo;
        C4897ooooo0.OooOOOo(interfaceC4871ooooO0Oo, "<this>");
        return (!(interfaceC4871ooooO0Oo instanceof InterfaceC4872ooooO0o) || (typeOooo0oo = ((InterfaceC4872ooooO0o) interfaceC4871ooooO0Oo).Oooo0oo()) == null) ? OooO0Oo(interfaceC4871ooooO0Oo, false, 1, null) : typeOooo0oo;
    }

    @InterfaceC4564ooOOOooo
    public static final Type OooO0o0(Class<?> cls, List<C4876ooooOO0> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List<C4876ooooOO0> list2 = list;
            ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(OooO0oO((C4876ooooOO0) it.next()));
            }
            return new C4969pd(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List<C4876ooooOO0> list3 = list;
            ArrayList arrayList2 = new ArrayList(C3117o0oooo00.Ooooo00(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(OooO0oO((C4876ooooOO0) it2.next()));
            }
            return new C4969pd(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeOooO0o0 = OooO0o0(declaringClass, list.subList(length, list.size()));
        List<C4876ooooOO0> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(C3117o0oooo00.Ooooo00(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(OooO0oO((C4876ooooOO0) it3.next()));
        }
        return new C4969pd(cls, typeOooO0o0, arrayList3);
    }

    public static final Type OooO0oO(C4876ooooOO0 c4876ooooOO0) {
        EnumC4878ooooOO0o enumC4878ooooOO0oOooO0oo = c4876ooooOO0.OooO0oo();
        if (enumC4878ooooOO0oOooO0oo == null) {
            return FI.OooOo0.OooO00o();
        }
        InterfaceC4871ooooO0Oo interfaceC4871ooooO0OoOooO0oO = c4876ooooOO0.OooO0oO();
        C4897ooooo0.OooOOO0(interfaceC4871ooooO0OoOooO0oO);
        int i = OooO00o.OooO00o[enumC4878ooooOO0oOooO0oo.ordinal()];
        if (i == 1) {
            return new FI(null, OooO0OO(interfaceC4871ooooO0OoOooO0oO, true));
        }
        if (i == 2) {
            return OooO0OO(interfaceC4871ooooO0OoOooO0oO, true);
        }
        if (i == 3) {
            return new FI(OooO0OO(interfaceC4871ooooO0OoOooO0oO, true), null);
        }
        throw new Y9();
    }

    public static final String OooOO0(Type type) {
        String name;
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            InterfaceC1367bq interfaceC1367bqOooOOO = C1775hq.OooOOO(type, OooO0O0.OooOoo0);
            name = ((Class) C1911jq.o0000o0O(interfaceC1367bqOooOOO)).getName() + C4989pw.o000o0oO("[]", C1911jq.Oooooo0(interfaceC1367bqOooOOO));
        } else {
            name = cls.getName();
        }
        C4897ooooo0.OooOOO0(name);
        return name;
    }

    @InterfaceC4564ooOOOooo
    public static /* synthetic */ void OooO(C4876ooooOO0 c4876ooooOO0) {
    }

    @G
    @InterfaceC5048qt(version = "1.4")
    @InterfaceC4564ooOOOooo
    public static /* synthetic */ void OooO0oo(InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
    }
}
