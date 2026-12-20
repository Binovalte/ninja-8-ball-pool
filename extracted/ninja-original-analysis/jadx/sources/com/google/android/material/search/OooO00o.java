package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import com.ninja.engine.C1851j5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C3139oA;
import com.ninja.engine.C3864oOoOOoo0;
import com.ninja.engine.C5013qH;
import com.ninja.engine.H7;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC4312oo0o0O0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o {
    public static final long OooOO0 = 250;
    public static final long OooOO0O = 500;
    public static final long OooOO0o = 750;
    public static final long OooOOO = 250;
    public static final long OooOOO0 = 250;
    public static final long OooOOOO = 300;
    public static final long OooOOOo = 75;
    public static final long OooOOo = 100;
    public static final long OooOOo0 = 250;

    @InterfaceC0711Ka
    public Animator OooO0Oo;
    public boolean OooO0o;

    @InterfaceC0711Ka
    public Animator OooO0o0;
    public boolean OooO0oO;
    public final Set<SearchBar.OooO0O0> OooO00o = new LinkedHashSet();
    public final Set<AnimatorListenerAdapter> OooO0O0 = new LinkedHashSet();
    public final Set<AnimatorListenerAdapter> OooO0OO = new LinkedHashSet();
    public boolean OooO0oo = true;
    public Animator OooO = null;

    /* JADX INFO: renamed from: com.google.android.material.search.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0056OooO00o extends AnimatorListenerAdapter {
        public C0056OooO00o() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO00o.this.OooOO0O(new InterfaceC0410OooO0oO() { // from class: com.ninja.engine.ep
                @Override // com.google.android.material.search.OooO00o.InterfaceC0410OooO0oO
                public final void OooO00o(SearchBar.OooO0O0 oooO0O0) {
                    oooO0O0.OooO00o();
                }
            });
        }
    }

    public class OooO0O0 extends AnimatorListenerAdapter {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ Animator OooO0O0;

        public OooO0O0(View view, Animator animator) {
            this.OooO00o = view;
            this.OooO0O0 = animator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.setVisibility(8);
            this.OooO0O0.start();
        }
    }

    public class OooO0OO extends AnimatorListenerAdapter {
        public OooO0OO() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO00o.this.OooO = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public class C0408OooO0Oo extends AnimatorListenerAdapter {
        public final /* synthetic */ SearchBar OooO00o;

        public C0408OooO0Oo(SearchBar searchBar) {
            this.OooO00o = searchBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO00o.this.OooO0o = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO00o.setVisibility(4);
        }
    }

    public class OooO0o extends AnimatorListenerAdapter {
        public final /* synthetic */ SearchBar OooO00o;

        public OooO0o(SearchBar searchBar) {
            this.OooO00o = searchBar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.OooO00o.setVisibility(0);
            OooO00o.this.OooO0oO = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.OooO00o.o00000o0();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.OooO00o$OooO0o0, reason: case insensitive filesystem */
    public class C0409OooO0o0 extends AnimatorListenerAdapter {
        public C0409OooO0o0() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            OooO00o.this.OooO = null;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.search.OooO00o$OooO0oO, reason: case insensitive filesystem */
    public interface InterfaceC0410OooO0oO {
        void OooO00o(SearchBar.OooO0O0 oooO0O0);
    }

    public static /* synthetic */ void OooOoOO(C1851j5 c1851j5, View view, ValueAnimator valueAnimator) {
        c1851j5.o00ooo(1.0f - valueAnimator.getAnimatedFraction());
        C1864jG.o000OoOo(view, c1851j5);
        view.setAlpha(1.0f);
    }

    public void OooO(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        this.OooO0O0.add(animatorListenerAdapter);
    }

    public void OooO0oo(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        this.OooO0OO.add(animatorListenerAdapter);
    }

    public void OooOO0(SearchBar.OooO0O0 oooO0O0) {
        this.OooO00o.add(oooO0O0);
    }

    public final void OooOO0O(InterfaceC0410OooO0oO interfaceC0410OooO0oO) {
        Iterator<SearchBar.OooO0O0> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            interfaceC0410OooO0oO.OooO00o(it.next());
        }
    }

    public final Animator OooOO0o(SearchBar searchBar, View view, AppBarLayout appBarLayout) {
        return OooOOOo(searchBar, view, appBarLayout).OooOOOo(250L).OooO0o0(new OooO0o(searchBar)).OooO0oo();
    }

    public final List<View> OooOOO(View view) {
        boolean zOooOOoo = C5013qH.OooOOoo(view);
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((!zOooOOoo && (childAt instanceof ActionMenuView)) || (zOooOOoo && !(childAt instanceof ActionMenuView))) {
                    arrayList.add(childAt);
                }
            }
        }
        return arrayList;
    }

    public final Animator OooOOO0(@InterfaceC0711Ka View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o(view));
        TimeInterpolator timeInterpolator = C2399o00O0oOo.OooO00o;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.OooO0oo ? 250L : 0L);
        valueAnimatorOfFloat.setStartDelay(this.OooO0oo ? 500L : 0L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(H7.OooO0o(view));
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(250L);
        valueAnimatorOfFloat2.setStartDelay(750L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        return animatorSet;
    }

    public final Animator OooOOOO(SearchBar searchBar, View view, @InterfaceC0711Ka AppBarLayout appBarLayout) {
        return OooOOOo(searchBar, view, appBarLayout).OooOOOo(300L).OooO0o0(new C0408OooO0Oo(searchBar)).OooOO0();
    }

    public final C3864oOoOOoo0 OooOOOo(SearchBar searchBar, View view, @InterfaceC0711Ka AppBarLayout appBarLayout) {
        return new C3864oOoOOoo0(searchBar, view).OooOOO(OooOOo0(searchBar, view)).OooOOOO(appBarLayout != null ? appBarLayout.getTop() : 0).OooO0OO(OooOOO(view));
    }

    public final List<View> OooOOo(SearchBar searchBar) {
        List<View> listOooOO0O = C5013qH.OooOO0O(searchBar);
        if (searchBar.getCenterView() != null) {
            listOooOO0O.remove(searchBar.getCenterView());
        }
        return listOooOO0O;
    }

    public final ValueAnimator.AnimatorUpdateListener OooOOo0(SearchBar searchBar, final View view) {
        final C1851j5 c1851j5OooOOO0 = C1851j5.OooOOO0(view.getContext());
        c1851j5OooOOO0.ooOO(searchBar.getCornerSize());
        c1851j5OooOOO0.o00Ooo(C1864jG.OoooO(searchBar));
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.dp
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.google.android.material.search.OooO00o.OooOoOO(c1851j5OooOOO0, view, valueAnimator);
            }
        };
    }

    public final Animator OooOOoo(SearchBar searchBar) {
        List<View> listOooOOo = OooOOo(searchBar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o0(listOooOOo));
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(C2399o00O0oOo.OooO00o);
        return valueAnimatorOfFloat;
    }

    public boolean OooOo() {
        return this.OooO0oO;
    }

    public final Animator OooOo0(@InterfaceC0711Ka View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o(view));
        valueAnimatorOfFloat.setInterpolator(C2399o00O0oOo.OooO00o);
        valueAnimatorOfFloat.setDuration(250L);
        return valueAnimatorOfFloat;
    }

    public final Animator OooOo00(SearchBar searchBar, final View view) {
        List<View> listOooOOo = OooOOo(searchBar);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o0(listOooOOo));
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ninja.engine.Zo
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setAlpha(0.0f);
            }
        });
        valueAnimatorOfFloat.setDuration(75L);
        valueAnimatorOfFloat.setInterpolator(C2399o00O0oOo.OooO00o);
        return valueAnimatorOfFloat;
    }

    public final Animator OooOo0O(TextView textView, @InterfaceC0711Ka View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(250L);
        animatorSet.play(OooOo0o(textView));
        if (view != null) {
            animatorSet.play(OooOo0(view));
        }
        return animatorSet;
    }

    public final Animator OooOo0o(TextView textView) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(H7.OooO0o(textView));
        valueAnimatorOfFloat.setInterpolator(C2399o00O0oOo.OooO00o);
        valueAnimatorOfFloat.setDuration(250L);
        return valueAnimatorOfFloat;
    }

    public boolean OooOoO() {
        return this.OooO0oo;
    }

    public boolean OooOoO0() {
        return this.OooO0o;
    }

    public final /* synthetic */ void OooOoo(SearchBar searchBar, View view, AppBarLayout appBarLayout, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(OooOo00(searchBar, view), OooOOOO(searchBar, view, appBarLayout));
        animatorSet.addListener(new OooO0OO());
        Iterator<AnimatorListenerAdapter> it = this.OooO0O0.iterator();
        while (it.hasNext()) {
            animatorSet.addListener(it.next());
        }
        if (z) {
            animatorSet.setDuration(0L);
        }
        animatorSet.start();
        this.OooO = animatorSet;
    }

    public boolean OooOooO(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        return this.OooO0OO.remove(animatorListenerAdapter);
    }

    public boolean OooOooo(@InterfaceC1485da AnimatorListenerAdapter animatorListenerAdapter) {
        return this.OooO0O0.remove(animatorListenerAdapter);
    }

    public void Oooo0(final SearchBar searchBar, final View view, @InterfaceC0711Ka final AppBarLayout appBarLayout, final boolean z) {
        Animator animator;
        if (OooOo() && (animator = this.OooO) != null) {
            animator.cancel();
        }
        this.OooO0o = true;
        view.setVisibility(4);
        view.post(new Runnable() { // from class: com.ninja.engine.cp
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooOoo(searchBar, view, appBarLayout, z);
            }
        });
    }

    public boolean Oooo000(SearchBar.OooO0O0 oooO0O0) {
        return this.OooO00o.remove(oooO0O0);
    }

    public void Oooo00O(boolean z) {
        this.OooO0oo = z;
    }

    public void Oooo00o(SearchBar searchBar, View view, @InterfaceC0711Ka AppBarLayout appBarLayout, boolean z) {
        Animator animator;
        if (OooOoO0() && (animator = this.OooO) != null) {
            animator.cancel();
        }
        this.OooO0oO = true;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(OooOO0o(searchBar, view, appBarLayout), OooOOoo(searchBar));
        animatorSet.addListener(new C0409OooO0o0());
        Iterator<AnimatorListenerAdapter> it = this.OooO0OO.iterator();
        while (it.hasNext()) {
            animatorSet.addListener(it.next());
        }
        if (z) {
            animatorSet.setDuration(0L);
        }
        animatorSet.start();
        this.OooO = animatorSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Oooo0O0(SearchBar searchBar) {
        OooOO0O(new InterfaceC0410OooO0oO() { // from class: com.ninja.engine.ap
            @Override // com.google.android.material.search.OooO00o.InterfaceC0410OooO0oO
            public final void OooO00o(SearchBar.OooO0O0 oooO0O0) {
                oooO0O0.OooO0O0();
            }
        });
        TextView textView = searchBar.getTextView();
        View centerView = searchBar.getCenterView();
        View viewOooO0o = C3139oA.OooO0o(searchBar);
        final Animator animatorOooOo0O = OooOo0O(textView, viewOooO0o);
        animatorOooOo0O.addListener(new C0056OooO00o());
        this.OooO0Oo = animatorOooOo0O;
        textView.setAlpha(0.0f);
        if (viewOooO0o != null) {
            viewOooO0o.setAlpha(0.0f);
        }
        if (centerView instanceof InterfaceC4312oo0o0O0) {
            ((InterfaceC4312oo0o0O0) centerView).OooO00o(new InterfaceC4312oo0o0O0.OooO00o() { // from class: com.ninja.engine.bp
                @Override // com.ninja.engine.InterfaceC4312oo0o0O0.OooO00o
                public final void OooO00o() {
                    animatorOooOo0O.start();
                }
            });
            return;
        }
        if (centerView == 0) {
            animatorOooOo0O.start();
            return;
        }
        centerView.setAlpha(0.0f);
        centerView.setVisibility(0);
        Animator animatorOooOOO0 = OooOOO0(centerView);
        this.OooO0o0 = animatorOooOOO0;
        animatorOooOOO0.addListener(new OooO0O0(centerView, animatorOooOo0O));
        animatorOooOOO0.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Oooo0OO(SearchBar searchBar) {
        Animator animator = this.OooO0Oo;
        if (animator != null) {
            animator.end();
        }
        Animator animator2 = this.OooO0o0;
        if (animator2 != null) {
            animator2.end();
        }
        View centerView = searchBar.getCenterView();
        if (centerView instanceof InterfaceC4312oo0o0O0) {
            ((InterfaceC4312oo0o0O0) centerView).OooO0O0();
        }
        if (centerView != 0) {
            centerView.setAlpha(0.0f);
        }
    }
}
