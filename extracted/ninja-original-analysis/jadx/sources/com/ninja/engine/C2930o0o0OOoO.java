package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2930o0o0OOoO extends VA {
    public boolean o0ooOO0;
    public static final String o0ooOOo = "android:changeBounds:bounds";
    public static final String o0ooOoO = "android:changeBounds:clip";
    public static final String o0OOO0o = "android:changeBounds:parent";
    public static final String o0Oo0oo = "android:changeBounds:windowX";
    public static final String o0OO00O = "android:changeBounds:windowY";
    public static final String[] oo0o0Oo = {o0ooOOo, o0ooOoO, o0OOO0o, o0Oo0oo, o0OO00O};
    public static final Property<OooO, PointF> o0O0O00 = new OooO00o(PointF.class, "topLeft");
    public static final Property<OooO, PointF> o000OOo = new OooO0O0(PointF.class, "bottomRight");
    public static final Property<View, PointF> o000000 = new OooO0OO(PointF.class, "bottomRight");
    public static final Property<View, PointF> o000000O = new C2931OooO0Oo(PointF.class, "topLeft");
    public static final Property<View, PointF> o000000o = new C2932OooO0o0(PointF.class, "position");
    public static final C1239Zk o00000 = new C1239Zk();

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO */
    public static class OooO {
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public final View OooO0o0;
        public int OooO0oO;

        public OooO(View view) {
            this.OooO0o0 = view;
        }

        public void OooO00o(PointF pointF) {
            this.OooO0OO = Math.round(pointF.x);
            this.OooO0Oo = Math.round(pointF.y);
            int i = this.OooO0oO + 1;
            this.OooO0oO = i;
            if (this.OooO0o == i) {
                OooO0O0();
            }
        }

        public final void OooO0O0() {
            C5157sH.OooO0o0(this.OooO0o0, this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo);
            this.OooO0o = 0;
            this.OooO0oO = 0;
        }

        public void OooO0OO(PointF pointF) {
            this.OooO00o = Math.round(pointF.x);
            this.OooO0O0 = Math.round(pointF.y);
            int i = this.OooO0o + 1;
            this.OooO0o = i;
            if (i == this.OooO0oO) {
                OooO0O0();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO00o */
    public class OooO00o extends Property<OooO, PointF> {
        public OooO00o(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public PointF get(OooO oooO) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(OooO oooO, PointF pointF) {
            oooO.OooO0OO(pointF);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO0O0 */
    public class OooO0O0 extends Property<OooO, PointF> {
        public OooO0O0(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public PointF get(OooO oooO) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(OooO oooO, PointF pointF) {
            oooO.OooO00o(pointF);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO0OO */
    public class OooO0OO extends Property<View, PointF> {
        public OooO0OO(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C5157sH.OooO0o0(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO0Oo, reason: case insensitive filesystem */
    public class C2931OooO0Oo extends Property<View, PointF> {
        public C2931OooO0Oo(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            C5157sH.OooO0o0(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO0o */
    public class OooO0o extends AnimatorListenerAdapter {
        public final /* synthetic */ OooO OooO00o;
        private final OooO mViewBounds;

        public OooO0o(OooO oooO) {
            this.OooO00o = oooO;
            this.mViewBounds = oooO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO0o0, reason: case insensitive filesystem */
    public class C2932OooO0o0 extends Property<View, PointF> {
        public C2932OooO0o0(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            C5157sH.OooO0o0(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO0oO, reason: case insensitive filesystem */
    public static class C2933OooO0oO extends AnimatorListenerAdapter implements VA.OooOO0 {
        public final int OooO;
        public final View OooO00o;
        public final Rect OooO0O0;
        public final boolean OooO0OO;
        public final Rect OooO0Oo;
        public final int OooO0o;
        public final boolean OooO0o0;
        public final int OooO0oO;
        public final int OooO0oo;
        public final int OooOO0;
        public final int OooOO0O;
        public final int OooOO0o;
        public boolean OooOOO;
        public final int OooOOO0;

        public C2933OooO0oO(View view, Rect rect, boolean z, Rect rect2, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.OooO00o = view;
            this.OooO0O0 = rect;
            this.OooO0OO = z;
            this.OooO0Oo = rect2;
            this.OooO0o0 = z2;
            this.OooO0o = i;
            this.OooO0oO = i2;
            this.OooO0oo = i3;
            this.OooO = i4;
            this.OooOO0 = i5;
            this.OooOO0O = i6;
            this.OooOO0o = i7;
            this.OooOOO0 = i8;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            Rect rect = (Rect) this.OooO00o.getTag(C0749Lj.OooO00o.OooO0o);
            this.OooO00o.setTag(C0749Lj.OooO00o.OooO0o, null);
            this.OooO00o.setClipBounds(rect);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
            this.OooOOO = true;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            this.OooO00o.setTag(C0749Lj.OooO00o.OooO0o, this.OooO00o.getClipBounds());
            this.OooO00o.setClipBounds(this.OooO0o0 ? null : this.OooO0Oo);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            int i;
            int i2;
            int i3;
            int i4;
            if (this.OooOOO) {
                return;
            }
            Rect rect = null;
            if (z) {
                if (!this.OooO0OO) {
                    rect = this.OooO0O0;
                }
            } else if (!this.OooO0o0) {
                rect = this.OooO0Oo;
            }
            this.OooO00o.setClipBounds(rect);
            View view = this.OooO00o;
            if (z) {
                i = this.OooO0o;
                i2 = this.OooO0oO;
                i3 = this.OooO0oo;
                i4 = this.OooO;
            } else {
                i = this.OooOO0;
                i2 = this.OooOO0O;
                i3 = this.OooOO0o;
                i4 = this.OooOOO0;
            }
            C5157sH.OooO0o0(view, i, i2, i3, i4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z) {
            int iMax = Math.max(this.OooO0oo - this.OooO0o, this.OooOO0o - this.OooOO0);
            int iMax2 = Math.max(this.OooO - this.OooO0oO, this.OooOOO0 - this.OooOO0O);
            int i = z ? this.OooOO0 : this.OooO0o;
            int i2 = z ? this.OooOO0O : this.OooO0oO;
            C5157sH.OooO0o0(this.OooO00o, i, i2, iMax + i, iMax2 + i2);
            this.OooO00o.setClipBounds(z ? this.OooO0Oo : this.OooO0O0);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoO$OooO0oo, reason: case insensitive filesystem */
    public static class C2934OooO0oo extends C5006qB {
        public boolean OooO00o = false;
        public final ViewGroup OooO0O0;

        public C2934OooO0oo(@InterfaceC1485da ViewGroup viewGroup) {
            this.OooO0O0 = viewGroup;
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            C5276uG.OooO0OO(this.OooO0O0, true);
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
            C5276uG.OooO0OO(this.OooO0O0, false);
            this.OooO00o = true;
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            C5276uG.OooO0OO(this.OooO0O0, false);
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            if (!this.OooO00o) {
                C5276uG.OooO0OO(this.OooO0O0, false);
            }
            va.oo0o0Oo(this);
        }
    }

    public C2930o0o0OOoO() {
        this.o0ooOO0 = false;
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        Rect rect;
        o0000O0(db);
        if (!this.o0ooOO0 || (rect = (Rect) db.OooO0O0.getTag(C0749Lj.OooO00o.OooO0o)) == null) {
            return;
        }
        db.OooO00o.put(o0ooOoO, rect);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        int i;
        View view;
        int i2;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorOooO0OO;
        Path pathOooO00o;
        Property<View, PointF> property;
        if (db == null || db2 == null) {
            return null;
        }
        Map<String, Object> map = db.OooO00o;
        Map<String, Object> map2 = db2.OooO00o;
        ViewGroup viewGroup2 = (ViewGroup) map.get(o0OOO0o);
        ViewGroup viewGroup3 = (ViewGroup) map2.get(o0OOO0o);
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = db2.OooO0O0;
        Rect rect = (Rect) db.OooO00o.get(o0ooOOo);
        Rect rect2 = (Rect) db2.OooO00o.get(o0ooOOo);
        int i3 = rect.left;
        int i4 = rect2.left;
        int i5 = rect.top;
        int i6 = rect2.top;
        int i7 = rect.right;
        int i8 = rect2.right;
        int i9 = rect.bottom;
        int i10 = rect2.bottom;
        int i11 = i7 - i3;
        int i12 = i9 - i5;
        int i13 = i8 - i4;
        int i14 = i10 - i6;
        Rect rect3 = (Rect) db.OooO00o.get(o0ooOoO);
        Rect rect4 = (Rect) db2.OooO00o.get(o0ooOoO);
        if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
            i = 0;
        } else {
            i = (i3 == i4 && i5 == i6) ? 0 : 1;
            if (i7 != i8 || i9 != i10) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        if (i <= 0) {
            return null;
        }
        if (this.o0ooOO0) {
            view = view2;
            C5157sH.OooO0o0(view, i3, i5, Math.max(i11, i13) + i3, i5 + Math.max(i12, i14));
            ObjectAnimator objectAnimatorOooO00o = (i3 == i4 && i5 == i6) ? null : C1822ib.OooO00o(view, o000000o, OoooOOo().OooO00o(i3, i5, i4, i6));
            boolean z = rect3 == null;
            if (z) {
                i2 = 0;
                rect3 = new Rect(0, 0, i11, i12);
            } else {
                i2 = 0;
            }
            Rect rect5 = rect3;
            boolean z2 = rect4 == null;
            Rect rect6 = z2 ? new Rect(i2, i2, i13, i14) : rect4;
            if (rect5.equals(rect6)) {
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect5);
                C1239Zk c1239Zk = o00000;
                Object[] objArr = new Object[2];
                objArr[i2] = rect5;
                objArr[1] = rect6;
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", c1239Zk, objArr);
                C2933OooO0oO c2933OooO0oO = new C2933OooO0oO(view, rect5, z, rect6, z2, i3, i5, i7, i9, i4, i6, i8, i10);
                objectAnimatorOfObject.addListener(c2933OooO0oO);
                OooO0o0(c2933OooO0oO);
            }
            animatorOooO0OO = CB.OooO0OO(objectAnimatorOooO00o, objectAnimatorOfObject);
        } else {
            view = view2;
            C5157sH.OooO0o0(view, i3, i5, i7, i9);
            if (i == 2) {
                if (i11 == i13 && i12 == i14) {
                    pathOooO00o = OoooOOo().OooO00o(i3, i5, i4, i6);
                    property = o000000o;
                } else {
                    OooO oooO = new OooO(view);
                    ObjectAnimator objectAnimatorOooO00o2 = C1822ib.OooO00o(oooO, o0O0O00, OoooOOo().OooO00o(i3, i5, i4, i6));
                    ObjectAnimator objectAnimatorOooO00o3 = C1822ib.OooO00o(oooO, o000OOo, OoooOOo().OooO00o(i7, i9, i8, i10));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOooO00o2, objectAnimatorOooO00o3);
                    animatorSet.addListener(new OooO0o(oooO));
                    animatorOooO0OO = animatorSet;
                }
            } else if (i3 == i4 && i5 == i6) {
                pathOooO00o = OoooOOo().OooO00o(i7, i9, i8, i10);
                property = o000000;
            } else {
                pathOooO00o = OoooOOo().OooO00o(i3, i5, i4, i6);
                property = o000000O;
            }
            animatorOooO0OO = C1822ib.OooO00o(view, property, pathOooO00o);
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            C5276uG.OooO0OO(viewGroup4, true);
            OoooOoO().OooO0o0(new C2934OooO0oo(viewGroup4));
        }
        return animatorOooO0OO;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public String[] Oooooo() {
        return oo0o0Oo;
    }

    public final void o0000O0(DB db) {
        View view = db.OooO0O0;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        db.OooO00o.put(o0ooOOo, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        db.OooO00o.put(o0OOO0o, db.OooO0O0.getParent());
        if (this.o0ooOO0) {
            db.OooO00o.put(o0ooOoO, view.getClipBounds());
        }
    }

    public boolean o0000O0O() {
        return this.o0ooOO0;
    }

    public void o000OO(boolean z) {
        this.o0ooOO0 = z;
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }

    public C2930o0o0OOoO(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0ooOO0 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooO0Oo);
        boolean zOooO0o0 = C1666gC.OooO0o0(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        o000OO(zOooO0o0);
    }
}
