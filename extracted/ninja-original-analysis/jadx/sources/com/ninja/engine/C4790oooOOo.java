package com.ninja.engine;

import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4790oooOOo extends AbstractC4789oooOOOoo {
    public final C2779o0Oo00O<String, AbstractC4789oooOOOoo> OooOOoo = new C2779o0Oo00O<>();

    public void OooOo(String str, Boolean bool) {
        OooOo0o(str, OooOoo0(bool));
    }

    public void OooOo0o(String str, AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        if (abstractC4789oooOOOoo == null) {
            abstractC4789oooOOOoo = C4793oooOOo0o.OooOOoo;
        }
        this.OooOOoo.put(str, abstractC4789oooOOOoo);
    }

    public void OooOoO(String str, Number number) {
        OooOo0o(str, OooOoo0(number));
    }

    public void OooOoO0(String str, Character ch) {
        OooOo0o(str, OooOoo0(ch));
    }

    public void OooOoOO(String str, String str2) {
        OooOo0o(str, OooOoo0(str2));
    }

    @Override // com.ninja.engine.AbstractC4789oooOOOoo
    /* JADX INFO: renamed from: OooOoo, reason: merged with bridge method [inline-methods] */
    public C4790oooOOo OooO00o() {
        C4790oooOOo c4790oooOOo = new C4790oooOOo();
        for (Map.Entry<String, AbstractC4789oooOOOoo> entry : this.OooOOoo.entrySet()) {
            c4790oooOOo.OooOo0o(entry.getKey(), entry.getValue().OooO00o());
        }
        return c4790oooOOo;
    }

    public final AbstractC4789oooOOOoo OooOoo0(Object obj) {
        return obj == null ? C4793oooOOo0o.OooOOoo : new C4796oooOOoOo(obj);
    }

    public Set<Map.Entry<String, AbstractC4789oooOOOoo>> OooOooO() {
        return this.OooOOoo.entrySet();
    }

    public AbstractC4789oooOOOoo OooOooo(String str) {
        return this.OooOOoo.get(str);
    }

    public boolean Oooo0(String str) {
        return this.OooOOoo.containsKey(str);
    }

    public C4785oooOOOOo Oooo000(String str) {
        return (C4785oooOOOOo) this.OooOOoo.get(str);
    }

    public C4790oooOOo Oooo00O(String str) {
        return (C4790oooOOo) this.OooOOoo.get(str);
    }

    public C4796oooOOoOo Oooo00o(String str) {
        return (C4796oooOOoOo) this.OooOOoo.get(str);
    }

    public Set<String> Oooo0O0() {
        return this.OooOOoo.keySet();
    }

    public AbstractC4789oooOOOoo Oooo0OO(String str) {
        return this.OooOOoo.remove(str);
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof C4790oooOOo) && ((C4790oooOOo) obj).OooOOoo.equals(this.OooOOoo));
    }

    public int hashCode() {
        return this.OooOOoo.hashCode();
    }

    public int size() {
        return this.OooOOoo.size();
    }
}
