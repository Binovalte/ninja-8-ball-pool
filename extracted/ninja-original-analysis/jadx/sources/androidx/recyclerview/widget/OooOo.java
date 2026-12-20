package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooOo extends RecyclerView.OooOOO0 {
    public static final String OooOOO = "SimpleItemAnimator";
    public static final boolean OooOOO0 = false;
    public boolean OooOO0o = true;

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public boolean OooO00o(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC0711Ka RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
        int i;
        int i2;
        return (c0316OooO0Oo == null || ((i = c0316OooO0Oo.OooO00o) == (i2 = c0316OooO0Oo2.OooO00o) && c0316OooO0Oo.OooO0O0 == c0316OooO0Oo2.OooO0O0)) ? OooOooO(abstractC0333Oooo00o) : Oooo000(abstractC0333Oooo00o, i, c0316OooO0Oo.OooO0O0, i2, c0316OooO0Oo2.OooO0O0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public boolean OooO0O0(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
        int i;
        int i2;
        int i3 = c0316OooO0Oo.OooO00o;
        int i4 = c0316OooO0Oo.OooO0O0;
        if (abstractC0333Oooo00o2.Oooo0oO()) {
            int i5 = c0316OooO0Oo.OooO00o;
            i2 = c0316OooO0Oo.OooO0O0;
            i = i5;
        } else {
            i = c0316OooO0Oo2.OooO00o;
            i2 = c0316OooO0Oo2.OooO0O0;
        }
        return OooOooo(abstractC0333Oooo00o, abstractC0333Oooo00o2, i3, i4, i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public boolean OooO0OO(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC0711Ka RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
        int i = c0316OooO0Oo.OooO00o;
        int i2 = c0316OooO0Oo.OooO0O0;
        View view = abstractC0333Oooo00o.OooO00o;
        int left = c0316OooO0Oo2 == null ? view.getLeft() : c0316OooO0Oo2.OooO00o;
        int top = c0316OooO0Oo2 == null ? view.getTop() : c0316OooO0Oo2.OooO0O0;
        if (abstractC0333Oooo00o.OooOoO() || (i == left && i2 == top)) {
            return Oooo00O(abstractC0333Oooo00o);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return Oooo000(abstractC0333Oooo00o, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public boolean OooO0Oo(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo, @InterfaceC1485da RecyclerView.OooOOO0.C0316OooO0Oo c0316OooO0Oo2) {
        int i = c0316OooO0Oo.OooO00o;
        int i2 = c0316OooO0Oo2.OooO00o;
        if (i != i2 || c0316OooO0Oo.OooO0O0 != c0316OooO0Oo2.OooO0O0) {
            return Oooo000(abstractC0333Oooo00o, i, c0316OooO0Oo.OooO0O0, i2, c0316OooO0Oo2.OooO0O0);
        }
        Oooo0o0(abstractC0333Oooo00o);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OooOOO0
    public boolean OooO0o(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        return !this.OooOO0o || abstractC0333Oooo00o.OooOo();
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean OooOooO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean OooOooo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o2, int i, int i2, int i3, int i4);

    public boolean Oooo() {
        return this.OooOO0o;
    }

    @SuppressLint({"UnknownNullness"})
    public final void Oooo0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OoooO0(abstractC0333Oooo00o);
    }

    @SuppressLint({"UnknownNullness"})
    public abstract boolean Oooo000(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i, int i2, int i3, int i4);

    @SuppressLint({"UnknownNullness"})
    public abstract boolean Oooo00O(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o);

    @SuppressLint({"UnknownNullness"})
    public final void Oooo00o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OoooO00(abstractC0333Oooo00o);
        OooO0oo(abstractC0333Oooo00o);
    }

    @SuppressLint({"UnknownNullness"})
    public final void Oooo0O0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, boolean z) {
        OoooO0O(abstractC0333Oooo00o, z);
        OooO0oo(abstractC0333Oooo00o);
    }

    @SuppressLint({"UnknownNullness"})
    public final void Oooo0OO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, boolean z) {
        OoooO(abstractC0333Oooo00o, z);
    }

    @SuppressLint({"UnknownNullness"})
    public final void Oooo0o(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        o000oOoO(abstractC0333Oooo00o);
    }

    @SuppressLint({"UnknownNullness"})
    public final void Oooo0o0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OoooOO0(abstractC0333Oooo00o);
        OooO0oo(abstractC0333Oooo00o);
    }

    @SuppressLint({"UnknownNullness"})
    public final void Oooo0oO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OoooOOO(abstractC0333Oooo00o);
        OooO0oo(abstractC0333Oooo00o);
    }

    @SuppressLint({"UnknownNullness"})
    public final void Oooo0oo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
        OoooOOo(abstractC0333Oooo00o);
    }

    @SuppressLint({"UnknownNullness"})
    public void OoooO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, boolean z) {
    }

    @SuppressLint({"UnknownNullness"})
    public void OoooO0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
    }

    @SuppressLint({"UnknownNullness"})
    public void OoooO00(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
    }

    @SuppressLint({"UnknownNullness"})
    public void OoooO0O(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, boolean z) {
    }

    @SuppressLint({"UnknownNullness"})
    public void OoooOO0(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
    }

    @SuppressLint({"UnknownNullness"})
    public void OoooOOO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
    }

    @SuppressLint({"UnknownNullness"})
    public void OoooOOo(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
    }

    public void OoooOo0(boolean z) {
        this.OooOO0o = z;
    }

    @SuppressLint({"UnknownNullness"})
    public void o000oOoO(RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o) {
    }
}
