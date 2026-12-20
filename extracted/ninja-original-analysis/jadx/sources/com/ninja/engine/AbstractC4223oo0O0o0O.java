package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0o0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@SuppressLint({"UnknownNullness"})
public abstract class AbstractC4223oo0O0o0O {

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0o0O$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ int OooOOoo;
        public final /* synthetic */ ArrayList OooOo0;
        public final /* synthetic */ ArrayList OooOo00;
        public final /* synthetic */ ArrayList OooOo0O;
        public final /* synthetic */ ArrayList OooOo0o;

        public OooO00o(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.OooOOoo = i;
            this.OooOo00 = arrayList;
            this.OooOo0 = arrayList2;
            this.OooOo0O = arrayList3;
            this.OooOo0o = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.OooOOoo; i++) {
                C1864jG.o00O00Oo((View) this.OooOo00.get(i), (String) this.OooOo0.get(i));
                C1864jG.o00O00Oo((View) this.OooOo0O.get(i), (String) this.OooOo0o.get(i));
            }
        }
    }

    public static boolean OooO(List list) {
        return list == null || list.isEmpty();
    }

    public static void OooO0Oo(List<View> list, View view) {
        int size = list.size();
        if (OooO0oO(list, view, size)) {
            return;
        }
        if (C1864jG.oo0o0Oo(view) != null) {
            list.add(view);
        }
        for (int i = size; i < list.size(); i++) {
            View view2 = list.get(i);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (!OooO0oO(list, childAt, size) && C1864jG.oo0o0Oo(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    public static boolean OooO0oO(List<View> list, View view, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2) == view) {
                return true;
            }
        }
        return false;
    }

    public abstract void OooO00o(Object obj, View view);

    public abstract void OooO0O0(Object obj, ArrayList<View> arrayList);

    public abstract void OooO0OO(ViewGroup viewGroup, Object obj);

    public abstract Object OooO0o(Object obj);

    public abstract boolean OooO0o0(Object obj);

    public void OooO0oo(View view, Rect rect) {
        if (C1864jG.o0000oo(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public abstract Object OooOO0(Object obj, Object obj2, Object obj3);

    public abstract Object OooOO0O(Object obj, Object obj2, Object obj3);

    public ArrayList<String> OooOO0o(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            View view = arrayList.get(i);
            arrayList2.add(C1864jG.oo0o0Oo(view));
            C1864jG.o00O00Oo(view, null);
        }
        return arrayList2;
    }

    public abstract void OooOOO(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract void OooOOO0(Object obj, View view);

    public abstract void OooOOOO(Object obj, View view, ArrayList<View> arrayList);

    public abstract void OooOOOo(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    public abstract void OooOOo(Object obj, View view);

    public abstract void OooOOo0(Object obj, Rect rect);

    public void OooOOoo(@InterfaceC1485da Fragment fragment, @InterfaceC1485da Object obj, @InterfaceC1485da C2905o0o00oo0 c2905o0o00oo0, @InterfaceC1485da Runnable runnable) {
        runnable.run();
    }

    public abstract void OooOo0(Object obj, View view, ArrayList<View> arrayList);

    public void OooOo00(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i = 0; i < size; i++) {
            View view2 = arrayList.get(i);
            String strOo0o0Oo = C1864jG.oo0o0Oo(view2);
            arrayList4.add(strOo0o0Oo);
            if (strOo0o0Oo != null) {
                C1864jG.o00O00Oo(view2, null);
                String str = map.get(strOo0o0Oo);
                for (int i2 = 0; i2 < size; i2++) {
                    if (str.equals(arrayList3.get(i2))) {
                        C1864jG.o00O00Oo(arrayList2.get(i2), strOo0o0Oo);
                        break;
                    }
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC1687gc.OooO00o(view, new OooO00o(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    public abstract void OooOo0O(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract Object OooOo0o(Object obj);
}
