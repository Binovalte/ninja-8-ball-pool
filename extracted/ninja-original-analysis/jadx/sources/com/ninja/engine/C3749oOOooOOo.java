package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOOooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3749oOOooOOo implements InterfaceC4604ooOo000 {
    public final boolean OooOOoo;

    public C3749oOOooOOo(boolean z) {
        this.OooOOoo = z;
    }

    @Override // com.ninja.engine.InterfaceC4604ooOo000
    public boolean OooO0o0() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC4604ooOo000
    @InterfaceC0687Ja
    public Z9 getList() {
        return null;
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(OooO0o0() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
