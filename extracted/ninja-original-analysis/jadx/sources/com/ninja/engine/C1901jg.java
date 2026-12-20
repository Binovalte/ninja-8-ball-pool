package com.ninja.engine;

import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1901jg {
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final Random OooO00o(@InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        Random randomOooOOo;
        C4897ooooo0.OooOOOo(abstractC5369vk, "<this>");
        AbstractC0900Oooo0OO abstractC0900Oooo0OO = abstractC5369vk instanceof AbstractC0900Oooo0OO ? (AbstractC0900Oooo0OO) abstractC5369vk : null;
        return (abstractC0900Oooo0OO == null || (randomOooOOo = abstractC0900Oooo0OO.OooOOo()) == null) ? new O00000O0(abstractC5369vk) : randomOooOOo;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final AbstractC5369vk OooO0O0(@InterfaceC1993ka Random random) {
        AbstractC5369vk abstractC5369vkOooO00o;
        C4897ooooo0.OooOOOo(random, "<this>");
        O00000O0 o00000o0 = random instanceof O00000O0 ? (O00000O0) random : null;
        return (o00000o0 == null || (abstractC5369vkOooO00o = o00000o0.OooO00o()) == null) ? new C1826ig(random) : abstractC5369vkOooO00o;
    }

    @InterfaceC4629ooOoO0
    public static final AbstractC5369vk OooO0OO() {
        return C1759hg.OooO00o.OooO0O0();
    }

    public static final double OooO0Oo(int i, int i2) {
        return ((((long) i) << 27) + ((long) i2)) / 9.007199254740992E15d;
    }
}
