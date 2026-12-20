package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.yz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.9")
@InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
public interface InterfaceC5578yz {

    /* JADX INFO: renamed from: com.ninja.engine.yz$OooO00o */
    public static final class OooO00o {
        public static boolean OooO00o(@InterfaceC1993ka InterfaceC5578yz interfaceC5578yz) {
            return C3664oOOo00o0.OooooOO(interfaceC5578yz.OooO0Oo());
        }

        public static boolean OooO0O0(@InterfaceC1993ka InterfaceC5578yz interfaceC5578yz) {
            return !C3664oOOo00o0.OooooOO(interfaceC5578yz.OooO0Oo());
        }

        @InterfaceC1993ka
        public static InterfaceC5578yz OooO0OO(@InterfaceC1993ka InterfaceC5578yz interfaceC5578yz, long j) {
            return interfaceC5578yz.OooO0O0(C3664oOOo00o0.o0Oo0oo(j));
        }

        @InterfaceC1993ka
        public static InterfaceC5578yz OooO0Oo(@InterfaceC1993ka InterfaceC5578yz interfaceC5578yz, long j) {
            return new C2338o000o0o(interfaceC5578yz, j, null);
        }
    }

    @InterfaceC1993ka
    InterfaceC5578yz OooO00o(long j);

    @InterfaceC1993ka
    InterfaceC5578yz OooO0O0(long j);

    boolean OooO0OO();

    long OooO0Oo();

    boolean OooO0o0();
}
