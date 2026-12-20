package com.ninja.engine;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class K1 extends SharedElementCallback {

    @InterfaceC0711Ka
    public static WeakReference<View> OooO0o;

    @InterfaceC0711Ka
    public Rect OooO0Oo;
    public boolean OooO00o = true;
    public boolean OooO0O0 = true;
    public boolean OooO0OO = false;

    @InterfaceC0711Ka
    public InterfaceC0708OooO0Oo OooO0o0 = new C0709OooO0o0();

    public class OooO00o extends AbstractC4946pB {
        public final /* synthetic */ Window OooO00o;

        public OooO00o(Window window) {
            this.OooO00o = window;
        }

        @Override // com.ninja.engine.AbstractC4946pB, android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            K1.OooOO0(this.OooO00o);
        }

        @Override // com.ninja.engine.AbstractC4946pB, android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            K1.OooO(this.OooO00o);
        }
    }

    public class OooO0O0 extends AbstractC4946pB {
        public final /* synthetic */ Activity OooO00o;

        public OooO0O0(Activity activity) {
            this.OooO00o = activity;
        }

        @Override // com.ninja.engine.AbstractC4946pB, android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            View view;
            if (K1.OooO0o != null && (view = (View) K1.OooO0o.get()) != null) {
                view.setAlpha(1.0f);
                WeakReference unused = K1.OooO0o = null;
            }
            this.OooO00o.finish();
            this.OooO00o.overridePendingTransition(0, 0);
        }
    }

    public class OooO0OO extends AbstractC4946pB {
        public final /* synthetic */ Window OooO00o;

        public OooO0OO(Window window) {
            this.OooO00o = window;
        }

        @Override // com.ninja.engine.AbstractC4946pB, android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            K1.OooO(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.K1$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0708OooO0Oo {
        @InterfaceC0711Ka
        C0668Iq OooO00o(@InterfaceC1485da View view);
    }

    /* JADX INFO: renamed from: com.ninja.engine.K1$OooO0o0, reason: case insensitive filesystem */
    public static class C0709OooO0o0 implements InterfaceC0708OooO0Oo {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ninja.engine.K1.InterfaceC0708OooO0Oo
        @InterfaceC0711Ka
        public C0668Iq OooO00o(@InterfaceC1485da View view) {
            if (view instanceof InterfaceC1436cr) {
                return ((InterfaceC1436cr) view).getShapeAppearanceModel();
            }
            return null;
        }
    }

    public static void OooO(Window window) {
        Drawable drawableOooO0o = OooO0o(window);
        if (drawableOooO0o == null) {
            return;
        }
        drawableOooO0o.mutate().setColorFilter(C2765o0OOoOo0.OooO00o(0, EnumC2764o0OOoOo.CLEAR));
    }

    @InterfaceC0711Ka
    public static Drawable OooO0o(Window window) {
        return window.getDecorView().getBackground();
    }

    public static void OooOO0(Window window) {
        Drawable drawableOooO0o = OooO0o(window);
        if (drawableOooO0o == null) {
            return;
        }
        drawableOooO0o.mutate().clearColorFilter();
    }

    public static void OooOOOo(Window window, I1 i1) {
        if (i1.getDuration() >= 0) {
            window.setTransitionBackgroundFadeDuration(i1.getDuration());
        }
    }

    @InterfaceC0711Ka
    public InterfaceC0708OooO0Oo OooO0o0() {
        return this.OooO0o0;
    }

    public boolean OooO0oO() {
        return this.OooO0OO;
    }

    public boolean OooO0oo() {
        return this.OooO0O0;
    }

    public void OooOO0O(@InterfaceC0711Ka InterfaceC0708OooO0Oo interfaceC0708OooO0Oo) {
        this.OooO0o0 = interfaceC0708OooO0Oo;
    }

    public void OooOO0o(boolean z) {
        this.OooO0OO = z;
    }

    public final void OooOOO(Window window) {
        Transition sharedElementEnterTransition = window.getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof I1) {
            I1 i1 = (I1) sharedElementEnterTransition;
            if (!this.OooO0OO) {
                window.setSharedElementReenterTransition(null);
            }
            if (this.OooO0O0) {
                OooOOOo(window, i1);
                i1.addListener(new OooO00o(window));
            }
        }
    }

    public void OooOOO0(boolean z) {
        this.OooO0O0 = z;
    }

    public final void OooOOOO(Activity activity, Window window) {
        Transition sharedElementReturnTransition = window.getSharedElementReturnTransition();
        if (sharedElementReturnTransition instanceof I1) {
            I1 i1 = (I1) sharedElementReturnTransition;
            i1.OooooO0(true);
            i1.addListener(new OooO0O0(activity));
            if (this.OooO0O0) {
                OooOOOo(window, i1);
                i1.addListener(new OooO0OO(window));
            }
        }
    }

    @Override // android.app.SharedElementCallback
    @InterfaceC0711Ka
    public Parcelable onCaptureSharedElementSnapshot(@InterfaceC1485da View view, @InterfaceC1485da Matrix matrix, @InterfaceC1485da RectF rectF) {
        OooO0o = new WeakReference<>(view);
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Override // android.app.SharedElementCallback
    @InterfaceC0711Ka
    public View onCreateSnapshotView(@InterfaceC1485da Context context, @InterfaceC0711Ka Parcelable parcelable) {
        WeakReference<View> weakReference;
        View view;
        C0668Iq c0668IqOooO00o;
        View viewOnCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        if (viewOnCreateSnapshotView != null && (weakReference = OooO0o) != null && this.OooO0o0 != null && (view = weakReference.get()) != null && (c0668IqOooO00o = this.OooO0o0.OooO00o(view)) != null) {
            viewOnCreateSnapshotView.setTag(C1293ak.C1297OooO0oo.o00OO0o, c0668IqOooO00o);
        }
        return viewOnCreateSnapshotView;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(@InterfaceC1485da List<String> list, @InterfaceC1485da Map<String, View> map) {
        View view;
        Activity activityOooO00o;
        if (list.isEmpty() || map.isEmpty() || (view = map.get(list.get(0))) == null || (activityOooO00o = C3292oO0O0oo0.OooO00o(view.getContext())) == null) {
            return;
        }
        Window window = activityOooO00o.getWindow();
        if (this.OooO00o) {
            OooOOO(window);
        } else {
            OooOOOO(activityOooO00o, window);
        }
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(@InterfaceC1485da List<String> list, @InterfaceC1485da List<View> list2, @InterfaceC1485da List<View> list3) {
        if (!list2.isEmpty() && (list2.get(0).getTag(C1293ak.C1297OooO0oo.o00OO0o) instanceof View)) {
            list2.get(0).setTag(C1293ak.C1297OooO0oo.o00OO0o, null);
        }
        if (!this.OooO00o && !list2.isEmpty()) {
            this.OooO0Oo = AB.OooOO0(list2.get(0));
        }
        this.OooO00o = false;
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementStart(@InterfaceC1485da List<String> list, @InterfaceC1485da List<View> list2, @InterfaceC1485da List<View> list3) {
        if (!list2.isEmpty() && !list3.isEmpty()) {
            list2.get(0).setTag(C1293ak.C1297OooO0oo.o00OO0o, list3.get(0));
        }
        if (this.OooO00o || list2.isEmpty() || this.OooO0Oo == null) {
            return;
        }
        View view = list2.get(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(this.OooO0Oo.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.OooO0Oo.height(), 1073741824));
        Rect rect = this.OooO0Oo;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
    }
}
