package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class F0 implements QB {
    public final C3244oO00oOOo OooOOoo;
    public final boolean OooOo00;

    public final class OooO00o<K, V> extends PB<Map<K, V>> {
        public final PB<K> OooO00o;
        public final PB<V> OooO0O0;
        public final InterfaceC1896jb<? extends Map<K, V>> OooO0OO;

        public OooO00o(C4386oo0ooo0 c4386oo0ooo0, Type type, PB<K> pb, Type type2, PB<V> pb2, InterfaceC1896jb<? extends Map<K, V>> interfaceC1896jb) {
            this.OooO00o = new RB(c4386oo0ooo0, pb, type);
            this.OooO0O0 = new RB(c4386oo0ooo0, pb2, type2);
            this.OooO0OO = interfaceC1896jb;
        }

        public final String OooOO0(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
            if (!abstractC4789oooOOOoo.OooOo0O()) {
                if (abstractC4789oooOOOoo.OooOo00()) {
                    return "null";
                }
                throw new AssertionError();
            }
            C4796oooOOoOo c4796oooOOoOoOooOOO = abstractC4789oooOOOoo.OooOOO();
            if (c4796oooOOoOoOooOOO.OooOoO()) {
                return String.valueOf(c4796oooOOoOoOooOOO.OooOOOo());
            }
            if (c4796oooOOoOoOooOOO.OooOo()) {
                return Boolean.toString(c4796oooOOoOoOooOOO.OooO0Oo());
            }
            if (c4796oooOOoOoOooOOO.OooOoo0()) {
                return c4796oooOOoOoOooOOO.OooOOo();
            }
            throw new AssertionError();
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public Map<K, V> OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = c4797oooOOoo.OooooOo();
            if (enumC4806oooOoO0OOooooOo == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            Map<K, V> mapOooO00o = this.OooO0OO.OooO00o();
            if (enumC4806oooOoO0OOooooOo == EnumC4806oooOoO0O.BEGIN_ARRAY) {
                c4797oooOOoo.OooO00o();
                while (c4797oooOOoo.OooOOO0()) {
                    c4797oooOOoo.OooO00o();
                    K kOooO0o0 = this.OooO00o.OooO0o0(c4797oooOOoo);
                    if (mapOooO00o.put(kOooO0o0, this.OooO0O0.OooO0o0(c4797oooOOoo)) != null) {
                        throw new C4804oooOoO0("duplicate key: " + kOooO0o0);
                    }
                    c4797oooOOoo.OooO0oo();
                }
                c4797oooOOoo.OooO0oo();
            } else {
                c4797oooOOoo.OooO0O0();
                while (c4797oooOOoo.OooOOO0()) {
                    AbstractC4799oooOOooO.OooO00o.OooO00o(c4797oooOOoo);
                    K kOooO0o1 = this.OooO00o.OooO0o0(c4797oooOOoo);
                    if (mapOooO00o.put(kOooO0o1, this.OooO0O0.OooO0o0(c4797oooOOoo)) != null) {
                        throw new C4804oooOoO0("duplicate key: " + kOooO0o1);
                    }
                }
                c4797oooOOoo.OooOO0();
            }
            return mapOooO00o;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0o, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Map<K, V> map) throws IOException {
            if (map == null) {
                c4811oooOoOOo.OooOoOO();
                return;
            }
            if (!F0.this.OooOo00) {
                c4811oooOoOOo.OooO0Oo();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c4811oooOoOOo.OooOOoo(String.valueOf(entry.getKey()));
                    this.OooO0O0.OooO(c4811oooOoOOo, entry.getValue());
                }
                c4811oooOoOOo.OooOO0();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC4789oooOOOoo abstractC4789oooOOOooOooO0oo = this.OooO00o.OooO0oo(entry2.getKey());
                arrayList.add(abstractC4789oooOOOooOooO0oo);
                arrayList2.add(entry2.getValue());
                z |= abstractC4789oooOOOooOooO0oo.OooOOoo() || abstractC4789oooOOOooOooO0oo.OooOo0();
            }
            if (!z) {
                c4811oooOoOOo.OooO0Oo();
                int size = arrayList.size();
                while (i < size) {
                    c4811oooOoOOo.OooOOoo(OooOO0((AbstractC4789oooOOOoo) arrayList.get(i)));
                    this.OooO0O0.OooO(c4811oooOoOOo, (V) arrayList2.get(i));
                    i++;
                }
                c4811oooOoOOo.OooOO0();
                return;
            }
            c4811oooOoOOo.OooO0OO();
            int size2 = arrayList.size();
            while (i < size2) {
                c4811oooOoOOo.OooO0OO();
                Jv.OooO0O0((AbstractC4789oooOOOoo) arrayList.get(i), c4811oooOoOOo);
                this.OooO0O0.OooO(c4811oooOoOOo, (V) arrayList2.get(i));
                c4811oooOoOOo.OooO0oo();
                i++;
            }
            c4811oooOoOOo.OooO0oo();
        }
    }

    public F0(C3244oO00oOOo c3244oO00oOOo, boolean z) {
        this.OooOOoo = c3244oO00oOOo;
        this.OooOo00 = z;
    }

    public final PB<?> OooO00o(C4386oo0ooo0 c4386oo0ooo0, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? SB.OooO0o : c4386oo0ooo0.OooOOOo(C1391cC.OooO0OO(type));
    }

    @Override // com.ninja.engine.QB
    public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
        Type typeOooO0oo = c1391cC.OooO0oo();
        if (!Map.class.isAssignableFrom(c1391cC.OooO0o())) {
            return null;
        }
        Type[] typeArrOooOO0 = C0860OooO0O0.OooOO0(typeOooO0oo, C0860OooO0O0.OooOO0O(typeOooO0oo));
        return new OooO00o(c4386oo0ooo0, typeArrOooOO0[0], OooO00o(c4386oo0ooo0, typeArrOooOO0[0]), typeArrOooOO0[1], c4386oo0ooo0.OooOOOo(C1391cC.OooO0OO(typeArrOooOO0[1])), this.OooOOoo.OooO00o(c1391cC));
    }
}
