package com.ninja.engine;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oo0OoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class C4295oo0OoooO extends FrameLayout {

    @InterfaceC1485da
    public ViewGroup OooOOoo;
    public boolean OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.oo0OoooO$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static float OooO00o(View view) {
            return view.getZ();
        }
    }

    public C4295oo0OoooO(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.OooOOoo = viewGroup;
        viewGroup.setTag(C0749Lj.OooO00o.OooO0O0, this);
        this.OooOOoo.getOverlay().add(this);
        this.OooOo00 = true;
    }

    public static C4295oo0OoooO OooO0O0(@InterfaceC1485da ViewGroup viewGroup) {
        return (C4295oo0OoooO) viewGroup.getTag(C0749Lj.OooO00o.OooO0O0);
    }

    public static void OooO0Oo(View view, ArrayList<View> arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            OooO0Oo((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    public static boolean OooO0o(ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        if (arrayList.isEmpty() || arrayList2.isEmpty() || arrayList.get(0) != arrayList2.get(0)) {
            return true;
        }
        int iMin = Math.min(arrayList.size(), arrayList2.size());
        for (int i = 1; i < iMin; i++) {
            View view = arrayList.get(i);
            View view2 = arrayList2.get(i);
            if (view != view2) {
                return OooO0o0(view, view2);
            }
        }
        return arrayList2.size() == iMin;
    }

    public static boolean OooO0o0(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childCount = viewGroup.getChildCount();
        if (OooO00o.OooO00o(view) != OooO00o.OooO00o(view2)) {
            return OooO00o.OooO00o(view) > OooO00o.OooO00o(view2);
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(C5276uG.OooO00o(viewGroup, i));
            if (childAt == view) {
                return false;
            }
            if (childAt == view2) {
                break;
            }
        }
        return true;
    }

    public void OooO00o(C4299oo0o000 c4299oo0o000) {
        ArrayList<View> arrayList = new ArrayList<>();
        OooO0Oo(c4299oo0o000.OooOo0, arrayList);
        int iOooO0OO = OooO0OO(arrayList);
        if (iOooO0OO < 0 || iOooO0OO >= getChildCount()) {
            addView(c4299oo0o000);
        } else {
            addView(c4299oo0o000, iOooO0OO);
        }
    }

    public final int OooO0OO(ArrayList<View> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount() - 1;
        int i = 0;
        while (i <= childCount) {
            int i2 = (i + childCount) / 2;
            OooO0Oo(((C4299oo0o000) getChildAt(i2)).OooOo0, arrayList2);
            if (OooO0o(arrayList, arrayList2)) {
                i = i2 + 1;
            } else {
                childCount = i2 - 1;
            }
            arrayList2.clear();
        }
        return i;
    }

    public void OooO0oO() {
        if (!this.OooOo00) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        this.OooOOoo.getOverlay().remove(this);
        this.OooOOoo.getOverlay().add(this);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (!this.OooOo00) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.OooOOoo.setTag(C0749Lj.OooO00o.OooO0O0, null);
            this.OooOOoo.getOverlay().remove(this);
            this.OooOo00 = false;
        }
    }
}
