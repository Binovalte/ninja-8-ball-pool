package com.ninja.engine;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.o0O0ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2679o0O0ooO extends Animatable {
    boolean OooO0O0(@InterfaceC1485da OooO00o oooO00o);

    void OooO0OO();

    void OooO0Oo(@InterfaceC1485da OooO00o oooO00o);

    /* JADX INFO: renamed from: com.ninja.engine.o0O0ooO$OooO00o */
    public static abstract class OooO00o {
        public Animatable2.AnimationCallback OooO00o;

        /* JADX INFO: renamed from: com.ninja.engine.o0O0ooO$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0086OooO00o extends Animatable2.AnimationCallback {
            public C0086OooO00o() {
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable) {
                OooO00o.this.OooO0O0(drawable);
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationStart(Drawable drawable) {
                OooO00o.this.OooO0OO(drawable);
            }
        }

        @InterfaceC1300am(23)
        public Animatable2.AnimationCallback OooO00o() {
            if (this.OooO00o == null) {
                this.OooO00o = new C0086OooO00o();
            }
            return this.OooO00o;
        }

        public void OooO0O0(Drawable drawable) {
        }

        public void OooO0OO(Drawable drawable) {
        }
    }
}
