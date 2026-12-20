package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import com.ninja.engine.C2066lj;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2365o00O0000;
import com.ninja.engine.ViewTreeObserverOnPreDrawListenerC1687gc;

/* JADX INFO: renamed from: androidx.fragment.app.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0256OooO0Oo {

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0Oo$OooO00o */
    public static class OooO00o {
        public final Animation OooO00o;
        public final Animator OooO0O0;

        public OooO00o(Animator animator) {
            this.OooO00o = null;
            this.OooO0O0 = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        public OooO00o(Animation animation) {
            this.OooO00o = animation;
            this.OooO0O0 = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0Oo$OooO0O0 */
    public static class OooO0O0 extends AnimationSet implements Runnable {
        public final ViewGroup OooOOoo;
        public boolean OooOo0;
        public final View OooOo00;
        public boolean OooOo0O;
        public boolean OooOo0o;

        public OooO0O0(@InterfaceC1485da Animation animation, @InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view) {
            super(false);
            this.OooOo0o = true;
            this.OooOOoo = viewGroup;
            this.OooOo00 = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, @InterfaceC1485da Transformation transformation) {
            this.OooOo0o = true;
            if (this.OooOo0) {
                return !this.OooOo0O;
            }
            if (!super.getTransformation(j, transformation)) {
                this.OooOo0 = true;
                ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(this.OooOOoo, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.OooOo0 || !this.OooOo0o) {
                this.OooOOoo.endViewTransition(this.OooOo00);
                this.OooOo0O = true;
            } else {
                this.OooOo0o = false;
                this.OooOOoo.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, @InterfaceC1485da Transformation transformation, float f) {
            this.OooOo0o = true;
            if (this.OooOo0) {
                return !this.OooOo0O;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.OooOo0 = true;
                ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(this.OooOOoo, this);
            }
            return true;
        }
    }

    @InterfaceC2365o00O0000
    public static int OooO00o(Fragment fragment, boolean z, boolean z2) {
        if (z2) {
            return z ? fragment.Oooo0oo() : fragment.Oooo();
        }
        return z ? fragment.OooOo0() : fragment.OooOoO0();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    public static OooO00o OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da Fragment fragment, boolean z, boolean z2) {
        Animator animatorLoadAnimator;
        int iOooo0OO = fragment.Oooo0OO();
        int iOooO00o = OooO00o(fragment, z, z2);
        fragment.o000o0O0(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.OoooOoO;
        if (viewGroup != null && viewGroup.getTag(C2066lj.OooO0OO.OooO0OO) != null) {
            fragment.OoooOoO.setTag(C2066lj.OooO0OO.OooO0OO, null);
        }
        ViewGroup viewGroup2 = fragment.OoooOoO;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationO00000O = fragment.o00000O(iOooo0OO, z, iOooO00o);
        if (animationO00000O != null) {
            return new OooO00o(animationO00000O);
        }
        Animator animatorO00000OO = fragment.o00000OO(iOooo0OO, z, iOooO00o);
        if (animatorO00000OO != null) {
            return new OooO00o(animatorO00000OO);
        }
        if (iOooO00o == 0 && iOooo0OO != 0) {
            iOooO00o = OooO0Oo(context, iOooo0OO, z);
        }
        if (iOooO00o != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iOooO00o));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iOooO00o);
                    if (animationLoadAnimation != null) {
                        return new OooO00o(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iOooO00o);
                        if (animatorLoadAnimator != null) {
                            return new OooO00o(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e2) {
                        if (zEquals) {
                            throw e2;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iOooO00o);
                        if (animationLoadAnimation2 != null) {
                            return new OooO00o(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iOooO00o);
                if (animatorLoadAnimator != null) {
                    return new OooO00o(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    @InterfaceC2365o00O0000
    public static int OooO0OO(@InterfaceC1485da Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @InterfaceC2365o00O0000
    public static int OooO0Oo(@InterfaceC1485da Context context, int i, boolean z) {
        int i2;
        if (i == 4097) {
            return z ? C2066lj.OooO0O0.OooO0o0 : C2066lj.OooO0O0.OooO0o;
        }
        if (i == 8194) {
            return z ? C2066lj.OooO0O0.OooO00o : C2066lj.OooO0O0.OooO0O0;
        }
        if (i == 8197) {
            i2 = z ? R.attr.activityCloseEnterAnimation : R.attr.activityCloseExitAnimation;
        } else {
            if (i == 4099) {
                return z ? C2066lj.OooO0O0.OooO0OO : C2066lj.OooO0O0.OooO0Oo;
            }
            if (i != 4100) {
                return -1;
            }
            i2 = z ? R.attr.activityOpenEnterAnimation : R.attr.activityOpenExitAnimation;
        }
        return OooO0OO(context, i2);
    }
}
