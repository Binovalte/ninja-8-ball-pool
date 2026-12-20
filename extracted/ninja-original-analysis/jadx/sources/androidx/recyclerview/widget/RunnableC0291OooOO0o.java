package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import com.ninja.engine.C5590zA;
import com.ninja.engine.InterfaceC0711Ka;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0291OooOO0o implements Runnable {
    public long OooOo0;
    public long OooOo00;
    public static final ThreadLocal<RunnableC0291OooOO0o> OooOo0o = new ThreadLocal<>();
    public static Comparator<OooO0OO> OooOo = new OooO00o();
    public ArrayList<RecyclerView> OooOOoo = new ArrayList<>();
    public ArrayList<OooO0OO> OooOo0O = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOO0o$OooO00o */
    public class OooO00o implements Comparator<OooO0OO> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(OooO0OO oooO0OO, OooO0OO oooO0OO2) {
            RecyclerView recyclerView = oooO0OO.OooO0Oo;
            if ((recyclerView == null) != (oooO0OO2.OooO0Oo == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z = oooO0OO.OooO00o;
            if (z != oooO0OO2.OooO00o) {
                return z ? -1 : 1;
            }
            int i = oooO0OO2.OooO0O0 - oooO0OO.OooO0O0;
            if (i != 0) {
                return i;
            }
            int i2 = oooO0OO.OooO0OO - oooO0OO2.OooO0OO;
            if (i2 != 0) {
                return i2;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOO0o$OooO0O0 */
    @SuppressLint({"VisibleForTests"})
    public static class OooO0O0 implements RecyclerView.AbstractC0317OooOOOo.OooO0OO {
        public int OooO00o;
        public int OooO0O0;
        public int[] OooO0OO;
        public int OooO0Oo;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo.OooO0OO
        public void OooO00o(int i, int i2) {
            if (i < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i2 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i3 = this.OooO0Oo;
            int i4 = i3 * 2;
            int[] iArr = this.OooO0OO;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.OooO0OO = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i4 >= iArr.length) {
                int[] iArr3 = new int[i3 * 4];
                this.OooO0OO = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.OooO0OO;
            iArr4[i4] = i;
            iArr4[i4 + 1] = i2;
            this.OooO0Oo++;
        }

        public void OooO0O0() {
            int[] iArr = this.OooO0OO;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.OooO0Oo = 0;
        }

        public void OooO0OO(RecyclerView recyclerView, boolean z) {
            this.OooO0Oo = 0;
            int[] iArr = this.OooO0OO;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo = recyclerView.Oooo000;
            if (recyclerView.OooOooo == null || abstractC0317OooOOOo == null || !abstractC0317OooOOOo.o0000Ooo()) {
                return;
            }
            if (z) {
                if (!recyclerView.OooOo0o.OooOOo0()) {
                    abstractC0317OooOOOo.OooOo(recyclerView.OooOooo.OooO0oO(), this);
                }
            } else if (!recyclerView.o00000OO()) {
                abstractC0317OooOOOo.OooOo0o(this.OooO00o, this.OooO0O0, recyclerView.o0Oo0oo, this);
            }
            int i = this.OooO0Oo;
            if (i > abstractC0317OooOOOo.OooOOO0) {
                abstractC0317OooOOOo.OooOOO0 = i;
                abstractC0317OooOOOo.OooOOO = z;
                recyclerView.OooOo0.OoooO00();
            }
        }

        public boolean OooO0Oo(int i) {
            if (this.OooO0OO != null) {
                int i2 = this.OooO0Oo * 2;
                for (int i3 = 0; i3 < i2; i3 += 2) {
                    if (this.OooO0OO[i3] == i) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void OooO0o0(int i, int i2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOO0o$OooO0OO */
    public static class OooO0OO {
        public boolean OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public RecyclerView OooO0Oo;
        public int OooO0o0;

        public void OooO00o() {
            this.OooO00o = false;
            this.OooO0O0 = 0;
            this.OooO0OO = 0;
            this.OooO0Oo = null;
            this.OooO0o0 = 0;
        }
    }

    public static boolean OooO0o0(RecyclerView recyclerView, int i) {
        int iOooOO0 = recyclerView.OooOo.OooOO0();
        for (int i2 = 0; i2 < iOooOO0; i2++) {
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oO0OO00O = RecyclerView.o0OO00O(recyclerView.OooOo.OooO(i2));
            if (abstractC0333Oooo00oO0OO00O.OooO0OO == i && !abstractC0333Oooo00oO0OO00O.OooOo()) {
                return true;
            }
        }
        return false;
    }

    public final RecyclerView.AbstractC0333Oooo00o OooO(RecyclerView recyclerView, int i, long j) {
        if (OooO0o0(recyclerView, i)) {
            return null;
        }
        RecyclerView.OooOo oooOo = recyclerView.OooOo0;
        try {
            recyclerView.o0000oO0();
            RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oOooo0oo = oooOo.Oooo0oo(i, false, j);
            if (abstractC0333Oooo00oOooo0oo != null) {
                if (!abstractC0333Oooo00oOooo0oo.OooOo0o() || abstractC0333Oooo00oOooo0oo.OooOo()) {
                    oooOo.OooO00o(abstractC0333Oooo00oOooo0oo, false);
                } else {
                    oooOo.Oooo00o(abstractC0333Oooo00oOooo0oo.OooO00o);
                }
            }
            return abstractC0333Oooo00oOooo0oo;
        } finally {
            recyclerView.o0000oOo(false);
        }
    }

    public void OooO00o(RecyclerView recyclerView) {
        if (RecyclerView.o0000O0 && this.OooOOoo.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.OooOOoo.add(recyclerView);
    }

    public final void OooO0O0() {
        OooO0OO oooO0OO;
        int size = this.OooOOoo.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView = this.OooOOoo.get(i2);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.o0OOO0o.OooO0OO(recyclerView, false);
                i += recyclerView.o0OOO0o.OooO0Oo;
            }
        }
        this.OooOo0O.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView2 = this.OooOOoo.get(i4);
            if (recyclerView2.getWindowVisibility() == 0) {
                OooO0O0 oooO0O0 = recyclerView2.o0OOO0o;
                int iAbs = Math.abs(oooO0O0.OooO00o) + Math.abs(oooO0O0.OooO0O0);
                for (int i5 = 0; i5 < oooO0O0.OooO0Oo * 2; i5 += 2) {
                    if (i3 >= this.OooOo0O.size()) {
                        oooO0OO = new OooO0OO();
                        this.OooOo0O.add(oooO0OO);
                    } else {
                        oooO0OO = this.OooOo0O.get(i3);
                    }
                    int[] iArr = oooO0O0.OooO0OO;
                    int i6 = iArr[i5 + 1];
                    oooO0OO.OooO00o = i6 <= iAbs;
                    oooO0OO.OooO0O0 = iAbs;
                    oooO0OO.OooO0OO = i6;
                    oooO0OO.OooO0Oo = recyclerView2;
                    oooO0OO.OooO0o0 = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(this.OooOo0O, OooOo);
    }

    public final void OooO0OO(OooO0OO oooO0OO, long j) {
        RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00oOooO = OooO(oooO0OO.OooO0Oo, oooO0OO.OooO0o0, oooO0OO.OooO00o ? Long.MAX_VALUE : j);
        if (abstractC0333Oooo00oOooO == null || abstractC0333Oooo00oOooO.OooO0O0 == null || !abstractC0333Oooo00oOooO.OooOo0o() || abstractC0333Oooo00oOooO.OooOo()) {
            return;
        }
        OooO0oo(abstractC0333Oooo00oOooO.OooO0O0.get(), j);
    }

    public final void OooO0Oo(long j) {
        for (int i = 0; i < this.OooOo0O.size(); i++) {
            OooO0OO oooO0OO = this.OooOo0O.get(i);
            if (oooO0OO.OooO0Oo == null) {
                return;
            }
            OooO0OO(oooO0OO, j);
            oooO0OO.OooO00o();
        }
    }

    public void OooO0o(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.o0000O0 && !this.OooOOoo.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.OooOo00 == 0) {
                this.OooOo00 = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.o0OOO0o.OooO0o0(i, i2);
    }

    public void OooO0oO(long j) {
        OooO0O0();
        OooO0Oo(j);
    }

    public final void OooO0oo(@InterfaceC0711Ka RecyclerView recyclerView, long j) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.OoooOOo && recyclerView.OooOo.OooOO0() != 0) {
            recyclerView.o000OO0O();
        }
        OooO0O0 oooO0O0 = recyclerView.o0OOO0o;
        oooO0O0.OooO0OO(recyclerView, true);
        if (oooO0O0.OooO0Oo != 0) {
            try {
                C5590zA.OooO0O0(RecyclerView.o000OO0O);
                recyclerView.o0Oo0oo.OooOO0O(recyclerView.OooOooo);
                for (int i = 0; i < oooO0O0.OooO0Oo * 2; i += 2) {
                    OooO(recyclerView, oooO0O0.OooO0OO[i], j);
                }
                C5590zA.OooO0Oo();
            } catch (Throwable th) {
                C5590zA.OooO0Oo();
                throw th;
            }
        }
    }

    public void OooOO0(RecyclerView recyclerView) {
        boolean zRemove = this.OooOOoo.remove(recyclerView);
        if (RecyclerView.o0000O0 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C5590zA.OooO0O0(RecyclerView.o000O0Oo);
            if (!this.OooOOoo.isEmpty()) {
                int size = this.OooOOoo.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    RecyclerView recyclerView = this.OooOOoo.get(i);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    OooO0oO(TimeUnit.MILLISECONDS.toNanos(jMax) + this.OooOo0);
                }
            }
        } finally {
            this.OooOo00 = 0L;
            C5590zA.OooO0Oo();
        }
    }
}
