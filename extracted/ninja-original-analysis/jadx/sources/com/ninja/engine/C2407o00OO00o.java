package com.ninja.engine;

import android.animation.Animator;

/* JADX INFO: renamed from: com.ninja.engine.o00OO00o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2407o00OO00o {

    @InterfaceC0711Ka
    public Animator OooO00o;

    public void OooO00o() {
        Animator animator = this.OooO00o;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void OooO0O0() {
        this.OooO00o = null;
    }

    public void OooO0OO(Animator animator) {
        OooO00o();
        this.OooO00o = animator;
    }
}
