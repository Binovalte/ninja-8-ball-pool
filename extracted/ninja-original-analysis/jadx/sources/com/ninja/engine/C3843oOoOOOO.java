package com.ninja.engine;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3843oOoOOOO implements QB, Cloneable {
    public static final C3843oOoOOOO OooOoO = new C3843oOoOOOO();
    public static final double OooOoO0 = -1.0d;
    public boolean OooOo0O;
    public double OooOOoo = -1.0d;
    public int OooOo00 = 136;
    public boolean OooOo0 = true;
    public List<InterfaceC3846oOoOOOOo> OooOo0o = Collections.emptyList();
    public List<InterfaceC3846oOoOOOOo> OooOo = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.oOoOOOO$OooO00o */
    public class OooO00o<T> extends PB<T> {
        public PB<T> OooO00o;
        public final /* synthetic */ boolean OooO0O0;
        public final /* synthetic */ boolean OooO0OO;
        public final /* synthetic */ C4386oo0ooo0 OooO0Oo;
        public final /* synthetic */ C1391cC OooO0o0;

        public OooO00o(boolean z, boolean z2, C4386oo0ooo0 c4386oo0ooo0, C1391cC c1391cC) {
            this.OooO0O0 = z;
            this.OooO0OO = z2;
            this.OooO0Oo = c4386oo0ooo0;
            this.OooO0o0 = c1391cC;
        }

        @Override // com.ninja.engine.PB
        public void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException {
            if (this.OooO0OO) {
                c4811oooOoOOo.OooOoOO();
            } else {
                OooOO0().OooO(c4811oooOoOOo, t);
            }
        }

        @Override // com.ninja.engine.PB
        public T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (!this.OooO0O0) {
                return OooOO0().OooO0o0(c4797oooOOoo);
            }
            c4797oooOOoo.oo0o0Oo();
            return null;
        }

        public final PB<T> OooOO0() {
            PB<T> pb = this.OooO00o;
            if (pb != null) {
                return pb;
            }
            PB<T> pbOooOOo = this.OooO0Oo.OooOOo(C3843oOoOOOO.this, this.OooO0o0);
            this.OooO00o = pbOooOOo;
            return pbOooOOo;
        }
    }

    public C3843oOoOOOO OooO() {
        C3843oOoOOOO c3843oOoOOOOClone = clone();
        c3843oOoOOOOClone.OooOo0O = true;
        return c3843oOoOOOOClone;
    }

    @Override // com.ninja.engine.QB
    public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
        Class<? super T> clsOooO0o = c1391cC.OooO0o();
        boolean zOooO0o = OooO0o(clsOooO0o, true);
        boolean zOooO0o2 = OooO0o(clsOooO0o, false);
        if (zOooO0o || zOooO0o2) {
            return new OooO00o(zOooO0o2, zOooO0o, c4386oo0ooo0, c1391cC);
        }
        return null;
    }

    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public C3843oOoOOOO clone() {
        try {
            return (C3843oOoOOOO) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean OooO0o(Class<?> cls, boolean z) {
        if (this.OooOOoo != -1.0d && !OooOOoo((InterfaceC4986pt) cls.getAnnotation(InterfaceC4986pt.class), (InterfaceC5400wE) cls.getAnnotation(InterfaceC5400wE.class))) {
            return true;
        }
        if ((!this.OooOo0 && OooOOO(cls)) || OooOO0(cls)) {
            return true;
        }
        Iterator<InterfaceC3846oOoOOOOo> it = (z ? this.OooOo0o : this.OooOo).iterator();
        while (it.hasNext()) {
            if (it.next().OooO00o(cls)) {
                return true;
            }
        }
        return false;
    }

    public C3843oOoOOOO OooO0o0() {
        C3843oOoOOOO c3843oOoOOOOClone = clone();
        c3843oOoOOOOClone.OooOo0 = false;
        return c3843oOoOOOOClone;
    }

    public boolean OooO0oO(Field field, boolean z) {
        InterfaceC3885oOoOoOO0 interfaceC3885oOoOoOO0;
        if ((this.OooOo00 & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.OooOOoo != -1.0d && !OooOOoo((InterfaceC4986pt) field.getAnnotation(InterfaceC4986pt.class), (InterfaceC5400wE) field.getAnnotation(InterfaceC5400wE.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.OooOo0O && ((interfaceC3885oOoOoOO0 = (InterfaceC3885oOoOoOO0) field.getAnnotation(InterfaceC3885oOoOoOO0.class)) == null || (!z ? interfaceC3885oOoOoOO0.deserialize() : interfaceC3885oOoOoOO0.serialize()))) {
            return true;
        }
        if ((!this.OooOo0 && OooOOO(field.getType())) || OooOO0(field.getType())) {
            return true;
        }
        List<InterfaceC3846oOoOOOOo> list = z ? this.OooOo0o : this.OooOo;
        if (list.isEmpty()) {
            return false;
        }
        C3936oOoo0ooO c3936oOoo0ooO = new C3936oOoo0ooO(field);
        Iterator<InterfaceC3846oOoOOOOo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().OooO0O0(c3936oOoo0ooO)) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooOO0(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public final boolean OooOOO(Class<?> cls) {
        return cls.isMemberClass() && !OooOOOO(cls);
    }

    public final boolean OooOOOO(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    public final boolean OooOOOo(InterfaceC4986pt interfaceC4986pt) {
        return interfaceC4986pt == null || interfaceC4986pt.value() <= this.OooOOoo;
    }

    public final boolean OooOOo0(InterfaceC5400wE interfaceC5400wE) {
        return interfaceC5400wE == null || interfaceC5400wE.value() > this.OooOOoo;
    }

    public final boolean OooOOoo(InterfaceC4986pt interfaceC4986pt, InterfaceC5400wE interfaceC5400wE) {
        return OooOOOo(interfaceC4986pt) && OooOOo0(interfaceC5400wE);
    }

    public C3843oOoOOOO OooOo0(int... iArr) {
        C3843oOoOOOO c3843oOoOOOOClone = clone();
        c3843oOoOOOOClone.OooOo00 = 0;
        for (int i : iArr) {
            c3843oOoOOOOClone.OooOo00 = i | c3843oOoOOOOClone.OooOo00;
        }
        return c3843oOoOOOOClone;
    }

    public C3843oOoOOOO OooOo00(InterfaceC3846oOoOOOOo interfaceC3846oOoOOOOo, boolean z, boolean z2) {
        C3843oOoOOOO c3843oOoOOOOClone = clone();
        if (z) {
            ArrayList arrayList = new ArrayList(this.OooOo0o);
            c3843oOoOOOOClone.OooOo0o = arrayList;
            arrayList.add(interfaceC3846oOoOOOOo);
        }
        if (z2) {
            ArrayList arrayList2 = new ArrayList(this.OooOo);
            c3843oOoOOOOClone.OooOo = arrayList2;
            arrayList2.add(interfaceC3846oOoOOOOo);
        }
        return c3843oOoOOOOClone;
    }

    public C3843oOoOOOO OooOo0O(double d) {
        C3843oOoOOOO c3843oOoOOOOClone = clone();
        c3843oOoOOOOClone.OooOOoo = d;
        return c3843oOoOOOOClone;
    }
}
