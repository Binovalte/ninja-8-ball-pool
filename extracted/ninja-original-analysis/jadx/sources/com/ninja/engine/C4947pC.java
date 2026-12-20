package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.pC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4947pC {
    static {
        String str = InterfaceC1967kC.InterfaceC1970OooO0oO.OooO00o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    public static int OooO00o(String str) {
        str.hashCode();
        switch (str) {
            case "transitionEasing":
                return InterfaceC1967kC.InterfaceC1970OooO0oO.OooO;
            case "percentWidth":
                return InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0O;
            case "percentHeight":
                return InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0o;
            case "drawPath":
                return InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0;
            case "sizePercent":
                return InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO0;
            case "percentX":
                return InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO;
            case "percentY":
                return InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOO;
            default:
                return -1;
        }
    }

    public static int OooO0O0(int i) {
        if (i == 100) {
            return 2;
        }
        if (i == 101) {
            return 8;
        }
        switch (i) {
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooO /* 501 */:
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0 /* 502 */:
                return 8;
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0O /* 503 */:
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOO0o /* 504 */:
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO0 /* 505 */:
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOO /* 506 */:
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOO /* 507 */:
                return 4;
            case InterfaceC1967kC.InterfaceC1970OooO0oO.OooOOOo /* 508 */:
                return 2;
            default:
                return -1;
        }
    }
}
