package androidx.recyclerview.widget;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0305OooOoOO<T2> extends C0303OooOoO.OooO0O0<T2> {
    public final RecyclerView.AbstractC0314OooO0oo<?> OooO00o;

    public AbstractC0305OooOoOO(@SuppressLint({"UnknownNullness", "MissingNullability"}) RecyclerView.AbstractC0314OooO0oo<?> abstractC0314OooO0oo) {
        this.OooO00o = abstractC0314OooO0oo;
    }

    @Override // com.ninja.engine.O0OOO
    public void OooO00o(int i, int i2) {
        this.OooO00o.OooOOo0(i, i2);
    }

    @Override // com.ninja.engine.O0OOO
    public void OooO0O0(int i, int i2) {
        this.OooO00o.OooOo00(i, i2);
    }

    @Override // com.ninja.engine.O0OOO
    public void OooO0OO(int i, int i2) {
        this.OooO00o.OooOo0(i, i2);
    }

    @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0, com.ninja.engine.O0OOO
    @SuppressLint({"UnknownNullness"})
    public void OooO0Oo(int i, int i2, Object obj) {
        this.OooO00o.OooOOoo(i, i2, obj);
    }

    @Override // androidx.recyclerview.widget.C0303OooOoO.OooO0O0
    public void OooO0oo(int i, int i2) {
        this.OooO00o.OooOOo(i, i2);
    }
}
