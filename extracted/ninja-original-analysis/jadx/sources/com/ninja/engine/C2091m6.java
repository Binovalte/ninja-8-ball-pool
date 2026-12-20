package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.m6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2091m6 implements InterfaceC4563ooOOOoo0 {
    public final String OooO00o;
    public final OooO00o OooO0O0;
    public final boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.m6$OooO00o */
    public enum OooO00o {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static OooO00o OooO0OO(int i) {
            if (i == 1) {
                return MERGE;
            }
            if (i == 2) {
                return ADD;
            }
            if (i == 3) {
                return SUBTRACT;
            }
            if (i != 4) {
                return i != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public C2091m6(String str, OooO00o oooO00o, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = z;
    }

    @Override // com.ninja.engine.InterfaceC4563ooOOOoo0
    @InterfaceC0711Ka
    public InterfaceC3253oO00ooO0 OooO00o(C1937k c1937k, AbstractC2699o0OO00oo abstractC2699o0OO00oo) {
        if (c1937k.OooOo0O()) {
            return new C2163n6(this);
        }
        C3487oOO00oo0.OooO0o0("Animation contains merge paths but they are disabled.");
        return null;
    }

    public OooO00o OooO0O0() {
        return this.OooO0O0;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public boolean OooO0Oo() {
        return this.OooO0OO;
    }

    public String toString() {
        return "MergePaths{mode=" + this.OooO0O0 + '}';
    }
}
