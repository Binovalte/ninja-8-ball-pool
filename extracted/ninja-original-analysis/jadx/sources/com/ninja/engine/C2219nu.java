package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2219nu {

    /* JADX INFO: renamed from: com.ninja.engine.nu$OooO00o */
    public static final class OooO00o extends AbstractC4652ooOoOOoO {
        public int OooOOoo;
        public final /* synthetic */ C2015ku<T> OooOo00;

        public OooO00o(C2015ku<T> c2015ku) {
            this.OooOo00 = c2015ku;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.ninja.engine.AbstractC4652ooOoOOoO
        public int OooO0O0() {
            C2015ku<T> c2015ku = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return c2015ku.OooOo00(i);
        }

        public final int OooO0OO() {
            return this.OooOOoo;
        }

        public final void OooO0o0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.Oooo000();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.nu$OooO0O0 */
    public static final class OooO0O0<T> implements Iterator<T>, InterfaceC4855oooo0o0o {
        public int OooOOoo;
        public final /* synthetic */ C2015ku<T> OooOo00;

        public OooO0O0(C2015ku<T> c2015ku) {
            this.OooOo00 = c2015ku;
        }

        public final int OooO00o() {
            return this.OooOOoo;
        }

        public final void OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.Oooo000();
        }

        @Override // java.util.Iterator
        public T next() {
            C2015ku<T> c2015ku = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return c2015ku.Oooo00O(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Replaced with member function. Remove extension import!")
    public static final /* synthetic */ boolean OooO(C2015ku c2015ku, int i, Object obj) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return c2015ku.OooOoO(i, obj);
    }

    public static final <T> boolean OooO00o(@InterfaceC1993ka C2015ku<T> c2015ku, int i) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return c2015ku.OooO0o(i);
    }

    public static final <T> void OooO0O0(@InterfaceC1993ka C2015ku<T> c2015ku, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super T, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        int iOooo000 = c2015ku.Oooo000();
        for (int i = 0; i < iOooo000; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(c2015ku.OooOo00(i)), c2015ku.Oooo00O(i));
        }
    }

    public static final <T> T OooO0OO(@InterfaceC1993ka C2015ku<T> c2015ku, int i, T t) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return c2015ku.OooOOO(i, t);
    }

    public static final <T> T OooO0Oo(@InterfaceC1993ka C2015ku<T> c2015ku, int i, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        T tOooOO0 = c2015ku.OooOO0(i);
        return tOooOO0 == null ? interfaceC4236oo0OO00o.OooOO0O() : tOooOO0;
    }

    public static final <T> boolean OooO0o(@InterfaceC1993ka C2015ku<T> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return !c2015ku.OooOOoo();
    }

    public static final <T> int OooO0o0(@InterfaceC1993ka C2015ku<T> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return c2015ku.Oooo000();
    }

    @InterfaceC1993ka
    public static final <T> AbstractC4652ooOoOOoO OooO0oO(@InterfaceC1993ka C2015ku<T> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return new OooO00o(c2015ku);
    }

    @InterfaceC1993ka
    public static final <T> C2015ku<T> OooO0oo(@InterfaceC1993ka C2015ku<T> c2015ku, @InterfaceC1993ka C2015ku<T> c2015ku2) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        C4897ooooo0.OooOOOo(c2015ku2, "other");
        C2015ku<T> c2015ku3 = new C2015ku<>(c2015ku.Oooo000() + c2015ku2.Oooo000());
        c2015ku3.OooOo0O(c2015ku);
        c2015ku3.OooOo0O(c2015ku2);
        return c2015ku3;
    }

    public static final <T> void OooOO0(@InterfaceC1993ka C2015ku<T> c2015ku, int i, T t) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        c2015ku.OooOo0(i, t);
    }

    @InterfaceC1993ka
    public static final <T> Iterator<T> OooOO0O(@InterfaceC1993ka C2015ku<T> c2015ku) {
        C4897ooooo0.OooOOOo(c2015ku, "<this>");
        return new OooO0O0(c2015ku);
    }
}
