package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.o0o0OOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2935o0o0OOoo extends VA {
    public static final String o0ooOOo = "android:clipBounds:bounds";
    public static final String o0ooOO0 = "android:clipBounds:clip";
    public static final String[] o0ooOoO = {o0ooOO0};
    public static final Rect o0OOO0o = new Rect();

    /* JADX INFO: renamed from: com.ninja.engine.o0o0OOoo$OooO00o */
    public static class OooO00o extends AnimatorListenerAdapter implements VA.OooOO0 {
        public final Rect OooO00o;
        public final Rect OooO0O0;
        public final View OooO0OO;

        public OooO00o(View view, Rect rect, Rect rect2) {
            this.OooO0OO = view;
            this.OooO00o = rect;
            this.OooO0O0 = rect2;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            this.OooO0OO.setClipBounds((Rect) this.OooO0OO.getTag(C0749Lj.OooO00o.OooO0o));
            this.OooO0OO.setTag(C0749Lj.OooO00o.OooO0o, null);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            Rect clipBounds = this.OooO0OO.getClipBounds();
            if (clipBounds == null) {
                clipBounds = C2935o0o0OOoo.o0OOO0o;
            }
            this.OooO0OO.setTag(C0749Lj.OooO00o.OooO0o, clipBounds);
            this.OooO0OO.setClipBounds(this.OooO0O0);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z) {
            this.OooO0OO.setClipBounds(!z ? this.OooO0O0 : this.OooO00o);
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

    public C2935o0o0OOoo() {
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
        if (db == null || db2 == null || !db.OooO00o.containsKey(o0ooOO0) || !db2.OooO00o.containsKey(o0ooOO0)) {
            return null;
        }
        Rect rect = (Rect) db.OooO00o.get(o0ooOO0);
        Rect rect2 = (Rect) db2.OooO00o.get(o0ooOO0);
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) db.OooO00o.get(o0ooOOo) : rect;
        Rect rect4 = rect2 == null ? (Rect) db2.OooO00o.get(o0ooOOo) : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        db2.OooO0O0.setClipBounds(rect);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(db2.OooO0O0, (Property<View, V>) C5157sH.OooO0Oo, (TypeEvaluator) new C1239Zk(new Rect()), (Object[]) new Rect[]{rect3, rect4});
        OooO00o oooO00o = new OooO00o(db2.OooO0O0, rect, rect2);
        objectAnimatorOfObject.addListener(oooO00o);
        OooO0o0(oooO00o);
        return objectAnimatorOfObject;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public String[] Oooooo() {
        return o0ooOoO;
    }

    public final void o0000O0(DB db, boolean z) {
        View view = db.OooO0O0;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z ? (Rect) view.getTag(C0749Lj.OooO00o.OooO0o) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != o0OOO0o ? clipBounds : null;
        db.OooO00o.put(o0ooOO0, rect);
        if (rect == null) {
            db.OooO00o.put(o0ooOOo, new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        return true;
    }

    public C2935o0o0OOoo(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
