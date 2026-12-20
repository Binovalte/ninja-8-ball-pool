package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: renamed from: com.ninja.engine.xG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,415:1\n37#1,2:416\n55#1:418\n327#1,4:422\n42#2,3:419\n*S KotlinDebug\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt\n*L\n70#1:416,2\n70#1:418\n311#1:422,4\n233#1:419,3\n*E\n"})
public final class C5460xG {

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO00o */
    @InterfaceC3445oO0oooO0(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", i = {0}, l = {410, 412}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
    public static final class OooO00o extends AbstractC1176Xm implements InterfaceC4244oo0OO0oo<AbstractC1505dq<? super View>, InterfaceC3787oOo00OOO<? super C1736hE>, Object> {
        public int OooOo0;
        public /* synthetic */ Object OooOo0O;
        public final /* synthetic */ View OooOo0o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(View view, InterfaceC3787oOo00OOO<? super OooO00o> interfaceC3787oOo00OOO) {
            super(2, interfaceC3787oOo00OOO);
            this.OooOo0o = view;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        public final InterfaceC3787oOo00OOO<C1736hE> OooOooo(Object obj, InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
            OooO00o oooO00o = new OooO00o(this.OooOo0o, interfaceC3787oOo00OOO);
            oooO00o.OooOo0O = obj;
            return oooO00o;
        }

        @Override // com.ninja.engine.AbstractC2685o0O0oooo
        public final Object Oooo00O(Object obj) {
            AbstractC1505dq abstractC1505dq;
            Object objOooOO0o = C4721oooO00O0.OooOO0o();
            int i = this.OooOo0;
            if (i != 0) {
                if (i == 1) {
                    abstractC1505dq = (AbstractC1505dq) this.OooOo0O;
                    C1301an.OooOOO(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C1301an.OooOOO(obj);
                }
                return C1736hE.OooO00o;
            }
            C1301an.OooOOO(obj);
            abstractC1505dq = (AbstractC1505dq) this.OooOo0O;
            View view = this.OooOo0o;
            this.OooOo0O = abstractC1505dq;
            this.OooOo0 = 1;
            if (abstractC1505dq.OooO00o(view, this) == objOooOO0o) {
                return objOooOO0o;
            }
            View view2 = this.OooOo0o;
            if (view2 instanceof ViewGroup) {
                InterfaceC1367bq<View> interfaceC1367bqOooO0o = C5011qG.OooO0o((ViewGroup) view2);
                this.OooOo0O = null;
                this.OooOo0 = 2;
                if (abstractC1505dq.OooO0O0(interfaceC1367bqOooO0o, this) == objOooOO0o) {
                    return objOooOO0o;
                }
            }
            return C1736hE.OooO00o;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        /* JADX INFO: renamed from: Oooo0oo, reason: merged with bridge method [inline-methods] */
        public final Object Ooooo00(AbstractC1505dq<? super View> abstractC1505dq, InterfaceC3787oOo00OOO<? super C1736hE> interfaceC3787oOo00OOO) {
            return ((OooO00o) OooOooo(abstractC1505dq, interfaceC3787oOo00OOO)).Oooo00O(C1736hE.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO0O0 */
    public /* synthetic */ class OooO0O0 extends C4260oo0OOooo implements InterfaceC4234oo0OO00<ViewParent, ViewParent> {
        public static final OooO0O0 OooOoo0 = new OooO0O0();

        public OooO0O0() {
            super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        /* JADX INFO: renamed from: o000OOo, reason: merged with bridge method [inline-methods] */
        public final ViewParent OooOoO(ViewParent viewParent) {
            return viewParent.getParent();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO0o */
    public static final class OooO0o implements View.OnLayoutChangeListener {
        public final /* synthetic */ InterfaceC4234oo0OO00<View, C1736hE> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0o(InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            this.OooO00o.OooOoO(view);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,52:1\n70#2:53\n*E\n"})
    public static final class ViewOnLayoutChangeListenerC5462OooO0o0 implements View.OnLayoutChangeListener {
        public final /* synthetic */ InterfaceC4234oo0OO00 OooO00o;

        public ViewOnLayoutChangeListenerC5462OooO0o0(InterfaceC4234oo0OO00 interfaceC4234oo0OO00) {
            this.OooO00o = interfaceC4234oo0OO00;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            this.OooO00o.OooOoO(view);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO0oO, reason: case insensitive filesystem */
    public static final class RunnableC5463OooO0oO implements Runnable {
        public final /* synthetic */ InterfaceC4234oo0OO00<View, C1736hE> OooOOoo;
        public final /* synthetic */ View OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public RunnableC5463OooO0oO(InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00, View view) {
            this.OooOOoo = interfaceC4234oo0OO00;
            this.OooOo00 = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.OooOoO(this.OooOo00);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO0oo, reason: case insensitive filesystem */
    public static final class RunnableC5464OooO0oo implements Runnable {
        public final /* synthetic */ InterfaceC4236oo0OO00o<C1736hE> OooOOoo;

        public RunnableC5464OooO0oo(InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
            this.OooOOoo = interfaceC4236oo0OO00o;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.OooOOoo.OooOO0O();
        }
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<View> OooO(@InterfaceC1993ka View view) {
        return C1639fq.OooO0O0(new OooO00o(view, null));
    }

    public static final void OooO0O0(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
        if (view.isAttachedToWindow()) {
            interfaceC4234oo0OO00.OooOoO(view);
        } else {
            view.addOnAttachStateChangeListener(new OooO0OO(view, interfaceC4234oo0OO00));
        }
    }

    public static final void OooO0OO(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
        if (view.isAttachedToWindow()) {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5461OooO0Oo(view, interfaceC4234oo0OO00));
        } else {
            interfaceC4234oo0OO00.OooOoO(view);
        }
    }

    public static final void OooO0Oo(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
        if (!view.isLaidOut() || view.isLayoutRequested()) {
            view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5462OooO0o0(interfaceC4234oo0OO00));
        } else {
            interfaceC4234oo0OO00.OooOoO(view);
        }
    }

    @InterfaceC1993ka
    public static final ViewTreeObserverOnPreDrawListenerC1687gc OooO0o(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
        return ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(view, new RunnableC5463OooO0oO(interfaceC4234oo0OO00, view));
    }

    public static final void OooO0o0(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
        view.addOnLayoutChangeListener(new OooO0o(interfaceC4234oo0OO00));
    }

    @InterfaceC1993ka
    public static final Bitmap OooO0oO(@InterfaceC1993ka View view, @InterfaceC1993ka Bitmap.Config config) {
        if (!view.isLaidOut()) {
            throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-view.getScrollX(), -view.getScrollY());
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap OooO0oo(View view, Bitmap.Config config, int i, Object obj) {
        if ((i & 1) != 0) {
            config = Bitmap.Config.ARGB_8888;
        }
        return OooO0oO(view, config);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<ViewParent> OooOO0(@InterfaceC1993ka View view) {
        return C1775hq.OooOOO(view.getParent(), OooO0O0.OooOoo0);
    }

    public static final int OooOO0O(@InterfaceC1993ka View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.bottomMargin;
        }
        return 0;
    }

    public static final int OooOO0o(@InterfaceC1993ka View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
        }
        return 0;
    }

    public static final int OooOOO(@InterfaceC1993ka View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.rightMargin;
        }
        return 0;
    }

    public static final int OooOOO0(@InterfaceC1993ka View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.leftMargin;
        }
        return 0;
    }

    public static final int OooOOOO(@InterfaceC1993ka View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
        }
        return 0;
    }

    public static final int OooOOOo(@InterfaceC1993ka View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public static final boolean OooOOo(@InterfaceC1993ka View view) {
        return view.getVisibility() == 4;
    }

    public static final boolean OooOOo0(@InterfaceC1993ka View view) {
        return view.getVisibility() == 8;
    }

    public static final boolean OooOOoo(@InterfaceC1993ka View view) {
        return view.getVisibility() == 0;
    }

    public static final void OooOo(@InterfaceC1993ka View view, boolean z) {
        view.setVisibility(z ? 4 : 0);
    }

    @InterfaceC1993ka
    public static final Runnable OooOo0(@InterfaceC1993ka View view, long j, @InterfaceC1993ka final InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        Runnable runnable = new Runnable() { // from class: com.ninja.engine.wG
            @Override // java.lang.Runnable
            public final void run() {
                C5460xG.OooOo0O(interfaceC4236oo0OO00o);
            }
        };
        view.postOnAnimationDelayed(runnable, j);
        return runnable;
    }

    @InterfaceC1993ka
    public static final Runnable OooOo00(@InterfaceC1993ka View view, long j, @InterfaceC1993ka InterfaceC4236oo0OO00o<C1736hE> interfaceC4236oo0OO00o) {
        RunnableC5464OooO0oo runnableC5464OooO0oo = new RunnableC5464OooO0oo(interfaceC4236oo0OO00o);
        view.postDelayed(runnableC5464OooO0oo, j);
        return runnableC5464OooO0oo;
    }

    public static final void OooOo0O(InterfaceC4236oo0OO00o interfaceC4236oo0OO00o) {
        interfaceC4236oo0OO00o.OooOO0O();
    }

    public static final void OooOo0o(@InterfaceC1993ka View view, boolean z) {
        view.setVisibility(z ? 8 : 0);
    }

    public static final void OooOoO(@InterfaceC1993ka View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }

    public static final void OooOoO0(@InterfaceC1993ka View view, @InterfaceC5553yi int i) {
        view.setPadding(i, i, i, i);
    }

    public static final void OooOoOO(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC4234oo0OO00<? super ViewGroup.LayoutParams, C1736hE> interfaceC4234oo0OO00) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        interfaceC4234oo0OO00.OooOoO(layoutParams);
        view.setLayoutParams(layoutParams);
    }

    public static final void OooOoo(@InterfaceC1993ka View view, @InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3, @InterfaceC5553yi int i4) {
        view.setPadding(i, i2, i3, i4);
    }

    @InterfaceC4821oooOooO0(name = "updateLayoutParamsTyped")
    public static final /* synthetic */ <T extends ViewGroup.LayoutParams> void OooOoo0(View view, InterfaceC4234oo0OO00<? super T, C1736hE> interfaceC4234oo0OO00) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C4897ooooo0.OooOoO0(1, C3854oOoOOo0o.o00o0ooo);
        interfaceC4234oo0OO00.OooOoO(layoutParams);
        view.setLayoutParams(layoutParams);
    }

    public static /* synthetic */ void OooOooO(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = view.getPaddingLeft();
        }
        if ((i5 & 2) != 0) {
            i2 = view.getPaddingTop();
        }
        if ((i5 & 4) != 0) {
            i3 = view.getPaddingRight();
        }
        if ((i5 & 8) != 0) {
            i4 = view.getPaddingBottom();
        }
        view.setPadding(i, i2, i3, i4);
    }

    public static final void OooOooo(@InterfaceC1993ka View view, @InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3, @InterfaceC5553yi int i4) {
        view.setPaddingRelative(i, i2, i3, i4);
    }

    public static /* synthetic */ void Oooo000(View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = view.getPaddingStart();
        }
        if ((i5 & 2) != 0) {
            i2 = view.getPaddingTop();
        }
        if ((i5 & 4) != 0) {
            i3 = view.getPaddingEnd();
        }
        if ((i5 & 8) != 0) {
            i4 = view.getPaddingBottom();
        }
        view.setPaddingRelative(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO0OO */
    public static final class OooO0OO implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View OooOOoo;
        public final /* synthetic */ InterfaceC4234oo0OO00<View, C1736hE> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(View view, InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
            this.OooOOoo = view;
            this.OooOo00 = interfaceC4234oo0OO00;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.OooOOoo.removeOnAttachStateChangeListener(this);
            this.OooOo00.OooOoO(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xG$OooO0Oo, reason: case insensitive filesystem */
    public static final class ViewOnAttachStateChangeListenerC5461OooO0Oo implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View OooOOoo;
        public final /* synthetic */ InterfaceC4234oo0OO00<View, C1736hE> OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public ViewOnAttachStateChangeListenerC5461OooO0Oo(View view, InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
            this.OooOOoo = view;
            this.OooOo00 = interfaceC4234oo0OO00;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.OooOOoo.removeOnAttachStateChangeListener(this);
            this.OooOo00.OooOoO(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
