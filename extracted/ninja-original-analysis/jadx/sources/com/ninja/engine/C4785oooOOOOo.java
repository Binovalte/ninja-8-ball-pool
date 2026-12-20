package com.ninja.engine;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oooOOOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4785oooOOOOo extends AbstractC4789oooOOOoo implements Iterable<AbstractC4789oooOOOoo> {
    public final List<AbstractC4789oooOOOoo> OooOOoo;

    public C4785oooOOOOo() {
        this.OooOOoo = new ArrayList();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public float OooO() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooO();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public BigDecimal OooO0O0() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooO0O0();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public BigInteger OooO0OO() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooO0OO();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public boolean OooO0Oo() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooO0Oo();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public byte OooO0o() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooO0o();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public char OooO0oO() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooO0oO();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public double OooO0oo() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooO0oo();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public int OooOO0() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooOO0();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public long OooOOOO() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooOOOO();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public Number OooOOOo() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooOOOo();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public String OooOOo() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooOOo();
        }
        throw new IllegalStateException();
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    public short OooOOo0() {
        if (this.OooOOoo.size() == 1) {
            return this.OooOOoo.get(0).OooOOo0();
        }
        throw new IllegalStateException();
    }

    public void OooOo(Boolean bool) {
        this.OooOOoo.add(bool == null ? C4793oooOOo0o.OooOOoo : new C4796oooOOoOo(bool));
    }

    public void OooOo0o(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        if (abstractC4789oooOOOoo == null) {
            abstractC4789oooOOOoo = C4793oooOOo0o.OooOOoo;
        }
        this.OooOOoo.add(abstractC4789oooOOOoo);
    }

    public void OooOoO(Number number) {
        this.OooOOoo.add(number == null ? C4793oooOOo0o.OooOOoo : new C4796oooOOoOo(number));
    }

    public void OooOoO0(Character ch) {
        this.OooOOoo.add(ch == null ? C4793oooOOo0o.OooOOoo : new C4796oooOOoOo(ch));
    }

    public void OooOoOO(String str) {
        this.OooOOoo.add(str == null ? C4793oooOOo0o.OooOOoo : new C4796oooOOoOo(str));
    }

    public boolean OooOoo(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        return this.OooOOoo.contains(abstractC4789oooOOOoo);
    }

    public void OooOoo0(C4785oooOOOOo c4785oooOOOOo) {
        this.OooOOoo.addAll(c4785oooOOOOo.OooOOoo);
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    /* JADX INFO: renamed from: OooOooO, reason: merged with bridge method [inline-methods] */
    public C4785oooOOOOo OooO00o() {
        if (this.OooOOoo.isEmpty()) {
            return new C4785oooOOOOo();
        }
        C4785oooOOOOo c4785oooOOOOo = new C4785oooOOOOo(this.OooOOoo.size());
        Iterator<AbstractC4789oooOOOoo> it = this.OooOOoo.iterator();
        while (it.hasNext()) {
            c4785oooOOOOo.OooOo0o(it.next().OooO00o());
        }
        return c4785oooOOOOo;
    }

    public AbstractC4789oooOOOoo OooOooo(int i) {
        return this.OooOOoo.get(i);
    }

    public AbstractC4789oooOOOoo Oooo000(int i) {
        return this.OooOOoo.remove(i);
    }

    public boolean Oooo00O(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        return this.OooOOoo.remove(abstractC4789oooOOOoo);
    }

    public AbstractC4789oooOOOoo Oooo00o(int i, AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        return this.OooOOoo.set(i, abstractC4789oooOOOoo);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C4785oooOOOOo) && ((C4785oooOOOOo) obj).OooOOoo.equals(this.OooOOoo));
    }

    public int hashCode() {
        return this.OooOOoo.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC4789oooOOOoo> iterator() {
        return this.OooOOoo.iterator();
    }

    public int size() {
        return this.OooOOoo.size();
    }

    public C4785oooOOOOo(int i) {
        this.OooOOoo = new ArrayList(i);
    }
}
