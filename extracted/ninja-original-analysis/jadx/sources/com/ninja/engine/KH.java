package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class KH extends VA {
    public static final int o0OO00O = 2;
    public static final String o0OOO0o = "android:visibility:screenLocation";
    public static final int o0Oo0oo = 1;
    public static final String o0ooOOo = "android:visibility:visibility";
    public static final String o0ooOoO = "android:visibility:parent";
    public static final String[] oo0o0Oo = {o0ooOOo, o0ooOoO};
    public int o0ooOO0;

    public static class OooO00o extends AnimatorListenerAdapter implements VA.OooOO0 {
        public final View OooO00o;
        public final int OooO0O0;
        public final ViewGroup OooO0OO;
        public final boolean OooO0Oo;
        public boolean OooO0o = false;
        public boolean OooO0o0;

        public OooO00o(View view, int i, boolean z) {
            this.OooO00o = view;
            this.OooO0O0 = i;
            this.OooO0OO = (ViewGroup) view.getParent();
            this.OooO0Oo = z;
            OooO0o(true);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
            OooO0o(true);
            if (this.OooO0o) {
                return;
            }
            C5157sH.OooO0oO(this.OooO00o, 0);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        public final void OooO0Oo() {
            if (!this.OooO0o) {
                C5157sH.OooO0oO(this.OooO00o, this.OooO0O0);
                ViewGroup viewGroup = this.OooO0OO;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            OooO0o(false);
        }

        public final void OooO0o(boolean z) {
            ViewGroup viewGroup;
            if (!this.OooO0Oo || this.OooO0o0 == z || (viewGroup = this.OooO0OO) == null) {
                return;
            }
            this.OooO0o0 = z;
            C5276uG.OooO0OO(viewGroup, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
            OooO0o(false);
            if (this.OooO0o) {
                return;
            }
            C5157sH.OooO0oO(this.OooO00o, this.OooO0O0);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            va.oo0o0Oo(this);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.OooO0o = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO0Oo();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@InterfaceC1485da Animator animator, boolean z) {
            if (z) {
                return;
            }
            OooO0Oo();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@InterfaceC1485da Animator animator, boolean z) {
            if (z) {
                C5157sH.OooO0oO(this.OooO00o, 0);
                ViewGroup viewGroup = this.OooO0OO;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    public class OooO0OO extends AnimatorListenerAdapter implements VA.OooOO0 {
        public final ViewGroup OooO00o;
        public final View OooO0O0;
        public final View OooO0OO;
        public boolean OooO0Oo = true;

        public OooO0OO(ViewGroup viewGroup, View view, View view2) {
            this.OooO00o = viewGroup;
            this.OooO0O0 = view;
            this.OooO0OO = view2;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooO0O0(VA va, boolean z) {
            ZA.OooO0O0(this, va, z);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
            if (this.OooO0Oo) {
                OooO0Oo();
            }
        }

        public final void OooO0Oo() {
            this.OooO0OO.setTag(C0749Lj.OooO00o.OooO0o0, null);
            this.OooO00o.getOverlay().remove(this.OooO0O0);
            this.OooO0Oo = false;
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            va.oo0o0Oo(this);
        }

        @Override // com.ninja.engine.VA.OooOO0
        public /* synthetic */ void OooOo00(VA va, boolean z) {
            ZA.OooO00o(this, va, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO0Oo();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.OooO00o.getOverlay().remove(this.OooO0O0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.OooO0O0.getParent() == null) {
                this.OooO00o.getOverlay().add(this.OooO0O0);
            } else {
                KH.this.OooOOoo();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@InterfaceC1485da Animator animator, boolean z) {
            if (z) {
                this.OooO0OO.setTag(C0749Lj.OooO00o.OooO0o0, this.OooO0O0);
                this.OooO00o.getOverlay().add(this.OooO0O0);
                this.OooO0Oo = true;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@InterfaceC1485da Animator animator, boolean z) {
            if (z) {
                return;
            }
            OooO0Oo();
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO00o(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
        }

        @Override // com.ninja.engine.VA.OooOO0
        public void OooOOOO(@InterfaceC1485da VA va) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.KH$OooO0Oo, reason: case insensitive filesystem */
    public static class C0710OooO0Oo {
        public boolean OooO00o;
        public boolean OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public ViewGroup OooO0o;
        public ViewGroup OooO0o0;
    }

    public KH() {
        this.o0ooOO0 = 3;
    }

    private void o0000O0(DB db) {
        db.OooO00o.put(o0ooOOo, Integer.valueOf(db.OooO0O0.getVisibility()));
        db.OooO00o.put(o0ooOoO, db.OooO0O0.getParent());
        int[] iArr = new int[2];
        db.OooO0O0.getLocationOnScreen(iArr);
        db.OooO00o.put(o0OOO0o, iArr);
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        C0710OooO0Oo c0710OooO0OoO000OO = o000OO(db, db2);
        if (!c0710OooO0OoO000OO.OooO00o) {
            return null;
        }
        if (c0710OooO0OoO000OO.OooO0o0 == null && c0710OooO0OoO000OO.OooO0o == null) {
            return null;
        }
        return c0710OooO0OoO000OO.OooO0O0 ? o0000OO(viewGroup, db, c0710OooO0OoO000OO.OooO0OO, db2, c0710OooO0OoO000OO.OooO0Oo) : o0000OOo(viewGroup, db, c0710OooO0OoO000OO.OooO0OO, db2, c0710OooO0OoO000OO.OooO0Oo);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC0711Ka
    public String[] Oooooo() {
        return oo0o0Oo;
    }

    public boolean o0000O(@InterfaceC0711Ka DB db) {
        if (db == null) {
            return false;
        }
        return ((Integer) db.OooO00o.get(o0ooOOo)).intValue() == 0 && ((View) db.OooO00o.get(o0ooOoO)) != null;
    }

    public int o0000O0O() {
        return this.o0ooOO0;
    }

    @InterfaceC0711Ka
    public Animator o0000OO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, int i, @InterfaceC0711Ka DB db2, int i2) {
        if ((this.o0ooOO0 & 1) != 1 || db2 == null) {
            return null;
        }
        if (db == null) {
            View view = (View) db2.OooO0O0.getParent();
            if (o000OO(o000oOoO(view, false), OoooooO(view, false)).OooO00o) {
                return null;
            }
        }
        return o0000OO0(viewGroup, db2.OooO0O0, db, db2);
    }

    @InterfaceC0711Ka
    public Animator o0000OO0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        return null;
    }

    @InterfaceC0711Ka
    public Animator o0000OOO(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da View view, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    @InterfaceC0711Ka
    public Animator o0000OOo(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, int i, @InterfaceC0711Ka DB db2, int i2) {
        View view;
        boolean z;
        boolean z2;
        View view2;
        if ((this.o0ooOO0 & 2) != 2 || db == null) {
            return null;
        }
        View view3 = db.OooO0O0;
        View viewOooO00o = db2 != null ? db2.OooO0O0 : null;
        View view4 = (View) view3.getTag(C0749Lj.OooO00o.OooO0o0);
        if (view4 != null) {
            view2 = null;
            z2 = true;
        } else {
            if (viewOooO00o == null || viewOooO00o.getParent() == null) {
                if (viewOooO00o != null) {
                    view = null;
                    z = false;
                } else {
                    viewOooO00o = null;
                    view = null;
                    z = true;
                }
            } else if (i2 == 4 || view3 == viewOooO00o) {
                view = viewOooO00o;
                z = false;
                viewOooO00o = null;
            } else {
                viewOooO00o = null;
                view = null;
                z = true;
            }
            if (z) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (o000OO(OoooooO(view5, true), o000oOoO(view5, true)).OooO00o) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.Oooo0oo) {
                            }
                        } else {
                            viewOooO00o = CB.OooO00o(viewGroup, view3, view5);
                        }
                    }
                    z2 = false;
                    View view6 = view;
                    view4 = viewOooO00o;
                    view2 = view6;
                }
                view2 = view;
                z2 = false;
                view4 = view3;
            } else {
                z2 = false;
                View view7 = view;
                view4 = viewOooO00o;
                view2 = view7;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            C5157sH.OooO0oO(view2, 0);
            Animator animatorO0000OOO = o0000OOO(viewGroup, view2, db, db2);
            if (animatorO0000OOO != null) {
                OooO00o oooO00o = new OooO00o(view2, i2, true);
                animatorO0000OOO.addListener(oooO00o);
                OoooOoO().OooO0o0(oooO00o);
            } else {
                C5157sH.OooO0oO(view2, visibility);
            }
            return animatorO0000OOO;
        }
        if (!z2) {
            int[] iArr = (int[]) db.OooO00o.get(o0OOO0o);
            int i3 = iArr[0];
            int i4 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i3 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i4 - iArr2[1]) - view4.getTop());
            viewGroup.getOverlay().add(view4);
        }
        Animator animatorO0000OOO2 = o0000OOO(viewGroup, view4, db, db2);
        if (!z2) {
            if (animatorO0000OOO2 == null) {
                viewGroup.getOverlay().remove(view4);
            } else {
                view3.setTag(C0749Lj.OooO00o.OooO0o0, view4);
                OooO0OO oooO0OO = new OooO0OO(viewGroup, view4, view3);
                animatorO0000OOO2.addListener(oooO0OO);
                animatorO0000OOO2.addPauseListener(oooO0OO);
                OoooOoO().OooO0o0(oooO0OO);
            }
        }
        return animatorO0000OOO2;
    }

    public void o0000Oo0(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.o0ooOO0 = i;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        if (r9 == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        if (r0.OooO0o0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0092, code lost:
    
        if (r0.OooO0OO == 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0710OooO0Oo o000OO(DB db, DB db2) {
        C0710OooO0Oo c0710OooO0Oo = new C0710OooO0Oo();
        c0710OooO0Oo.OooO00o = false;
        c0710OooO0Oo.OooO0O0 = false;
        ViewGroup viewGroup = null;
        if (db == null || !db.OooO00o.containsKey(o0ooOOo)) {
            c0710OooO0Oo.OooO0OO = -1;
            c0710OooO0Oo.OooO0o0 = null;
        } else {
            c0710OooO0Oo.OooO0OO = ((Integer) db.OooO00o.get(o0ooOOo)).intValue();
            c0710OooO0Oo.OooO0o0 = (ViewGroup) db.OooO00o.get(o0ooOoO);
        }
        if (db2 == null || !db2.OooO00o.containsKey(o0ooOOo)) {
            c0710OooO0Oo.OooO0Oo = -1;
        } else {
            c0710OooO0Oo.OooO0Oo = ((Integer) db2.OooO00o.get(o0ooOOo)).intValue();
            viewGroup = (ViewGroup) db2.OooO00o.get(o0ooOoO);
        }
        c0710OooO0Oo.OooO0o = viewGroup;
        if (db != null && db2 != null) {
            int i = c0710OooO0Oo.OooO0OO;
            int i2 = c0710OooO0Oo.OooO0Oo;
            if (i == i2 && c0710OooO0Oo.OooO0o0 == c0710OooO0Oo.OooO0o) {
                return c0710OooO0Oo;
            }
            if (i != i2) {
                if (i == 0) {
                    c0710OooO0Oo.OooO0O0 = false;
                    c0710OooO0Oo.OooO00o = true;
                }
            } else if (c0710OooO0Oo.OooO0o == null) {
                c0710OooO0Oo.OooO0O0 = false;
                c0710OooO0Oo.OooO00o = true;
            }
        } else if (db == null && c0710OooO0Oo.OooO0Oo == 0) {
            c0710OooO0Oo.OooO0O0 = true;
            c0710OooO0Oo.OooO00o = true;
        } else if (db2 == null) {
        }
        return c0710OooO0Oo;
    }

    @Override // com.ninja.engine.VA
    public boolean ooOO(@InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db == null && db2 == null) {
            return false;
        }
        if (db != null && db2 != null && db2.OooO00o.containsKey(o0ooOOo) != db.OooO00o.containsKey(o0ooOOo)) {
            return false;
        }
        C0710OooO0Oo c0710OooO0OoO000OO = o000OO(db, db2);
        if (c0710OooO0OoO000OO.OooO00o) {
            return c0710OooO0OoO000OO.OooO0OO == 0 || c0710OooO0OoO000OO.OooO0Oo == 0;
        }
        return false;
    }

    public KH(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0ooOO0 = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooO0o0);
        int iOooOO0O = C1666gC.OooOO0O(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iOooOO0O != 0) {
            o0000Oo0(iOooOO0O);
        }
    }
}
