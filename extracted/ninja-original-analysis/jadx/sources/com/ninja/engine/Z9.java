package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Z9 extends OOo implements InterfaceC4604ooOo000 {
    @Override // com.ninja.engine.InterfaceC4604ooOo000
    public boolean OooO0o0() {
        return true;
    }

    @InterfaceC1993ka
    public final String o0000OOo(@InterfaceC1993ka String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("List{");
        sb.append(str);
        sb.append("}[");
        boolean z = true;
        for (OoO00 ooO00O00000O = (OoO00) o00000O0(); !C4897ooooo0.OooO0oO(ooO00O00000O, this); ooO00O00000O = ooO00O00000O.o00000O()) {
            if (ooO00O00000O instanceof AbstractC4777oooOOO0) {
                AbstractC4777oooOOO0 abstractC4777oooOOO0 = (AbstractC4777oooOOO0) ooO00O00000O;
                if (z) {
                    z = false;
                } else {
                    sb.append(", ");
                }
                sb.append(abstractC4777oooOOO0);
            }
        }
        sb.append("]");
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // com.ninja.engine.OoO00
    @InterfaceC1993ka
    public String toString() {
        return super.toString();
    }

    @Override // com.ninja.engine.InterfaceC4604ooOo000
    @InterfaceC1993ka
    public Z9 getList() {
        return this;
    }
}
