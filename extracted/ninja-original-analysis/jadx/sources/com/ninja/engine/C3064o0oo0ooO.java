package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0oo0ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,205:1\n1559#2:206\n1590#2,4:207\n1253#2,4:211\n1238#2,4:217\n453#3:215\n403#3:216\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:206\n107#1:207,4\n155#1:211,4\n163#1:217,4\n163#1:215\n163#1:216\n*E\n"})
public final class C3064o0oo0ooO implements InterfaceC4849oooo0Oo0<Object>, InterfaceC3062o0oo0oo {

    @InterfaceC1993ka
    public static final HashMap<String, String> OooOo;

    @InterfaceC1993ka
    public static final Map<Class<? extends InterfaceC4232oo0OO<?>>, Integer> OooOo0;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);

    @InterfaceC1993ka
    public static final HashMap<String, String> OooOo0O;

    @InterfaceC1993ka
    public static final HashMap<String, String> OooOo0o;

    @InterfaceC1993ka
    public static final Map<String, String> OooOoO0;

    @InterfaceC1993ka
    public final Class<?> OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.o0oo0ooO$OooO00o */
    @InterfaceC1585eu({"SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC0687Ja
        public final String OooO00o(@InterfaceC1993ka Class<?> cls) {
            String str;
            C4897ooooo0.OooOOOo(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (!cls.isArray()) {
                String str3 = (String) C3064o0oo0ooO.OooOo.get(cls.getName());
                return str3 == null ? cls.getCanonicalName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) C3064o0oo0ooO.OooOo.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            return str2 == null ? "kotlin.Array" : str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        
            if (r2 == null) goto L13;
         */
        @InterfaceC0687Ja
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String OooO0O0(@InterfaceC1993ka Class<?> cls) {
            String strO0ooOO;
            String str;
            C4897ooooo0.OooOOOo(cls, "jClass");
            String str2 = null;
            if (cls.isAnonymousClass()) {
                return null;
            }
            if (cls.isLocalClass()) {
                String simpleName = cls.getSimpleName();
                Method enclosingMethod = cls.getEnclosingMethod();
                if (enclosingMethod != null) {
                    C4897ooooo0.OooOOO0(simpleName);
                    strO0ooOO = C5051qw.o0ooOO(simpleName, enclosingMethod.getName() + KC.OooO0OO, null, 2, null);
                }
                Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                C4897ooooo0.OooOOO0(simpleName);
                if (enclosingConstructor == null) {
                    return C5051qw.o0oOOo(simpleName, KC.OooO0OO, null, 2, null);
                }
                return C5051qw.o0ooOO(simpleName, enclosingConstructor.getName() + KC.OooO0OO, null, 2, null);
            }
            if (!cls.isArray()) {
                String str3 = (String) C3064o0oo0ooO.OooOoO0.get(cls.getName());
                return str3 == null ? cls.getSimpleName() : str3;
            }
            Class<?> componentType = cls.getComponentType();
            strO0ooOO = "Array";
            if (componentType.isPrimitive() && (str = (String) C3064o0oo0ooO.OooOoO0.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            if (str2 != null) {
                return str2;
            }
            return strO0ooOO;
        }

        public final boolean OooO0OO(@InterfaceC0687Ja Object obj, @InterfaceC1993ka Class<?> cls) {
            C4897ooooo0.OooOOOo(cls, "jClass");
            Map map = C3064o0oo0ooO.OooOo0;
            C4897ooooo0.OooOOO(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(cls);
            if (num != null) {
                return YB.OooOoo0(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = C4812oooOoOo.OooO0oO(C4812oooOoOo.OooO(cls));
            }
            return cls.isInstance(obj);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 0;
        List listOooo0oo = C3114o0oooOoO.Oooo0oo(InterfaceC4236oo0OO00o.class, InterfaceC4234oo0OO00.class, InterfaceC4244oo0OO0oo.class, InterfaceC4245oo0OOO00.class, InterfaceC4247oo0OOOo.class, InterfaceC4248oo0OOOoO.class, InterfaceC4698ooo0000O.class, InterfaceC4697ooo00000.class, InterfaceC4249oo0OOOoo.class, InterfaceC4252oo0OOo00.class, InterfaceC4235oo0OO000.class, InterfaceC4262oo0Oo0.class, InterfaceC4286oo0Ooo.class, InterfaceC4274oo0OoO.class, InterfaceC4233oo0OO0.class, InterfaceC4256oo0OOoOO.class, InterfaceC4240oo0OO0Oo.class, InterfaceC4253oo0OOo0O.class, InterfaceC4238oo0OO0O0.class, InterfaceC4237oo0OO0O.class, InterfaceC4242oo0OO0o0.class, InterfaceC4241oo0OO0o.class, InterfaceC4243oo0OO0oO.class);
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(listOooo0oo, 10));
        for (Object obj : listOooo0oo) {
            int i2 = i + 1;
            if (i < 0) {
                C3114o0oooOoO.OoooOoO();
            }
            arrayList.add(MB.OooO00o((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        OooOo0 = M0.o000000(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put(InterfaceC1967kC.OooO0O0.OooO0o, "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put(InterfaceC1967kC.OooO0O0.OooO0OO, "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        OooOo0O = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        OooOo0o = map2;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        C4897ooooo0.OooOOOO(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            C4897ooooo0.OooOOO0(str);
            sb.append(C5051qw.o00oOOOO(str, '.', null, 2, null));
            sb.append("CompanionObject");
            C1996kd c1996kdOooO00o = MB.OooO00o(sb.toString(), str + ".Companion");
            map3.put(c1996kdOooO00o.OooO0o0(), c1996kdOooO00o.OooO0o());
        }
        for (Map.Entry<Class<? extends InterfaceC4232oo0OO<?>>, Integer> entry : OooOo0.entrySet()) {
            map3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        OooOo = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(L0.OooOO0(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), C5051qw.o00oOOOO((String) entry2.getValue(), '.', null, 2, null));
        }
        OooOoO0 = linkedHashMap;
    }

    public C3064o0oo0ooO(@InterfaceC1993ka Class<?> cls) {
        C4897ooooo0.OooOOOo(cls, "jClass");
        this.OooOOoo = cls;
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0, com.ninja.engine.InterfaceC4854oooo0o00
    @InterfaceC1993ka
    public Collection<InterfaceC4847oooo0OOo<?>> OooO() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC0687Ja
    public EnumC4875ooooOO OooO0OO() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean OooO0Oo() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC1993ka
    public List<InterfaceC4873ooooO0oO> OooO0o0() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean OooO0oO() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC0687Ja
    public String OooOO0o() {
        return OooOo00.OooO00o(OooOOOO());
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC1993ka
    public Collection<InterfaceC4849oooo0Oo0<?>> OooOOO0() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC3062o0oo0oo
    @InterfaceC1993ka
    public Class<?> OooOOOO() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC1993ka
    public Collection<InterfaceC4853oooo0o0<Object>> OooOOOo() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean OooOo0O() {
        OooOoO();
        throw new O000000O();
    }

    public final Void OooOoO() {
        throw new O00000OO();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC1993ka
    public List<InterfaceC4849oooo0Oo0<? extends Object>> OooOoOO() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean OooOooo() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC1993ka
    public List<InterfaceC4871ooooO0Oo> Oooo0() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean Oooo000() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC0687Ja
    public String Oooo00O() {
        return OooOo00.OooO0O0(OooOOOO());
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC0687Ja
    public Object Oooo0o() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean OoooO() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean OoooO0() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    @InterfaceC5048qt(version = "1.1")
    public boolean OooooOo(@InterfaceC0687Ja Object obj) {
        return OooOo00.OooO0OO(obj, OooOOOO());
    }

    @Override // com.ninja.engine.InterfaceC4846oooo0OOO
    @InterfaceC1993ka
    public List<Annotation> Oooooo0() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean equals(@InterfaceC0687Ja Object obj) {
        return (obj instanceof C3064o0oo0ooO) && C4897ooooo0.OooO0oO(C4812oooOoOo.OooO0oO(this), C4812oooOoOo.OooO0oO((InterfaceC4849oooo0Oo0) obj));
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public int hashCode() {
        return C4812oooOoOo.OooO0oO(this).hashCode();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean isOpen() {
        OooOoO();
        throw new O000000O();
    }

    @Override // com.ninja.engine.InterfaceC4849oooo0Oo0
    public boolean o0ooOO0() {
        OooOoO();
        throw new O000000O();
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOOOO().toString() + C1906jl.OooO0O0;
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void OooOoo() {
    }

    @InterfaceC5048qt(version = "1.3")
    public static /* synthetic */ void OooOoo0() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void OooOooO() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void Oooo0o0() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void Oooo0oO() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void OoooO00() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void OoooO0O() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void OoooOO0() {
    }

    @InterfaceC5048qt(version = "1.4")
    public static /* synthetic */ void OoooOOO() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void OoooOOo() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void OoooOo0() {
    }

    @InterfaceC5048qt(version = "1.1")
    public static /* synthetic */ void Ooooo00() {
    }

    @InterfaceC5048qt(version = "1.5")
    public static /* synthetic */ void Ooooo0o() {
    }
}
