package com.ninja.engine;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: renamed from: com.ninja.engine.ooOoOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4659ooOoOoOO {

    @InterfaceC1485da
    public static final C4659ooOoOoOO OooO0o0 = new C4659ooOoOoOO(0, 0, 0, 0);
    public final int OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;
    public final int OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.ooOoOoOO$OooO00o */
    @InterfaceC1300am(29)
    public static class OooO00o {
        public static Insets OooO00o(int i, int i2, int i3, int i4) {
            return Insets.of(i, i2, i3, i4);
        }
    }

    public C4659ooOoOoOO(int i, int i2, int i3, int i4) {
        this.OooO00o = i;
        this.OooO0O0 = i2;
        this.OooO0OO = i3;
        this.OooO0Oo = i4;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Deprecated
    @InterfaceC1300am(api = 29)
    @InterfaceC1485da
    public static C4659ooOoOoOO OooO(@InterfaceC1485da Insets insets) {
        return OooO0oO(insets);
    }

    @InterfaceC1485da
    public static C4659ooOoOoOO OooO00o(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2) {
        return OooO0Oo(c4659ooOoOoOO.OooO00o + c4659ooOoOoOO2.OooO00o, c4659ooOoOoOO.OooO0O0 + c4659ooOoOoOO2.OooO0O0, c4659ooOoOoOO.OooO0OO + c4659ooOoOoOO2.OooO0OO, c4659ooOoOoOO.OooO0Oo + c4659ooOoOoOO2.OooO0Oo);
    }

    @InterfaceC1485da
    public static C4659ooOoOoOO OooO0O0(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2) {
        return OooO0Oo(Math.max(c4659ooOoOoOO.OooO00o, c4659ooOoOoOO2.OooO00o), Math.max(c4659ooOoOoOO.OooO0O0, c4659ooOoOoOO2.OooO0O0), Math.max(c4659ooOoOoOO.OooO0OO, c4659ooOoOoOO2.OooO0OO), Math.max(c4659ooOoOoOO.OooO0Oo, c4659ooOoOoOO2.OooO0Oo));
    }

    @InterfaceC1485da
    public static C4659ooOoOoOO OooO0OO(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2) {
        return OooO0Oo(Math.min(c4659ooOoOoOO.OooO00o, c4659ooOoOoOO2.OooO00o), Math.min(c4659ooOoOoOO.OooO0O0, c4659ooOoOoOO2.OooO0O0), Math.min(c4659ooOoOoOO.OooO0OO, c4659ooOoOoOO2.OooO0OO), Math.min(c4659ooOoOoOO.OooO0Oo, c4659ooOoOoOO2.OooO0Oo));
    }

    @InterfaceC1485da
    public static C4659ooOoOoOO OooO0Oo(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? OooO0o0 : new C4659ooOoOoOO(i, i2, i3, i4);
    }

    @InterfaceC1485da
    public static C4659ooOoOoOO OooO0o(@InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO, @InterfaceC1485da C4659ooOoOoOO c4659ooOoOoOO2) {
        return OooO0Oo(c4659ooOoOoOO.OooO00o - c4659ooOoOoOO2.OooO00o, c4659ooOoOoOO.OooO0O0 - c4659ooOoOoOO2.OooO0O0, c4659ooOoOoOO.OooO0OO - c4659ooOoOoOO2.OooO0OO, c4659ooOoOoOO.OooO0Oo - c4659ooOoOoOO2.OooO0Oo);
    }

    @InterfaceC1485da
    public static C4659ooOoOoOO OooO0o0(@InterfaceC1485da Rect rect) {
        return OooO0Oo(rect.left, rect.top, rect.right, rect.bottom);
    }

    @InterfaceC1300am(api = 29)
    @InterfaceC1485da
    public static C4659ooOoOoOO OooO0oO(@InterfaceC1485da Insets insets) {
        return OooO0Oo(insets.left, insets.top, insets.right, insets.bottom);
    }

    @InterfaceC1300am(29)
    @InterfaceC1485da
    public Insets OooO0oo() {
        return OooO00o.OooO00o(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4659ooOoOoOO.class != obj.getClass()) {
            return false;
        }
        C4659ooOoOoOO c4659ooOoOoOO = (C4659ooOoOoOO) obj;
        return this.OooO0Oo == c4659ooOoOoOO.OooO0Oo && this.OooO00o == c4659ooOoOoOO.OooO00o && this.OooO0OO == c4659ooOoOoOO.OooO0OO && this.OooO0O0 == c4659ooOoOoOO.OooO0O0;
    }

    public int hashCode() {
        return (((((this.OooO00o * 31) + this.OooO0O0) * 31) + this.OooO0OO) * 31) + this.OooO0Oo;
    }

    @InterfaceC1485da
    public String toString() {
        return "Insets{left=" + this.OooO00o + ", top=" + this.OooO0O0 + ", right=" + this.OooO0OO + ", bottom=" + this.OooO0Oo + '}';
    }
}
