package com.ninja.engine;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.k7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1954k7 extends AbstractC1599f7 {
    public static final String OoooO = "viewTransitionOnPositiveCross";
    public static final String OoooO0 = "KeyTrigger";
    public static final String OoooO0O = "viewTransitionOnCross";
    public static final String OoooOO0 = "viewTransitionOnNegativeCross";
    public static final String OoooOOO = "triggerSlack";
    public static final String OoooOOo = "triggerCollisionView";
    public static final String OoooOo0 = "triggerCollisionId";
    public static final String OoooOoO = "triggerID";
    public static final String OoooOoo = "positiveCross";
    public static final String Ooooo00 = "negativeCross";
    public static final String Ooooo0o = "triggerReceiver";
    public static final String OooooO0 = "CROSS";
    public static final int OooooOO = 301;
    public static final int OooooOo = 302;
    public static final int Oooooo = 304;
    public static final int Oooooo0 = 303;
    public static final int OoooooO = 305;
    public static final int Ooooooo = 306;
    public static final String o000oOoO = "postLayout";
    public static final int o00O0O = 309;
    public static final int o00Oo0 = 310;
    public static final int o00Ooo = 311;
    public static final int o00o0O = 312;
    public static final int o00ooo = 5;
    public static final int o0OoOo0 = 307;
    public static final int ooOO = 308;
    public int OooOoOO;
    public String OooOoo;
    public String OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public C4056oo000OOO Oooo;
    public boolean Oooo0;
    public float Oooo000;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public float Oooo0O0;
    public float Oooo0OO;
    public int Oooo0o;
    public boolean Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public C4056oo000OOO OoooO00;
    public int OooOoO0 = -1;
    public String OooOoO = null;

    public C1954k7() {
        int i = AbstractC1599f7.OooOOO0;
        this.OooOoOO = i;
        this.OooOoo0 = null;
        this.OooOoo = null;
        this.OooOooO = i;
        this.OooOooo = i;
        this.Oooo000 = 0.1f;
        this.Oooo00O = true;
        this.Oooo00o = true;
        this.Oooo0 = true;
        this.Oooo0O0 = Float.NaN;
        this.Oooo0o0 = false;
        this.Oooo0o = i;
        this.Oooo0oO = i;
        this.Oooo0oo = i;
        this.Oooo = new C4056oo000OOO();
        this.OoooO00 = new C4056oo000OOO();
        this.OooOO0O = 5;
        this.OooOO0o = new HashMap<>();
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO00o(int i, int i2) {
        if (i == 307) {
            this.OooOooo = i2;
            return true;
        }
        if (i == 308) {
            this.OooOooO = OooOo0(Integer.valueOf(i2));
            return true;
        }
        if (i == 311) {
            this.OooOoOO = i2;
            return true;
        }
        switch (i) {
            case 301:
                this.Oooo0oo = i2;
                return true;
            case 302:
                this.Oooo0oO = i2;
                return true;
            case 303:
                this.Oooo0o = i2;
                return true;
            default:
                return super.OooO00o(i, i2);
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0O0(int i, float f) {
        if (i != 305) {
            return super.OooO0O0(i, f);
        }
        this.Oooo000 = f;
        return true;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0OO(int i, String str) {
        if (i == 309) {
            this.OooOoo = str;
            return true;
        }
        if (i == 310) {
            this.OooOoo0 = str;
            return true;
        }
        if (i != 312) {
            return super.OooO0OO(i, str);
        }
        this.OooOoO = str;
        return true;
    }

    @Override // com.ninja.engine.AbstractC1599f7, com.ninja.engine.InterfaceC1967kC
    public boolean OooO0Oo(int i, boolean z) {
        if (i != 304) {
            return super.OooO0Oo(i, z);
        }
        this.Oooo0o0 = z;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    @Override // com.ninja.engine.InterfaceC1967kC
    public int OooO0o0(String str) {
        str.hashCode();
        switch (str) {
            case "positiveCross":
                return 309;
            case "viewTransitionOnPositiveCross":
                return 302;
            case "triggerCollisionId":
                return 307;
            case "triggerID":
                return 308;
            case "negativeCross":
                return 310;
            case "triggerCollisionView":
                return 306;
            case "viewTransitionOnNegativeCross":
                return 303;
            case "triggerSlack":
                return 305;
            case "viewTransitionOnCross":
                return 301;
            case "postLayout":
                return 304;
            case "triggerReceiver":
                return 311;
            default:
                return -1;
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7
    /* JADX INFO: renamed from: OooO0oO */
    public AbstractC1599f7 clone() {
        return new C1954k7().OooO0oo(this);
    }

    public final void OooOo(String str, C5393w7 c5393w7) {
        boolean z = str.length() == 1;
        if (!z) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.OooOO0o.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z || lowerCase.matches(str)) {
                C3392oO0oO00o c3392oO0oO00o = this.OooOO0o.get(str2);
                if (c3392oO0oO00o != null) {
                    c3392oO0oO00o.OooO00o(c5393w7);
                }
            }
        }
    }

    @Override // com.ninja.engine.AbstractC1599f7
    /* JADX INFO: renamed from: OooOo0o, reason: merged with bridge method [inline-methods] */
    public C1954k7 OooO0oo(AbstractC1599f7 abstractC1599f7) {
        super.OooO0oo(abstractC1599f7);
        C1954k7 c1954k7 = (C1954k7) abstractC1599f7;
        this.OooOoO0 = c1954k7.OooOoO0;
        this.OooOoO = c1954k7.OooOoO;
        this.OooOoOO = c1954k7.OooOoOO;
        this.OooOoo0 = c1954k7.OooOoo0;
        this.OooOoo = c1954k7.OooOoo;
        this.OooOooO = c1954k7.OooOooO;
        this.OooOooo = c1954k7.OooOooo;
        this.Oooo000 = c1954k7.Oooo000;
        this.Oooo00O = c1954k7.Oooo00O;
        this.Oooo00o = c1954k7.Oooo00o;
        this.Oooo0 = c1954k7.Oooo0;
        this.Oooo0O0 = c1954k7.Oooo0O0;
        this.Oooo0OO = c1954k7.Oooo0OO;
        this.Oooo0o0 = c1954k7.Oooo0o0;
        this.Oooo = c1954k7.Oooo;
        this.OoooO00 = c1954k7.OoooO00;
        return this;
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO(HashSet<String> hashSet) {
    }

    @Override // com.ninja.engine.AbstractC1599f7
    public void OooO0o(HashMap<String, AbstractC0461Au> map) {
    }

    public void OooOo0O(float f, C5393w7 c5393w7) {
    }
}
