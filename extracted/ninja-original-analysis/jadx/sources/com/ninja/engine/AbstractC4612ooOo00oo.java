package com.ninja.engine;

import android.animation.Animator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ooOo00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4612ooOo00oo<T extends Animator> {
    public C4602ooOo0 OooO00o;
    public final List<AbstractC3645oOOOooO.OooO00o> OooO0O0 = new ArrayList();

    public AbstractC4612ooOo00oo(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.OooO0O0.add(new AbstractC3645oOOOooO.OooO00o());
        }
    }

    public abstract void OooO();

    public abstract void OooO00o();

    public float OooO0O0(int i, int i2, int i3) {
        return (i - i2) / i3;
    }

    public abstract void OooO0OO();

    public abstract void OooO0Oo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o);

    public abstract void OooO0o();

    public void OooO0o0(@InterfaceC1485da C4602ooOo0 c4602ooOo0) {
        this.OooO00o = c4602ooOo0;
    }

    @PH
    public abstract void OooO0oO();

    @PH
    public abstract void OooO0oo(float f);

    public abstract void OooOO0();
}
