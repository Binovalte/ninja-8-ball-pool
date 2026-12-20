package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2937o0o0Oo0 extends VA {
    public static final String o0ooOO0 = "android:changeImageTransform:matrix";
    public static final String o0ooOOo = "android:changeImageTransform:bounds";
    public static final String[] o0ooOoO = {o0ooOO0, o0ooOOo};
    public static final TypeEvaluator<Matrix> o0OOO0o = new OooO00o();
    public static final Property<ImageView, Matrix> o0Oo0oo = new OooO0O0(Matrix.class, "animatedTransform");

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0$OooO00o */
    public class OooO00o implements TypeEvaluator<Matrix> {
        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0$OooO0O0 */
    public class OooO0O0 extends Property<ImageView, Matrix> {
        public OooO0O0(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Matrix get(ImageView imageView) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(ImageView imageView, Matrix matrix) {
            C4596ooOOooO.OooO00o(imageView, matrix);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0$OooO0OO */
    public static /* synthetic */ class OooO0OO {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            OooO00o = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0Oo0$OooO0Oo, reason: case insensitive filesystem */
    public static class C2938OooO0Oo extends AnimatorListenerAdapter implements VA.OooOO0 {
        public final ImageView OooO00o;
        public final Matrix OooO0O0;
        public final Matrix OooO0OO;
        public boolean OooO0Oo = true;

        public C2938OooO0Oo(ImageView imageView, Matrix matrix, Matrix matrix2) {
            this.OooO00o = imageView;
            this.OooO0O0 = matrix;
            this.OooO0OO = matrix2;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            OooO0Oo();
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        public final void OooO0Oo() {
            Matrix matrix = (Matrix) this.OooO00o.getTag(C0749Lj.OooO00o.OooO0oo);
            if (matrix != null) {
                C4596ooOOooO.OooO00o(this.OooO00o, matrix);
                this.OooO00o.setTag(C0749Lj.OooO00o.OooO0oo, null);
            }
        }

        public final void OooO0o(Matrix matrix) {
            this.OooO00o.setTag(C0749Lj.OooO00o.OooO0oo, matrix);
            C4596ooOOooO.OooO00o(this.OooO00o, this.OooO0OO);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            if (this.OooO0Oo) {
                OooO0o(this.OooO0O0);
            }
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO0Oo = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            OooO0o((Matrix) ((ObjectAnimator) animator).getAnimatedValue());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            OooO0Oo();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO0Oo = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@InterfaceC1485da Animator animator, boolean z) {
            this.OooO0Oo = z;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@InterfaceC1485da Animator animator, boolean z) {
            this.OooO0Oo = false;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
        }
    }

    public C2937o0o0Oo0() {
    }

    private void o0000O0(DB db, boolean z) {
        View view = db.OooO0O0;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            Map<String, Object> map = db.OooO00o;
            map.put(o0ooOOo, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            Matrix matrixO000OO = z ? (Matrix) imageView.getTag(C0749Lj.OooO00o.OooO0oo) : null;
            if (matrixO000OO == null) {
                matrixO000OO = o000OO(imageView);
            }
            map.put(o0ooOO0, matrixO000OO);
        }
    }

    public static Matrix o0000O0O(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f2 = intrinsicHeight;
        float fMax = Math.max(width / f, height / f2);
        int iRound = Math.round((width - (f * fMax)) / 2.0f);
        int iRound2 = Math.round((height - (f2 * fMax)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(iRound, iRound2);
        return matrix;
    }

    public static Matrix o0000OO(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    @InterfaceC1485da
    public static Matrix o000OO(@InterfaceC1485da ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return new Matrix(imageView.getImageMatrix());
        }
        int i = OooO0OO.OooO00o[imageView.getScaleType().ordinal()];
        if (i != 1) {
            return i != 2 ? new Matrix(imageView.getImageMatrix()) : o0000O0O(imageView);
        }
        return o0000OO(imageView);
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        o0000O0(db, false);
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        o0000O0(db, true);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db != null && db2 != null) {
            Rect rect = (Rect) db.OooO00o.get(o0ooOOo);
            Rect rect2 = (Rect) db2.OooO00o.get(o0ooOOo);
            if (rect != null && rect2 != null) {
                Matrix matrix = (Matrix) db.OooO00o.get(o0ooOO0);
                Matrix matrix2 = (Matrix) db2.OooO00o.get(o0ooOO0);
                boolean z = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
                if (rect.equals(rect2) && z) {
                    return null;
                }
                ImageView imageView = (ImageView) db2.OooO0O0;
                Drawable drawable = imageView.getDrawable();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    return o0000OO0(imageView);
                }
                if (matrix == null) {
                    matrix = E5.OooO00o;
                }
                if (matrix2 == null) {
                    matrix2 = E5.OooO00o;
                }
                o0Oo0oo.set(imageView, matrix);
                ObjectAnimator objectAnimatorO0000O = o0000O(imageView, matrix, matrix2);
                C2938OooO0Oo c2938OooO0Oo = new C2938OooO0Oo(imageView, matrix, matrix2);
                objectAnimatorO0000O.addListener(c2938OooO0Oo);
                objectAnimatorO0000O.addPauseListener(c2938OooO0Oo);
                OooO0o0(c2938OooO0Oo);
                return objectAnimatorO0000O;
            }
        }
        return null;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public String[] Oooooo() {
        return o0ooOoO;
    }

    public final ObjectAnimator o0000O(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) o0Oo0oo, (TypeEvaluator) new CB.OooO0O0(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    @InterfaceC1485da
    public final ObjectAnimator o0000OO0(@InterfaceC1485da ImageView imageView) {
        Property<ImageView, Matrix> property = o0Oo0oo;
        TypeEvaluator<Matrix> typeEvaluator = o0OOO0o;
        Matrix matrix = E5.OooO00o;
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix});
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }

    public C2937o0o0Oo0(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
