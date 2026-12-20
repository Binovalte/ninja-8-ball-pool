package com.ninja.engine;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2027l5 extends AbstractC5330v5<MH> {
    public static final int o00000 = 0;
    public static final int o00000O = 2;
    public static final int o00000O0 = 1;

    @InterfaceC2615o0O00Ooo
    public static final int o00000OO = C1293ak.OooO0OO.o0oOooOo;

    @InterfaceC2615o0O00Ooo
    public static final int o00000Oo = C1293ak.OooO0OO.o0oo0O0O;
    public final int o000000O;
    public final boolean o000000o;

    /* JADX INFO: renamed from: com.ninja.engine.l5$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO00o {
    }

    public C2027l5(int i, boolean z) {
        super(o000O000(i, z), o000OoO());
        this.o000000O = i;
        this.o000000o = z;
    }

    public static MH o000O000(int i, boolean z) {
        if (i == 0) {
            return new C0706Jt(z ? 8388613 : C4373oo0oo0oo.OooO0O0);
        }
        if (i == 1) {
            return new C0706Jt(z ? 80 : 48);
        }
        if (i == 2) {
            return new C5126ro(z);
        }
        throw new IllegalArgumentException("Invalid axis: " + i);
    }

    private static MH o000OoO() {
        return new C3931oOoo0oO();
    }

    @Override // com.ninja.engine.AbstractC5330v5
    public /* bridge */ /* synthetic */ void o000(@InterfaceC0711Ka MH mh) {
        super.o000(mh);
    }

    @Override // com.ninja.engine.AbstractC5330v5, com.ninja.engine.KH
    public /* bridge */ /* synthetic */ Animator o0000OO0(ViewGroup viewGroup, View view, DB db, DB db2) {
        return super.o0000OO0(viewGroup, view, db, db2);
    }

    @Override // com.ninja.engine.AbstractC5330v5, com.ninja.engine.KH
    public /* bridge */ /* synthetic */ Animator o0000OOO(ViewGroup viewGroup, View view, DB db, DB db2) {
        return super.o0000OOO(viewGroup, view, db, db2);
    }

    @Override // com.ninja.engine.AbstractC5330v5
    public /* bridge */ /* synthetic */ void o0000Oo(@InterfaceC1485da MH mh) {
        super.o0000Oo(mh);
    }

    @Override // com.ninja.engine.AbstractC5330v5
    @InterfaceC2615o0O00Ooo
    public int o0000o(boolean z) {
        return o00000OO;
    }

    @Override // com.ninja.engine.AbstractC5330v5
    public /* bridge */ /* synthetic */ void o0000o0() {
        super.o0000o0();
    }

    @Override // com.ninja.engine.AbstractC5330v5
    @InterfaceC2615o0O00Ooo
    public int o0000oO0(boolean z) {
        return o00000Oo;
    }

    @Override // com.ninja.engine.AbstractC5330v5
    @InterfaceC1485da
    public /* bridge */ /* synthetic */ MH o0000oOO() {
        return super.o0000oOO();
    }

    @Override // com.ninja.engine.AbstractC5330v5
    @InterfaceC0711Ka
    public /* bridge */ /* synthetic */ MH o0000oOo() {
        return super.o0000oOo();
    }

    @Override // com.ninja.engine.AbstractC5330v5
    public /* bridge */ /* synthetic */ boolean o0000ooO(@InterfaceC1485da MH mh) {
        return super.o0000ooO(mh);
    }

    public int o000O0o() {
        return this.o000000O;
    }

    public boolean o000Ooo() {
        return this.o000000o;
    }

    @Override // com.ninja.engine.AbstractC5330v5, com.ninja.engine.VA
    public /* bridge */ /* synthetic */ boolean o0OoOo0() {
        return super.o0OoOo0();
    }
}
