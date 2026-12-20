package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.qC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5007qC {
    static {
        String str = InterfaceC1967kC.InterfaceC1971OooO0oo.OooO00o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    public static int OooO00o(String str) {
        str.hashCode();
        switch (str) {
            case "transitionFlags":
                return InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOo0;
            case "duration":
                return InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0;
            case "motionInterpolator":
                return InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOOO;
            case "autoTransition":
                return InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOO;
            case "to":
                return InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0o;
            case "from":
                return InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0O;
            case "pathMotionArc":
                return 509;
            case "staggered":
                return InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOOo;
            default:
                return -1;
        }
    }

    public static int OooO0O0(int i) {
        if (i == 509) {
            return 2;
        }
        switch (i) {
            case InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0 /* 700 */:
                return 2;
            case InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0O /* 701 */:
            case InterfaceC1967kC.InterfaceC1971OooO0oo.OooOO0o /* 702 */:
                return 8;
            default:
                switch (i) {
                    case InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOOO /* 705 */:
                    case InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOo0 /* 707 */:
                        return 8;
                    case InterfaceC1967kC.InterfaceC1971OooO0oo.OooOOOo /* 706 */:
                        return 4;
                    default:
                        return -1;
                }
        }
    }
}
