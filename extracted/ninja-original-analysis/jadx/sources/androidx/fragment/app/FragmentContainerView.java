package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2066lj;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2388o00O0o00;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4821oooOooO0;
import com.ninja.engine.InterfaceC4823oooOooOo;
import com.ninja.engine.KC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001CB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020 H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010'\u001a\u00020 H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010+\u001a\u00020$H\u0001¢\u0006\u0004\b,\u0010-J)\u00101\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 2\u0006\u0010.\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00102\u0006\u0010'\u001a\u00020 H\u0016¢\u0006\u0004\b5\u0010)J\u0017\u00106\u001a\u00020\u00102\u0006\u0010'\u001a\u00020 H\u0016¢\u0006\u0004\b6\u0010)J\u001f\u00109\u001a\u00020\u00102\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\bH\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00102\u0006\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010:J\u000f\u0010<\u001a\u00020\u0010H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00028\u0000\"\n\b\u0000\u0010?*\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00102\u0006\u0010B\u001a\u00020 H\u0002¢\u0006\u0004\bC\u0010)R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020 0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020 0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010L\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010+\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, d2 = {"Landroidx/fragment/app/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/fragment/app/FragmentManager;", "fm", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroidx/fragment/app/FragmentManager;)V", "Landroid/animation/LayoutTransition;", C2388o00O0o00.OoooO0, "Lcom/ninja/engine/hE;", "setLayoutTransition", "(Landroid/animation/LayoutTransition;)V", "Landroid/view/View$OnApplyWindowInsetsListener;", "listener", "setOnApplyWindowInsetsListener", "(Landroid/view/View$OnApplyWindowInsetsListener;)V", "Landroid/view/WindowInsets;", "insets", "onApplyWindowInsets", "(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;", "dispatchApplyWindowInsets", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/View;", "child", "", "drawingTime", "", "drawChild", "(Landroid/graphics/Canvas;Landroid/view/View;J)Z", "view", "startViewTransition", "(Landroid/view/View;)V", "endViewTransition", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "(Z)V", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "removeViewAt", "(I)V", "removeViewInLayout", "removeView", "start", "count", "removeViews", "(II)V", "removeViewsInLayout", "removeAllViewsInLayout", "()V", "Landroidx/fragment/app/Fragment;", "F", "getFragment", "()Landroidx/fragment/app/Fragment;", "v", "OooO00o", "", "OooOOoo", "Ljava/util/List;", "disappearingFragmentChildren", "OooOo00", "transitioningFragmentViews", "OooOo0", "Landroid/view/View$OnApplyWindowInsetsListener;", "applyWindowInsetsListener", "OooOo0O", "Z", "fragment_release"}, k = 1, mv = {1, 6, 0})
public final class FragmentContainerView extends FrameLayout {

    /* JADX INFO: renamed from: OooOOoo, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final List<View> disappearingFragmentChildren;

    /* JADX INFO: renamed from: OooOo0, reason: from kotlin metadata */
    @InterfaceC0687Ja
    public View.OnApplyWindowInsetsListener applyWindowInsetsListener;

    /* JADX INFO: renamed from: OooOo00, reason: from kotlin metadata */
    @InterfaceC1993ka
    public final List<View> transitioningFragmentViews;

    /* JADX INFO: renamed from: OooOo0O, reason: from kotlin metadata */
    public boolean drawDisappearingViewsFirst;

    @InterfaceC1300am(20)
    public static final class OooO00o {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o();

        @InterfaceC1993ka
        public final WindowInsets OooO00o(@InterfaceC1993ka View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, @InterfaceC1993ka View view, @InterfaceC1993ka WindowInsets windowInsets) {
            C4897ooooo0.OooOOOo(onApplyWindowInsetsListener, "onApplyWindowInsetsListener");
            C4897ooooo0.OooOOOo(view, "v");
            C4897ooooo0.OooOOOo(windowInsets, "insets");
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            C4897ooooo0.OooOOOO(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            return windowInsetsOnApplyWindowInsets;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(@InterfaceC1993ka Context context) {
        super(context);
        C4897ooooo0.OooOOOo(context, "context");
        this.disappearingFragmentChildren = new ArrayList();
        this.transitioningFragmentViews = new ArrayList();
        this.drawDisappearingViewsFirst = true;
    }

    public final void OooO00o(View v) {
        if (this.transitioningFragmentViews.contains(v)) {
            this.disappearingFragmentChildren.add(v);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(@InterfaceC1993ka View child, int index, @InterfaceC0687Ja ViewGroup.LayoutParams params) {
        C4897ooooo0.OooOOOo(child, "child");
        if (FragmentManager.o0000O00(child) != null) {
            super.addView(child, index, params);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    @InterfaceC1300am(20)
    @InterfaceC1993ka
    public WindowInsets dispatchApplyWindowInsets(@InterfaceC1993ka WindowInsets insets) {
        C2109mJ c2109mJO0000oOo;
        C4897ooooo0.OooOOOo(insets, "insets");
        C2109mJ c2109mJOooo0OO = C2109mJ.Oooo0OO(insets);
        C4897ooooo0.OooOOOO(c2109mJOooo0OO, "toWindowInsetsCompat(insets)");
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.applyWindowInsetsListener;
        if (onApplyWindowInsetsListener != null) {
            OooO00o oooO00o = OooO00o.OooO00o;
            C4897ooooo0.OooOOO0(onApplyWindowInsetsListener);
            c2109mJO0000oOo = C2109mJ.Oooo0OO(oooO00o.OooO00o(onApplyWindowInsetsListener, this, insets));
        } else {
            c2109mJO0000oOo = C1864jG.o0000oOo(this, c2109mJOooo0OO);
        }
        C4897ooooo0.OooOOOO(c2109mJO0000oOo, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!c2109mJO0000oOo.OooOoOO()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                C1864jG.OooOOOo(getChildAt(i), c2109mJO0000oOo);
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@InterfaceC1993ka Canvas canvas) {
        C4897ooooo0.OooOOOo(canvas, "canvas");
        if (this.drawDisappearingViewsFirst) {
            Iterator<T> it = this.disappearingFragmentChildren.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(@InterfaceC1993ka Canvas canvas, @InterfaceC1993ka View child, long drawingTime) {
        C4897ooooo0.OooOOOo(canvas, "canvas");
        C4897ooooo0.OooOOOo(child, "child");
        if (this.drawDisappearingViewsFirst && (!this.disappearingFragmentChildren.isEmpty()) && this.disappearingFragmentChildren.contains(child)) {
            return false;
        }
        return super.drawChild(canvas, child, drawingTime);
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "view");
        this.transitioningFragmentViews.remove(view);
        if (this.disappearingFragmentChildren.remove(view)) {
            this.drawDisappearingViewsFirst = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends Fragment> F getFragment() {
        return (F) FragmentManager.o0ooOO0(this).oo000o(getId());
    }

    @Override // android.view.View
    @InterfaceC1300am(20)
    @InterfaceC1993ka
    public WindowInsets onApplyWindowInsets(@InterfaceC1993ka WindowInsets insets) {
        C4897ooooo0.OooOOOo(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                C4897ooooo0.OooOOOO(childAt, "view");
                OooO00o(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "view");
        OooO00o(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
        View childAt = getChildAt(index);
        C4897ooooo0.OooOOOO(childAt, "view");
        OooO00o(childAt);
        super.removeViewAt(index);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "view");
        OooO00o(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
        int i = start + count;
        for (int i2 = start; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            C4897ooooo0.OooOOOO(childAt, "view");
            OooO00o(childAt);
        }
        super.removeViews(start, count);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
        int i = start + count;
        for (int i2 = start; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            C4897ooooo0.OooOOOO(childAt, "view");
            OooO00o(childAt);
        }
        super.removeViewsInLayout(start, count);
    }

    @InterfaceC4821oooOooO0(name = "setDrawDisappearingViewsLast")
    public final void setDrawDisappearingViewsLast(boolean drawDisappearingViewsFirst) {
        this.drawDisappearingViewsFirst = drawDisappearingViewsFirst;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(@InterfaceC0687Ja LayoutTransition transition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(@InterfaceC1993ka View.OnApplyWindowInsetsListener listener) {
        C4897ooooo0.OooOOOo(listener, "listener");
        this.applyWindowInsetsListener = listener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "view");
        if (view.getParent() == this) {
            this.transitioningFragmentViews.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC4823oooOooOo
    public FragmentContainerView(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4897ooooo0.OooOOOo(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @InterfaceC4823oooOooOo
    public FragmentContainerView(@InterfaceC1993ka Context context, @InterfaceC0687Ja AttributeSet attributeSet, int i) {
        String str;
        super(context, attributeSet, i);
        C4897ooooo0.OooOOOo(context, "context");
        this.disappearingFragmentChildren = new ArrayList();
        this.transitioningFragmentViews = new ArrayList();
        this.drawDisappearingViewsFirst = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            int[] iArr = C2066lj.C2067OooO0Oo.OooO0o0;
            C4897ooooo0.OooOOOO(iArr, "FragmentContainerView");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(C2066lj.C2067OooO0Oo.OooO0o);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + KC.OooO0O0);
        }
    }

    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(@InterfaceC1993ka Context context, @InterfaceC1993ka AttributeSet attributeSet, @InterfaceC1993ka FragmentManager fragmentManager) {
        String str;
        super(context, attributeSet);
        C4897ooooo0.OooOOOo(context, "context");
        C4897ooooo0.OooOOOo(attributeSet, "attrs");
        C4897ooooo0.OooOOOo(fragmentManager, "fm");
        this.disappearingFragmentChildren = new ArrayList();
        this.transitioningFragmentViews = new ArrayList();
        this.drawDisappearingViewsFirst = true;
        String classAttribute = attributeSet.getClassAttribute();
        int[] iArr = C2066lj.C2067OooO0Oo.OooO0o0;
        C4897ooooo0.OooOOOO(iArr, "FragmentContainerView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(C2066lj.C2067OooO0Oo.OooO0o) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(C2066lj.C2067OooO0Oo.OooO0oO);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        Fragment fragmentOo000o = fragmentManager.oo000o(id);
        if (classAttribute != null && fragmentOo000o == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag " + string;
                } else {
                    str = "";
                }
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + str);
            }
            Fragment fragmentOooO00o = fragmentManager.o00000().OooO00o(context.getClassLoader(), classAttribute);
            C4897ooooo0.OooOOOO(fragmentOooO00o, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            fragmentOooO00o.o0000O0(context, attributeSet, null);
            fragmentManager.OooOo0().OoooO00(true).OooOO0(this, fragmentOooO00o, string).OooOo00();
        }
        fragmentManager.o000O000(this);
    }
}
