package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.InterfaceC1485da;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public static final boolean OoooOOo = false;
    public static final String OoooOo0 = "GridLayoutManager";
    public static final int OoooOoO = -1;
    public int Oooo;
    public boolean Oooo0oo;
    public final SparseIntArray OoooO;
    public View[] OoooO0;
    public int[] OoooO00;
    public final SparseIntArray OoooO0O;
    public OooO0OO OoooOO0;
    public boolean OoooOOO;
    public final Rect o000oOoO;

    public static final class OooO00o extends OooO0OO {
        @Override // androidx.recyclerview.widget.GridLayoutManager.OooO0OO
        public int OooO0o(int i) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.OooO0OO
        public int OooO0o0(int i, int i2) {
            return i % i2;
        }
    }

    public static class OooO0O0 extends RecyclerView.C0320OooOOo0 {
        public static final int OooO0oO = -1;
        public int OooO0o;
        public int OooO0o0;

        public OooO0O0(int i, int i2) {
            super(i, i2);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public int OooOO0() {
            return this.OooO0o0;
        }

        public int OooOO0O() {
            return this.OooO0o;
        }

        public OooO0O0(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public OooO0O0(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public OooO0O0(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public OooO0O0(RecyclerView.C0320OooOOo0 c0320OooOOo0) {
            super(c0320OooOOo0);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }
    }

    public static abstract class OooO0OO {
        public final SparseIntArray OooO00o = new SparseIntArray();
        public final SparseIntArray OooO0O0 = new SparseIntArray();
        public boolean OooO0OO = false;
        public boolean OooO0Oo = false;

        public static int OooO00o(SparseIntArray sparseIntArray, int i) {
            int size = sparseIntArray.size() - 1;
            int i2 = 0;
            while (i2 <= size) {
                int i3 = (i2 + size) >>> 1;
                if (sparseIntArray.keyAt(i3) < i) {
                    i2 = i3 + 1;
                } else {
                    size = i3 - 1;
                }
            }
            int i4 = i2 - 1;
            if (i4 < 0 || i4 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i4);
        }

        public boolean OooO() {
            return this.OooO0Oo;
        }

        public int OooO0O0(int i, int i2) {
            if (!this.OooO0Oo) {
                return OooO0Oo(i, i2);
            }
            int i3 = this.OooO0O0.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iOooO0Oo = OooO0Oo(i, i2);
            this.OooO0O0.put(i, iOooO0Oo);
            return iOooO0Oo;
        }

        public int OooO0OO(int i, int i2) {
            if (!this.OooO0OO) {
                return OooO0o0(i, i2);
            }
            int i3 = this.OooO00o.get(i, -1);
            if (i3 != -1) {
                return i3;
            }
            int iOooO0o0 = OooO0o0(i, i2);
            this.OooO00o.put(i, iOooO0o0);
            return iOooO0o0;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0035  */
        /* JADX WARN: Code duplicated, block: B:16:0x0039 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x003b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0044  */
        /* JADX WARN: Code duplicated, block: B:26:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
        public int OooO0Oo(int i, int i2) {
            int i3;
            int iOooO0OO;
            int i4;
            int iOooO0o;
            int iOooO0o2;
            int iOooO00o;
            if (this.OooO0Oo && (iOooO00o = OooO00o(this.OooO0O0, i)) != -1) {
                i4 = this.OooO0O0.get(iOooO00o);
                i3 = iOooO00o + 1;
                iOooO0OO = OooO0OO(iOooO00o, i2) + OooO0o(iOooO00o);
                i4 = iOooO0OO == i2 ? i4 + 1 : 0;
                iOooO0o = OooO0o(i);
                while (i3 < i) {
                    iOooO0o2 = OooO0o(i3);
                    iOooO0OO += iOooO0o2;
                    if (iOooO0OO == i2) {
                        i4++;
                        iOooO0OO = 0;
                    } else if (iOooO0OO > i2) {
                        i4++;
                        iOooO0OO = iOooO0o2;
                    }
                    i3++;
                }
                if (iOooO0OO + iOooO0o > i2) {
                    return i4 + 1;
                }
                return i4;
            }
            i3 = 0;
            iOooO0OO = 0;
            iOooO0o = OooO0o(i);
            while (i3 < i) {
                iOooO0o2 = OooO0o(i3);
                iOooO0OO += iOooO0o2;
                if (iOooO0OO == i2) {
                    i4++;
                    iOooO0OO = 0;
                } else if (iOooO0OO > i2) {
                    i4++;
                    iOooO0OO = iOooO0o2;
                }
                i3++;
            }
            if (iOooO0OO + iOooO0o > i2) {
                return i4 + 1;
            }
            return i4;
        }

        public abstract int OooO0o(int i);

        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:15:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public int OooO0o0(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.OooO0o(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.OooO0OO
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.OooO00o
                int r2 = OooO00o(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.OooO00o
                int r3 = r3.get(r2)
                int r4 = r5.OooO0o(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = 0
                r3 = 0
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.OooO0o(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = 0
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.OooO0OO.OooO0o0(int, int):int");
        }

        public void OooO0oO() {
            this.OooO0O0.clear();
        }

        public void OooO0oo() {
            this.OooO00o.clear();
        }

        public boolean OooOO0() {
            return this.OooO0OO;
        }

        public void OooOO0O(boolean z) {
            if (!z) {
                this.OooO0O0.clear();
            }
            this.OooO0Oo = z;
        }

        public void OooOO0o(boolean z) {
            if (!z) {
                this.OooO0O0.clear();
            }
            this.OooO0OO = z;
        }
    }

    public GridLayoutManager(Context context, int i) {
        super(context);
        this.Oooo0oo = false;
        this.Oooo = -1;
        this.OoooO0O = new SparseIntArray();
        this.OoooO = new SparseIntArray();
        this.OoooOO0 = new OooO00o();
        this.o000oOoO = new Rect();
        o00Oo0O0(i);
    }

    public static int[] o0o0Oo(int[] iArr, int i, int i2) {
        int i3;
        if (iArr == null || iArr.length != i + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i2 / i;
        int i6 = i2 % i;
        int i7 = 0;
        for (int i8 = 1; i8 <= i; i8++) {
            i4 += i6;
            if (i4 <= 0 || i - i4 >= i6) {
                i3 = i5;
            } else {
                i3 = i5 + 1;
                i4 -= i;
            }
            i7 += i3;
            iArr[i8] = i7;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOo0(RecyclerView.C0320OooOOo0 c0320OooOOo0) {
        return c0320OooOOo0 instanceof OooO0O0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OoooOOO ? o00OOOO0(c0330OooOooO) : super.OooOoO(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoOO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OoooOOO ? o00OOOO(c0330OooOooO) : super.OooOoOO(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoo(RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OoooOOO ? o00OOOO0(c0330OooOooO) : super.OooOoo(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOooO(RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OoooOOO ? o00OOOO(c0330OooOooO) : super.OooOooO(c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 Oooo() {
        return this.OooOOoo == 0 ? new OooO0O0(-2, -1) : new OooO0O0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 OoooO0(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new OooO0O0((ViewGroup.MarginLayoutParams) layoutParams) : new OooO0O0(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 OoooO00(Context context, AttributeSet attributeSet) {
        return new OooO0O0(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OoooOoo(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (this.OooOOoo == 1) {
            return this.Oooo;
        }
        if (c0330OooOooO.OooO0Oo() < 1) {
            return 0;
        }
        return o00OOOoO(oooOo, c0330OooOooO, c0330OooOooO.OooO0Oo() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000(RecyclerView recyclerView) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000o(@InterfaceC1485da RecyclerView.OooOo oooOo, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
        super.o0000o(oooOo, c0330OooOooO, c2247o0000OOO);
        c2247o0000OOO.o0000oOO(GridView.class.getName());
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View o0000o0(View view, int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        int iO000oOoO;
        int iO000oOoO2;
        int i2;
        View view2;
        View view3;
        int i3;
        int i4;
        int i5;
        int i6;
        RecyclerView.OooOo oooOo2 = oooOo;
        RecyclerView.C0330OooOooO c0330OooOooO2 = c0330OooOooO;
        View viewOooo0oO = Oooo0oO(view);
        View view4 = null;
        if (viewOooo0oO == null) {
            return null;
        }
        OooO0O0 oooO0O0 = (OooO0O0) viewOooo0oO.getLayoutParams();
        int i7 = oooO0O0.OooO0o0;
        int i8 = oooO0O0.OooO0o + i7;
        if (super.o0000o0(view, i, oooOo, c0330OooOooO) == null) {
            return null;
        }
        if ((o00(i) == 1) != this.OooOo) {
            iO000oOoO2 = o000oOoO() - 1;
            iO000oOoO = -1;
            i2 = -1;
        } else {
            iO000oOoO = o000oOoO();
            iO000oOoO2 = 0;
            i2 = 1;
        }
        boolean z = this.OooOOoo == 1 && o00O0Oo();
        int iO00OOOoO = o00OOOoO(oooOo2, c0330OooOooO2, iO000oOoO2);
        int i9 = iO000oOoO2;
        int iMin = 0;
        int i10 = -1;
        int i11 = -1;
        int iMin2 = 0;
        View view5 = null;
        while (i9 != iO000oOoO) {
            int iO00OOOoO2 = o00OOOoO(oooOo2, c0330OooOooO2, i9);
            View viewOoooOO0 = OoooOO0(i9);
            if (viewOoooOO0 == viewOooo0oO) {
                break;
            }
            if (!viewOoooOO0.hasFocusable() || iO00OOOoO2 == iO00OOOoO) {
                OooO0O0 oooO0O1 = (OooO0O0) viewOoooOO0.getLayoutParams();
                int i12 = oooO0O1.OooO0o0;
                view2 = viewOooo0oO;
                int i13 = oooO0O1.OooO0o + i12;
                if (viewOoooOO0.hasFocusable() && i12 == i7 && i13 == i8) {
                    return viewOoooOO0;
                }
                if (!(viewOoooOO0.hasFocusable() && view4 == null) && (viewOoooOO0.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i13, i8) - Math.max(i12, i7);
                    if (!viewOoooOO0.hasFocusable()) {
                        if (view4 == null) {
                            i3 = iMin;
                            i4 = iO000oOoO;
                            if (o0000oo(viewOoooOO0, false, true)) {
                                i5 = iMin2;
                                if (iMin3 > i5) {
                                    i6 = i11;
                                } else if (iMin3 == i5) {
                                    i6 = i11;
                                    if (z == (i12 > i6)) {
                                    }
                                    i9 += i2;
                                    oooOo2 = oooOo;
                                    c0330OooOooO2 = c0330OooOooO;
                                    viewOooo0oO = view2;
                                    iO000oOoO = i4;
                                } else {
                                    i6 = i11;
                                }
                                if (viewOoooOO0.hasFocusable()) {
                                    i10 = oooO0O1.OooO0o0;
                                    i11 = i6;
                                    iMin2 = i5;
                                    view5 = view3;
                                    view4 = viewOoooOO0;
                                    iMin = Math.min(i13, i8) - Math.max(i12, i7);
                                } else {
                                    int i14 = oooO0O1.OooO0o0;
                                    iMin2 = Math.min(i13, i8) - Math.max(i12, i7);
                                    i11 = i14;
                                    iMin = i3;
                                    view5 = viewOoooOO0;
                                }
                                i9 += i2;
                                oooOo2 = oooOo;
                                c0330OooOooO2 = c0330OooOooO;
                                viewOooo0oO = view2;
                                iO000oOoO = i4;
                            }
                            i11 = i6;
                            iMin2 = i5;
                            iMin = i3;
                            view5 = view3;
                            i9 += i2;
                            oooOo2 = oooOo;
                            c0330OooOooO2 = c0330OooOooO;
                            viewOooo0oO = view2;
                            iO000oOoO = i4;
                        }
                        i6 = i11;
                        i5 = iMin2;
                        i11 = i6;
                        iMin2 = i5;
                        iMin = i3;
                        view5 = view3;
                        i9 += i2;
                        oooOo2 = oooOo;
                        c0330OooOooO2 = c0330OooOooO;
                        viewOooo0oO = view2;
                        iO000oOoO = i4;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                i3 = iMin;
                i4 = iO000oOoO;
                i6 = i11;
                i5 = iMin2;
                if (viewOoooOO0.hasFocusable()) {
                    i10 = oooO0O1.OooO0o0;
                    i11 = i6;
                    iMin2 = i5;
                    view5 = view3;
                    view4 = viewOoooOO0;
                    iMin = Math.min(i13, i8) - Math.max(i12, i7);
                } else {
                    int i15 = oooO0O1.OooO0o0;
                    iMin2 = Math.min(i13, i8) - Math.max(i12, i7);
                    i11 = i15;
                    iMin = i3;
                    view5 = viewOoooOO0;
                }
                i9 += i2;
                oooOo2 = oooOo;
                c0330OooOooO2 = c0330OooOooO;
                viewOooo0oO = view2;
                iO000oOoO = i4;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewOooo0oO;
                view3 = view5;
            }
            i3 = iMin;
            i4 = iO000oOoO;
            i6 = i11;
            i5 = iMin2;
            i11 = i6;
            iMin2 = i5;
            iMin = i3;
            view5 = view3;
            i9 += i2;
            oooOo2 = oooOo;
            c0330OooOooO2 = c0330OooOooO;
            viewOooo0oO = view2;
            iO000oOoO = i4;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000oOo(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, View view, C2247o0000OOO c2247o0000OOO) {
        int iOooOO0;
        int iOooOO0O;
        boolean z;
        boolean z2;
        int iOooOO0O2;
        int iOooOO1;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof OooO0O0)) {
            super.o0000oOO(view, c2247o0000OOO);
            return;
        }
        OooO0O0 oooO0O0 = (OooO0O0) layoutParams;
        int iO00OOOoO = o00OOOoO(oooOo, c0330OooOooO, oooO0O0.OooO0Oo());
        if (this.OooOOoo == 0) {
            iOooOO1 = oooO0O0.OooOO0();
            iOooOO0O2 = oooO0O0.OooOO0O();
            z = false;
            z2 = false;
            iOooOO0O = 1;
            iOooOO0 = iO00OOOoO;
        } else {
            iOooOO0 = oooO0O0.OooOO0();
            iOooOO0O = oooO0O0.OooOO0O();
            z = false;
            z2 = false;
            iOooOO0O2 = 1;
            iOooOO1 = iO00OOOoO;
        }
        c2247o0000OOO.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(iOooOO1, iOooOO0O2, iOooOO0, iOooOO0O, z, z2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000ooO(RecyclerView recyclerView, int i, int i2) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O000(RecyclerView recyclerView, int i, int i2, int i3) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O0O(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (c0330OooOooO.OooOO0()) {
            o00OOO0();
        }
        super.o000O0O(oooOo, c0330OooOooO);
        o00OOO();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000Oo0(RecyclerView.C0330OooOooO c0330OooOooO) {
        super.o000Oo0(c0330OooOooO);
        this.Oooo0oo = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000OoO(RecyclerView recyclerView, int i, int i2) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000Ooo(RecyclerView recyclerView, int i, int i2, Object obj) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        o00Oo0o0();
        oOooo0o();
        return super.o000o00(i, oooOo, c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00o(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        o00Oo0o0();
        oOooo0o();
        return super.o000o00o(i, oooOo, c0330OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000o0o0(Rect rect, int i, int i2) {
        int iOooOo0O;
        int iOooOo0O2;
        if (this.OoooO00 == null) {
            super.o000o0o0(rect, i, i2);
        }
        int iO00oO0o = o00oO0o() + o00oO0O();
        int iO0ooOOo = o0ooOOo() + o00ooo();
        if (this.OooOOoo == 1) {
            iOooOo0O2 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i2, rect.height() + iO0ooOOo, o00Ooo());
            int[] iArr = this.OoooO00;
            iOooOo0O = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i, iArr[iArr.length - 1] + iO00oO0o, o00o0O());
        } else {
            iOooOo0O = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i, rect.width() + iO00oO0o, o00o0O());
            int[] iArr2 = this.OoooO00;
            iOooOo0O2 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(i2, iArr2[iArr2.length - 1] + iO0ooOOo, o00Ooo());
        }
        o000o0Oo(iOooOo0O, iOooOo0O2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o000ooO() {
        return this.OooOooO == null && !this.Oooo0oo;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o000ooo0(RecyclerView.C0330OooOooO c0330OooOooO, LinearLayoutManager.OooO0OO oooO0OO, RecyclerView.AbstractC0317OooOOOo.OooO0OO oooO0OO2) {
        int iOooO0o = this.Oooo;
        for (int i = 0; i < this.Oooo && oooO0OO.OooO0OO(c0330OooOooO) && iOooO0o > 0; i++) {
            int i2 = oooO0OO.OooO0Oo;
            oooO0OO2.OooO00o(i2, Math.max(0, oooO0OO.OooO0oO));
            iOooO0o -= this.OoooOO0.OooO0o(i2);
            oooO0OO.OooO0Oo += oooO0OO.OooO0o0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View o00O0O00(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, boolean z, boolean z2) {
        int i;
        int iO000oOoO;
        int iO000oOoO2 = o000oOoO();
        int i2 = 1;
        if (z2) {
            iO000oOoO = o000oOoO() - 1;
            i = -1;
            i2 = -1;
        } else {
            i = iO000oOoO2;
            iO000oOoO = 0;
        }
        int iOooO0Oo = c0330OooOooO.OooO0Oo();
        o0O0ooO();
        int iOooOOO = this.OooOo0.OooOOO();
        int iOooO = this.OooOo0.OooO();
        View view = null;
        View view2 = null;
        while (iO000oOoO != i) {
            View viewOoooOO0 = OoooOO0(iO000oOoO);
            int iO0ooOoO = o0ooOoO(viewOoooOO0);
            if (iO0ooOoO >= 0 && iO0ooOoO < iOooO0Oo && o00OOoo(oooOo, c0330OooOooO, iO0ooOoO) == 0) {
                if (((RecyclerView.C0320OooOOo0) viewOoooOO0.getLayoutParams()).OooO0oO()) {
                    if (view2 == null) {
                        view2 = viewOoooOO0;
                    }
                } else {
                    if (this.OooOo0.OooO0oO(viewOoooOO0) < iOooO && this.OooOo0.OooO0Oo(viewOoooOO0) >= iOooOOO) {
                        return viewOoooOO0;
                    }
                    if (view == null) {
                        view = viewOoooOO0;
                    }
                }
            }
            iO000oOoO += i2;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o00O0Ooo(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, LinearLayoutManager.OooO0OO oooO0OO, LinearLayoutManager.OooO0O0 oooO0O0) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iOooO0o;
        int i6;
        int iOooO0o2;
        int iOooO0o3;
        int i7;
        int iOoooOOO;
        int iOoooOOO2;
        View viewOooO0o0;
        int iOooOOO0 = this.OooOo0.OooOOO0();
        boolean z = iOooOOO0 != 1073741824;
        int i8 = o000oOoO() > 0 ? this.OoooO00[this.Oooo] : 0;
        if (z) {
            o00Oo0o0();
        }
        boolean z2 = oooO0OO.OooO0o0 == 1;
        int iO00OOoo = this.Oooo;
        if (!z2) {
            iO00OOoo = o00OOoo(oooOo, c0330OooOooO, oooO0OO.OooO0Oo) + o00OOooO(oooOo, c0330OooOooO, oooO0OO.OooO0Oo);
        }
        int i9 = 0;
        while (i9 < this.Oooo && oooO0OO.OooO0OO(c0330OooOooO) && iO00OOoo > 0) {
            int i10 = oooO0OO.OooO0Oo;
            int iO00OOooO = o00OOooO(oooOo, c0330OooOooO, i10);
            if (iO00OOooO > this.Oooo) {
                throw new IllegalArgumentException("Item at position " + i10 + " requires " + iO00OOooO + " spans but GridLayoutManager has only " + this.Oooo + " spans.");
            }
            iO00OOoo -= iO00OOooO;
            if (iO00OOoo < 0 || (viewOooO0o0 = oooO0OO.OooO0o0(oooOo)) == null) {
                break;
            }
            this.OoooO0[i9] = viewOooO0o0;
            i9++;
        }
        if (i9 == 0) {
            oooO0O0.OooO0O0 = true;
            return;
        }
        o00OOO00(oooOo, c0330OooOooO, i9, z2);
        float f = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            View view = this.OoooO0[i12];
            if (oooO0OO.OooOO0o == null) {
                if (z2) {
                    OooOO0(view);
                } else {
                    OooOO0O(view, 0);
                }
            } else if (z2) {
                OooO0oo(view);
            } else {
                OooO(view, 0);
            }
            OooOOo(view, this.o000oOoO);
            o00Oo00(view, iOooOOO0, false);
            int iOooO0o0 = this.OooOo0.OooO0o0(view);
            if (iOooO0o0 > i11) {
                i11 = iOooO0o0;
            }
            float fOooO0o = (this.OooOo0.OooO0o(view) * 1.0f) / ((OooO0O0) view.getLayoutParams()).OooO0o;
            if (fOooO0o > f) {
                f = fOooO0o;
            }
        }
        if (z) {
            o00OoOoO(f, i8);
            i11 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                View view2 = this.OoooO0[i13];
                o00Oo00(view2, 1073741824, true);
                int iOooO0o1 = this.OooOo0.OooO0o0(view2);
                if (iOooO0o1 > i11) {
                    i11 = iOooO0o1;
                }
            }
        }
        for (int i14 = 0; i14 < i9; i14++) {
            View view3 = this.OoooO0[i14];
            if (this.OooOo0.OooO0o0(view3) != i11) {
                OooO0O0 oooO0O1 = (OooO0O0) view3.getLayoutParams();
                Rect rect = oooO0O1.OooO0O0;
                int i15 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) oooO0O1).topMargin + ((ViewGroup.MarginLayoutParams) oooO0O1).bottomMargin;
                int i16 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) oooO0O1).leftMargin + ((ViewGroup.MarginLayoutParams) oooO0O1).rightMargin;
                int iO00OOOo0 = o00OOOo0(oooO0O1.OooO0o0, oooO0O1.OooO0o);
                if (this.OooOOoo == 1) {
                    iOoooOOO2 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(iO00OOOo0, 1073741824, i16, ((ViewGroup.MarginLayoutParams) oooO0O1).width, false);
                    iOoooOOO = View.MeasureSpec.makeMeasureSpec(i11 - i15, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i16, 1073741824);
                    iOoooOOO = RecyclerView.AbstractC0317OooOOOo.OoooOOO(iO00OOOo0, 1073741824, i15, ((ViewGroup.MarginLayoutParams) oooO0O1).height, false);
                    iOoooOOO2 = iMakeMeasureSpec;
                }
                o00Oo00o(view3, iOoooOOO2, iOoooOOO, true);
            }
        }
        oooO0O0.OooO00o = i11;
        if (this.OooOOoo == 1) {
            if (oooO0OO.OooO0o == -1) {
                iOooO0o = oooO0OO.OooO0O0;
                i7 = iOooO0o - i11;
            } else {
                i7 = oooO0OO.OooO0O0;
                iOooO0o = i7 + i11;
            }
            i4 = i7;
            i5 = 0;
            i3 = 0;
        } else {
            if (oooO0OO.OooO0o == -1) {
                i2 = oooO0OO.OooO0O0;
                i = i2 - i11;
            } else {
                i = oooO0OO.OooO0O0;
                i2 = i + i11;
            }
            i3 = i;
            i4 = 0;
            i5 = i2;
            iOooO0o = 0;
        }
        int i17 = 0;
        while (i17 < i9) {
            View view4 = this.OoooO0[i17];
            OooO0O0 oooO0O2 = (OooO0O0) view4.getLayoutParams();
            if (this.OooOOoo == 1) {
                if (o00O0Oo()) {
                    int iO00oO0o = o00oO0o() + this.OoooO00[this.Oooo - oooO0O2.OooO0o0];
                    iOooO0o2 = iO00oO0o;
                    iOooO0o3 = iO00oO0o - this.OooOo0.OooO0o(view4);
                } else {
                    int iO00oO0o2 = o00oO0o() + this.OoooO00[oooO0O2.OooO0o0];
                    iOooO0o3 = iO00oO0o2;
                    iOooO0o2 = this.OooOo0.OooO0o(view4) + iO00oO0o2;
                }
                i6 = i4;
            } else {
                int iO0ooOOo = o0ooOOo() + this.OoooO00[oooO0O2.OooO0o0];
                i6 = iO0ooOOo;
                iOooO0o2 = i5;
                iOooO0o3 = i3;
                iOooO0o = this.OooOo0.OooO0o(view4) + iO0ooOOo;
            }
            o0000O0(view4, iOooO0o3, i6, iOooO0o2, iOooO0o);
            if (oooO0O2.OooO0oO() || oooO0O2.OooO0o()) {
                oooO0O0.OooO0OO = true;
            }
            oooO0O0.OooO0Oo |= view4.hasFocusable();
            i17++;
            iOooO0o = iOooO0o;
            i5 = iOooO0o2;
            i3 = iOooO0o3;
            i4 = i6;
        }
        Arrays.fill(this.OoooO0, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o00O0o0(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, LinearLayoutManager.OooO00o oooO00o, int i) {
        super.o00O0o0(oooOo, c0330OooOooO, oooO00o, i);
        o00Oo0o0();
        if (c0330OooOooO.OooO0Oo() > 0 && !c0330OooOooO.OooOO0()) {
            o00OOOOo(oooOo, c0330OooOooO, oooO00o, i);
        }
        oOooo0o();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o00OO0(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.o00OO0(false);
    }

    public final void o00OOO() {
        this.OoooO0O.clear();
        this.OoooO.clear();
    }

    public final void o00OOO0() {
        int iO000oOoO = o000oOoO();
        for (int i = 0; i < iO000oOoO; i++) {
            OooO0O0 oooO0O0 = (OooO0O0) OoooOO0(i).getLayoutParams();
            int iOooO0Oo = oooO0O0.OooO0Oo();
            this.OoooO0O.put(iOooO0Oo, oooO0O0.OooOO0O());
            this.OoooO.put(iOooO0Oo, oooO0O0.OooOO0());
        }
    }

    public final void o00OOO00(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        if (z) {
            i3 = i;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = i - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View view = this.OoooO0[i2];
            OooO0O0 oooO0O0 = (OooO0O0) view.getLayoutParams();
            int iO00OOooO = o00OOooO(oooOo, c0330OooOooO, o0ooOoO(view));
            oooO0O0.OooO0o = iO00OOooO;
            oooO0O0.OooO0o0 = i5;
            i5 += iO00OOooO;
            i2 += i4;
        }
    }

    public final void o00OOO0O(int i) {
        this.OoooO00 = o0o0Oo(this.OoooO00, this.Oooo, i);
    }

    public final int o00OOOO(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() != 0 && c0330OooOooO.OooO0Oo() != 0) {
            o0O0ooO();
            View viewO00O00O = o00O00O(!o00O0OoO(), true);
            View viewO00O00 = o00O00(!o00O0OoO(), true);
            if (viewO00O00O != null && viewO00O00 != null) {
                if (!o00O0OoO()) {
                    return this.OoooOO0.OooO0O0(c0330OooOooO.OooO0Oo() - 1, this.Oooo) + 1;
                }
                return (int) (((this.OooOo0.OooO0Oo(viewO00O00) - this.OooOo0.OooO0oO(viewO00O00O)) / ((this.OoooOO0.OooO0O0(o0ooOoO(viewO00O00), this.Oooo) - this.OoooOO0.OooO0O0(o0ooOoO(viewO00O00O), this.Oooo)) + 1)) * (this.OoooOO0.OooO0O0(c0330OooOooO.OooO0Oo() - 1, this.Oooo) + 1));
            }
        }
        return 0;
    }

    public final int o00OOOO0(RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() != 0 && c0330OooOooO.OooO0Oo() != 0) {
            o0O0ooO();
            boolean zO00O0OoO = o00O0OoO();
            View viewO00O00O = o00O00O(!zO00O0OoO, true);
            View viewO00O00 = o00O00(!zO00O0OoO, true);
            if (viewO00O00O != null && viewO00O00 != null) {
                int iOooO0O0 = this.OoooOO0.OooO0O0(o0ooOoO(viewO00O00O), this.Oooo);
                int iOooO0O1 = this.OoooOO0.OooO0O0(o0ooOoO(viewO00O00), this.Oooo);
                int iMax = this.OooOo ? Math.max(0, ((this.OoooOO0.OooO0O0(c0330OooOooO.OooO0Oo() - 1, this.Oooo) + 1) - Math.max(iOooO0O0, iOooO0O1)) - 1) : Math.max(0, Math.min(iOooO0O0, iOooO0O1));
                if (zO00O0OoO) {
                    return Math.round((iMax * (Math.abs(this.OooOo0.OooO0Oo(viewO00O00) - this.OooOo0.OooO0oO(viewO00O00O)) / ((this.OoooOO0.OooO0O0(o0ooOoO(viewO00O00), this.Oooo) - this.OoooOO0.OooO0O0(o0ooOoO(viewO00O00O), this.Oooo)) + 1))) + (this.OooOo0.OooOOO() - this.OooOo0.OooO0oO(viewO00O00O)));
                }
                return iMax;
            }
        }
        return 0;
    }

    public final void o00OOOOo(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, LinearLayoutManager.OooO00o oooO00o, int i) {
        boolean z = i == 1;
        int iO00OOoo = o00OOoo(oooOo, c0330OooOooO, oooO00o.OooO0O0);
        if (z) {
            while (iO00OOoo > 0) {
                int i2 = oooO00o.OooO0O0;
                if (i2 <= 0) {
                    return;
                }
                int i3 = i2 - 1;
                oooO00o.OooO0O0 = i3;
                iO00OOoo = o00OOoo(oooOo, c0330OooOooO, i3);
            }
            return;
        }
        int iOooO0Oo = c0330OooOooO.OooO0Oo() - 1;
        int i4 = oooO00o.OooO0O0;
        while (i4 < iOooO0Oo) {
            int i5 = i4 + 1;
            int iO00OOoo2 = o00OOoo(oooOo, c0330OooOooO, i5);
            if (iO00OOoo2 <= iO00OOoo) {
                break;
            }
            i4 = i5;
            iO00OOoo = iO00OOoo2;
        }
        oooO00o.OooO0O0 = i4;
    }

    public int o00OOOo() {
        return this.Oooo;
    }

    public int o00OOOo0(int i, int i2) {
        if (this.OooOOoo != 1 || !o00O0Oo()) {
            int[] iArr = this.OoooO00;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.OoooO00;
        int i3 = this.Oooo;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    public final int o00OOOoO(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        if (!c0330OooOooO.OooOO0()) {
            return this.OoooOO0.OooO0O0(i, this.Oooo);
        }
        int iOooO0oO = oooOo.OooO0oO(i);
        if (iOooO0oO != -1) {
            return this.OoooOO0.OooO0O0(iOooO0oO, this.Oooo);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot find span size for pre layout position. ");
        sb.append(i);
        return 0;
    }

    public final int o00OOoo(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        if (!c0330OooOooO.OooOO0()) {
            return this.OoooOO0.OooO0OO(i, this.Oooo);
        }
        int i2 = this.OoooO.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iOooO0oO = oooOo.OooO0oO(i);
        if (iOooO0oO != -1) {
            return this.OoooOO0.OooO0OO(iOooO0oO, this.Oooo);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
        sb.append(i);
        return 0;
    }

    public final int o00OOooO(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        if (!c0330OooOooO.OooOO0()) {
            return this.OoooOO0.OooO0o(i);
        }
        int i2 = this.OoooO0O.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        int iOooO0oO = oooOo.OooO0oO(i);
        if (iOooO0oO != -1) {
            return this.OoooOO0.OooO0o(iOooO0oO);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
        sb.append(i);
        return 1;
    }

    public OooO0OO o00OOooo() {
        return this.OoooOO0;
    }

    public final void o00Oo00(View view, int i, boolean z) {
        int iOoooOOO;
        int iOoooOOO2;
        OooO0O0 oooO0O0 = (OooO0O0) view.getLayoutParams();
        Rect rect = oooO0O0.OooO0O0;
        int i2 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) oooO0O0).topMargin + ((ViewGroup.MarginLayoutParams) oooO0O0).bottomMargin;
        int i3 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) oooO0O0).leftMargin + ((ViewGroup.MarginLayoutParams) oooO0O0).rightMargin;
        int iO00OOOo0 = o00OOOo0(oooO0O0.OooO0o0, oooO0O0.OooO0o);
        if (this.OooOOoo == 1) {
            iOoooOOO2 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(iO00OOOo0, i, i3, ((ViewGroup.MarginLayoutParams) oooO0O0).width, false);
            iOoooOOO = RecyclerView.AbstractC0317OooOOOo.OoooOOO(this.OooOo0.OooOOOO(), o0OoOo0(), i2, ((ViewGroup.MarginLayoutParams) oooO0O0).height, true);
        } else {
            int iOoooOOO3 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(iO00OOOo0, i, i2, ((ViewGroup.MarginLayoutParams) oooO0O0).height, false);
            int iOoooOOO4 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(this.OooOo0.OooOOOO(), o000000O(), i3, ((ViewGroup.MarginLayoutParams) oooO0O0).width, true);
            iOoooOOO = iOoooOOO3;
            iOoooOOO2 = iOoooOOO4;
        }
        o00Oo00o(view, iOoooOOO2, iOoooOOO, z);
    }

    public boolean o00Oo000() {
        return this.OoooOOO;
    }

    public final void o00Oo00o(View view, int i, int i2, boolean z) {
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        if (z ? o000oo0(view, i, i2, c0320OooOOo0) : o000oOoo(view, i, i2, c0320OooOOo0)) {
            view.measure(i, i2);
        }
    }

    public void o00Oo0O(OooO0OO oooO0OO) {
        this.OoooOO0 = oooO0OO;
    }

    public void o00Oo0O0(int i) {
        if (i == this.Oooo) {
            return;
        }
        this.Oooo0oo = true;
        if (i >= 1) {
            this.Oooo = i;
            this.OoooOO0.OooO0oo();
            o000OooO();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i);
        }
    }

    public void o00Oo0Oo(boolean z) {
        this.OoooOOO = z;
    }

    public final void o00Oo0o0() {
        int iOoooooo;
        int iO0ooOOo;
        if (o00O0OOO() == 1) {
            iOoooooo = o000000() - o00oO0O();
            iO0ooOOo = o00oO0o();
        } else {
            iOoooooo = Ooooooo() - o00ooo();
            iO0ooOOo = o0ooOOo();
        }
        o00OOO0O(iOoooooo - iO0ooOOo);
    }

    public final void o00OoOoO(float f, int i) {
        o00OOO0O(Math.max(Math.round(f * this.Oooo), i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o0OO00O(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (this.OooOOoo == 0) {
            return this.Oooo;
        }
        if (c0330OooOooO.OooO0Oo() < 1) {
            return 0;
        }
        return o00OOOoO(oooOo, c0330OooOooO, c0330OooOooO.OooO0Oo() - 1) + 1;
    }

    public final void oOooo0o() {
        View[] viewArr = this.OoooO0;
        if (viewArr == null || viewArr.length != this.Oooo) {
            this.OoooO0 = new View[this.Oooo];
        }
    }

    public GridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i2, z);
        this.Oooo0oo = false;
        this.Oooo = -1;
        this.OoooO0O = new SparseIntArray();
        this.OoooO = new SparseIntArray();
        this.OoooOO0 = new OooO00o();
        this.o000oOoO = new Rect();
        o00Oo0O0(i);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Oooo0oo = false;
        this.Oooo = -1;
        this.OoooO0O = new SparseIntArray();
        this.OoooO = new SparseIntArray();
        this.OoooOO0 = new OooO00o();
        this.o000oOoO = new Rect();
        o00Oo0O0(RecyclerView.AbstractC0317OooOOOo.o0OOO0o(context, attributeSet, i, i2).OooO0O0);
    }
}
