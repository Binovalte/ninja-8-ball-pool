package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: com.ninja.engine.o00O0o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2393o00O0o0o extends LF implements InterfaceC2679o0O0ooO {
    public static final String OooOoOO = "AnimatedVDCompat";
    public static final String OooOoo = "target";
    public static final String OooOoo0 = "animated-vector";
    public static final boolean OooOooO = false;
    public Animator.AnimatorListener OooOo;
    public Context OooOo0;
    public OooO0OO OooOo00;
    public ArgbEvaluator OooOo0O;
    public C2394OooO0Oo OooOo0o;
    public final Drawable.Callback OooOoO;
    public ArrayList<InterfaceC2679o0O0ooO.OooO00o> OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o0o$OooO00o */
    public class OooO00o implements Drawable.Callback {
        public OooO00o() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C2393o00O0o0o.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            C2393o00O0o0o.this.scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C2393o00O0o0o.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o0o$OooO0O0 */
    public class OooO0O0 extends AnimatorListenerAdapter {
        public OooO0O0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(C2393o00O0o0o.this.OooOoO0);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC2679o0O0ooO.OooO00o) arrayList.get(i)).OooO0O0(C2393o00O0o0o.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(C2393o00O0o0o.this.OooOoO0);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC2679o0O0ooO.OooO00o) arrayList.get(i)).OooO0OO(C2393o00O0o0o.this);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o0o$OooO0OO */
    public static class OooO0OO extends Drawable.ConstantState {
        public int OooO00o;
        public MF OooO0O0;
        public AnimatorSet OooO0OO;
        public ArrayList<Animator> OooO0Oo;
        public C2569o00ooo0o<Animator, String> OooO0o0;

        public OooO0OO(Context context, OooO0OO oooO0OO, Drawable.Callback callback, Resources resources) {
            if (oooO0OO != null) {
                this.OooO00o = oooO0OO.OooO00o;
                MF mf = oooO0OO.OooO0O0;
                if (mf != null) {
                    Drawable.ConstantState constantState = mf.getConstantState();
                    this.OooO0O0 = (MF) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    MF mf2 = (MF) this.OooO0O0.mutate();
                    this.OooO0O0 = mf2;
                    mf2.setCallback(callback);
                    this.OooO0O0.setBounds(oooO0OO.OooO0O0.getBounds());
                    this.OooO0O0.OooOOO0(false);
                }
                ArrayList<Animator> arrayList = oooO0OO.OooO0Oo;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.OooO0Oo = new ArrayList<>(size);
                    this.OooO0o0 = new C2569o00ooo0o<>(size);
                    for (int i = 0; i < size; i++) {
                        Animator animator = oooO0OO.OooO0Oo.get(i);
                        Animator animatorClone = animator.clone();
                        String str = oooO0OO.OooO0o0.get(animator);
                        animatorClone.setTarget(this.OooO0O0.OooO0oo(str));
                        this.OooO0Oo.add(animatorClone);
                        this.OooO0o0.put(animatorClone, str);
                    }
                    OooO00o();
                }
            }
        }

        public void OooO00o() {
            if (this.OooO0OO == null) {
                this.OooO0OO = new AnimatorSet();
            }
            this.OooO0OO.playTogether(this.OooO0Oo);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.OooO00o;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o00O0o0o$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static class C2394OooO0Oo extends Drawable.ConstantState {
        public final Drawable.ConstantState OooO00o;

        public C2394OooO0Oo(Drawable.ConstantState constantState) {
            this.OooO00o = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.OooO00o.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.OooO00o.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C2393o00O0o0o c2393o00O0o0o = new C2393o00O0o0o();
            Drawable drawableNewDrawable = this.OooO00o.newDrawable();
            c2393o00O0o0o.OooOOoo = drawableNewDrawable;
            drawableNewDrawable.setCallback(c2393o00O0o0o.OooOoO);
            return c2393o00O0o0o;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C2393o00O0o0o c2393o00O0o0o = new C2393o00O0o0o();
            Drawable drawableNewDrawable = this.OooO00o.newDrawable(resources);
            c2393o00O0o0o.OooOOoo = drawableNewDrawable;
            drawableNewDrawable.setCallback(c2393o00O0o0o.OooOoO);
            return c2393o00O0o0o;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C2393o00O0o0o c2393o00O0o0o = new C2393o00O0o0o();
            Drawable drawableNewDrawable = this.OooO00o.newDrawable(resources, theme);
            c2393o00O0o0o.OooOOoo = drawableNewDrawable;
            drawableNewDrawable.setCallback(c2393o00O0o0o.OooOoO);
            return c2393o00O0o0o;
        }
    }

    public C2393o00O0o0o() {
        this(null, null, null);
    }

    public static void OooO00o(Drawable drawable) {
        if (drawable instanceof Animatable) {
            if (Build.VERSION.SDK_INT >= 24) {
                ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            } else {
                ((C2393o00O0o0o) drawable).OooO0OO();
            }
        }
    }

    public static C2393o00O0o0o OooO0o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C2393o00O0o0o c2393o00O0o0o = new C2393o00O0o0o(context);
        c2393o00O0o0o.inflate(resources, xmlPullParser, attributeSet, theme);
        return c2393o00O0o0o;
    }

    @InterfaceC0711Ka
    public static C2393o00O0o0o OooO0o0(@InterfaceC1485da Context context, @InterfaceC3612oOOOo00 int i) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C2393o00O0o0o c2393o00O0o0o = new C2393o00O0o0o(context);
            Drawable drawableOooO0oO = C0752Lm.OooO0oO(context.getResources(), i, context.getTheme());
            c2393o00O0o0o.OooOOoo = drawableOooO0oO;
            drawableOooO0oO.setCallback(c2393o00O0o0o.OooOoO);
            c2393o00O0o0o.OooOo0o = new C2394OooO0Oo(c2393o00O0o0o.OooOOoo.getConstantState());
            return c2393o00O0o0o;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return OooO0o(context, context.getResources(), xml, attributeSetAsAttributeSet, context.getTheme());
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    public static void OooO0oO(Drawable drawable, InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        if (drawable == null || oooO00o == null || !(drawable instanceof Animatable)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            OooO0oo((AnimatedVectorDrawable) drawable, oooO00o);
        } else {
            ((C2393o00O0o0o) drawable).OooO0Oo(oooO00o);
        }
    }

    @InterfaceC1300am(23)
    public static void OooO0oo(@InterfaceC1485da AnimatedVectorDrawable animatedVectorDrawable, @InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        animatedVectorDrawable.registerAnimationCallback(oooO00o.OooO00o());
    }

    public static boolean OooOO0o(Drawable drawable, InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        if (drawable == null || oooO00o == null || !(drawable instanceof Animatable)) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 24 ? OooOOO0((AnimatedVectorDrawable) drawable, oooO00o) : ((C2393o00O0o0o) drawable).OooO0O0(oooO00o);
    }

    @InterfaceC1300am(23)
    public static boolean OooOOO0(AnimatedVectorDrawable animatedVectorDrawable, InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        return animatedVectorDrawable.unregisterAnimationCallback(oooO00o.OooO00o());
    }

    public final void OooO() {
        Animator.AnimatorListener animatorListener = this.OooOo;
        if (animatorListener != null) {
            this.OooOo00.OooO0OO.removeListener(animatorListener);
            this.OooOo = null;
        }
    }

    @Override // com.ninja.engine.InterfaceC2679o0O0ooO
    public boolean OooO0O0(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            OooOOO0((AnimatedVectorDrawable) drawable, oooO00o);
        }
        ArrayList<InterfaceC2679o0O0ooO.OooO00o> arrayList = this.OooOoO0;
        if (arrayList == null || oooO00o == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(oooO00o);
        if (this.OooOoO0.size() == 0) {
            OooO();
        }
        return zRemove;
    }

    @Override // com.ninja.engine.InterfaceC2679o0O0ooO
    public void OooO0OO() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).clearAnimationCallbacks();
            return;
        }
        OooO();
        ArrayList<InterfaceC2679o0O0ooO.OooO00o> arrayList = this.OooOoO0;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
    }

    @Override // com.ninja.engine.InterfaceC2679o0O0ooO
    public void OooO0Oo(@InterfaceC1485da InterfaceC2679o0O0ooO.OooO00o oooO00o) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            OooO0oo((AnimatedVectorDrawable) drawable, oooO00o);
            return;
        }
        if (oooO00o == null) {
            return;
        }
        if (this.OooOoO0 == null) {
            this.OooOoO0 = new ArrayList<>();
        }
        if (this.OooOoO0.contains(oooO00o)) {
            return;
        }
        this.OooOoO0.add(oooO00o);
        if (this.OooOo == null) {
            this.OooOo = new OooO0O0();
        }
        this.OooOo00.OooO0OO.addListener(this.OooOo);
    }

    public final void OooOO0(String str, Animator animator) {
        animator.setTarget(this.OooOo00.OooO0O0.OooO0oo(str));
        OooO0OO oooO0OO = this.OooOo00;
        if (oooO0OO.OooO0Oo == null) {
            oooO0OO.OooO0Oo = new ArrayList<>();
            this.OooOo00.OooO0o0 = new C2569o00ooo0o<>();
        }
        this.OooOo00.OooO0Oo.add(animator);
        this.OooOo00.OooO0o0.put(animator, str);
    }

    public final void OooOO0O(Animator animator) {
        ArrayList<Animator> childAnimations;
        if ((animator instanceof AnimatorSet) && (childAnimations = ((AnimatorSet) animator).getChildAnimations()) != null) {
            for (int i = 0; i < childAnimations.size(); i++) {
                OooOO0O(childAnimations.get(i));
            }
        }
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            String propertyName = objectAnimator.getPropertyName();
            if ("fillColor".equals(propertyName) || "strokeColor".equals(propertyName)) {
                if (this.OooOo0O == null) {
                    this.OooOo0O = new ArgbEvaluator();
                }
                objectAnimator.setEvaluator(this.OooOo0O);
            }
        }
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooO00o(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            return C3603oOOOOoO.OooO0O0(drawable);
        }
        return false;
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.OooOo00.OooO0O0.draw(canvas);
        if (this.OooOo00.OooO0OO.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? C3603oOOOOoO.OooO0Oo(drawable) : this.OooOo00.OooO0O0.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.OooOo00.OooO00o;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? C3603oOOOOoO.OooO0o0(drawable) : this.OooOo00.OooO0O0.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.OooOOoo == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new C2394OooO0Oo(this.OooOOoo.getConstantState());
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.getIntrinsicHeight() : this.OooOo00.OooO0O0.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.getIntrinsicWidth() : this.OooOo00.OooO0O0.getIntrinsicWidth();
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.getOpacity() : this.OooOo00.OooO0O0.getOpacity();
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? C3603oOOOOoO.OooO0oo(drawable) : this.OooOo00.OooO0O0.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.OooOo00.OooO0OO.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.isStateful() : this.OooOo00.OooO0O0.isStateful();
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.OooOo00.OooO0O0.setBounds(rect);
        }
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.setLevel(i) : this.OooOo00.OooO0O0.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.OooOOoo;
        return drawable != null ? drawable.setState(iArr) : this.OooOo00.OooO0O0.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.OooOo00.OooO0O0.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOO0(drawable, z);
        } else {
            this.OooOo00.OooO0O0.setAutoMirrored(z);
        }
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff.Mode mode) {
        super.setColorFilter(i, mode);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // com.ninja.engine.LF, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTint(int i) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOOO(drawable, i);
        } else {
            this.OooOo00.OooO0O0.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOOOO(drawable, colorStateList);
        } else {
            this.OooOo00.OooO0O0.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, com.ninja.engine.Oz
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooOOOo(drawable, mode);
        } else {
            this.OooOo00.OooO0O0.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        this.OooOo00.OooO0O0.setVisible(z, z2);
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.OooOo00.OooO0OO.isStarted()) {
                return;
            }
            this.OooOo00.OooO0OO.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.OooOo00.OooO0OO.end();
        }
    }

    public C2393o00O0o0o(@InterfaceC0711Ka Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes;
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            C3603oOOOOoO.OooO0oO(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (OooOoo0.equals(name)) {
                    typedArrayObtainAttributes = C1666gC.OooOOoo(resources, theme, attributeSet, C2352o000ooo.Oooo0o);
                    int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        MF mfOooO0o0 = MF.OooO0o0(resources, resourceId, theme);
                        mfOooO0o0.OooOOO0(false);
                        mfOooO0o0.setCallback(this.OooOoO);
                        MF mf = this.OooOo00.OooO0O0;
                        if (mf != null) {
                            mf.setCallback(null);
                        }
                        this.OooOo00.OooO0O0 = mfOooO0o0;
                    }
                } else if ("target".equals(name)) {
                    typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C2352o000ooo.Oooo0oo);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.OooOo0;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        OooOO0(string, C2402o00O0ooo.OooOO0(context, resourceId2));
                    }
                } else {
                    continue;
                }
                typedArrayObtainAttributes.recycle();
            }
            eventType = xmlPullParser.next();
        }
        this.OooOo00.OooO00o();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.OooOOoo;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.OooOo00.OooO0O0.setColorFilter(colorFilter);
        }
    }

    public C2393o00O0o0o(@InterfaceC0711Ka Context context, @InterfaceC0711Ka OooO0OO oooO0OO, @InterfaceC0711Ka Resources resources) {
        this.OooOo0O = null;
        this.OooOo = null;
        this.OooOoO0 = null;
        OooO00o oooO00o = new OooO00o();
        this.OooOoO = oooO00o;
        this.OooOo0 = context;
        if (oooO0OO != null) {
            this.OooOo00 = oooO0OO;
        } else {
            this.OooOo00 = new OooO0OO(context, oooO0OO, oooO00o, resources);
        }
    }
}
