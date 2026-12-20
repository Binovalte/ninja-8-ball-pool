package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oo0Oo000, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4717oooO0000
public interface InterfaceC4264oo0Oo000<T> extends InterfaceC4066oo000oO<T> {

    /* JADX INFO: renamed from: com.ninja.engine.oo0Oo000$OooO00o */
    public static final class OooO00o {
        public static /* synthetic */ InterfaceC4066oo000oO OooO00o(InterfaceC4264oo0Oo000 interfaceC4264oo0Oo000, InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, EnumC2803o0Oo0oOo enumC2803o0Oo0oOo, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i2 & 1) != 0) {
                interfaceC3333oO0OoO = C3750oOOooOo.OooOOoo;
            }
            if ((i2 & 2) != 0) {
                i = -3;
            }
            if ((i2 & 4) != 0) {
                enumC2803o0Oo0oOo = EnumC2803o0Oo0oOo.SUSPEND;
            }
            return interfaceC4264oo0Oo000.OooO0OO(interfaceC3333oO0OoO, i, enumC2803o0Oo0oOo);
        }
    }

    @InterfaceC1993ka
    InterfaceC4066oo000oO<T> OooO0OO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, int i, @InterfaceC1993ka EnumC2803o0Oo0oOo enumC2803o0Oo0oOo);
}
