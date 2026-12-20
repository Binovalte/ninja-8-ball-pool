package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC0317OooOOOo implements OooOOO0.OooOO0, RecyclerView.AbstractC0328OooOoo.OooO0O0 {
    public static final String Oooo0 = "LinearLayoutManager";
    public static final boolean Oooo0O0 = false;
    public static final int Oooo0OO = 0;
    public static final int Oooo0o = Integer.MIN_VALUE;
    public static final int Oooo0o0 = 1;
    public static final float Oooo0oO = 0.33333334f;
    public int OooOOoo;
    public boolean OooOo;
    public OooOo00 OooOo0;
    public OooO0OO OooOo00;
    public boolean OooOo0O;
    public boolean OooOo0o;
    public boolean OooOoO;
    public boolean OooOoO0;
    public int OooOoOO;
    public boolean OooOoo;
    public int OooOoo0;
    public C0278OooO0Oo OooOooO;
    public final OooO00o OooOooo;
    public final OooO0O0 Oooo000;
    public int Oooo00O;
    public int[] Oooo00o;

    public static class OooO00o {
        public OooOo00 OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public boolean OooO0Oo;
        public boolean OooO0o0;

        public OooO00o() {
            OooO0o0();
        }

        public void OooO00o() {
            this.OooO0OO = this.OooO0Oo ? this.OooO00o.OooO() : this.OooO00o.OooOOO();
        }

        public void OooO0O0(View view, int i) {
            this.OooO0OO = this.OooO0Oo ? this.OooO00o.OooO0Oo(view) + this.OooO00o.OooOOOo() : this.OooO00o.OooO0oO(view);
            this.OooO0O0 = i;
        }

        public void OooO0OO(View view, int i) {
            int iOooOOOo = this.OooO00o.OooOOOo();
            if (iOooOOOo >= 0) {
                OooO0O0(view, i);
                return;
            }
            this.OooO0O0 = i;
            if (this.OooO0Oo) {
                int iOooO = (this.OooO00o.OooO() - iOooOOOo) - this.OooO00o.OooO0Oo(view);
                this.OooO0OO = this.OooO00o.OooO() - iOooO;
                if (iOooO > 0) {
                    int iOooO0o0 = this.OooO0OO - this.OooO00o.OooO0o0(view);
                    int iOooOOO = this.OooO00o.OooOOO();
                    int iMin = iOooO0o0 - (iOooOOO + Math.min(this.OooO00o.OooO0oO(view) - iOooOOO, 0));
                    if (iMin < 0) {
                        this.OooO0OO += Math.min(iOooO, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iOooO0oO = this.OooO00o.OooO0oO(view);
            int iOooOOO2 = iOooO0oO - this.OooO00o.OooOOO();
            this.OooO0OO = iOooO0oO;
            if (iOooOOO2 > 0) {
                int iOooO2 = (this.OooO00o.OooO() - Math.min(0, (this.OooO00o.OooO() - iOooOOOo) - this.OooO00o.OooO0Oo(view))) - (iOooO0oO + this.OooO00o.OooO0o0(view));
                if (iOooO2 < 0) {
                    this.OooO0OO -= Math.min(iOooOOO2, -iOooO2);
                }
            }
        }

        public boolean OooO0Oo(View view, RecyclerView.C0330OooOooO c0330OooOooO) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            return !c0320OooOOo0.OooO0oO() && c0320OooOOo0.OooO0Oo() >= 0 && c0320OooOOo0.OooO0Oo() < c0330OooOooO.OooO0Oo();
        }

        public void OooO0o0() {
            this.OooO0O0 = -1;
            this.OooO0OO = Integer.MIN_VALUE;
            this.OooO0Oo = false;
            this.OooO0o0 = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.OooO0O0 + ", mCoordinate=" + this.OooO0OO + ", mLayoutFromEnd=" + this.OooO0Oo + ", mValid=" + this.OooO0o0 + '}';
        }
    }

    public static class OooO0O0 {
        public int OooO00o;
        public boolean OooO0O0;
        public boolean OooO0OO;
        public boolean OooO0Oo;

        public void OooO00o() {
            this.OooO00o = 0;
            this.OooO0O0 = false;
            this.OooO0OO = false;
            this.OooO0Oo = false;
        }
    }

    public static class OooO0OO {
        public static final String OooOOO = "LLM#LayoutState";
        public static final int OooOOOO = -1;
        public static final int OooOOOo = 1;
        public static final int OooOOo = -1;
        public static final int OooOOo0 = Integer.MIN_VALUE;
        public static final int OooOOoo = 1;
        public static final int OooOo00 = Integer.MIN_VALUE;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public int OooOO0O;
        public boolean OooOOO0;
        public boolean OooO00o = true;
        public int OooO0oo = 0;
        public int OooO = 0;
        public boolean OooOO0 = false;
        public List<RecyclerView.AbstractC0333Oooo00o> OooOO0o = null;

        public void OooO00o() {
            OooO0O0(null);
        }

        public void OooO0O0(View view) {
            View viewOooO0oO = OooO0oO(view);
            this.OooO0Oo = viewOooO0oO == null ? -1 : ((RecyclerView.C0320OooOOo0) viewOooO0oO.getLayoutParams()).OooO0Oo();
        }

        public boolean OooO0OO(RecyclerView.C0330OooOooO c0330OooOooO) {
            int i = this.OooO0Oo;
            return i >= 0 && i < c0330OooOooO.OooO0Oo();
        }

        public void OooO0Oo() {
            StringBuilder sb = new StringBuilder();
            sb.append("avail:");
            sb.append(this.OooO0OO);
            sb.append(", ind:");
            sb.append(this.OooO0Oo);
            sb.append(", dir:");
            sb.append(this.OooO0o0);
            sb.append(", offset:");
            sb.append(this.OooO0O0);
            sb.append(", layoutDir:");
            sb.append(this.OooO0o);
        }

        public final View OooO0o() {
            int size = this.OooOO0o.size();
            for (int i = 0; i < size; i++) {
                View view = this.OooOO0o.get(i).OooO00o;
                RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
                if (!c0320OooOOo0.OooO0oO() && this.OooO0Oo == c0320OooOOo0.OooO0Oo()) {
                    OooO0O0(view);
                    return view;
                }
            }
            return null;
        }

        public View OooO0o0(RecyclerView.OooOo oooOo) {
            if (this.OooOO0o != null) {
                return OooO0o();
            }
            View viewOooOOOo = oooOo.OooOOOo(this.OooO0Oo);
            this.OooO0Oo += this.OooO0o0;
            return viewOooOOOo;
        }

        public View OooO0oO(View view) {
            int iOooO0Oo;
            int size = this.OooOO0o.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.OooOO0o.get(i2).OooO00o;
                RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view3.getLayoutParams();
                if (view3 != view && !c0320OooOOo0.OooO0oO() && (iOooO0Oo = (c0320OooOOo0.OooO0Oo() - this.OooO0Oo) * this.OooO0o0) >= 0 && iOooO0Oo < i) {
                    view2 = view3;
                    if (iOooO0Oo == 0) {
                        break;
                    }
                    i = iOooO0Oo;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @SuppressLint({"BanParcelableUsage"})
    public static class C0278OooO0Oo implements Parcelable {
        public static final Parcelable.Creator<C0278OooO0Oo> CREATOR = new OooO00o();
        public int OooOOoo;
        public boolean OooOo0;
        public int OooOo00;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$OooO0Oo$OooO00o */
        public class OooO00o implements Parcelable.Creator<C0278OooO0Oo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0278OooO0Oo createFromParcel(Parcel parcel) {
                return new C0278OooO0Oo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0278OooO0Oo[] newArray(int i) {
                return new C0278OooO0Oo[i];
            }
        }

        public C0278OooO0Oo() {
        }

        public boolean OooO00o() {
            return this.OooOOoo >= 0;
        }

        public void OooO0O0() {
            this.OooOOoo = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.OooOOoo);
            parcel.writeInt(this.OooOo00);
            parcel.writeInt(this.OooOo0 ? 1 : 0);
        }

        public C0278OooO0Oo(Parcel parcel) {
            this.OooOOoo = parcel.readInt();
            this.OooOo00 = parcel.readInt();
            this.OooOo0 = parcel.readInt() == 1;
        }

        @SuppressLint({"UnknownNullness"})
        public C0278OooO0Oo(C0278OooO0Oo c0278OooO0Oo) {
            this.OooOOoo = c0278OooO0Oo.OooOOoo;
            this.OooOo00 = c0278OooO0Oo.OooOo00;
            this.OooOo0 = c0278OooO0Oo.OooOo0;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context) {
        this(context, 1, false);
    }

    private View o00O0O0o() {
        return OoooOO0(this.OooOo ? 0 : o000oOoO() - 1);
    }

    private View o00O0OO0() {
        return OoooOO0(this.OooOo ? o000oOoO() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo.OooO0O0
    @SuppressLint({"UnknownNullness"})
    public PointF OooO0OO(int i) {
        if (o000oOoO() == 0) {
            return null;
        }
        int i2 = (i < o0ooOoO(OoooOO0(0))) != this.OooOo ? -1 : 1;
        return this.OooOOoo == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    @Override // androidx.recyclerview.widget.OooOOO0.OooOO0
    public void OooO0Oo(@InterfaceC1485da View view, @InterfaceC1485da View view2, int i, int i2) {
        int iOooO0oO;
        OooOOO("Cannot drop a view during a scroll or layout calculation");
        o0O0ooO();
        o00O0oOo();
        int iO0ooOoO = o0ooOoO(view);
        int iO0ooOoO2 = o0ooOoO(view2);
        byte b = iO0ooOoO < iO0ooOoO2 ? (byte) 1 : (byte) -1;
        if (this.OooOo) {
            if (b == 1) {
                o00O0oo(iO0ooOoO2, this.OooOo0.OooO() - (this.OooOo0.OooO0oO(view2) + this.OooOo0.OooO0o0(view)));
                return;
            }
            iOooO0oO = this.OooOo0.OooO() - this.OooOo0.OooO0Oo(view2);
        } else {
            if (b != -1) {
                o00O0oo(iO0ooOoO2, this.OooOo0.OooO0Oo(view2) - this.OooOo0.OooO0o0(view));
                return;
            }
            iOooO0oO = this.OooOo0.OooO0oO(view2);
        }
        o00O0oo(iO0ooOoO2, iOooO0oO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void OooOOO(String str) {
        if (this.OooOooO == null) {
            super.OooOOO(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOOoo() {
        return this.OooOOoo == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void OooOo(int i, RecyclerView.AbstractC0317OooOOOo.OooO0OO oooO0OO) {
        boolean z;
        int i2;
        C0278OooO0Oo c0278OooO0Oo = this.OooOooO;
        if (c0278OooO0Oo == null || !c0278OooO0Oo.OooO00o()) {
            o00O0oOo();
            z = this.OooOo;
            i2 = this.OooOoOO;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            C0278OooO0Oo c0278OooO0Oo2 = this.OooOooO;
            z = c0278OooO0Oo2.OooOo0;
            i2 = c0278OooO0Oo2.OooOOoo;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.Oooo00O && i2 >= 0 && i2 < i; i4++) {
            oooO0OO.OooO00o(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOo00() {
        return this.OooOOoo == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void OooOo0o(int i, int i2, RecyclerView.C0330OooOooO c0330OooOooO, RecyclerView.AbstractC0317OooOOOo.OooO0OO oooO0OO) {
        if (this.OooOOoo != 0) {
            i = i2;
        }
        if (o000oOoO() == 0 || i == 0) {
            return;
        }
        o0O0ooO();
        o00OO0o0(i > 0 ? 1 : -1, Math.abs(i), true, c0330OooOooO);
        o000ooo0(c0330OooOooO, this.OooOo00, oooO0OO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int OooOoO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o000oooO(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int OooOoO0(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o000ooo(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int OooOoOO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o000oooo(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int OooOoo(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o000oooO(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int OooOoo0(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o000ooo(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int OooOooO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o000oooo(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.C0320OooOOo0 Oooo() {
        return new RecyclerView.C0320OooOOo0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public View Oooo0oo(int i) {
        int iO000oOoO = o000oOoO();
        if (iO000oOoO == 0) {
            return null;
        }
        int iO0ooOoO = i - o0ooOoO(OoooOO0(0));
        if (iO0ooOoO >= 0 && iO0ooOoO < iO000oOoO) {
            View viewOoooOO0 = OoooOO0(iO0ooOoO);
            if (o0ooOoO(viewOoooOO0) == i) {
                return viewOoooOO0;
            }
        }
        return super.Oooo0oo(i);
    }

    public int o00(int i) {
        if (i == 1) {
            return (this.OooOOoo != 1 && o00O0Oo()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.OooOOoo != 1 && o00O0Oo()) ? -1 : 1;
        }
        if (i == 17) {
            return this.OooOOoo == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.OooOOoo == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.OooOOoo == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.OooOOoo == 0 ? 1 : Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o00000OO() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void o0000OoO(RecyclerView recyclerView, RecyclerView.OooOo oooOo) {
        super.o0000OoO(recyclerView, oooOo);
        if (this.OooOoo) {
            o000OOO(oooOo);
            oooOo.OooO0Oo();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public View o0000o0(View view, int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        int iO00;
        o00O0oOo();
        if (o000oOoO() == 0 || (iO00 = o00(i)) == Integer.MIN_VALUE) {
            return null;
        }
        o0O0ooO();
        o00OO0o0(iO00, (int) (this.OooOo0.OooOOOO() * 0.33333334f), false, c0330OooOooO);
        OooO0OO oooO0OO = this.OooOo00;
        oooO0OO.OooO0oO = Integer.MIN_VALUE;
        oooO0OO.OooO00o = false;
        o00oOoo(oooOo, oooO0OO, c0330OooOooO, true);
        View viewO00O0 = iO00 == -1 ? o00O0() : oo00o();
        View viewO00O0OO0 = iO00 == -1 ? o00O0OO0() : o00O0O0o();
        if (!viewO00O0OO0.hasFocusable()) {
            return viewO00O0;
        }
        if (viewO00O0 == null) {
            return null;
        }
        return viewO00O0OO0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void o0000o0O(AccessibilityEvent accessibilityEvent) {
        super.o0000o0O(accessibilityEvent);
        if (o000oOoO() > 0) {
            accessibilityEvent.setFromIndex(oOO00O());
            accessibilityEvent.setToIndex(o00O00o0());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void o000O0O(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        int i;
        int i2;
        int i3;
        int i4;
        int iO00O0O0;
        int i5;
        View viewOooo0oo;
        int iOooO0oO;
        int iOooO;
        int i6 = -1;
        if (!(this.OooOooO == null && this.OooOoOO == -1) && c0330OooOooO.OooO0Oo() == 0) {
            o000OOO(oooOo);
            return;
        }
        C0278OooO0Oo c0278OooO0Oo = this.OooOooO;
        if (c0278OooO0Oo != null && c0278OooO0Oo.OooO00o()) {
            this.OooOoOO = this.OooOooO.OooOOoo;
        }
        o0O0ooO();
        this.OooOo00.OooO00o = false;
        o00O0oOo();
        View viewOoooooO = OoooooO();
        OooO00o oooO00o = this.OooOooo;
        if (!oooO00o.OooO0o0 || this.OooOoOO != -1 || this.OooOooO != null) {
            oooO00o.OooO0o0();
            OooO00o oooO00o2 = this.OooOooo;
            oooO00o2.OooO0Oo = this.OooOo ^ this.OooOoO0;
            o00OO0OO(oooOo, c0330OooOooO, oooO00o2);
            this.OooOooo.OooO0o0 = true;
        } else if (viewOoooooO != null && (this.OooOo0.OooO0oO(viewOoooooO) >= this.OooOo0.OooO() || this.OooOo0.OooO0Oo(viewOoooooO) <= this.OooOo0.OooOOO())) {
            this.OooOooo.OooO0OO(viewOoooooO, o0ooOoO(viewOoooooO));
        }
        OooO0OO oooO0OO = this.OooOo00;
        oooO0OO.OooO0o = oooO0OO.OooOO0O >= 0 ? 1 : -1;
        int[] iArr = this.Oooo00o;
        iArr[0] = 0;
        iArr[1] = 0;
        o000ooOO(c0330OooOooO, iArr);
        int iMax = Math.max(0, this.Oooo00o[0]) + this.OooOo0.OooOOO();
        int iMax2 = Math.max(0, this.Oooo00o[1]) + this.OooOo0.OooOO0();
        if (c0330OooOooO.OooOO0() && (i5 = this.OooOoOO) != -1 && this.OooOoo0 != Integer.MIN_VALUE && (viewOooo0oo = Oooo0oo(i5)) != null) {
            if (this.OooOo) {
                iOooO = this.OooOo0.OooO() - this.OooOo0.OooO0Oo(viewOooo0oo);
                iOooO0oO = this.OooOoo0;
            } else {
                iOooO0oO = this.OooOo0.OooO0oO(viewOooo0oo) - this.OooOo0.OooOOO();
                iOooO = this.OooOoo0;
            }
            int i7 = iOooO - iOooO0oO;
            if (i7 > 0) {
                iMax += i7;
            } else {
                iMax2 -= i7;
            }
        }
        OooO00o oooO00o3 = this.OooOooo;
        if (!oooO00o3.OooO0Oo ? !this.OooOo : this.OooOo) {
            i6 = 1;
        }
        o00O0o0(oooOo, c0330OooOooO, oooO00o3, i6);
        OooOooo(oooOo);
        this.OooOo00.OooOOO0 = o00O0oOO();
        this.OooOo00.OooOO0 = c0330OooOooO.OooOO0();
        this.OooOo00.OooO = 0;
        OooO00o oooO00o4 = this.OooOooo;
        if (oooO00o4.OooO0Oo) {
            oo0O(oooO00o4);
            OooO0OO oooO0OO2 = this.OooOo00;
            oooO0OO2.OooO0oo = iMax;
            o00oOoo(oooOo, oooO0OO2, c0330OooOooO, false);
            OooO0OO oooO0OO3 = this.OooOo00;
            i2 = oooO0OO3.OooO0O0;
            int i8 = oooO0OO3.OooO0Oo;
            int i9 = oooO0OO3.OooO0OO;
            if (i9 > 0) {
                iMax2 += i9;
            }
            o00OO0oO(this.OooOooo);
            OooO0OO oooO0OO4 = this.OooOo00;
            oooO0OO4.OooO0oo = iMax2;
            oooO0OO4.OooO0Oo += oooO0OO4.OooO0o0;
            o00oOoo(oooOo, oooO0OO4, c0330OooOooO, false);
            OooO0OO oooO0OO5 = this.OooOo00;
            i = oooO0OO5.OooO0O0;
            int i10 = oooO0OO5.OooO0OO;
            if (i10 > 0) {
                o00OO0oo(i8, i2);
                OooO0OO oooO0OO6 = this.OooOo00;
                oooO0OO6.OooO0oo = i10;
                o00oOoo(oooOo, oooO0OO6, c0330OooOooO, false);
                i2 = this.OooOo00.OooO0O0;
            }
        } else {
            o00OO0oO(oooO00o4);
            OooO0OO oooO0OO7 = this.OooOo00;
            oooO0OO7.OooO0oo = iMax2;
            o00oOoo(oooOo, oooO0OO7, c0330OooOooO, false);
            OooO0OO oooO0OO8 = this.OooOo00;
            i = oooO0OO8.OooO0O0;
            int i11 = oooO0OO8.OooO0Oo;
            int i12 = oooO0OO8.OooO0OO;
            if (i12 > 0) {
                iMax += i12;
            }
            oo0O(this.OooOooo);
            OooO0OO oooO0OO9 = this.OooOo00;
            oooO0OO9.OooO0oo = iMax;
            oooO0OO9.OooO0Oo += oooO0OO9.OooO0o0;
            o00oOoo(oooOo, oooO0OO9, c0330OooOooO, false);
            OooO0OO oooO0OO10 = this.OooOo00;
            i2 = oooO0OO10.OooO0O0;
            int i13 = oooO0OO10.OooO0OO;
            if (i13 > 0) {
                o00OO0o(i11, i);
                OooO0OO oooO0OO11 = this.OooOo00;
                oooO0OO11.OooO0oo = i13;
                o00oOoo(oooOo, oooO0OO11, c0330OooOooO, false);
                i = this.OooOo00.OooO0O0;
            }
        }
        if (o000oOoO() > 0) {
            if (this.OooOo ^ this.OooOoO0) {
                int iO00O0O1 = o00O0O0(i, oooOo, c0330OooOooO, true);
                i3 = i2 + iO00O0O1;
                i4 = i + iO00O0O1;
                iO00O0O0 = o00O0O0O(i3, oooOo, c0330OooOooO, false);
            } else {
                int iO00O0O0O = o00O0O0O(i2, oooOo, c0330OooOooO, true);
                i3 = i2 + iO00O0O0O;
                i4 = i + iO00O0O0O;
                iO00O0O0 = o00O0O0(i4, oooOo, c0330OooOooO, false);
            }
            i2 = i3 + iO00O0O0;
            i = i4 + iO00O0O0;
        }
        o00O0o00(oooOo, c0330OooOooO, i2, i);
        if (c0330OooOooO.OooOO0()) {
            this.OooOooo.OooO0o0();
        } else {
            this.OooOo0.OooOo0();
        }
        this.OooOo0O = this.OooOoO0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void o000O0Oo(Parcelable parcelable) {
        if (parcelable instanceof C0278OooO0Oo) {
            C0278OooO0Oo c0278OooO0Oo = (C0278OooO0Oo) parcelable;
            this.OooOooO = c0278OooO0Oo;
            if (this.OooOoOO != -1) {
                c0278OooO0Oo.OooO0O0();
            }
            o000OooO();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public Parcelable o000OO0O() {
        if (this.OooOooO != null) {
            return new C0278OooO0Oo(this.OooOooO);
        }
        C0278OooO0Oo c0278OooO0Oo = new C0278OooO0Oo();
        if (o000oOoO() > 0) {
            o0O0ooO();
            boolean z = this.OooOo0O ^ this.OooOo;
            c0278OooO0Oo.OooOo0 = z;
            if (z) {
                View viewO00O0O0o = o00O0O0o();
                c0278OooO0Oo.OooOo00 = this.OooOo0.OooO() - this.OooOo0.OooO0Oo(viewO00O0O0o);
                c0278OooO0Oo.OooOOoo = o0ooOoO(viewO00O0O0o);
            } else {
                View viewO00O0OO0 = o00O0OO0();
                c0278OooO0Oo.OooOOoo = o0ooOoO(viewO00O0OO0);
                c0278OooO0Oo.OooOo00 = this.OooOo0.OooO0oO(viewO00O0OO0) - this.OooOo0.OooOOO();
            }
        } else {
            c0278OooO0Oo.OooO0O0();
        }
        return c0278OooO0Oo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void o000Oo0(RecyclerView.C0330OooOooO c0330OooOooO) {
        super.o000Oo0(c0330OooOooO);
        this.OooOooO = null;
        this.OooOoOO = -1;
        this.OooOoo0 = Integer.MIN_VALUE;
        this.OooOooo.OooO0o0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int o000o00(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (this.OooOOoo == 1) {
            return 0;
        }
        return o00O0oo0(i, oooOo, c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000o00O(int i) {
        this.OooOoOO = i;
        this.OooOoo0 = Integer.MIN_VALUE;
        C0278OooO0Oo c0278OooO0Oo = this.OooOooO;
        if (c0278OooO0Oo != null) {
            c0278OooO0Oo.OooO0O0();
        }
        o000OooO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public int o000o00o(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (this.OooOOoo == 0) {
            return 0;
        }
        return o00O0oo0(i, oooOo, c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o000oo00() {
        return (o0OoOo0() == 1073741824 || o000000O() == 1073741824 || !o000000o()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @SuppressLint({"UnknownNullness"})
    public void o000oo0O(RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        OooOOOO oooOOOO = new OooOOOO(recyclerView.getContext());
        oooOOOO.OooOOo0(i);
        o000oo0o(oooOOOO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o000ooO() {
        return this.OooOooO == null && this.OooOo0O == this.OooOoO0;
    }

    public void o000ooOO(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, @InterfaceC1485da int[] iArr) {
        int i;
        int iOo0o0O0 = oo0o0O0(c0330OooOooO);
        if (this.OooOo00.OooO0o == -1) {
            i = 0;
        } else {
            i = iOo0o0O0;
            iOo0o0O0 = 0;
        }
        iArr[0] = iOo0o0O0;
        iArr[1] = i;
    }

    public final int o000ooo(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0) {
            return 0;
        }
        o0O0ooO();
        return C0302OooOo0o.OooO00o(c0330OooOooO, this.OooOo0, o00O00O(!this.OooOoO, true), o00O00(!this.OooOoO, true), this, this.OooOoO);
    }

    public void o000ooo0(RecyclerView.C0330OooOooO c0330OooOooO, OooO0OO oooO0OO, RecyclerView.AbstractC0317OooOOOo.OooO0OO oooO0OO2) {
        int i = oooO0OO.OooO0Oo;
        if (i < 0 || i >= c0330OooOooO.OooO0Oo()) {
            return;
        }
        oooO0OO2.OooO00o(i, Math.max(0, oooO0OO.OooO0oO));
    }

    public final int o000oooO(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0) {
            return 0;
        }
        o0O0ooO();
        return C0302OooOo0o.OooO0O0(c0330OooOooO, this.OooOo0, o00O00O(!this.OooOoO, true), o00O00(!this.OooOoO, true), this, this.OooOoO, this.OooOo);
    }

    public final int o000oooo(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0) {
            return 0;
        }
        o0O0ooO();
        return C0302OooOo0o.OooO0OO(c0330OooOooO, this.OooOo0, o00O00O(!this.OooOoO, true), o00O00(!this.OooOoO, true), this, this.OooOoO);
    }

    public void o00O(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        OooOOO(null);
        if (i != this.OooOOoo || this.OooOo0 == null) {
            OooOo00 oooOo00OooO0O0 = OooOo00.OooO0O0(this, i);
            this.OooOo0 = oooOo00OooO0O0;
            this.OooOooo.OooO00o = oooOo00OooO0O0;
            this.OooOOoo = i;
            o000OooO();
        }
    }

    public final View o00O0() {
        return this.OooOo ? o00O00Oo() : o00O000o();
    }

    public View o00O00(boolean z, boolean z2) {
        int iO000oOoO;
        int iO000oOoO2;
        if (this.OooOo) {
            iO000oOoO = 0;
            iO000oOoO2 = o000oOoO();
        } else {
            iO000oOoO = o000oOoO() - 1;
            iO000oOoO2 = -1;
        }
        return o00O00oO(iO000oOoO, iO000oOoO2, z, z2);
    }

    public int o00O000() {
        View viewO00O00oO = o00O00oO(0, o000oOoO(), true, false);
        if (viewO00O00oO == null) {
            return -1;
        }
        return o0ooOoO(viewO00O00oO);
    }

    public OooO0OO o00O0000() {
        return new OooO0OO();
    }

    public final View o00O000o() {
        return o00O00o(0, o000oOoO());
    }

    public View o00O00O(boolean z, boolean z2) {
        int iO000oOoO;
        int iO000oOoO2;
        if (this.OooOo) {
            iO000oOoO = o000oOoO() - 1;
            iO000oOoO2 = -1;
        } else {
            iO000oOoO = 0;
            iO000oOoO2 = o000oOoO();
        }
        return o00O00oO(iO000oOoO, iO000oOoO2, z, z2);
    }

    public int o00O00OO() {
        View viewO00O00oO = o00O00oO(o000oOoO() - 1, -1, true, false);
        if (viewO00O00oO == null) {
            return -1;
        }
        return o0ooOoO(viewO00O00oO);
    }

    public final View o00O00Oo() {
        return o00O00o(o000oOoO() - 1, -1);
    }

    public View o00O00o(int i, int i2) {
        int i3;
        int i4;
        o0O0ooO();
        if (i2 <= i && i2 >= i) {
            return OoooOO0(i);
        }
        if (this.OooOo0.OooO0oO(OoooOO0(i)) < this.OooOo0.OooOOO()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = androidx.fragment.app.OooOO0.Oooo0;
        }
        return (this.OooOOoo == 0 ? this.OooO0o0 : this.OooO0o).OooO00o(i, i2, i3, i4);
    }

    public int o00O00o0() {
        View viewO00O00oO = o00O00oO(o000oOoO() - 1, -1, false, true);
        if (viewO00O00oO == null) {
            return -1;
        }
        return o0ooOoO(viewO00O00oO);
    }

    public View o00O00oO(int i, int i2, boolean z, boolean z2) {
        o0O0ooO();
        return (this.OooOOoo == 0 ? this.OooO0o0 : this.OooO0o).OooO00o(i, i2, z ? 24579 : 320, z2 ? 320 : 0);
    }

    public final int o00O0O0(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, boolean z) {
        int iOooO;
        int iOooO2 = this.OooOo0.OooO() - i;
        if (iOooO2 <= 0) {
            return 0;
        }
        int i2 = -o00O0oo0(-iOooO2, oooOo, c0330OooOooO);
        int i3 = i + i2;
        if (!z || (iOooO = this.OooOo0.OooO() - i3) <= 0) {
            return i2;
        }
        this.OooOo0.OooOo00(iOooO);
        return iOooO + i2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public View o00O0O00(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, boolean z, boolean z2) {
        int i;
        int iO000oOoO;
        int i2;
        o0O0ooO();
        int iO000oOoO2 = o000oOoO();
        if (z2) {
            iO000oOoO = o000oOoO() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iO000oOoO2;
            iO000oOoO = 0;
            i2 = 1;
        }
        int iOooO0Oo = c0330OooOooO.OooO0Oo();
        int iOooOOO = this.OooOo0.OooOOO();
        int iOooO = this.OooOo0.OooO();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iO000oOoO != i) {
            View viewOoooOO0 = OoooOO0(iO000oOoO);
            int iO0ooOoO = o0ooOoO(viewOoooOO0);
            int iOooO0oO = this.OooOo0.OooO0oO(viewOoooOO0);
            int iOooO0Oo2 = this.OooOo0.OooO0Oo(viewOoooOO0);
            if (iO0ooOoO >= 0 && iO0ooOoO < iOooO0Oo) {
                if (!((RecyclerView.C0320OooOOo0) viewOoooOO0.getLayoutParams()).OooO0oO()) {
                    boolean z3 = iOooO0Oo2 <= iOooOOO && iOooO0oO < iOooOOO;
                    boolean z4 = iOooO0oO >= iOooO && iOooO0Oo2 > iOooO;
                    if (!z3 && !z4) {
                        return viewOoooOO0;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewOoooOO0;
                        } else if (view == null) {
                            view = viewOoooOO0;
                        }
                    } else if (z3) {
                        view2 = viewOoooOO0;
                    } else if (view == null) {
                        view = viewOoooOO0;
                    }
                } else if (view3 == null) {
                    view3 = viewOoooOO0;
                }
            }
            iO000oOoO += i2;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int o00O0O0O(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, boolean z) {
        int iOooOOO;
        int iOooOOO2 = i - this.OooOo0.OooOOO();
        if (iOooOOO2 <= 0) {
            return 0;
        }
        int i2 = -o00O0oo0(iOooOOO2, oooOo, c0330OooOooO);
        int i3 = i + i2;
        if (!z || (iOooOOO = i3 - this.OooOo0.OooOOO()) <= 0) {
            return i2;
        }
        this.OooOo0.OooOo00(-iOooOOO);
        return i2 - iOooOOO;
    }

    public int o00O0OO() {
        return this.Oooo00O;
    }

    public int o00O0OOO() {
        return this.OooOOoo;
    }

    public boolean o00O0OOo() {
        return this.OooOoo;
    }

    public boolean o00O0Oo() {
        return o00O0O() == 1;
    }

    public boolean o00O0Oo0() {
        return this.OooOo0o;
    }

    public boolean o00O0OoO() {
        return this.OooOoO;
    }

    public void o00O0Ooo(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, OooO0OO oooO0OO, OooO0O0 oooO0O0) {
        int i;
        int i2;
        int i3;
        int iO00oO0o;
        int iOooO0o;
        View viewOooO0o0 = oooO0OO.OooO0o0(oooOo);
        if (viewOooO0o0 == null) {
            oooO0O0.OooO0O0 = true;
            return;
        }
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) viewOooO0o0.getLayoutParams();
        if (oooO0OO.OooOO0o == null) {
            if (this.OooOo == (oooO0OO.OooO0o == -1)) {
                OooOO0(viewOooO0o0);
            } else {
                OooOO0O(viewOooO0o0, 0);
            }
        } else {
            if (this.OooOo == (oooO0OO.OooO0o == -1)) {
                OooO0oo(viewOooO0o0);
            } else {
                OooO(viewOooO0o0, 0);
            }
        }
        o000OO(viewOooO0o0, 0, 0);
        oooO0O0.OooO00o = this.OooOo0.OooO0o0(viewOooO0o0);
        if (this.OooOOoo == 1) {
            if (o00O0Oo()) {
                iOooO0o = o000000() - o00oO0O();
                iO00oO0o = iOooO0o - this.OooOo0.OooO0o(viewOooO0o0);
            } else {
                iO00oO0o = o00oO0o();
                iOooO0o = this.OooOo0.OooO0o(viewOooO0o0) + iO00oO0o;
            }
            int i4 = oooO0OO.OooO0o;
            int i5 = oooO0OO.OooO0O0;
            if (i4 == -1) {
                i3 = i5;
                i2 = iOooO0o;
                i = i5 - oooO0O0.OooO00o;
            } else {
                i = i5;
                i2 = iOooO0o;
                i3 = oooO0O0.OooO00o + i5;
            }
        } else {
            int iO0ooOOo = o0ooOOo();
            int iOooO0o2 = this.OooOo0.OooO0o(viewOooO0o0) + iO0ooOOo;
            int i6 = oooO0OO.OooO0o;
            int i7 = oooO0OO.OooO0O0;
            if (i6 == -1) {
                i2 = i7;
                i = iO0ooOOo;
                i3 = iOooO0o2;
                iO00oO0o = i7 - oooO0O0.OooO00o;
            } else {
                i = iO0ooOOo;
                i2 = oooO0O0.OooO00o + i7;
                i3 = iOooO0o2;
                iO00oO0o = i7;
            }
        }
        o0000O0(viewOooO0o0, iO00oO0o, i, i2, i3);
        if (c0320OooOOo0.OooO0oO() || c0320OooOOo0.OooO0o()) {
            oooO0O0.OooO0OO = true;
        }
        oooO0O0.OooO0Oo = viewOooO0o0.hasFocusable();
    }

    public final void o00O0o(RecyclerView.OooOo oooOo, int i, int i2) {
        int iO000oOoO = o000oOoO();
        if (i < 0) {
            return;
        }
        int iOooO0oo = (this.OooOo0.OooO0oo() - i) + i2;
        if (this.OooOo) {
            for (int i3 = 0; i3 < iO000oOoO; i3++) {
                View viewOoooOO0 = OoooOO0(i3);
                if (this.OooOo0.OooO0oO(viewOoooOO0) < iOooO0oo || this.OooOo0.OooOOo(viewOoooOO0) < iOooO0oo) {
                    o00O0o0o(oooOo, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = iO000oOoO - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View viewOoooOO1 = OoooOO0(i5);
            if (this.OooOo0.OooO0oO(viewOoooOO1) < iOooO0oo || this.OooOo0.OooOOo(viewOoooOO1) < iOooO0oo) {
                o00O0o0o(oooOo, i4, i5);
                return;
            }
        }
    }

    public void o00O0o0(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, OooO00o oooO00o, int i) {
    }

    public final void o00O0o00(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, int i, int i2) {
        if (!c0330OooOooO.OooOOO() || o000oOoO() == 0 || c0330OooOooO.OooOO0() || !o000ooO()) {
            return;
        }
        List<RecyclerView.AbstractC0333Oooo00o> listOooOO0o = oooOo.OooOO0o();
        int size = listOooOO0o.size();
        int iO0ooOoO = o0ooOoO(OoooOO0(0));
        int iOooO0o0 = 0;
        int iOooO0o1 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o = listOooOO0o.get(i3);
            if (!abstractC0333Oooo00o.OooOoO()) {
                if ((abstractC0333Oooo00o.OooOOOo() < iO0ooOoO) != this.OooOo) {
                    iOooO0o0 += this.OooOo0.OooO0o0(abstractC0333Oooo00o.OooO00o);
                } else {
                    iOooO0o1 += this.OooOo0.OooO0o0(abstractC0333Oooo00o.OooO00o);
                }
            }
        }
        this.OooOo00.OooOO0o = listOooOO0o;
        if (iOooO0o0 > 0) {
            o00OO0oo(o0ooOoO(o00O0OO0()), i);
            OooO0OO oooO0OO = this.OooOo00;
            oooO0OO.OooO0oo = iOooO0o0;
            oooO0OO.OooO0OO = 0;
            oooO0OO.OooO00o();
            o00oOoo(oooOo, this.OooOo00, c0330OooOooO, false);
        }
        if (iOooO0o1 > 0) {
            o00OO0o(o0ooOoO(o00O0O0o()), i2);
            OooO0OO oooO0OO2 = this.OooOo00;
            oooO0OO2.OooO0oo = iOooO0o1;
            oooO0OO2.OooO0OO = 0;
            oooO0OO2.OooO00o();
            o00oOoo(oooOo, this.OooOo00, c0330OooOooO, false);
        }
        this.OooOo00.OooOO0o = null;
    }

    public final void o00O0o0O(RecyclerView.OooOo oooOo, OooO0OO oooO0OO) {
        if (!oooO0OO.OooO00o || oooO0OO.OooOOO0) {
            return;
        }
        int i = oooO0OO.OooO0oO;
        int i2 = oooO0OO.OooO;
        if (oooO0OO.OooO0o == -1) {
            o00O0o(oooOo, i, i2);
        } else {
            o00O0oO(oooOo, i, i2);
        }
    }

    public final void o00O0o0o(RecyclerView.OooOo oooOo, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                o000Oo00(i, oooOo);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                o000Oo00(i3, oooOo);
            }
        }
    }

    public final void o00O0oO(RecyclerView.OooOo oooOo, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int iO000oOoO = o000oOoO();
        if (!this.OooOo) {
            for (int i4 = 0; i4 < iO000oOoO; i4++) {
                View viewOoooOO0 = OoooOO0(i4);
                if (this.OooOo0.OooO0Oo(viewOoooOO0) > i3 || this.OooOo0.OooOOo0(viewOoooOO0) > i3) {
                    o00O0o0o(oooOo, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = iO000oOoO - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View viewOoooOO1 = OoooOO0(i6);
            if (this.OooOo0.OooO0Oo(viewOoooOO1) > i3 || this.OooOo0.OooOOo0(viewOoooOO1) > i3) {
                o00O0o0o(oooOo, i5, i6);
                return;
            }
        }
    }

    public boolean o00O0oOO() {
        return this.OooOo0.OooOO0o() == 0 && this.OooOo0.OooO0oo() == 0;
    }

    public final void o00O0oOo() {
        this.OooOo = (this.OooOOoo == 1 || !o00O0Oo()) ? this.OooOo0o : !this.OooOo0o;
    }

    public void o00O0oo(int i, int i2) {
        this.OooOoOO = i;
        this.OooOoo0 = i2;
        C0278OooO0Oo c0278OooO0Oo = this.OooOooO;
        if (c0278OooO0Oo != null) {
            c0278OooO0Oo.OooO0O0();
        }
        o000OooO();
    }

    public int o00O0oo0(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0 || i == 0) {
            return 0;
        }
        o0O0ooO();
        this.OooOo00.OooO00o = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        o00OO0o0(i2, iAbs, true, c0330OooOooO);
        OooO0OO oooO0OO = this.OooOo00;
        int iO00oOoo = oooO0OO.OooO0oO + o00oOoo(oooOo, oooO0OO, c0330OooOooO, false);
        if (iO00oOoo < 0) {
            return 0;
        }
        if (iAbs > iO00oOoo) {
            i = i2 * iO00oOoo;
        }
        this.OooOo0.OooOo00(-i);
        this.OooOo00.OooOO0O = i;
        return i;
    }

    public void o00O0ooo(int i) {
        this.Oooo00O = i;
    }

    public void o00OO() {
        StringBuilder sb = new StringBuilder();
        sb.append("validating child count ");
        sb.append(o000oOoO());
        if (o000oOoO() < 1) {
            return;
        }
        int iO0ooOoO = o0ooOoO(OoooOO0(0));
        int iOooO0oO = this.OooOo0.OooO0oO(OoooOO0(0));
        if (this.OooOo) {
            for (int i = 1; i < o000oOoO(); i++) {
                View viewOoooOO0 = OoooOO0(i);
                int iO0ooOoO2 = o0ooOoO(viewOoooOO0);
                int iOooO0oO2 = this.OooOo0.OooO0oO(viewOoooOO0);
                if (iO0ooOoO2 < iO0ooOoO) {
                    o00oOOo();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("detected invalid position. loc invalid? ");
                    sb2.append(iOooO0oO2 < iOooO0oO);
                    throw new RuntimeException(sb2.toString());
                }
                if (iOooO0oO2 > iOooO0oO) {
                    o00oOOo();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i2 = 1; i2 < o000oOoO(); i2++) {
            View viewOoooOO1 = OoooOO0(i2);
            int iO0ooOoO3 = o0ooOoO(viewOoooOO1);
            int iOooO0oO3 = this.OooOo0.OooO0oO(viewOoooOO1);
            if (iO0ooOoO3 < iO0ooOoO) {
                o00oOOo();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("detected invalid position. loc invalid? ");
                sb3.append(iOooO0oO3 < iOooO0oO);
                throw new RuntimeException(sb3.toString());
            }
            if (iOooO0oO3 < iOooO0oO) {
                o00oOOo();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    public void o00OO0(boolean z) {
        OooOOO(null);
        if (this.OooOoO0 == z) {
            return;
        }
        this.OooOoO0 = z;
        o000OooO();
    }

    public void o00OO000(boolean z) {
        this.OooOoo = z;
    }

    public void o00OO00O(boolean z) {
        OooOOO(null);
        if (z == this.OooOo0o) {
            return;
        }
        this.OooOo0o = z;
        o000OooO();
    }

    public void o00OO00o(boolean z) {
        this.OooOoO = z;
    }

    public final boolean o00OO0O(RecyclerView.C0330OooOooO c0330OooOooO, OooO00o oooO00o) {
        int i;
        if (!c0330OooOooO.OooOO0() && (i = this.OooOoOO) != -1) {
            if (i >= 0 && i < c0330OooOooO.OooO0Oo()) {
                oooO00o.OooO0O0 = this.OooOoOO;
                C0278OooO0Oo c0278OooO0Oo = this.OooOooO;
                if (c0278OooO0Oo != null && c0278OooO0Oo.OooO00o()) {
                    boolean z = this.OooOooO.OooOo0;
                    oooO00o.OooO0Oo = z;
                    oooO00o.OooO0OO = z ? this.OooOo0.OooO() - this.OooOooO.OooOo00 : this.OooOo0.OooOOO() + this.OooOooO.OooOo00;
                    return true;
                }
                if (this.OooOoo0 != Integer.MIN_VALUE) {
                    boolean z2 = this.OooOo;
                    oooO00o.OooO0Oo = z2;
                    oooO00o.OooO0OO = z2 ? this.OooOo0.OooO() - this.OooOoo0 : this.OooOo0.OooOOO() + this.OooOoo0;
                    return true;
                }
                View viewOooo0oo = Oooo0oo(this.OooOoOO);
                if (viewOooo0oo == null) {
                    if (o000oOoO() > 0) {
                        oooO00o.OooO0Oo = (this.OooOoOO < o0ooOoO(OoooOO0(0))) == this.OooOo;
                    }
                    oooO00o.OooO00o();
                } else {
                    if (this.OooOo0.OooO0o0(viewOooo0oo) > this.OooOo0.OooOOOO()) {
                        oooO00o.OooO00o();
                        return true;
                    }
                    if (this.OooOo0.OooO0oO(viewOooo0oo) - this.OooOo0.OooOOO() < 0) {
                        oooO00o.OooO0OO = this.OooOo0.OooOOO();
                        oooO00o.OooO0Oo = false;
                        return true;
                    }
                    if (this.OooOo0.OooO() - this.OooOo0.OooO0Oo(viewOooo0oo) < 0) {
                        oooO00o.OooO0OO = this.OooOo0.OooO();
                        oooO00o.OooO0Oo = true;
                        return true;
                    }
                    oooO00o.OooO0OO = oooO00o.OooO0Oo ? this.OooOo0.OooO0Oo(viewOooo0oo) + this.OooOo0.OooOOOo() : this.OooOo0.OooO0oO(viewOooo0oo);
                }
                return true;
            }
            this.OooOoOO = -1;
            this.OooOoo0 = Integer.MIN_VALUE;
        }
        return false;
    }

    public final boolean o00OO0O0(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, OooO00o oooO00o) {
        View viewO00O0O00;
        boolean z = false;
        if (o000oOoO() == 0) {
            return false;
        }
        View viewOoooooO = OoooooO();
        if (viewOoooooO != null && oooO00o.OooO0Oo(viewOoooooO, c0330OooOooO)) {
            oooO00o.OooO0OO(viewOoooooO, o0ooOoO(viewOoooooO));
            return true;
        }
        boolean z2 = this.OooOo0O;
        boolean z3 = this.OooOoO0;
        if (z2 != z3 || (viewO00O0O00 = o00O0O00(oooOo, c0330OooOooO, oooO00o.OooO0Oo, z3)) == null) {
            return false;
        }
        oooO00o.OooO0O0(viewO00O0O00, o0ooOoO(viewO00O0O00));
        if (!c0330OooOooO.OooOO0() && o000ooO()) {
            int iOooO0oO = this.OooOo0.OooO0oO(viewO00O0O00);
            int iOooO0Oo = this.OooOo0.OooO0Oo(viewO00O0O00);
            int iOooOOO = this.OooOo0.OooOOO();
            int iOooO = this.OooOo0.OooO();
            boolean z4 = iOooO0Oo <= iOooOOO && iOooO0oO < iOooOOO;
            if (iOooO0oO >= iOooO && iOooO0Oo > iOooO) {
                z = true;
            }
            if (z4 || z) {
                if (oooO00o.OooO0Oo) {
                    iOooOOO = iOooO;
                }
                oooO00o.OooO0OO = iOooOOO;
            }
        }
        return true;
    }

    public final void o00OO0OO(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, OooO00o oooO00o) {
        if (o00OO0O(c0330OooOooO, oooO00o) || o00OO0O0(oooOo, c0330OooOooO, oooO00o)) {
            return;
        }
        oooO00o.OooO00o();
        oooO00o.OooO0O0 = this.OooOoO0 ? c0330OooOooO.OooO0Oo() - 1 : 0;
    }

    public final void o00OO0o(int i, int i2) {
        this.OooOo00.OooO0OO = this.OooOo0.OooO() - i2;
        OooO0OO oooO0OO = this.OooOo00;
        oooO0OO.OooO0o0 = this.OooOo ? -1 : 1;
        oooO0OO.OooO0Oo = i;
        oooO0OO.OooO0o = 1;
        oooO0OO.OooO0O0 = i2;
        oooO0OO.OooO0oO = Integer.MIN_VALUE;
    }

    public final void o00OO0o0(int i, int i2, boolean z, RecyclerView.C0330OooOooO c0330OooOooO) {
        int iOooOOO;
        this.OooOo00.OooOOO0 = o00O0oOO();
        this.OooOo00.OooO0o = i;
        int[] iArr = this.Oooo00o;
        iArr[0] = 0;
        iArr[1] = 0;
        o000ooOO(c0330OooOooO, iArr);
        int iMax = Math.max(0, this.Oooo00o[0]);
        int iMax2 = Math.max(0, this.Oooo00o[1]);
        boolean z2 = i == 1;
        OooO0OO oooO0OO = this.OooOo00;
        int i3 = z2 ? iMax2 : iMax;
        oooO0OO.OooO0oo = i3;
        if (!z2) {
            iMax = iMax2;
        }
        oooO0OO.OooO = iMax;
        if (z2) {
            oooO0OO.OooO0oo = i3 + this.OooOo0.OooOO0();
            View viewO00O0O0o = o00O0O0o();
            OooO0OO oooO0OO2 = this.OooOo00;
            oooO0OO2.OooO0o0 = this.OooOo ? -1 : 1;
            int iO0ooOoO = o0ooOoO(viewO00O0O0o);
            OooO0OO oooO0OO3 = this.OooOo00;
            oooO0OO2.OooO0Oo = iO0ooOoO + oooO0OO3.OooO0o0;
            oooO0OO3.OooO0O0 = this.OooOo0.OooO0Oo(viewO00O0O0o);
            iOooOOO = this.OooOo0.OooO0Oo(viewO00O0O0o) - this.OooOo0.OooO();
        } else {
            View viewO00O0OO0 = o00O0OO0();
            this.OooOo00.OooO0oo += this.OooOo0.OooOOO();
            OooO0OO oooO0OO4 = this.OooOo00;
            oooO0OO4.OooO0o0 = this.OooOo ? 1 : -1;
            int iO0ooOoO2 = o0ooOoO(viewO00O0OO0);
            OooO0OO oooO0OO5 = this.OooOo00;
            oooO0OO4.OooO0Oo = iO0ooOoO2 + oooO0OO5.OooO0o0;
            oooO0OO5.OooO0O0 = this.OooOo0.OooO0oO(viewO00O0OO0);
            iOooOOO = (-this.OooOo0.OooO0oO(viewO00O0OO0)) + this.OooOo0.OooOOO();
        }
        OooO0OO oooO0OO6 = this.OooOo00;
        oooO0OO6.OooO0OO = i2;
        if (z) {
            oooO0OO6.OooO0OO = i2 - iOooOOO;
        }
        oooO0OO6.OooO0oO = iOooOOO;
    }

    public final void o00OO0oO(OooO00o oooO00o) {
        o00OO0o(oooO00o.OooO0O0, oooO00o.OooO0OO);
    }

    public final void o00OO0oo(int i, int i2) {
        this.OooOo00.OooO0OO = i2 - this.OooOo0.OooOOO();
        OooO0OO oooO0OO = this.OooOo00;
        oooO0OO.OooO0Oo = i;
        oooO0OO.OooO0o0 = this.OooOo ? 1 : -1;
        oooO0OO.OooO0o = -1;
        oooO0OO.OooO0O0 = i2;
        oooO0OO.OooO0oO = Integer.MIN_VALUE;
    }

    public final void o00oOOo() {
        for (int i = 0; i < o000oOoO(); i++) {
            View viewOoooOO0 = OoooOO0(i);
            StringBuilder sb = new StringBuilder();
            sb.append("item ");
            sb.append(o0ooOoO(viewOoooOO0));
            sb.append(", coord:");
            sb.append(this.OooOo0.OooO0oO(viewOoooOO0));
        }
    }

    public int o00oOoo(RecyclerView.OooOo oooOo, OooO0OO oooO0OO, RecyclerView.C0330OooOooO c0330OooOooO, boolean z) {
        int i = oooO0OO.OooO0OO;
        int i2 = oooO0OO.OooO0oO;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                oooO0OO.OooO0oO = i2 + i;
            }
            o00O0o0O(oooOo, oooO0OO);
        }
        int i3 = oooO0OO.OooO0OO + oooO0OO.OooO0oo;
        OooO0O0 oooO0O0 = this.Oooo000;
        while (true) {
            if ((!oooO0OO.OooOOO0 && i3 <= 0) || !oooO0OO.OooO0OO(c0330OooOooO)) {
                break;
            }
            oooO0O0.OooO00o();
            o00O0Ooo(oooOo, c0330OooOooO, oooO0OO, oooO0O0);
            if (!oooO0O0.OooO0O0) {
                oooO0OO.OooO0O0 += oooO0O0.OooO00o * oooO0OO.OooO0o;
                if (!oooO0O0.OooO0OO || oooO0OO.OooOO0o != null || !c0330OooOooO.OooOO0()) {
                    int i4 = oooO0OO.OooO0OO;
                    int i5 = oooO0O0.OooO00o;
                    oooO0OO.OooO0OO = i4 - i5;
                    i3 -= i5;
                }
                int i6 = oooO0OO.OooO0oO;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + oooO0O0.OooO00o;
                    oooO0OO.OooO0oO = i7;
                    int i8 = oooO0OO.OooO0OO;
                    if (i8 < 0) {
                        oooO0OO.OooO0oO = i7 + i8;
                    }
                    o00O0o0O(oooOo, oooO0OO);
                }
                if (z && oooO0O0.OooO0Oo) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - oooO0OO.OooO0OO;
    }

    public void o0O0ooO() {
        if (this.OooOo00 == null) {
            this.OooOo00 = o00O0000();
        }
    }

    public int oOO00O() {
        View viewO00O00oO = o00O00oO(0, o000oOoO(), false, true);
        if (viewO00O00oO == null) {
            return -1;
        }
        return o0ooOoO(viewO00O00oO);
    }

    public final View oo00o() {
        return this.OooOo ? o00O000o() : o00O00Oo();
    }

    public final void oo0O(OooO00o oooO00o) {
        o00OO0oo(oooO00o.OooO0O0, oooO00o.OooO0OO);
    }

    @Deprecated
    public int oo0o0O0(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (c0330OooOooO.OooO0oo()) {
            return this.OooOo0.OooOOOO();
        }
        return 0;
    }

    public boolean oo0oOO0() {
        return this.OooOoO0;
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i, boolean z) {
        this.OooOOoo = 1;
        this.OooOo0o = false;
        this.OooOo = false;
        this.OooOoO0 = false;
        this.OooOoO = true;
        this.OooOoOO = -1;
        this.OooOoo0 = Integer.MIN_VALUE;
        this.OooOooO = null;
        this.OooOooo = new OooO00o();
        this.Oooo000 = new OooO0O0();
        this.Oooo00O = 2;
        this.Oooo00o = new int[2];
        o00O(i);
        o00OO00O(z);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.OooOOoo = 1;
        this.OooOo0o = false;
        this.OooOo = false;
        this.OooOoO0 = false;
        this.OooOoO = true;
        this.OooOoOO = -1;
        this.OooOoo0 = Integer.MIN_VALUE;
        this.OooOooO = null;
        this.OooOooo = new OooO00o();
        this.Oooo000 = new OooO0O0();
        this.Oooo00O = 2;
        this.Oooo00o = new int[2];
        RecyclerView.AbstractC0317OooOOOo.C0318OooO0Oo c0318OooO0OoO0OOO0o = RecyclerView.AbstractC0317OooOOOo.o0OOO0o(context, attributeSet, i, i2);
        o00O(c0318OooO0OoO0OOO0o.OooO00o);
        o00OO00O(c0318OooO0OoO0OOO0o.OooO0OO);
        o00OO0(c0318OooO0OoO0OOO0o.OooO0Oo);
    }
}
