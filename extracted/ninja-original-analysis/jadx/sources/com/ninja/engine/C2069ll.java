package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.ll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2069ll implements QB {
    public final C3244oO00oOOo OooOOoo;
    public final C3843oOoOOOO OooOo0;
    public final InterfaceC3897oOoo OooOo00;
    public final C4783oooOOOO OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.ll$OooO00o */
    public class OooO00o extends OooO0OO {
        public final /* synthetic */ boolean OooO;
        public final /* synthetic */ Field OooO0Oo;
        public final /* synthetic */ PB OooO0o;
        public final /* synthetic */ boolean OooO0o0;
        public final /* synthetic */ C4386oo0ooo0 OooO0oO;
        public final /* synthetic */ C1391cC OooO0oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, boolean z, boolean z2, Field field, boolean z3, PB pb, C4386oo0ooo0 c4386oo0ooo0, C1391cC c1391cC, boolean z4) {
            super(str, z, z2);
            this.OooO0Oo = field;
            this.OooO0o0 = z3;
            this.OooO0o = pb;
            this.OooO0oO = c4386oo0ooo0;
            this.OooO0oo = c1391cC;
            this.OooO = z4;
        }

        @Override // com.ninja.engine.C2069ll.OooO0OO
        public void OooO00o(C4797oooOOoo c4797oooOOoo, Object obj) throws IllegalAccessException, IOException {
            Object objOooO0o0 = this.OooO0o.OooO0o0(c4797oooOOoo);
            if (objOooO0o0 == null && this.OooO) {
                return;
            }
            this.OooO0Oo.set(obj, objOooO0o0);
        }

        @Override // com.ninja.engine.C2069ll.OooO0OO
        public void OooO0O0(C4811oooOoOOo c4811oooOoOOo, Object obj) throws IllegalAccessException, IOException {
            (this.OooO0o0 ? this.OooO0o : new RB(this.OooO0oO, this.OooO0o, this.OooO0oo.OooO0oo())).OooO(c4811oooOoOOo, this.OooO0Oo.get(obj));
        }

        @Override // com.ninja.engine.C2069ll.OooO0OO
        public boolean OooO0OO(Object obj) throws IllegalAccessException, IOException {
            return this.OooO0O0 && this.OooO0Oo.get(obj) != obj;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ll$OooO0O0 */
    public static final class OooO0O0<T> extends PB<T> {
        public final InterfaceC1896jb<T> OooO00o;
        public final Map<String, OooO0OO> OooO0O0;

        public OooO0O0(InterfaceC1896jb<T> interfaceC1896jb, Map<String, OooO0OO> map) {
            this.OooO00o = interfaceC1896jb;
            this.OooO0O0 = map;
        }

        @Override // com.ninja.engine.PB
        public void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException {
            if (t == null) {
                c4811oooOoOOo.OooOoOO();
                return;
            }
            c4811oooOoOOo.OooO0Oo();
            try {
                for (OooO0OO oooO0OO : this.OooO0O0.values()) {
                    if (oooO0OO.OooO0OO(t)) {
                        c4811oooOoOOo.OooOOoo(oooO0OO.OooO00o);
                        oooO0OO.OooO0O0(c4811oooOoOOo, t);
                    }
                }
                c4811oooOoOOo.OooOO0();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        @Override // com.ninja.engine.PB
        public T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            T tOooO00o = this.OooO00o.OooO00o();
            try {
                c4797oooOOoo.OooO0O0();
                while (c4797oooOOoo.OooOOO0()) {
                    OooO0OO oooO0OO = this.OooO0O0.get(c4797oooOOoo.OoooO0O());
                    if (oooO0OO == null || !oooO0OO.OooO0OO) {
                        c4797oooOOoo.oo0o0Oo();
                    } else {
                        oooO0OO.OooO00o(c4797oooOOoo, tOooO00o);
                    }
                }
                c4797oooOOoo.OooOO0();
                return tOooO00o;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new C4804oooOoO0(e2);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ll$OooO0OO */
    public static abstract class OooO0OO {
        public final String OooO00o;
        public final boolean OooO0O0;
        public final boolean OooO0OO;

        public OooO0OO(String str, boolean z, boolean z2) {
            this.OooO00o = str;
            this.OooO0O0 = z;
            this.OooO0OO = z2;
        }

        public abstract void OooO00o(C4797oooOOoo c4797oooOOoo, Object obj) throws IllegalAccessException, IOException;

        public abstract void OooO0O0(C4811oooOoOOo c4811oooOoOOo, Object obj) throws IllegalAccessException, IOException;

        public abstract boolean OooO0OO(Object obj) throws IllegalAccessException, IOException;
    }

    public C2069ll(C3244oO00oOOo c3244oO00oOOo, InterfaceC3897oOoo interfaceC3897oOoo, C3843oOoOOOO c3843oOoOOOO, C4783oooOOOO c4783oooOOOO) {
        this.OooOOoo = c3244oO00oOOo;
        this.OooOo00 = interfaceC3897oOoo;
        this.OooOo0 = c3843oOoOOOO;
        this.OooOo0O = c4783oooOOOO;
    }

    public static boolean OooO0Oo(Field field, boolean z, C3843oOoOOOO c3843oOoOOOO) {
        return (c3843oOoOOOO.OooO0o(field.getType(), z) || c3843oOoOOOO.OooO0oO(field, z)) ? false : true;
    }

    public final OooO0OO OooO00o(C4386oo0ooo0 c4386oo0ooo0, Field field, String str, C1391cC<?> c1391cC, boolean z, boolean z2) {
        boolean zOooO0O0 = C5618zh.OooO0O0(c1391cC.OooO0o());
        InterfaceC4784oooOOOO0 interfaceC4784oooOOOO0 = (InterfaceC4784oooOOOO0) field.getAnnotation(InterfaceC4784oooOOOO0.class);
        PB<?> pbOooO00o = interfaceC4784oooOOOO0 != null ? this.OooOo0O.OooO00o(this.OooOOoo, c4386oo0ooo0, c1391cC, interfaceC4784oooOOOO0) : null;
        boolean z3 = pbOooO00o != null;
        if (pbOooO00o == null) {
            pbOooO00o = c4386oo0ooo0.OooOOOo(c1391cC);
        }
        return new OooO00o(str, z, z2, field, z3, pbOooO00o, c4386oo0ooo0, c1391cC, zOooO0O0);
    }

    public boolean OooO0O0(Field field, boolean z) {
        return OooO0Oo(field, z, this.OooOo0);
    }

    @Override // com.ninja.engine.QB
    public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
        Class<? super T> clsOooO0o = c1391cC.OooO0o();
        if (Object.class.isAssignableFrom(clsOooO0o)) {
            return new OooO0O0(this.OooOOoo.OooO00o(c1391cC), OooO0o0(c4386oo0ooo0, c1391cC, clsOooO0o));
        }
        return null;
    }

    public final List<String> OooO0o(Field field) {
        InterfaceC4924oq interfaceC4924oq = (InterfaceC4924oq) field.getAnnotation(InterfaceC4924oq.class);
        if (interfaceC4924oq == null) {
            return Collections.singletonList(this.OooOo00.OooO0OO(field));
        }
        String strValue = interfaceC4924oq.value();
        String[] strArrAlternate = interfaceC4924oq.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        for (String str : strArrAlternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public final Map<String, OooO0OO> OooO0o0(C4386oo0ooo0 c4386oo0ooo0, C1391cC<?> c1391cC, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type typeOooO0oo = c1391cC.OooO0oo();
        C1391cC<?> c1391cCOooO0OO = c1391cC;
        Class<?> clsOooO0o = cls;
        while (clsOooO0o != Object.class) {
            Field[] declaredFields = clsOooO0o.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean zOooO0O0 = OooO0O0(field, true);
                boolean zOooO0O1 = OooO0O0(field, z);
                if (zOooO0O0 || zOooO0O1) {
                    field.setAccessible(true);
                    Type typeOooOOOo = C0860OooO0O0.OooOOOo(c1391cCOooO0OO.OooO0oo(), clsOooO0o, field.getGenericType());
                    List<String> listOooO0o = OooO0o(field);
                    int size = listOooO0o.size();
                    OooO0OO oooO0OO = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = listOooO0o.get(i2);
                        boolean z2 = i2 != 0 ? false : zOooO0O0;
                        int i3 = i2;
                        OooO0OO oooO0OO2 = oooO0OO;
                        int i4 = size;
                        List<String> list = listOooO0o;
                        Field field2 = field;
                        oooO0OO = oooO0OO2 == null ? (OooO0OO) linkedHashMap.put(str, OooO00o(c4386oo0ooo0, field, str, C1391cC.OooO0OO(typeOooOOOo), z2, zOooO0O1)) : oooO0OO2;
                        i2 = i3 + 1;
                        zOooO0O0 = z2;
                        listOooO0o = list;
                        size = i4;
                        field = field2;
                    }
                    OooO0OO oooO0OO3 = oooO0OO;
                    if (oooO0OO3 != null) {
                        throw new IllegalArgumentException(typeOooO0oo + " declares multiple JSON fields named " + oooO0OO3.OooO00o);
                    }
                }
                i++;
                z = false;
            }
            c1391cCOooO0OO = C1391cC.OooO0OO(C0860OooO0O0.OooOOOo(c1391cCOooO0OO.OooO0oo(), clsOooO0o, clsOooO0o.getGenericSuperclass()));
            clsOooO0o = c1391cCOooO0OO.OooO0o();
        }
        return linkedHashMap;
    }
}
