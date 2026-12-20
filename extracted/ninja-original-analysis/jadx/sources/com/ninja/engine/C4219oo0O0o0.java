package com.ninja.engine;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(21)
public class C4219oo0O0o0 extends AbstractC4223oo0O0o0O {

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o0$OooO00o */
    public class OooO00o extends Transition.EpicenterCallback {
        public final /* synthetic */ Rect OooO00o;

        public OooO00o(Rect rect) {
            this.OooO00o = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o0$OooO0o */
    @InterfaceC1300am(19)
    public static class OooO0o {
        public static void OooO00o(@InterfaceC1485da Transition transition, @InterfaceC1485da Transition.TransitionListener transitionListener) {
            transition.addListener(transitionListener);
        }

        public static void OooO0O0(@InterfaceC1485da Transition transition, @InterfaceC1485da Transition.TransitionListener transitionListener) {
            transition.removeListener(transitionListener);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o0$OooO0o0, reason: case insensitive filesystem */
    public class C4221OooO0o0 extends Transition.EpicenterCallback {
        public final /* synthetic */ Rect OooO00o;

        public C4221OooO0o0(Rect rect) {
            this.OooO00o = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.OooO00o;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.OooO00o;
        }
    }

    public static boolean OooOo(Transition transition) {
        return (AbstractC4223oo0O0o0O.OooO(transition.getTargetIds()) && AbstractC4223oo0O0o0O.OooO(transition.getTargetNames()) && AbstractC4223oo0O0o0O.OooO(transition.getTargetTypes())) ? false : true;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooO00o(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooO0O0(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                OooO0O0(transitionSet.getTransitionAt(i), arrayList);
                i++;
            }
            return;
        }
        if (OooOo(transition) || !AbstractC4223oo0O0o0O.OooO(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            transition.addTarget(arrayList.get(i));
            i++;
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooO0OO(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public Object OooO0o(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public boolean OooO0o0(Object obj) {
        return obj instanceof Transition;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public Object OooOO0(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public Object OooOO0O(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOO(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                OooOOO(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (OooOo(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i < size) {
            transition.addTarget(arrayList2.get(i));
            i++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget(arrayList.get(size2));
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOO0(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).removeTarget(view);
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOOO(Object obj, View view, ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new OooO0O0(view, arrayList));
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOOo(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new OooO0OO(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOo(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            OooO0oo(view, rect);
            ((Transition) obj).setEpicenterCallback(new OooO00o(rect));
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOo0(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new C4221OooO0o0(rect));
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOOoo(@InterfaceC1485da Fragment fragment, @InterfaceC1485da Object obj, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0, @InterfaceC1485da Runnable runnable) {
        ((Transition) obj).addListener(new C4220OooO0Oo(runnable));
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOo0(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC4223oo0O0o0O.OooO0Oo(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        OooO0O0(transitionSet, arrayList);
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public void OooOo0O(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            OooOOO(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // com.ninja.engine.AbstractC4223oo0O0o0O
    public Object OooOo0o(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o0$OooO0O0 */
    public class OooO0O0 implements Transition.TransitionListener {
        public final /* synthetic */ View OooO00o;
        public final /* synthetic */ ArrayList OooO0O0;

        public OooO0O0(View view, ArrayList arrayList) {
            this.OooO00o = view;
            this.OooO0O0 = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            OooO0o.OooO0O0(transition, this);
            this.OooO00o.setVisibility(8);
            int size = this.OooO0O0.size();
            for (int i = 0; i < size; i++) {
                ((View) this.OooO0O0.get(i)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            OooO0o.OooO0O0(transition, this);
            OooO0o.OooO00o(transition, this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o0$OooO0OO */
    public class OooO0OO implements Transition.TransitionListener {
        public final /* synthetic */ Object OooO00o;
        public final /* synthetic */ ArrayList OooO0O0;
        public final /* synthetic */ Object OooO0OO;
        public final /* synthetic */ ArrayList OooO0Oo;
        public final /* synthetic */ ArrayList OooO0o;
        public final /* synthetic */ Object OooO0o0;

        public OooO0OO(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.OooO00o = obj;
            this.OooO0O0 = arrayList;
            this.OooO0OO = obj2;
            this.OooO0Oo = arrayList2;
            this.OooO0o0 = obj3;
            this.OooO0o = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            OooO0o.OooO0O0(transition, this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.OooO00o;
            if (obj != null) {
                C4219oo0O0o0.this.OooOOO(obj, this.OooO0O0, null);
            }
            Object obj2 = this.OooO0OO;
            if (obj2 != null) {
                C4219oo0O0o0.this.OooOOO(obj2, this.OooO0Oo, null);
            }
            Object obj3 = this.OooO0o0;
            if (obj3 != null) {
                C4219oo0O0o0.this.OooOOO(obj3, this.OooO0o, null);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o0$OooO0Oo, reason: case insensitive filesystem */
    public class C4220OooO0Oo implements Transition.TransitionListener {
        public final /* synthetic */ Runnable OooO00o;

        public C4220OooO0Oo(Runnable runnable) {
            this.OooO00o = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.OooO00o.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }
}
