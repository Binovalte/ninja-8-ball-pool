package com.ninja.engine;

import android.os.Build;
import android.window.BackEvent;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2667o0O0oOO0 {
    public static final int OooO0o = 0;

    @InterfaceC1993ka
    public static final OooO00o OooO0o0 = new OooO00o(null);
    public static final int OooO0oO = 1;
    public final float OooO00o;
    public final float OooO0O0;
    public final float OooO0OO;
    public final int OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oOO0$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oOO0$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Target({ElementType.TYPE_USE})
    @InterfaceC1708gn(EnumC2404o00OO0.SOURCE)
    @Retention(RetentionPolicy.SOURCE)
    @Mx(allowedTargets = {EnumC2409o00OO0O0.TYPE})
    public @interface OooO0O0 {
    }

    @PH
    public C2667o0O0oOO0(float f, float f2, @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f3, int i) {
        this.OooO00o = f;
        this.OooO0O0 = f2;
        this.OooO0OO = f3;
        this.OooO0Oo = i;
    }

    public final float OooO00o() {
        return this.OooO0OO;
    }

    public final int OooO0O0() {
        return this.OooO0Oo;
    }

    public final float OooO0OO() {
        return this.OooO00o;
    }

    public final float OooO0Oo() {
        return this.OooO0O0;
    }

    @InterfaceC1300am(34)
    @InterfaceC1993ka
    public final BackEvent OooO0o0() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C2411o00OO0o.OooO00o.OooO00o(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 34+");
    }

    @InterfaceC1993ka
    public String toString() {
        return "BackEventCompat{touchX=" + this.OooO00o + ", touchY=" + this.OooO0O0 + ", progress=" + this.OooO0OO + ", swipeEdge=" + this.OooO0Oo + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @InterfaceC1300am(34)
    public C2667o0O0oOO0(@InterfaceC1993ka BackEvent backEvent) {
        C4897ooooo0.OooOOOo(backEvent, "backEvent");
        C2411o00OO0o c2411o00OO0o = C2411o00OO0o.OooO00o;
        this(c2411o00OO0o.OooO0Oo(backEvent), c2411o00OO0o.OooO0o0(backEvent), c2411o00OO0o.OooO0O0(backEvent), c2411o00OO0o.OooO0OO(backEvent));
    }
}
