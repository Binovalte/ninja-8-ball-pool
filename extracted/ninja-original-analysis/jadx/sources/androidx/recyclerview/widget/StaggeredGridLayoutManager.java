package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC0317OooOOOo implements RecyclerView.AbstractC0328OooOoo.OooO0O0 {
    public static final int OoooO = 1;
    public static final boolean OoooO0 = false;
    public static final String OoooO00 = "StaggeredGridLManager";
    public static final int OoooO0O = 0;
    public static final int OoooOO0 = 0;
    public static final int OoooOOO = 2;
    public static final int OoooOOo = Integer.MIN_VALUE;
    public static final float OoooOo0 = 0.33333334f;

    @Deprecated
    public static final int o000oOoO = 1;
    public int OooOo;

    @InterfaceC1485da
    public OooOo00 OooOo0;
    public OooO0o[] OooOo00;

    @InterfaceC1485da
    public OooOo00 OooOo0O;
    public int OooOo0o;

    @InterfaceC1485da
    public final OooOOO OooOoO0;
    public BitSet OooOoo0;
    public C0335OooO0o0 Oooo0;
    public boolean Oooo00O;
    public boolean Oooo00o;
    public int Oooo0O0;
    public int[] Oooo0oo;
    public int OooOOoo = -1;
    public boolean OooOoO = false;
    public boolean OooOoOO = false;
    public int OooOoo = -1;
    public int OooOooO = Integer.MIN_VALUE;
    public C0334OooO0Oo OooOooo = new C0334OooO0Oo();
    public int Oooo000 = 2;
    public final Rect Oooo0OO = new Rect();
    public final OooO0O0 Oooo0o0 = new OooO0O0();
    public boolean Oooo0o = false;
    public boolean Oooo0oO = true;
    public final Runnable Oooo = new OooO00o();

    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.o00O0000();
        }
    }

    public class OooO0O0 {
        public int OooO00o;
        public int OooO0O0;
        public boolean OooO0OO;
        public boolean OooO0Oo;
        public int[] OooO0o;
        public boolean OooO0o0;

        public OooO0O0() {
            OooO0OO();
        }

        public void OooO00o() {
            this.OooO0O0 = this.OooO0OO ? StaggeredGridLayoutManager.this.OooOo0.OooO() : StaggeredGridLayoutManager.this.OooOo0.OooOOO();
        }

        public void OooO0O0(int i) {
            this.OooO0O0 = this.OooO0OO ? StaggeredGridLayoutManager.this.OooOo0.OooO() - i : StaggeredGridLayoutManager.this.OooOo0.OooOOO() + i;
        }

        public void OooO0OO() {
            this.OooO00o = -1;
            this.OooO0O0 = Integer.MIN_VALUE;
            this.OooO0OO = false;
            this.OooO0Oo = false;
            this.OooO0o0 = false;
            int[] iArr = this.OooO0o;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        public void OooO0Oo(OooO0o[] oooO0oArr) {
            int length = oooO0oArr.length;
            int[] iArr = this.OooO0o;
            if (iArr == null || iArr.length < length) {
                this.OooO0o = new int[StaggeredGridLayoutManager.this.OooOo00.length];
            }
            for (int i = 0; i < length; i++) {
                this.OooO0o[i] = oooO0oArr[i].OooOo0(Integer.MIN_VALUE);
            }
        }
    }

    public static class OooO0OO extends RecyclerView.C0320OooOOo0 {
        public static final int OooO0oO = -1;
        public boolean OooO0o;
        public OooO0o OooO0o0;

        public OooO0OO(int i, int i2) {
            super(i, i2);
        }

        public final int OooOO0() {
            OooO0o oooO0o = this.OooO0o0;
            if (oooO0o == null) {
                return -1;
            }
            return oooO0o.OooO0o0;
        }

        public boolean OooOO0O() {
            return this.OooO0o;
        }

        public void OooOO0o(boolean z) {
            this.OooO0o = z;
        }

        public OooO0OO(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public OooO0OO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public OooO0OO(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public OooO0OO(RecyclerView.C0320OooOOo0 c0320OooOOo0) {
            super(c0320OooOOo0);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$OooO0Oo, reason: case insensitive filesystem */
    public static class C0334OooO0Oo {
        public static final int OooO0OO = 10;
        public int[] OooO00o;
        public List<OooO00o> OooO0O0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$OooO0Oo$OooO00o */
        @SuppressLint({"BanParcelableUsage"})
        public static class OooO00o implements Parcelable {
            public static final Parcelable.Creator<OooO00o> CREATOR = new C0033OooO00o();
            public int OooOOoo;
            public int[] OooOo0;
            public int OooOo00;
            public boolean OooOo0O;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$OooO0Oo$OooO00o$OooO00o, reason: collision with other inner class name */
            public class C0033OooO00o implements Parcelable.Creator<OooO00o> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
                public OooO00o createFromParcel(Parcel parcel) {
                    return new OooO00o(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
                public OooO00o[] newArray(int i) {
                    return new OooO00o[i];
                }
            }

            public OooO00o() {
            }

            public int OooO00o(int i) {
                int[] iArr = this.OooOo0;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.OooOOoo + ", mGapDir=" + this.OooOo00 + ", mHasUnwantedGapAfter=" + this.OooOo0O + ", mGapPerSpan=" + Arrays.toString(this.OooOo0) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.OooOOoo);
                parcel.writeInt(this.OooOo00);
                parcel.writeInt(this.OooOo0O ? 1 : 0);
                int[] iArr = this.OooOo0;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.OooOo0);
                }
            }

            public OooO00o(Parcel parcel) {
                this.OooOOoo = parcel.readInt();
                this.OooOo00 = parcel.readInt();
                this.OooOo0O = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    this.OooOo0 = iArr;
                    parcel.readIntArray(iArr);
                }
            }
        }

        public final int OooO(int i) {
            if (this.OooO0O0 == null) {
                return -1;
            }
            OooO00o oooO00oOooO0o = OooO0o(i);
            if (oooO00oOooO0o != null) {
                this.OooO0O0.remove(oooO00oOooO0o);
            }
            int size = this.OooO0O0.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (this.OooO0O0.get(i2).OooOOoo >= i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return -1;
            }
            OooO00o oooO00o = this.OooO0O0.get(i2);
            this.OooO0O0.remove(i2);
            return oooO00o.OooOOoo;
        }

        public void OooO00o(OooO00o oooO00o) {
            if (this.OooO0O0 == null) {
                this.OooO0O0 = new ArrayList();
            }
            int size = this.OooO0O0.size();
            for (int i = 0; i < size; i++) {
                OooO00o oooO00o2 = this.OooO0O0.get(i);
                if (oooO00o2.OooOOoo == oooO00o.OooOOoo) {
                    this.OooO0O0.remove(i);
                }
                if (oooO00o2.OooOOoo >= oooO00o.OooOOoo) {
                    this.OooO0O0.add(i, oooO00o);
                    return;
                }
            }
            this.OooO0O0.add(oooO00o);
        }

        public void OooO0O0() {
            int[] iArr = this.OooO00o;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.OooO0O0 = null;
        }

        public void OooO0OO(int i) {
            int[] iArr = this.OooO00o;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i, 10) + 1];
                this.OooO00o = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i >= iArr.length) {
                int[] iArr3 = new int[OooOOOO(i)];
                this.OooO00o = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.OooO00o;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public int OooO0Oo(int i) {
            List<OooO00o> list = this.OooO0O0;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.OooO0O0.get(size).OooOOoo >= i) {
                        this.OooO0O0.remove(size);
                    }
                }
            }
            return OooO0oo(i);
        }

        public OooO00o OooO0o(int i) {
            List<OooO00o> list = this.OooO0O0;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                OooO00o oooO00o = this.OooO0O0.get(size);
                if (oooO00o.OooOOoo == i) {
                    return oooO00o;
                }
            }
            return null;
        }

        public OooO00o OooO0o0(int i, int i2, int i3, boolean z) {
            List<OooO00o> list = this.OooO0O0;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                OooO00o oooO00o = this.OooO0O0.get(i4);
                int i5 = oooO00o.OooOOoo;
                if (i5 >= i2) {
                    return null;
                }
                if (i5 >= i && (i3 == 0 || oooO00o.OooOo00 == i3 || (z && oooO00o.OooOo0O))) {
                    return oooO00o;
                }
            }
            return null;
        }

        public int OooO0oO(int i) {
            int[] iArr = this.OooO00o;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            return iArr[i];
        }

        public int OooO0oo(int i) {
            int[] iArr = this.OooO00o;
            if (iArr == null || i >= iArr.length) {
                return -1;
            }
            int iOooO = OooO(i);
            if (iOooO == -1) {
                int[] iArr2 = this.OooO00o;
                Arrays.fill(iArr2, i, iArr2.length, -1);
                return this.OooO00o.length;
            }
            int iMin = Math.min(iOooO + 1, this.OooO00o.length);
            Arrays.fill(this.OooO00o, i, iMin, -1);
            return iMin;
        }

        public void OooOO0(int i, int i2) {
            int[] iArr = this.OooO00o;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            OooO0OO(i3);
            int[] iArr2 = this.OooO00o;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.OooO00o, i, i3, -1);
            OooOO0o(i, i2);
        }

        public void OooOO0O(int i, int i2) {
            int[] iArr = this.OooO00o;
            if (iArr == null || i >= iArr.length) {
                return;
            }
            int i3 = i + i2;
            OooO0OO(i3);
            int[] iArr2 = this.OooO00o;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.OooO00o;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            OooOOO0(i, i2);
        }

        public final void OooOO0o(int i, int i2) {
            List<OooO00o> list = this.OooO0O0;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                OooO00o oooO00o = this.OooO0O0.get(size);
                int i3 = oooO00o.OooOOoo;
                if (i3 >= i) {
                    oooO00o.OooOOoo = i3 + i2;
                }
            }
        }

        public void OooOOO(int i, OooO0o oooO0o) {
            OooO0OO(i);
            this.OooO00o[i] = oooO0o.OooO0o0;
        }

        public final void OooOOO0(int i, int i2) {
            List<OooO00o> list = this.OooO0O0;
            if (list == null) {
                return;
            }
            int i3 = i + i2;
            for (int size = list.size() - 1; size >= 0; size--) {
                OooO00o oooO00o = this.OooO0O0.get(size);
                int i4 = oooO00o.OooOOoo;
                if (i4 >= i) {
                    if (i4 < i3) {
                        this.OooO0O0.remove(size);
                    } else {
                        oooO00o.OooOOoo = i4 - i2;
                    }
                }
            }
        }

        public int OooOOOO(int i) {
            int length = this.OooO00o.length;
            while (length <= i) {
                length *= 2;
            }
            return length;
        }
    }

    public class OooO0o {
        public static final int OooO0oO = Integer.MIN_VALUE;
        public ArrayList<View> OooO00o = new ArrayList<>();
        public int OooO0O0 = Integer.MIN_VALUE;
        public int OooO0OO = Integer.MIN_VALUE;
        public int OooO0Oo = 0;
        public final int OooO0o0;

        public OooO0o(int i) {
            this.OooO0o0 = i;
        }

        public int OooO() {
            return StaggeredGridLayoutManager.this.OooOoO ? OooOOO(0, this.OooO00o.size(), true) : OooOOO(this.OooO00o.size() - 1, -1, true);
        }

        public void OooO00o(View view) {
            OooO0OO oooO0OOOooOOoo = OooOOoo(view);
            oooO0OOOooOOoo.OooO0o0 = this;
            this.OooO00o.add(view);
            this.OooO0OO = Integer.MIN_VALUE;
            if (this.OooO00o.size() == 1) {
                this.OooO0O0 = Integer.MIN_VALUE;
            }
            if (oooO0OOOooOOoo.OooO0oO() || oooO0OOOooOOoo.OooO0o()) {
                this.OooO0Oo += StaggeredGridLayoutManager.this.OooOo0.OooO0o0(view);
            }
        }

        public void OooO0O0(boolean z, int i) {
            int iOooOOo0 = z ? OooOOo0(Integer.MIN_VALUE) : OooOo0(Integer.MIN_VALUE);
            OooO0o0();
            if (iOooOOo0 == Integer.MIN_VALUE) {
                return;
            }
            if (!z || iOooOOo0 >= StaggeredGridLayoutManager.this.OooOo0.OooO()) {
                if (z || iOooOOo0 <= StaggeredGridLayoutManager.this.OooOo0.OooOOO()) {
                    if (i != Integer.MIN_VALUE) {
                        iOooOOo0 += i;
                    }
                    this.OooO0OO = iOooOOo0;
                    this.OooO0O0 = iOooOOo0;
                }
            }
        }

        public void OooO0OO() {
            C0334OooO0Oo.OooO00o oooO00oOooO0o;
            ArrayList<View> arrayList = this.OooO00o;
            View view = arrayList.get(arrayList.size() - 1);
            OooO0OO oooO0OOOooOOoo = OooOOoo(view);
            this.OooO0OO = StaggeredGridLayoutManager.this.OooOo0.OooO0Oo(view);
            if (oooO0OOOooOOoo.OooO0o && (oooO00oOooO0o = StaggeredGridLayoutManager.this.OooOooo.OooO0o(oooO0OOOooOOoo.OooO0Oo())) != null && oooO00oOooO0o.OooOo00 == 1) {
                this.OooO0OO += oooO00oOooO0o.OooO00o(this.OooO0o0);
            }
        }

        public void OooO0Oo() {
            C0334OooO0Oo.OooO00o oooO00oOooO0o;
            View view = this.OooO00o.get(0);
            OooO0OO oooO0OOOooOOoo = OooOOoo(view);
            this.OooO0O0 = StaggeredGridLayoutManager.this.OooOo0.OooO0oO(view);
            if (oooO0OOOooOOoo.OooO0o && (oooO00oOooO0o = StaggeredGridLayoutManager.this.OooOooo.OooO0o(oooO0OOOooOOoo.OooO0Oo())) != null && oooO00oOooO0o.OooOo00 == -1) {
                this.OooO0O0 -= oooO00oOooO0o.OooO00o(this.OooO0o0);
            }
        }

        public int OooO0o() {
            return StaggeredGridLayoutManager.this.OooOoO ? OooOOO(this.OooO00o.size() - 1, -1, true) : OooOOO(0, this.OooO00o.size(), true);
        }

        public void OooO0o0() {
            this.OooO00o.clear();
            OooOo0O();
            this.OooO0Oo = 0;
        }

        public int OooO0oO() {
            return StaggeredGridLayoutManager.this.OooOoO ? OooOOO0(this.OooO00o.size() - 1, -1, true) : OooOOO0(0, this.OooO00o.size(), true);
        }

        public int OooO0oo() {
            return StaggeredGridLayoutManager.this.OooOoO ? OooOOO(this.OooO00o.size() - 1, -1, false) : OooOOO(0, this.OooO00o.size(), false);
        }

        public int OooOO0() {
            return StaggeredGridLayoutManager.this.OooOoO ? OooOOO0(0, this.OooO00o.size(), true) : OooOOO0(this.OooO00o.size() - 1, -1, true);
        }

        public int OooOO0O() {
            return StaggeredGridLayoutManager.this.OooOoO ? OooOOO(0, this.OooO00o.size(), false) : OooOOO(this.OooO00o.size() - 1, -1, false);
        }

        public int OooOO0o(int i, int i2, boolean z, boolean z2, boolean z3) {
            int iOooOOO = StaggeredGridLayoutManager.this.OooOo0.OooOOO();
            int iOooO = StaggeredGridLayoutManager.this.OooOo0.OooO();
            int i3 = i2 > i ? 1 : -1;
            while (i != i2) {
                View view = this.OooO00o.get(i);
                int iOooO0oO = StaggeredGridLayoutManager.this.OooOo0.OooO0oO(view);
                int iOooO0Oo = StaggeredGridLayoutManager.this.OooOo0.OooO0Oo(view);
                boolean z4 = false;
                boolean z5 = !z3 ? iOooO0oO >= iOooO : iOooO0oO > iOooO;
                if (!z3 ? iOooO0Oo > iOooOOO : iOooO0Oo >= iOooOOO) {
                    z4 = true;
                }
                if (z5 && z4) {
                    if (z && z2) {
                        if (iOooO0oO >= iOooOOO && iOooO0Oo <= iOooO) {
                            return StaggeredGridLayoutManager.this.o0ooOoO(view);
                        }
                    } else if (z2 || iOooO0oO < iOooOOO || iOooO0Oo > iOooO) {
                        return StaggeredGridLayoutManager.this.o0ooOoO(view);
                    }
                }
                i += i3;
            }
            return -1;
        }

        public int OooOOO(int i, int i2, boolean z) {
            return OooOO0o(i, i2, z, true, false);
        }

        public int OooOOO0(int i, int i2, boolean z) {
            return OooOO0o(i, i2, false, false, z);
        }

        public int OooOOOO() {
            return this.OooO0Oo;
        }

        public int OooOOOo() {
            int i = this.OooO0OO;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            OooO0OO();
            return this.OooO0OO;
        }

        public View OooOOo(int i, int i2) {
            View view = null;
            if (i2 != -1) {
                int size = this.OooO00o.size() - 1;
                while (size >= 0) {
                    View view2 = this.OooO00o.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.OooOoO && staggeredGridLayoutManager.o0ooOoO(view2) >= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.OooOoO && staggeredGridLayoutManager2.o0ooOoO(view2) <= i) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.OooO00o.size();
                int i3 = 0;
                while (i3 < size2) {
                    View view3 = this.OooO00o.get(i3);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.OooOoO && staggeredGridLayoutManager3.o0ooOoO(view3) <= i) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.OooOoO && staggeredGridLayoutManager4.o0ooOoO(view3) >= i) || !view3.hasFocusable()) {
                        break;
                    }
                    i3++;
                    view = view3;
                }
            }
            return view;
        }

        public int OooOOo0(int i) {
            int i2 = this.OooO0OO;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.OooO00o.size() == 0) {
                return i;
            }
            OooO0OO();
            return this.OooO0OO;
        }

        public OooO0OO OooOOoo(View view) {
            return (OooO0OO) view.getLayoutParams();
        }

        public void OooOo() {
            int size = this.OooO00o.size();
            View viewRemove = this.OooO00o.remove(size - 1);
            OooO0OO oooO0OOOooOOoo = OooOOoo(viewRemove);
            oooO0OOOooOOoo.OooO0o0 = null;
            if (oooO0OOOooOOoo.OooO0oO() || oooO0OOOooOOoo.OooO0o()) {
                this.OooO0Oo -= StaggeredGridLayoutManager.this.OooOo0.OooO0o0(viewRemove);
            }
            if (size == 1) {
                this.OooO0O0 = Integer.MIN_VALUE;
            }
            this.OooO0OO = Integer.MIN_VALUE;
        }

        public int OooOo0(int i) {
            int i2 = this.OooO0O0;
            if (i2 != Integer.MIN_VALUE) {
                return i2;
            }
            if (this.OooO00o.size() == 0) {
                return i;
            }
            OooO0Oo();
            return this.OooO0O0;
        }

        public int OooOo00() {
            int i = this.OooO0O0;
            if (i != Integer.MIN_VALUE) {
                return i;
            }
            OooO0Oo();
            return this.OooO0O0;
        }

        public void OooOo0O() {
            this.OooO0O0 = Integer.MIN_VALUE;
            this.OooO0OO = Integer.MIN_VALUE;
        }

        public void OooOo0o(int i) {
            int i2 = this.OooO0O0;
            if (i2 != Integer.MIN_VALUE) {
                this.OooO0O0 = i2 + i;
            }
            int i3 = this.OooO0OO;
            if (i3 != Integer.MIN_VALUE) {
                this.OooO0OO = i3 + i;
            }
        }

        public void OooOoO(View view) {
            OooO0OO oooO0OOOooOOoo = OooOOoo(view);
            oooO0OOOooOOoo.OooO0o0 = this;
            this.OooO00o.add(0, view);
            this.OooO0O0 = Integer.MIN_VALUE;
            if (this.OooO00o.size() == 1) {
                this.OooO0OO = Integer.MIN_VALUE;
            }
            if (oooO0OOOooOOoo.OooO0oO() || oooO0OOOooOOoo.OooO0o()) {
                this.OooO0Oo += StaggeredGridLayoutManager.this.OooOo0.OooO0o0(view);
            }
        }

        public void OooOoO0() {
            View viewRemove = this.OooO00o.remove(0);
            OooO0OO oooO0OOOooOOoo = OooOOoo(viewRemove);
            oooO0OOOooOOoo.OooO0o0 = null;
            if (this.OooO00o.size() == 0) {
                this.OooO0OO = Integer.MIN_VALUE;
            }
            if (oooO0OOOooOOoo.OooO0oO() || oooO0OOOooOOoo.OooO0o()) {
                this.OooO0Oo -= StaggeredGridLayoutManager.this.OooOo0.OooO0o0(viewRemove);
            }
            this.OooO0O0 = Integer.MIN_VALUE;
        }

        public void OooOoOO(int i) {
            this.OooO0O0 = i;
            this.OooO0OO = i;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @SuppressLint({"BanParcelableUsage"})
    public static class C0335OooO0o0 implements Parcelable {
        public static final Parcelable.Creator<C0335OooO0o0> CREATOR = new OooO00o();
        public int OooOOoo;
        public int[] OooOo;
        public int OooOo0;
        public int OooOo00;
        public int[] OooOo0O;
        public int OooOo0o;
        public boolean OooOoO;
        public List<C0334OooO0Oo.OooO00o> OooOoO0;
        public boolean OooOoOO;
        public boolean OooOoo0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$OooO0o0$OooO00o */
        public class OooO00o implements Parcelable.Creator<C0335OooO0o0> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0335OooO0o0 createFromParcel(Parcel parcel) {
                return new C0335OooO0o0(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0335OooO0o0[] newArray(int i) {
                return new C0335OooO0o0[i];
            }
        }

        public C0335OooO0o0() {
        }

        public void OooO00o() {
            this.OooOo0O = null;
            this.OooOo0 = 0;
            this.OooOOoo = -1;
            this.OooOo00 = -1;
        }

        public void OooO0O0() {
            this.OooOo0O = null;
            this.OooOo0 = 0;
            this.OooOo0o = 0;
            this.OooOo = null;
            this.OooOoO0 = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.OooOOoo);
            parcel.writeInt(this.OooOo00);
            parcel.writeInt(this.OooOo0);
            if (this.OooOo0 > 0) {
                parcel.writeIntArray(this.OooOo0O);
            }
            parcel.writeInt(this.OooOo0o);
            if (this.OooOo0o > 0) {
                parcel.writeIntArray(this.OooOo);
            }
            parcel.writeInt(this.OooOoO ? 1 : 0);
            parcel.writeInt(this.OooOoOO ? 1 : 0);
            parcel.writeInt(this.OooOoo0 ? 1 : 0);
            parcel.writeList(this.OooOoO0);
        }

        public C0335OooO0o0(Parcel parcel) {
            this.OooOOoo = parcel.readInt();
            this.OooOo00 = parcel.readInt();
            int i = parcel.readInt();
            this.OooOo0 = i;
            if (i > 0) {
                int[] iArr = new int[i];
                this.OooOo0O = iArr;
                parcel.readIntArray(iArr);
            }
            int i2 = parcel.readInt();
            this.OooOo0o = i2;
            if (i2 > 0) {
                int[] iArr2 = new int[i2];
                this.OooOo = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.OooOoO = parcel.readInt() == 1;
            this.OooOoOO = parcel.readInt() == 1;
            this.OooOoo0 = parcel.readInt() == 1;
            this.OooOoO0 = parcel.readArrayList(C0334OooO0Oo.OooO00o.class.getClassLoader());
        }

        public C0335OooO0o0(C0335OooO0o0 c0335OooO0o0) {
            this.OooOo0 = c0335OooO0o0.OooOo0;
            this.OooOOoo = c0335OooO0o0.OooOOoo;
            this.OooOo00 = c0335OooO0o0.OooOo00;
            this.OooOo0O = c0335OooO0o0.OooOo0O;
            this.OooOo0o = c0335OooO0o0.OooOo0o;
            this.OooOo = c0335OooO0o0.OooOo;
            this.OooOoO = c0335OooO0o0.OooOoO;
            this.OooOoOO = c0335OooO0o0.OooOoOO;
            this.OooOoo0 = c0335OooO0o0.OooOoo0;
            this.OooOoO0 = c0335OooO0o0.OooOoO0;
        }
    }

    public StaggeredGridLayoutManager(int i, int i2) {
        this.OooOo0o = i2;
        oo0O(i);
        this.OooOoO0 = new OooOOO();
        o00O00OO();
    }

    private int o00O00(int i) {
        if (i == 1) {
            return (this.OooOo0o != 1 && o00O0oO()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.OooOo0o != 1 && o00O0oO()) ? -1 : 1;
        }
        if (i == 17) {
            return this.OooOo0o == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 33) {
            return this.OooOo0o == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i != 66) {
            return (i == 130 && this.OooOo0o == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.OooOo0o == 0 ? 1 : Integer.MIN_VALUE;
    }

    private int o00O000(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0) {
            return 0;
        }
        return C0302OooOo0o.OooO0O0(c0330OooOooO, this.OooOo0, oo00o(!this.Oooo0oO), o00O00oO(!this.Oooo0oO), this, this.Oooo0oO, this.OooOoOO);
    }

    private int o00O000o(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0) {
            return 0;
        }
        return C0302OooOo0o.OooO0OO(c0330OooOooO, this.OooOo0, oo00o(!this.Oooo0oO), o00O00oO(!this.Oooo0oO), this, this.Oooo0oO);
    }

    private void o00O0oOO(View view, int i, int i2, boolean z) {
        OooOOo(view, this.Oooo0OO);
        OooO0OO oooO0OO = (OooO0OO) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) oooO0OO).leftMargin;
        Rect rect = this.Oooo0OO;
        int iO00OOOO = o00OOOO(i, i3 + rect.left, ((ViewGroup.MarginLayoutParams) oooO0OO).rightMargin + rect.right);
        int i4 = ((ViewGroup.MarginLayoutParams) oooO0OO).topMargin;
        Rect rect2 = this.Oooo0OO;
        int iO00OOOO2 = o00OOOO(i2, i4 + rect2.top, ((ViewGroup.MarginLayoutParams) oooO0OO).bottomMargin + rect2.bottom);
        if (z ? o000oo0(view, iO00OOOO, iO00OOOO2, oooO0OO) : o000oOoo(view, iO00OOOO, iO00OOOO2, oooO0OO)) {
            view.measure(iO00OOOO, iO00OOOO2);
        }
    }

    private void o00OO0O0() {
        this.OooOoOO = (this.OooOo0o == 1 || !o00O0oO()) ? this.OooOoO : !this.OooOoO;
    }

    private int o00oOoo(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0) {
            return 0;
        }
        return C0302OooOo0o.OooO00o(c0330OooOooO, this.OooOo0, oo00o(!this.Oooo0oO), o00O00oO(!this.Oooo0oO), this, this.Oooo0oO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo.OooO0O0
    public PointF OooO0OO(int i) {
        int iO00 = o00(i);
        PointF pointF = new PointF();
        if (iO00 == 0) {
            return null;
        }
        if (this.OooOo0o == 0) {
            pointF.x = iO00;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iO00;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void OooOOO(String str) {
        if (this.Oooo0 == null) {
            super.OooOOO(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOOoo() {
        return this.OooOo0o == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOo0(RecyclerView.C0320OooOOo0 c0320OooOOo0) {
        return c0320OooOOo0 instanceof OooO0OO;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOo00() {
        return this.OooOo0o == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooOo0o(int i, int i2, RecyclerView.C0330OooOooO c0330OooOooO, RecyclerView.AbstractC0317OooOOOo.OooO0OO oooO0OO) {
        int iOooOOo0;
        int iOooOo0;
        if (this.OooOo0o != 0) {
            i = i2;
        }
        if (o000oOoO() == 0 || i == 0) {
            return;
        }
        o00O0ooo(i, c0330OooOooO);
        int[] iArr = this.Oooo0oo;
        if (iArr == null || iArr.length < this.OooOOoo) {
            this.Oooo0oo = new int[this.OooOOoo];
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.OooOOoo; i4++) {
            OooOOO oooOOO = this.OooOoO0;
            if (oooOOO.OooO0Oo == -1) {
                iOooOOo0 = oooOOO.OooO0o;
                iOooOo0 = this.OooOo00[i4].OooOo0(iOooOOo0);
            } else {
                iOooOOo0 = this.OooOo00[i4].OooOOo0(oooOOO.OooO0oO);
                iOooOo0 = this.OooOoO0.OooO0oO;
            }
            int i5 = iOooOOo0 - iOooOo0;
            if (i5 >= 0) {
                this.Oooo0oo[i3] = i5;
                i3++;
            }
        }
        Arrays.sort(this.Oooo0oo, 0, i3);
        for (int i6 = 0; i6 < i3 && this.OooOoO0.OooO00o(c0330OooOooO); i6++) {
            oooO0OO.OooO00o(this.OooOoO0.OooO0OO, this.Oooo0oo[i6]);
            OooOOO oooOOO2 = this.OooOoO0;
            oooOOO2.OooO0OO += oooOOO2.OooO0Oo;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00O000(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoO0(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00oOoo(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoOO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00O000o(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoo(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00O000(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoo0(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00oOoo(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOooO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00O000o(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 Oooo() {
        return this.OooOo0o == 0 ? new OooO0OO(-2, -1) : new OooO0OO(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 OoooO0(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new OooO0OO((ViewGroup.MarginLayoutParams) layoutParams) : new OooO0OO(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 OoooO00(Context context, AttributeSet attributeSet) {
        return new OooO0OO(context, attributeSet);
    }

    public final int o00(int i) {
        if (o000oOoO() == 0) {
            return this.OooOoOO ? 1 : -1;
        }
        return (i < o00O0OO()) != this.OooOoOO ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000(RecyclerView recyclerView) {
        this.OooOooo.OooO0O0();
        o000OooO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o00000OO() {
        return this.Oooo000 != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000OO(int i) {
        super.o0000OO(i);
        for (int i2 = 0; i2 < this.OooOOoo; i2++) {
            this.OooOo00[i2].OooOo0o(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000OO0(int i) {
        super.o0000OO0(i);
        for (int i2 = 0; i2 < this.OooOOoo; i2++) {
            this.OooOo00[i2].OooOo0o(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000OOO(@InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo abstractC0314OooO0oo, @InterfaceC0711Ka RecyclerView.AbstractC0314OooO0oo abstractC0314OooO0oo2) {
        this.OooOooo.OooO0O0();
        for (int i = 0; i < this.OooOOoo; i++) {
            this.OooOo00[i].OooO0o0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000OoO(RecyclerView recyclerView, RecyclerView.OooOo oooOo) {
        super.o0000OoO(recyclerView, oooOo);
        o000Oo0O(this.Oooo);
        for (int i = 0; i < this.OooOOoo; i++) {
            this.OooOo00[i].OooO0o0();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @InterfaceC0711Ka
    public View o0000o0(View view, int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        View viewOooo0oO;
        View viewOooOOo;
        if (o000oOoO() == 0 || (viewOooo0oO = Oooo0oO(view)) == null) {
            return null;
        }
        o00OO0O0();
        int iO00O00 = o00O00(i);
        if (iO00O00 == Integer.MIN_VALUE) {
            return null;
        }
        OooO0OO oooO0OO = (OooO0OO) viewOooo0oO.getLayoutParams();
        boolean z = oooO0OO.OooO0o;
        OooO0o oooO0o = oooO0OO.OooO0o0;
        int iO00O0OOo = iO00O00 == 1 ? o00O0OOo() : o00O0OO();
        o0o0Oo(iO00O0OOo, c0330OooOooO);
        o00OO0o(iO00O00);
        OooOOO oooOOO = this.OooOoO0;
        oooOOO.OooO0OO = oooOOO.OooO0Oo + iO00O0OOo;
        oooOOO.OooO0O0 = (int) (this.OooOo0.OooOOOO() * 0.33333334f);
        OooOOO oooOOO2 = this.OooOoO0;
        oooOOO2.OooO0oo = true;
        oooOOO2.OooO00o = false;
        o00O00Oo(oooOo, oooOOO2, c0330OooOooO);
        this.Oooo00O = this.OooOoOO;
        if (!z && (viewOooOOo = oooO0o.OooOOo(iO00O0OOo, iO00O00)) != null && viewOooOOo != viewOooo0oO) {
            return viewOooOOo;
        }
        if (o00O0oo(iO00O00)) {
            for (int i2 = this.OooOOoo - 1; i2 >= 0; i2--) {
                View viewOooOOo2 = this.OooOo00[i2].OooOOo(iO00O0OOo, iO00O00);
                if (viewOooOOo2 != null && viewOooOOo2 != viewOooo0oO) {
                    return viewOooOOo2;
                }
            }
        } else {
            for (int i3 = 0; i3 < this.OooOOoo; i3++) {
                View viewOooOOo3 = this.OooOo00[i3].OooOOo(iO00O0OOo, iO00O00);
                if (viewOooOOo3 != null && viewOooOOo3 != viewOooo0oO) {
                    return viewOooOOo3;
                }
            }
        }
        boolean z2 = (this.OooOoO ^ true) == (iO00O00 == -1);
        if (!z) {
            View viewOooo0oo = Oooo0oo(z2 ? oooO0o.OooO0oO() : oooO0o.OooOO0());
            if (viewOooo0oo != null && viewOooo0oo != viewOooo0oO) {
                return viewOooo0oo;
            }
        }
        if (o00O0oo(iO00O00)) {
            for (int i4 = this.OooOOoo - 1; i4 >= 0; i4--) {
                if (i4 != oooO0o.OooO0o0) {
                    OooO0o[] oooO0oArr = this.OooOo00;
                    View viewOooo0oo2 = Oooo0oo(z2 ? oooO0oArr[i4].OooO0oO() : oooO0oArr[i4].OooOO0());
                    if (viewOooo0oo2 != null && viewOooo0oo2 != viewOooo0oO) {
                        return viewOooo0oo2;
                    }
                }
            }
        } else {
            for (int i5 = 0; i5 < this.OooOOoo; i5++) {
                OooO0o[] oooO0oArr2 = this.OooOo00;
                View viewOooo0oo3 = Oooo0oo(z2 ? oooO0oArr2[i5].OooO0oO() : oooO0oArr2[i5].OooOO0());
                if (viewOooo0oo3 != null && viewOooo0oo3 != viewOooo0oO) {
                    return viewOooo0oo3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000o0O(AccessibilityEvent accessibilityEvent) {
        super.o0000o0O(accessibilityEvent);
        if (o000oOoO() > 0) {
            View viewOo00o = oo00o(false);
            View viewO00O00oO = o00O00oO(false);
            if (viewOo00o == null || viewO00O00oO == null) {
                return;
            }
            int iO0ooOoO = o0ooOoO(viewOo00o);
            int iO0ooOoO2 = o0ooOoO(viewO00O00oO);
            if (iO0ooOoO < iO0ooOoO2) {
                accessibilityEvent.setFromIndex(iO0ooOoO);
                accessibilityEvent.setToIndex(iO0ooOoO2);
            } else {
                accessibilityEvent.setFromIndex(iO0ooOoO2);
                accessibilityEvent.setToIndex(iO0ooOoO);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000ooO(RecyclerView recyclerView, int i, int i2) {
        o00O0o0O(i, i2, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O000(RecyclerView recyclerView, int i, int i2, int i3) {
        o00O0o0O(i, i2, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O0O(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        o00O0oo0(oooOo, c0330OooOooO, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O0O0(int i) {
        if (i == 0) {
            o00O0000();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O0Oo(Parcelable parcelable) {
        if (parcelable instanceof C0335OooO0o0) {
            C0335OooO0o0 c0335OooO0o0 = (C0335OooO0o0) parcelable;
            this.Oooo0 = c0335OooO0o0;
            if (this.OooOoo != -1) {
                c0335OooO0o0.OooO00o();
                this.Oooo0.OooO0O0();
            }
            o000OooO();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public Parcelable o000OO0O() {
        int iOooOo0;
        int iOooOOO;
        int[] iArr;
        if (this.Oooo0 != null) {
            return new C0335OooO0o0(this.Oooo0);
        }
        C0335OooO0o0 c0335OooO0o0 = new C0335OooO0o0();
        c0335OooO0o0.OooOoO = this.OooOoO;
        c0335OooO0o0.OooOoOO = this.Oooo00O;
        c0335OooO0o0.OooOoo0 = this.Oooo00o;
        C0334OooO0Oo c0334OooO0Oo = this.OooOooo;
        if (c0334OooO0Oo == null || (iArr = c0334OooO0Oo.OooO00o) == null) {
            c0335OooO0o0.OooOo0o = 0;
        } else {
            c0335OooO0o0.OooOo = iArr;
            c0335OooO0o0.OooOo0o = iArr.length;
            c0335OooO0o0.OooOoO0 = c0334OooO0Oo.OooO0O0;
        }
        if (o000oOoO() > 0) {
            c0335OooO0o0.OooOOoo = this.Oooo00O ? o00O0OOo() : o00O0OO();
            c0335OooO0o0.OooOo00 = o00O0();
            int i = this.OooOOoo;
            c0335OooO0o0.OooOo0 = i;
            c0335OooO0o0.OooOo0O = new int[i];
            for (int i2 = 0; i2 < this.OooOOoo; i2++) {
                if (this.Oooo00O) {
                    iOooOo0 = this.OooOo00[i2].OooOOo0(Integer.MIN_VALUE);
                    if (iOooOo0 != Integer.MIN_VALUE) {
                        iOooOOO = this.OooOo0.OooO();
                        iOooOo0 -= iOooOOO;
                    }
                } else {
                    iOooOo0 = this.OooOo00[i2].OooOo0(Integer.MIN_VALUE);
                    if (iOooOo0 != Integer.MIN_VALUE) {
                        iOooOOO = this.OooOo0.OooOOO();
                        iOooOo0 -= iOooOOO;
                    }
                }
                c0335OooO0o0.OooOo0O[i2] = iOooOo0;
            }
        } else {
            c0335OooO0o0.OooOOoo = -1;
            c0335OooO0o0.OooOo00 = -1;
            c0335OooO0o0.OooOo0 = 0;
        }
        return c0335OooO0o0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000Oo0(RecyclerView.C0330OooOooO c0330OooOooO) {
        super.o000Oo0(c0330OooOooO);
        this.OooOoo = -1;
        this.OooOooO = Integer.MIN_VALUE;
        this.Oooo0 = null;
        this.Oooo0o0.OooO0OO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000OoO(RecyclerView recyclerView, int i, int i2) {
        o00O0o0O(i, i2, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000Ooo(RecyclerView recyclerView, int i, int i2, Object obj) {
        o00O0o0O(i, i2, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00OO0O(i, oooOo, c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000o00O(int i) {
        C0335OooO0o0 c0335OooO0o0 = this.Oooo0;
        if (c0335OooO0o0 != null && c0335OooO0o0.OooOOoo != i) {
            c0335OooO0o0.OooO00o();
        }
        this.OooOoo = i;
        this.OooOooO = Integer.MIN_VALUE;
        o000OooO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00o(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        return o00OO0O(i, oooOo, c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000o0o0(Rect rect, int i, int i2) {
        int iOooOo0O;
        int iOooOo0O2;
        int iO00oO0o = o00oO0o() + o00oO0O();
        int iO0ooOOo = o0ooOOo() + o00ooo();
        if (this.OooOo0o == 1) {
            iOooOo0O2 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i2, rect.height() + iO0ooOOo, o00Ooo());
            iOooOo0O = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i, (this.OooOo * this.OooOOoo) + iO00oO0o, o00o0O());
        } else {
            iOooOo0O = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i, rect.width() + iO00oO0o, o00o0O());
            iOooOo0O2 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i2, (this.OooOo * this.OooOOoo) + iO0ooOOo, o00Ooo());
        }
        o000o0Oo(iOooOo0O, iOooOo0O2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000oo0O(RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        OooOOOO oooOOOO = new OooOOOO(recyclerView.getContext());
        oooOOOO.OooOOo0(i);
        o000oo0o(oooOOOO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o000ooO() {
        return this.Oooo0 == null;
    }

    public final void o000ooOO(View view) {
        for (int i = this.OooOOoo - 1; i >= 0; i--) {
            this.OooOo00[i].OooO00o(view);
        }
    }

    public boolean o000ooo() {
        int iOooOOo0 = this.OooOo00[0].OooOOo0(Integer.MIN_VALUE);
        for (int i = 1; i < this.OooOOoo; i++) {
            if (this.OooOo00[i].OooOOo0(Integer.MIN_VALUE) != iOooOOo0) {
                return false;
            }
        }
        return true;
    }

    public final void o000ooo0(OooO0O0 oooO0O0) {
        boolean z;
        C0335OooO0o0 c0335OooO0o0 = this.Oooo0;
        int i = c0335OooO0o0.OooOo0;
        if (i > 0) {
            if (i == this.OooOOoo) {
                for (int i2 = 0; i2 < this.OooOOoo; i2++) {
                    this.OooOo00[i2].OooO0o0();
                    C0335OooO0o0 c0335OooO0o1 = this.Oooo0;
                    int iOooO = c0335OooO0o1.OooOo0O[i2];
                    if (iOooO != Integer.MIN_VALUE) {
                        iOooO += c0335OooO0o1.OooOoOO ? this.OooOo0.OooO() : this.OooOo0.OooOOO();
                    }
                    this.OooOo00[i2].OooOoOO(iOooO);
                }
            } else {
                c0335OooO0o0.OooO0O0();
                C0335OooO0o0 c0335OooO0o2 = this.Oooo0;
                c0335OooO0o2.OooOOoo = c0335OooO0o2.OooOo00;
            }
        }
        C0335OooO0o0 c0335OooO0o3 = this.Oooo0;
        this.Oooo00o = c0335OooO0o3.OooOoo0;
        o00OO0oo(c0335OooO0o3.OooOoO);
        o00OO0O0();
        C0335OooO0o0 c0335OooO0o4 = this.Oooo0;
        int i3 = c0335OooO0o4.OooOOoo;
        if (i3 != -1) {
            this.OooOoo = i3;
            z = c0335OooO0o4.OooOoOO;
        } else {
            z = this.OooOoOO;
        }
        oooO0O0.OooO0OO = z;
        if (c0335OooO0o4.OooOo0o > 1) {
            C0334OooO0Oo c0334OooO0Oo = this.OooOooo;
            c0334OooO0Oo.OooO00o = c0335OooO0o4.OooOo;
            c0334OooO0Oo.OooO0O0 = c0335OooO0o4.OooOoO0;
        }
    }

    public boolean o000oooO() {
        int iOooOo0 = this.OooOo00[0].OooOo0(Integer.MIN_VALUE);
        for (int i = 1; i < this.OooOOoo; i++) {
            if (this.OooOo00[i].OooOo0(Integer.MIN_VALUE) != iOooOo0) {
                return false;
            }
        }
        return true;
    }

    public final void o000oooo(View view, OooO0OO oooO0OO, OooOOO oooOOO) {
        if (oooOOO.OooO0o0 == 1) {
            if (oooO0OO.OooO0o) {
                o000ooOO(view);
                return;
            } else {
                oooO0OO.OooO0o0.OooO00o(view);
                return;
            }
        }
        if (oooO0OO.OooO0o) {
            o00O(view);
        } else {
            oooO0OO.OooO0o0.OooOoO(view);
        }
    }

    public final void o00O(View view) {
        for (int i = this.OooOOoo - 1; i >= 0; i--) {
            this.OooOo00[i].OooOoO(view);
        }
    }

    public int o00O0() {
        View viewO00O00oO = this.OooOoOO ? o00O00oO(true) : oo00o(true);
        if (viewO00O00oO == null) {
            return -1;
        }
        return o0ooOoO(viewO00O00oO);
    }

    public boolean o00O0000() {
        int iO00O0OO;
        int iO00O0OOo;
        if (o000oOoO() == 0 || this.Oooo000 == 0 || !o00000O()) {
            return false;
        }
        if (this.OooOoOO) {
            iO00O0OO = o00O0OOo();
            iO00O0OOo = o00O0OO();
        } else {
            iO00O0OO = o00O0OO();
            iO00O0OOo = o00O0OOo();
        }
        if (iO00O0OO == 0 && o00O0o0o() != null) {
            this.OooOooo.OooO0O0();
        } else {
            if (!this.Oooo0o) {
                return false;
            }
            int i = this.OooOoOO ? -1 : 1;
            int i2 = iO00O0OOo + 1;
            C0334OooO0Oo.OooO00o oooO00oOooO0o0 = this.OooOooo.OooO0o0(iO00O0OO, i2, i, true);
            if (oooO00oOooO0o0 == null) {
                this.Oooo0o = false;
                this.OooOooo.OooO0Oo(i2);
                return false;
            }
            C0334OooO0Oo.OooO00o oooO00oOooO0o1 = this.OooOooo.OooO0o0(iO00O0OO, oooO00oOooO0o0.OooOOoo, i * (-1), true);
            if (oooO00oOooO0o1 == null) {
                this.OooOooo.OooO0Oo(oooO00oOooO0o0.OooOOoo);
            } else {
                this.OooOooo.OooO0Oo(oooO00oOooO0o1.OooOOoo + 1);
            }
        }
        o000Oooo();
        o000OooO();
        return true;
    }

    public final C0334OooO0Oo.OooO00o o00O00O(int i) {
        C0334OooO0Oo.OooO00o oooO00o = new C0334OooO0Oo.OooO00o();
        oooO00o.OooOo0 = new int[this.OooOOoo];
        for (int i2 = 0; i2 < this.OooOOoo; i2++) {
            oooO00o.OooOo0[i2] = i - this.OooOo00[i2].OooOOo0(i);
        }
        return oooO00o;
    }

    public final void o00O00OO() {
        this.OooOo0 = OooOo00.OooO0O0(this, this.OooOo0o);
        this.OooOo0O = OooOo00.OooO0O0(this, 1 - this.OooOo0o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final int o00O00Oo(RecyclerView.OooOo oooOo, OooOOO oooOOO, RecyclerView.C0330OooOooO c0330OooOooO) {
        int i;
        int iO00O0Oo0;
        OooO0o oooO0oO00O0Ooo;
        int iOooO0o0;
        int i2;
        int iOooO0o1;
        int iOooO0o2;
        int i3;
        int i4;
        ?? r9 = 0;
        this.OooOoo0.set(0, this.OooOOoo, true);
        if (this.OooOoO0.OooO) {
            i = oooOOO.OooO0o0 == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i = oooOOO.OooO0o0 == 1 ? oooOOO.OooO0oO + oooOOO.OooO0O0 : oooOOO.OooO0o - oooOOO.OooO0O0;
        }
        o00OO(oooOOO.OooO0o0, i);
        int iOooO = this.OooOoOO ? this.OooOo0.OooO() : this.OooOo0.OooOOO();
        boolean z = false;
        while (oooOOO.OooO00o(c0330OooOooO) && (this.OooOoO0.OooO || !this.OooOoo0.isEmpty())) {
            View viewOooO0O0 = oooOOO.OooO0O0(oooOo);
            OooO0OO oooO0OO = (OooO0OO) viewOooO0O0.getLayoutParams();
            int iOooO0Oo = oooO0OO.OooO0Oo();
            int iOooO0oO = this.OooOooo.OooO0oO(iOooO0Oo);
            boolean z2 = iOooO0oO == -1;
            if (z2) {
                oooO0oO00O0Ooo = oooO0OO.OooO0o ? this.OooOo00[r9] : o00O0Ooo(oooOOO);
                this.OooOooo.OooOOO(iOooO0Oo, oooO0oO00O0Ooo);
            } else {
                oooO0oO00O0Ooo = this.OooOo00[iOooO0oO];
            }
            OooO0o oooO0o = oooO0oO00O0Ooo;
            oooO0OO.OooO0o0 = oooO0o;
            if (oooOOO.OooO0o0 == 1) {
                OooOO0(viewOooO0O0);
            } else {
                OooOO0O(viewOooO0O0, r9);
            }
            o00O0oOo(viewOooO0O0, oooO0OO, r9);
            if (oooOOO.OooO0o0 == 1) {
                int iO00O0Oo1 = oooO0OO.OooO0o ? o00O0Oo0(iOooO) : oooO0o.OooOOo0(iOooO);
                int iOooO0o3 = this.OooOo0.OooO0o0(viewOooO0O0) + iO00O0Oo1;
                if (z2 && oooO0OO.OooO0o) {
                    C0334OooO0Oo.OooO00o oooO00oO00O00O = o00O00O(iO00O0Oo1);
                    oooO00oO00O00O.OooOo00 = -1;
                    oooO00oO00O00O.OooOOoo = iOooO0Oo;
                    this.OooOooo.OooO00o(oooO00oO00O00O);
                }
                i2 = iOooO0o3;
                iOooO0o0 = iO00O0Oo1;
            } else {
                int iO00O0OoO = oooO0OO.OooO0o ? o00O0OoO(iOooO) : oooO0o.OooOo0(iOooO);
                iOooO0o0 = iO00O0OoO - this.OooOo0.OooO0o0(viewOooO0O0);
                if (z2 && oooO0OO.OooO0o) {
                    C0334OooO0Oo.OooO00o oooO00oOOO00O = oOO00O(iO00O0OoO);
                    oooO00oOOO00O.OooOo00 = 1;
                    oooO00oOOO00O.OooOOoo = iOooO0Oo;
                    this.OooOooo.OooO00o(oooO00oOOO00O);
                }
                i2 = iO00O0OoO;
            }
            if (oooO0OO.OooO0o && oooOOO.OooO0Oo == -1) {
                if (z2) {
                    this.Oooo0o = true;
                } else {
                    if (!(oooOOO.OooO0o0 == 1 ? o000ooo() : o000oooO())) {
                        C0334OooO0Oo.OooO00o oooO00oOooO0o = this.OooOooo.OooO0o(iOooO0Oo);
                        if (oooO00oOooO0o != null) {
                            oooO00oOooO0o.OooOo0O = true;
                        }
                        this.Oooo0o = true;
                    }
                }
            }
            o000oooo(viewOooO0O0, oooO0OO, oooOOO);
            if (o00O0oO() && this.OooOo0o == 1) {
                int iOooO2 = oooO0OO.OooO0o ? this.OooOo0O.OooO() : this.OooOo0O.OooO() - (((this.OooOOoo - 1) - oooO0o.OooO0o0) * this.OooOo);
                iOooO0o2 = iOooO2;
                iOooO0o1 = iOooO2 - this.OooOo0O.OooO0o0(viewOooO0O0);
            } else {
                int iOooOOO = oooO0OO.OooO0o ? this.OooOo0O.OooOOO() : (oooO0o.OooO0o0 * this.OooOo) + this.OooOo0O.OooOOO();
                iOooO0o1 = iOooOOO;
                iOooO0o2 = this.OooOo0O.OooO0o0(viewOooO0O0) + iOooOOO;
            }
            if (this.OooOo0o == 1) {
                i3 = iOooO0o1;
                iOooO0o1 = iOooO0o0;
                i4 = iOooO0o2;
            } else {
                i3 = iOooO0o0;
                i4 = i2;
                i2 = iOooO0o2;
            }
            o0000O0(viewOooO0O0, i3, iOooO0o1, i4, i2);
            if (oooO0OO.OooO0o) {
                o00OO(this.OooOoO0.OooO0o0, i);
            } else {
                o00OOOO0(oooO0o, this.OooOoO0.OooO0o0, i);
            }
            o00OO000(oooOo, this.OooOoO0);
            if (this.OooOoO0.OooO0oo && viewOooO0O0.hasFocusable()) {
                if (oooO0OO.OooO0o) {
                    this.OooOoo0.clear();
                } else {
                    this.OooOoo0.set(oooO0o.OooO0o0, false);
                }
            }
            z = true;
            r9 = 0;
        }
        if (!z) {
            o00OO000(oooOo, this.OooOoO0);
        }
        if (this.OooOoO0.OooO0o0 == -1) {
            iO00O0Oo0 = this.OooOo0.OooOOO() - o00O0OoO(this.OooOo0.OooOOO());
        } else {
            iO00O0Oo0 = o00O0Oo0(this.OooOo0.OooO()) - this.OooOo0.OooO();
        }
        if (iO00O0Oo0 > 0) {
            return Math.min(oooOOO.OooO0O0, iO00O0Oo0);
        }
        return 0;
    }

    public final int o00O00o(int i) {
        int iO000oOoO = o000oOoO();
        for (int i2 = 0; i2 < iO000oOoO; i2++) {
            int iO0ooOoO = o0ooOoO(OoooOO0(i2));
            if (iO0ooOoO >= 0 && iO0ooOoO < i) {
                return iO0ooOoO;
            }
        }
        return 0;
    }

    public int[] o00O00o0(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.OooOOoo];
        } else if (iArr.length < this.OooOOoo) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.OooOOoo + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.OooOOoo; i++) {
            iArr[i] = this.OooOo00[i].OooO0o();
        }
        return iArr;
    }

    public View o00O00oO(boolean z) {
        int iOooOOO = this.OooOo0.OooOOO();
        int iOooO = this.OooOo0.OooO();
        View view = null;
        for (int iO000oOoO = o000oOoO() - 1; iO000oOoO >= 0; iO000oOoO--) {
            View viewOoooOO0 = OoooOO0(iO000oOoO);
            int iOooO0oO = this.OooOo0.OooO0oO(viewOoooOO0);
            int iOooO0Oo = this.OooOo0.OooO0Oo(viewOoooOO0);
            if (iOooO0Oo > iOooOOO && iOooO0oO < iOooO) {
                if (iOooO0Oo <= iOooO || !z) {
                    return viewOoooOO0;
                }
                if (view == null) {
                    view = viewOoooOO0;
                }
            }
        }
        return view;
    }

    public int[] o00O0O0(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.OooOOoo];
        } else if (iArr.length < this.OooOOoo) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.OooOOoo + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.OooOOoo; i++) {
            iArr[i] = this.OooOo00[i].OooO();
        }
        return iArr;
    }

    public int[] o00O0O00(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.OooOOoo];
        } else if (iArr.length < this.OooOOoo) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.OooOOoo + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.OooOOoo; i++) {
            iArr[i] = this.OooOo00[i].OooO0oo();
        }
        return iArr;
    }

    public final int o00O0O0O(int i) {
        for (int iO000oOoO = o000oOoO() - 1; iO000oOoO >= 0; iO000oOoO--) {
            int iO0ooOoO = o0ooOoO(OoooOO0(iO000oOoO));
            if (iO0ooOoO >= 0 && iO0ooOoO < i) {
                return iO0ooOoO;
            }
        }
        return 0;
    }

    public int[] o00O0O0o(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.OooOOoo];
        } else if (iArr.length < this.OooOOoo) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.OooOOoo + ", array size:" + iArr.length);
        }
        for (int i = 0; i < this.OooOOoo; i++) {
            iArr[i] = this.OooOo00[i].OooOO0O();
        }
        return iArr;
    }

    public int o00O0OO() {
        if (o000oOoO() == 0) {
            return 0;
        }
        return o0ooOoO(OoooOO0(0));
    }

    public final void o00O0OO0(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, boolean z) {
        int iOooO;
        int iO00O0Oo0 = o00O0Oo0(Integer.MIN_VALUE);
        if (iO00O0Oo0 != Integer.MIN_VALUE && (iOooO = this.OooOo0.OooO() - iO00O0Oo0) > 0) {
            int i = iOooO - (-o00OO0O(-iOooO, oooOo, c0330OooOooO));
            if (!z || i <= 0) {
                return;
            }
            this.OooOo0.OooOo00(i);
        }
    }

    public int o00O0OOO() {
        return this.Oooo000;
    }

    public int o00O0OOo() {
        int iO000oOoO = o000oOoO();
        if (iO000oOoO == 0) {
            return 0;
        }
        return o0ooOoO(OoooOO0(iO000oOoO - 1));
    }

    public final int o00O0Oo(int i) {
        int iOooOOo0 = this.OooOo00[0].OooOOo0(i);
        for (int i2 = 1; i2 < this.OooOOoo; i2++) {
            int iOooOOo1 = this.OooOo00[i2].OooOOo0(i);
            if (iOooOOo1 < iOooOOo0) {
                iOooOOo0 = iOooOOo1;
            }
        }
        return iOooOOo0;
    }

    public final int o00O0Oo0(int i) {
        int iOooOOo0 = this.OooOo00[0].OooOOo0(i);
        for (int i2 = 1; i2 < this.OooOOoo; i2++) {
            int iOooOOo1 = this.OooOo00[i2].OooOOo0(i);
            if (iOooOOo1 > iOooOOo0) {
                iOooOOo0 = iOooOOo1;
            }
        }
        return iOooOOo0;
    }

    public final int o00O0OoO(int i) {
        int iOooOo0 = this.OooOo00[0].OooOo0(i);
        for (int i2 = 1; i2 < this.OooOOoo; i2++) {
            int iOooOo1 = this.OooOo00[i2].OooOo0(i);
            if (iOooOo1 < iOooOo0) {
                iOooOo0 = iOooOo1;
            }
        }
        return iOooOo0;
    }

    public final OooO0o o00O0Ooo(OooOOO oooOOO) {
        int i;
        int i2;
        int i3;
        if (o00O0oo(oooOOO.OooO0o0)) {
            i2 = this.OooOOoo - 1;
            i = -1;
            i3 = -1;
        } else {
            i = this.OooOOoo;
            i2 = 0;
            i3 = 1;
        }
        OooO0o oooO0o = null;
        if (oooOOO.OooO0o0 == 1) {
            int iOooOOO = this.OooOo0.OooOOO();
            int i4 = Integer.MAX_VALUE;
            while (i2 != i) {
                OooO0o oooO0o2 = this.OooOo00[i2];
                int iOooOOo0 = oooO0o2.OooOOo0(iOooOOO);
                if (iOooOOo0 < i4) {
                    oooO0o = oooO0o2;
                    i4 = iOooOOo0;
                }
                i2 += i3;
            }
            return oooO0o;
        }
        int iOooO = this.OooOo0.OooO();
        int i5 = Integer.MIN_VALUE;
        while (i2 != i) {
            OooO0o oooO0o3 = this.OooOo00[i2];
            int iOooOo0 = oooO0o3.OooOo0(iOooO);
            if (iOooOo0 > i5) {
                oooO0o = oooO0o3;
                i5 = iOooOo0;
            }
            i2 += i3;
        }
        return oooO0o;
    }

    public void o00O0o() {
        this.OooOooo.OooO0O0();
        o000OooO();
    }

    public int o00O0o0() {
        return this.OooOOoo;
    }

    public int o00O0o00() {
        return this.OooOo0o;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void o00O0o0O(int i, int i2, int i3) {
        int i4;
        int i5;
        int iO00O0OOo;
        int iO00O0OOo2 = this.OooOoOO ? o00O0OOo() : o00O0OO();
        if (i3 == 8) {
            if (i < i2) {
                i4 = i2 + 1;
            } else {
                i4 = i + 1;
                i5 = i2;
            }
            this.OooOooo.OooO0oo(i5);
            if (i3 != 1) {
                this.OooOooo.OooOO0(i, i2);
            } else if (i3 != 2) {
                this.OooOooo.OooOO0O(i, i2);
            } else if (i3 == 8) {
                this.OooOooo.OooOO0O(i, 1);
                this.OooOooo.OooOO0(i2, 1);
            }
            if (i4 <= iO00O0OOo2) {
                return;
            }
            if (this.OooOoOO) {
                iO00O0OOo = o00O0OO();
            } else {
                iO00O0OOo = o00O0OOo();
            }
            if (i5 <= iO00O0OOo) {
                o000OooO();
            }
        }
        i4 = i + i2;
        i5 = i;
        this.OooOooo.OooO0oo(i5);
        if (i3 != 1) {
            this.OooOooo.OooOO0(i, i2);
        } else if (i3 != 2) {
            this.OooOooo.OooOO0O(i, i2);
        } else if (i3 == 8) {
            this.OooOooo.OooOO0O(i, 1);
            this.OooOooo.OooOO0(i2, 1);
        }
        if (i4 <= iO00O0OOo2) {
            return;
        }
        if (this.OooOoOO) {
            iO00O0OOo = o00O0OO();
        } else {
            iO00O0OOo = o00O0OOo();
        }
        if (i5 <= iO00O0OOo) {
            o000OooO();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    public View o00O0o0o() {
        int i;
        boolean z;
        boolean z2;
        int iO000oOoO = o000oOoO();
        int i2 = iO000oOoO - 1;
        BitSet bitSet = new BitSet(this.OooOOoo);
        bitSet.set(0, this.OooOOoo, true);
        byte b = (this.OooOo0o == 1 && o00O0oO()) ? (byte) 1 : (byte) -1;
        if (this.OooOoOO) {
            iO000oOoO = -1;
        } else {
            i2 = 0;
        }
        int i3 = i2 < iO000oOoO ? 1 : -1;
        while (i2 != iO000oOoO) {
            View viewOoooOO0 = OoooOO0(i2);
            OooO0OO oooO0OO = (OooO0OO) viewOoooOO0.getLayoutParams();
            if (bitSet.get(oooO0OO.OooO0o0.OooO0o0)) {
                if (o0O0ooO(oooO0OO.OooO0o0)) {
                    return viewOoooOO0;
                }
                bitSet.clear(oooO0OO.OooO0o0.OooO0o0);
            }
            if (!oooO0OO.OooO0o && (i = i2 + i3) != iO000oOoO) {
                View viewOoooOO1 = OoooOO0(i);
                if (this.OooOoOO) {
                    int iOooO0Oo = this.OooOo0.OooO0Oo(viewOoooOO0);
                    int iOooO0Oo2 = this.OooOo0.OooO0Oo(viewOoooOO1);
                    if (iOooO0Oo < iOooO0Oo2) {
                        return viewOoooOO0;
                    }
                    if (iOooO0Oo == iOooO0Oo2) {
                        if (oooO0OO.OooO0o0.OooO0o0 - ((OooO0OO) viewOoooOO1.getLayoutParams()).OooO0o0.OooO0o0 < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewOoooOO0;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iOooO0oO = this.OooOo0.OooO0oO(viewOoooOO0);
                    int iOooO0oO2 = this.OooOo0.OooO0oO(viewOoooOO1);
                    if (iOooO0oO > iOooO0oO2) {
                        return viewOoooOO0;
                    }
                    if (iOooO0oO == iOooO0oO2) {
                        if (oooO0OO.OooO0o0.OooO0o0 - ((OooO0OO) viewOoooOO1.getLayoutParams()).OooO0o0.OooO0o0 < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (b < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z != z2) {
                            return viewOoooOO0;
                        }
                    } else {
                        continue;
                    }
                }
            }
            i2 += i3;
        }
        return null;
    }

    public boolean o00O0oO() {
        return o00O0O() == 1;
    }

    public final void o00O0oOo(View view, OooO0OO oooO0OO, boolean z) {
        int iOoooOOO;
        int iOoooOOO2;
        if (!oooO0OO.OooO0o) {
            if (this.OooOo0o == 1) {
                iOoooOOO = RecyclerView.AbstractC0317OooOOOo.OoooOOO(this.OooOo, o000000O(), 0, ((ViewGroup.MarginLayoutParams) oooO0OO).width, false);
            } else {
                iOoooOOO = RecyclerView.AbstractC0317OooOOOo.OoooOOO(o000000(), o000000O(), o00oO0o() + o00oO0O(), ((ViewGroup.MarginLayoutParams) oooO0OO).width, true);
                iOoooOOO2 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(this.OooOo, o0OoOo0(), 0, ((ViewGroup.MarginLayoutParams) oooO0OO).height, false);
            }
            o00O0oOO(view, iOoooOOO, iOoooOOO2, z);
        }
        if (this.OooOo0o != 1) {
            o00O0oOO(view, RecyclerView.AbstractC0317OooOOOo.OoooOOO(o000000(), o000000O(), o00oO0o() + o00oO0O(), ((ViewGroup.MarginLayoutParams) oooO0OO).width, true), this.Oooo0O0, z);
            return;
        }
        iOoooOOO = this.Oooo0O0;
        iOoooOOO2 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(Ooooooo(), o0OoOo0(), o0ooOOo() + o00ooo(), ((ViewGroup.MarginLayoutParams) oooO0OO).height, true);
        o00O0oOO(view, iOoooOOO, iOoooOOO2, z);
    }

    public final boolean o00O0oo(int i) {
        if (this.OooOo0o == 0) {
            return (i == -1) != this.OooOoOO;
        }
        return ((i == -1) == this.OooOoOO) == o00O0oO();
    }

    /* JADX WARN: Code duplicated, block: B:87:0x014a  */
    public final void o00O0oo0(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, boolean z) {
        boolean z2;
        C0335OooO0o0 c0335OooO0o0;
        OooO0O0 oooO0O0 = this.Oooo0o0;
        if (!(this.Oooo0 == null && this.OooOoo == -1) && c0330OooOooO.OooO0Oo() == 0) {
            o000OOO(oooOo);
            oooO0O0.OooO0OO();
            return;
        }
        boolean z3 = (oooO0O0.OooO0o0 && this.OooOoo == -1 && this.Oooo0 == null) ? false : true;
        if (z3) {
            oooO0O0.OooO0OO();
            if (this.Oooo0 != null) {
                o000ooo0(oooO0O0);
            } else {
                o00OO0O0();
                oooO0O0.OooO0OO = this.OooOoOO;
            }
            o00OOO0O(c0330OooOooO, oooO0O0);
            oooO0O0.OooO0o0 = true;
        }
        if (this.Oooo0 == null && this.OooOoo == -1 && (oooO0O0.OooO0OO != this.Oooo00O || o00O0oO() != this.Oooo00o)) {
            this.OooOooo.OooO0O0();
            oooO0O0.OooO0Oo = true;
        }
        if (o000oOoO() > 0 && ((c0335OooO0o0 = this.Oooo0) == null || c0335OooO0o0.OooOo0 < 1)) {
            if (oooO0O0.OooO0Oo) {
                for (int i = 0; i < this.OooOOoo; i++) {
                    this.OooOo00[i].OooO0o0();
                    int i2 = oooO0O0.OooO0O0;
                    if (i2 != Integer.MIN_VALUE) {
                        this.OooOo00[i].OooOoOO(i2);
                    }
                }
            } else if (z3 || this.Oooo0o0.OooO0o == null) {
                for (int i3 = 0; i3 < this.OooOOoo; i3++) {
                    this.OooOo00[i3].OooO0O0(this.OooOoOO, oooO0O0.OooO0O0);
                }
                this.Oooo0o0.OooO0Oo(this.OooOo00);
            } else {
                for (int i4 = 0; i4 < this.OooOOoo; i4++) {
                    OooO0o oooO0o = this.OooOo00[i4];
                    oooO0o.OooO0o0();
                    oooO0o.OooOoOO(this.Oooo0o0.OooO0o[i4]);
                }
            }
        }
        OooOooo(oooOo);
        this.OooOoO0.OooO00o = false;
        this.Oooo0o = false;
        o00OOO(this.OooOo0O.OooOOOO());
        o0o0Oo(oooO0O0.OooO00o, c0330OooOooO);
        if (oooO0O0.OooO0OO) {
            o00OO0o(-1);
            o00O00Oo(oooOo, this.OooOoO0, c0330OooOooO);
            o00OO0o(1);
        } else {
            o00OO0o(1);
            o00O00Oo(oooOo, this.OooOoO0, c0330OooOooO);
            o00OO0o(-1);
        }
        OooOOO oooOOO = this.OooOoO0;
        oooOOO.OooO0OO = oooO0O0.OooO00o + oooOOO.OooO0Oo;
        o00O00Oo(oooOo, oooOOO, c0330OooOooO);
        o00OO0();
        if (o000oOoO() > 0) {
            if (this.OooOoOO) {
                o00O0OO0(oooOo, c0330OooOooO, true);
                oo0o0O0(oooOo, c0330OooOooO, false);
            } else {
                oo0o0O0(oooOo, c0330OooOooO, true);
                o00O0OO0(oooOo, c0330OooOooO, false);
            }
        }
        if (z && !c0330OooOooO.OooOO0() && this.Oooo000 != 0 && o000oOoO() > 0 && (this.Oooo0o || o00O0o0o() != null)) {
            o000Oo0O(this.Oooo);
            z2 = o00O0000();
        }
        if (c0330OooOooO.OooOO0()) {
            this.Oooo0o0.OooO0OO();
        }
        this.Oooo00O = oooO0O0.OooO0OO;
        this.Oooo00o = o00O0oO();
        if (z2) {
            this.Oooo0o0.OooO0OO();
            o00O0oo0(oooOo, c0330OooOooO, false);
        }
    }

    public void o00O0ooo(int i, RecyclerView.C0330OooOooO c0330OooOooO) {
        int iO00O0OO;
        int i2;
        if (i > 0) {
            iO00O0OO = o00O0OOo();
            i2 = 1;
        } else {
            iO00O0OO = o00O0OO();
            i2 = -1;
        }
        this.OooOoO0.OooO00o = true;
        o0o0Oo(iO00O0OO, c0330OooOooO);
        o00OO0o(i2);
        OooOOO oooOOO = this.OooOoO0;
        oooOOO.OooO0OO = iO00O0OO + oooOOO.OooO0Oo;
        oooOOO.OooO0O0 = Math.abs(i);
    }

    public final void o00OO(int i, int i2) {
        for (int i3 = 0; i3 < this.OooOOoo; i3++) {
            if (!this.OooOo00[i3].OooO00o.isEmpty()) {
                o00OOOO0(this.OooOo00[i3], i, i2);
            }
        }
    }

    public final void o00OO0() {
        if (this.OooOo0O.OooOO0o() == 1073741824) {
            return;
        }
        int iO000oOoO = o000oOoO();
        float fMax = 0.0f;
        for (int i = 0; i < iO000oOoO; i++) {
            View viewOoooOO0 = OoooOO0(i);
            float fOooO0o0 = this.OooOo0O.OooO0o0(viewOoooOO0);
            if (fOooO0o0 >= fMax) {
                if (((OooO0OO) viewOoooOO0.getLayoutParams()).OooOO0O()) {
                    fOooO0o0 = (fOooO0o0 * 1.0f) / this.OooOOoo;
                }
                fMax = Math.max(fMax, fOooO0o0);
            }
        }
        int i2 = this.OooOo;
        int iRound = Math.round(fMax * this.OooOOoo);
        if (this.OooOo0O.OooOO0o() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.OooOo0O.OooOOOO());
        }
        o00OOO(iRound);
        if (this.OooOo == i2) {
            return;
        }
        for (int i3 = 0; i3 < iO000oOoO; i3++) {
            View viewOoooOO1 = OoooOO0(i3);
            OooO0OO oooO0OO = (OooO0OO) viewOoooOO1.getLayoutParams();
            if (!oooO0OO.OooO0o) {
                if (o00O0oO() && this.OooOo0o == 1) {
                    int i4 = this.OooOOoo;
                    int i5 = oooO0OO.OooO0o0.OooO0o0;
                    viewOoooOO1.offsetLeftAndRight(((-((i4 - 1) - i5)) * this.OooOo) - ((-((i4 - 1) - i5)) * i2));
                } else {
                    int i6 = oooO0OO.OooO0o0.OooO0o0;
                    int i7 = this.OooOo0o;
                    int i8 = (this.OooOo * i6) - (i6 * i2);
                    if (i7 == 1) {
                        viewOoooOO1.offsetLeftAndRight(i8);
                    } else {
                        viewOoooOO1.offsetTopAndBottom(i8);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0010, code lost:
    
        if (r4.OooO0o0 == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o00OO000(RecyclerView.OooOo oooOo, OooOOO oooOOO) {
        int iMin;
        if (!oooOOO.OooO00o || oooOOO.OooO) {
            return;
        }
        if (oooOOO.OooO0O0 != 0) {
            if (oooOOO.OooO0o0 == -1) {
                int i = oooOOO.OooO0o;
                int iOo0oOO0 = i - oo0oOO0(i);
                int iMin2 = iOo0oOO0 < 0 ? oooOOO.OooO0oO : oooOOO.OooO0oO - Math.min(iOo0oOO0, oooOOO.OooO0O0);
                o00OO00O(oooOo, iMin2);
                return;
            }
            int iO00O0Oo = o00O0Oo(oooOOO.OooO0oO) - oooOOO.OooO0oO;
            if (iO00O0Oo < 0) {
                iMin = oooOOO.OooO0o;
            } else {
                iMin = Math.min(iO00O0Oo, oooOOO.OooO0O0) + oooOOO.OooO0o;
            }
            o00OO00o(oooOo, iMin);
        }
    }

    public final void o00OO00O(RecyclerView.OooOo oooOo, int i) {
        for (int iO000oOoO = o000oOoO() - 1; iO000oOoO >= 0; iO000oOoO--) {
            View viewOoooOO0 = OoooOO0(iO000oOoO);
            if (this.OooOo0.OooO0oO(viewOoooOO0) < i || this.OooOo0.OooOOo(viewOoooOO0) < i) {
                return;
            }
            OooO0OO oooO0OO = (OooO0OO) viewOoooOO0.getLayoutParams();
            if (oooO0OO.OooO0o) {
                for (int i2 = 0; i2 < this.OooOOoo; i2++) {
                    if (this.OooOo00[i2].OooO00o.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.OooOOoo; i3++) {
                    this.OooOo00[i3].OooOo();
                }
            } else if (oooO0OO.OooO0o0.OooO00o.size() == 1) {
                return;
            } else {
                oooO0OO.OooO0o0.OooOo();
            }
            o000OOoO(viewOoooOO0, oooOo);
        }
    }

    public final void o00OO00o(RecyclerView.OooOo oooOo, int i) {
        while (o000oOoO() > 0) {
            View viewOoooOO0 = OoooOO0(0);
            if (this.OooOo0.OooO0Oo(viewOoooOO0) > i || this.OooOo0.OooOOo0(viewOoooOO0) > i) {
                return;
            }
            OooO0OO oooO0OO = (OooO0OO) viewOoooOO0.getLayoutParams();
            if (oooO0OO.OooO0o) {
                for (int i2 = 0; i2 < this.OooOOoo; i2++) {
                    if (this.OooOo00[i2].OooO00o.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.OooOOoo; i3++) {
                    this.OooOo00[i3].OooOoO0();
                }
            } else if (oooO0OO.OooO0o0.OooO00o.size() == 1) {
                return;
            } else {
                oooO0OO.OooO0o0.OooOoO0();
            }
            o000OOoO(viewOoooOO0, oooOo);
        }
    }

    public int o00OO0O(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0 || i == 0) {
            return 0;
        }
        o00O0ooo(i, c0330OooOooO);
        int iO00O00Oo = o00O00Oo(oooOo, this.OooOoO0, c0330OooOooO);
        if (this.OooOoO0.OooO0O0 >= iO00O00Oo) {
            i = i < 0 ? -iO00O00Oo : iO00O00Oo;
        }
        this.OooOo0.OooOo00(-i);
        this.Oooo00O = this.OooOoOO;
        OooOOO oooOOO = this.OooOoO0;
        oooOOO.OooO0O0 = 0;
        o00OO000(oooOo, oooOOO);
        return i;
    }

    public void o00OO0OO(int i, int i2) {
        C0335OooO0o0 c0335OooO0o0 = this.Oooo0;
        if (c0335OooO0o0 != null) {
            c0335OooO0o0.OooO00o();
        }
        this.OooOoo = i;
        this.OooOooO = i2;
        o000OooO();
    }

    public final void o00OO0o(int i) {
        OooOOO oooOOO = this.OooOoO0;
        oooOOO.OooO0o0 = i;
        oooOOO.OooO0Oo = this.OooOoOO != (i == -1) ? -1 : 1;
    }

    public void o00OO0o0(int i) {
        OooOOO(null);
        if (i == this.Oooo000) {
            return;
        }
        if (i != 0 && i != 2) {
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
        this.Oooo000 = i;
        o000OooO();
    }

    public void o00OO0oO(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        OooOOO(null);
        if (i == this.OooOo0o) {
            return;
        }
        this.OooOo0o = i;
        OooOo00 oooOo00 = this.OooOo0;
        this.OooOo0 = this.OooOo0O;
        this.OooOo0O = oooOo00;
        o000OooO();
    }

    public void o00OO0oo(boolean z) {
        OooOOO(null);
        C0335OooO0o0 c0335OooO0o0 = this.Oooo0;
        if (c0335OooO0o0 != null && c0335OooO0o0.OooOoO != z) {
            c0335OooO0o0.OooOoO = z;
        }
        this.OooOoO = z;
        o000OooO();
    }

    public void o00OOO(int i) {
        this.OooOo = i / this.OooOOoo;
        this.Oooo0O0 = View.MeasureSpec.makeMeasureSpec(i, this.OooOo0O.OooOO0o());
    }

    public boolean o00OOO0(RecyclerView.C0330OooOooO c0330OooOooO, OooO0O0 oooO0O0) {
        int i;
        int iOooOOO;
        int iOooO0oO;
        if (!c0330OooOooO.OooOO0() && (i = this.OooOoo) != -1) {
            if (i >= 0 && i < c0330OooOooO.OooO0Oo()) {
                C0335OooO0o0 c0335OooO0o0 = this.Oooo0;
                if (c0335OooO0o0 == null || c0335OooO0o0.OooOOoo == -1 || c0335OooO0o0.OooOo0 < 1) {
                    View viewOooo0oo = Oooo0oo(this.OooOoo);
                    if (viewOooo0oo != null) {
                        oooO0O0.OooO00o = this.OooOoOO ? o00O0OOo() : o00O0OO();
                        if (this.OooOooO != Integer.MIN_VALUE) {
                            if (oooO0O0.OooO0OO) {
                                iOooOOO = this.OooOo0.OooO() - this.OooOooO;
                                iOooO0oO = this.OooOo0.OooO0Oo(viewOooo0oo);
                            } else {
                                iOooOOO = this.OooOo0.OooOOO() + this.OooOooO;
                                iOooO0oO = this.OooOo0.OooO0oO(viewOooo0oo);
                            }
                            oooO0O0.OooO0O0 = iOooOOO - iOooO0oO;
                            return true;
                        }
                        if (this.OooOo0.OooO0o0(viewOooo0oo) > this.OooOo0.OooOOOO()) {
                            oooO0O0.OooO0O0 = oooO0O0.OooO0OO ? this.OooOo0.OooO() : this.OooOo0.OooOOO();
                            return true;
                        }
                        int iOooO0oO2 = this.OooOo0.OooO0oO(viewOooo0oo) - this.OooOo0.OooOOO();
                        if (iOooO0oO2 < 0) {
                            oooO0O0.OooO0O0 = -iOooO0oO2;
                            return true;
                        }
                        int iOooO = this.OooOo0.OooO() - this.OooOo0.OooO0Oo(viewOooo0oo);
                        if (iOooO < 0) {
                            oooO0O0.OooO0O0 = iOooO;
                            return true;
                        }
                        oooO0O0.OooO0O0 = Integer.MIN_VALUE;
                    } else {
                        int i2 = this.OooOoo;
                        oooO0O0.OooO00o = i2;
                        int i3 = this.OooOooO;
                        if (i3 == Integer.MIN_VALUE) {
                            oooO0O0.OooO0OO = o00(i2) == 1;
                            oooO0O0.OooO00o();
                        } else {
                            oooO0O0.OooO0O0(i3);
                        }
                        oooO0O0.OooO0Oo = true;
                    }
                } else {
                    oooO0O0.OooO0O0 = Integer.MIN_VALUE;
                    oooO0O0.OooO00o = this.OooOoo;
                }
                return true;
            }
            this.OooOoo = -1;
            this.OooOooO = Integer.MIN_VALUE;
        }
        return false;
    }

    public final boolean o00OOO00(RecyclerView.C0330OooOooO c0330OooOooO, OooO0O0 oooO0O0) {
        boolean z = this.Oooo00O;
        int iOooO0Oo = c0330OooOooO.OooO0Oo();
        oooO0O0.OooO00o = z ? o00O0O0O(iOooO0Oo) : o00O00o(iOooO0Oo);
        oooO0O0.OooO0O0 = Integer.MIN_VALUE;
        return true;
    }

    public void o00OOO0O(RecyclerView.C0330OooOooO c0330OooOooO, OooO0O0 oooO0O0) {
        if (o00OOO0(c0330OooOooO, oooO0O0) || o00OOO00(c0330OooOooO, oooO0O0)) {
            return;
        }
        oooO0O0.OooO00o();
        oooO0O0.OooO00o = 0;
    }

    public final int o00OOOO(int i, int i2, int i3) {
        if (i2 == 0 && i3 == 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode) : i;
    }

    public final void o00OOOO0(OooO0o oooO0o, int i, int i2) {
        int iOooOOOO = oooO0o.OooOOOO();
        if (i == -1) {
            if (oooO0o.OooOo00() + iOooOOOO > i2) {
                return;
            }
        } else if (oooO0o.OooOOOo() - iOooOOOO < i2) {
            return;
        }
        this.OooOoo0.set(oooO0o.OooO0o0, false);
    }

    public boolean o00oOOo() {
        return this.OooOoO;
    }

    public final boolean o0O0ooO(OooO0o oooO0o) {
        if (this.OooOoOO) {
            if (oooO0o.OooOOOo() < this.OooOo0.OooO()) {
                ArrayList<View> arrayList = oooO0o.OooO00o;
                return !oooO0o.OooOOoo(arrayList.get(arrayList.size() - 1)).OooO0o;
            }
        } else if (oooO0o.OooOo00() > this.OooOo0.OooOOO()) {
            return !oooO0o.OooOOoo(oooO0o.OooO00o.get(0)).OooO0o;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    public final void o0o0Oo(int i, RecyclerView.C0330OooOooO c0330OooOooO) {
        int iOooOOOO;
        int iOooOOOO2;
        int iOooO0oO;
        OooOOO oooOOO = this.OooOoO0;
        boolean z = false;
        oooOOO.OooO0O0 = 0;
        oooOOO.OooO0OO = i;
        if (o0000O00() && (iOooO0oO = c0330OooOooO.OooO0oO()) != -1) {
            if (this.OooOoOO == (iOooO0oO < i)) {
                iOooOOOO = this.OooOo0.OooOOOO();
            } else {
                iOooOOOO2 = this.OooOo0.OooOOOO();
                iOooOOOO = 0;
            }
            if (OoooOoO()) {
                this.OooOoO0.OooO0o = this.OooOo0.OooOOO() - iOooOOOO2;
                this.OooOoO0.OooO0oO = this.OooOo0.OooO() + iOooOOOO;
            } else {
                this.OooOoO0.OooO0oO = this.OooOo0.OooO0oo() + iOooOOOO;
                this.OooOoO0.OooO0o = -iOooOOOO2;
            }
            OooOOO oooOOO2 = this.OooOoO0;
            oooOOO2.OooO0oo = false;
            oooOOO2.OooO00o = true;
            if (this.OooOo0.OooOO0o() == 0 && this.OooOo0.OooO0oo() == 0) {
                z = true;
            }
            oooOOO2.OooO = z;
        }
        iOooOOOO = 0;
        iOooOOOO2 = 0;
        if (OoooOoO()) {
            this.OooOoO0.OooO0o = this.OooOo0.OooOOO() - iOooOOOO2;
            this.OooOoO0.OooO0oO = this.OooOo0.OooO() + iOooOOOO;
        } else {
            this.OooOoO0.OooO0oO = this.OooOo0.OooO0oo() + iOooOOOO;
            this.OooOoO0.OooO0o = -iOooOOOO2;
        }
        OooOOO oooOOO3 = this.OooOoO0;
        oooOOO3.OooO0oo = false;
        oooOOO3.OooO00o = true;
        if (this.OooOo0.OooOO0o() == 0) {
            z = true;
        }
        oooOOO3.OooO = z;
    }

    public final C0334OooO0Oo.OooO00o oOO00O(int i) {
        C0334OooO0Oo.OooO00o oooO00o = new C0334OooO0Oo.OooO00o();
        oooO00o.OooOo0 = new int[this.OooOOoo];
        for (int i2 = 0; i2 < this.OooOOoo; i2++) {
            oooO00o.OooOo0[i2] = this.OooOo00[i2].OooOo0(i) - i;
        }
        return oooO00o;
    }

    public View oo00o(boolean z) {
        int iOooOOO = this.OooOo0.OooOOO();
        int iOooO = this.OooOo0.OooO();
        int iO000oOoO = o000oOoO();
        View view = null;
        for (int i = 0; i < iO000oOoO; i++) {
            View viewOoooOO0 = OoooOO0(i);
            int iOooO0oO = this.OooOo0.OooO0oO(viewOoooOO0);
            if (this.OooOo0.OooO0Oo(viewOoooOO0) > iOooOOO && iOooO0oO < iOooO) {
                if (iOooO0oO >= iOooOOO || !z) {
                    return viewOoooOO0;
                }
                if (view == null) {
                    view = viewOoooOO0;
                }
            }
        }
        return view;
    }

    public void oo0O(int i) {
        OooOOO(null);
        if (i != this.OooOOoo) {
            o00O0o();
            this.OooOOoo = i;
            this.OooOoo0 = new BitSet(this.OooOOoo);
            this.OooOo00 = new OooO0o[this.OooOOoo];
            for (int i2 = 0; i2 < this.OooOOoo; i2++) {
                this.OooOo00[i2] = new OooO0o(i2);
            }
            o000OooO();
        }
    }

    public final void oo0o0O0(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, boolean z) {
        int iOooOOO;
        int iO00O0OoO = o00O0OoO(Integer.MAX_VALUE);
        if (iO00O0OoO != Integer.MAX_VALUE && (iOooOOO = iO00O0OoO - this.OooOo0.OooOOO()) > 0) {
            int iO00OO0O = iOooOOO - o00OO0O(iOooOOO, oooOo, c0330OooOooO);
            if (!z || iO00OO0O <= 0) {
                return;
            }
            this.OooOo0.OooOo00(-iO00OO0O);
        }
    }

    public final int oo0oOO0(int i) {
        int iOooOo0 = this.OooOo00[0].OooOo0(i);
        for (int i2 = 1; i2 < this.OooOOoo; i2++) {
            int iOooOo1 = this.OooOo00[i2].OooOo0(i);
            if (iOooOo1 > iOooOo0) {
                iOooOo0 = iOooOo1;
            }
        }
        return iOooOo0;
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        RecyclerView.AbstractC0317OooOOOo.C0318OooO0Oo c0318OooO0OoO0OOO0o = RecyclerView.AbstractC0317OooOOOo.o0OOO0o(context, attributeSet, i, i2);
        o00OO0oO(c0318OooO0OoO0OOO0o.OooO00o);
        oo0O(c0318OooO0OoO0OOO0o.OooO0O0);
        o00OO0oo(c0318OooO0OoO0OOO0o.OooO0OO);
        this.OooOoO0 = new OooOOO();
        o00O00OO();
    }
}
