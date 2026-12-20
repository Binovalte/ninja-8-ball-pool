package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0310OooOooo {

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooo$OooO00o */
    public static class OooO00o implements InterfaceC0310OooOooo {
        public SparseArray<C0297OooOOo> OooO00o = new SparseArray<>();
        public int OooO0O0 = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooo$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0032OooO00o implements OooO0OO {
            public SparseIntArray OooO00o = new SparseIntArray(1);
            public SparseIntArray OooO0O0 = new SparseIntArray(1);
            public final C0297OooOOo OooO0OO;

            public C0032OooO00o(C0297OooOOo c0297OooOOo) {
                this.OooO0OO = c0297OooOOo;
            }

            @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo.OooO0OO
            public void OooO0Oo() {
                OooO00o.this.OooO0Oo(this.OooO0OO);
            }

            @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo.OooO0OO
            public int OooO0o(int i) {
                int iIndexOfKey = this.OooO00o.indexOfKey(i);
                if (iIndexOfKey > -1) {
                    return this.OooO00o.valueAt(iIndexOfKey);
                }
                int iOooO0OO = OooO00o.this.OooO0OO(this.OooO0OO);
                this.OooO00o.put(i, iOooO0OO);
                this.OooO0O0.put(iOooO0OO, i);
                return iOooO0OO;
            }

            @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo.OooO0OO
            public int OooO0o0(int i) {
                int iIndexOfKey = this.OooO0O0.indexOfKey(i);
                if (iIndexOfKey >= 0) {
                    return this.OooO0O0.valueAt(iIndexOfKey);
                }
                throw new IllegalStateException("requested global type " + i + " does not belong to the adapter:" + this.OooO0OO.OooO0OO);
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo
        @InterfaceC1485da
        public C0297OooOOo OooO00o(int i) {
            C0297OooOOo c0297OooOOo = this.OooO00o.get(i);
            if (c0297OooOOo != null) {
                return c0297OooOOo;
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i);
        }

        @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo
        @InterfaceC1485da
        public OooO0OO OooO0O0(@InterfaceC1485da C0297OooOOo c0297OooOOo) {
            return new C0032OooO00o(c0297OooOOo);
        }

        public int OooO0OO(C0297OooOOo c0297OooOOo) {
            int i = this.OooO0O0;
            this.OooO0O0 = i + 1;
            this.OooO00o.put(i, c0297OooOOo);
            return i;
        }

        public void OooO0Oo(@InterfaceC1485da C0297OooOOo c0297OooOOo) {
            for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
                if (this.OooO00o.valueAt(size) == c0297OooOOo) {
                    this.OooO00o.removeAt(size);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooo$OooO0O0 */
    public static class OooO0O0 implements InterfaceC0310OooOooo {
        public SparseArray<List<C0297OooOOo>> OooO00o = new SparseArray<>();

        /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooo$OooO0O0$OooO00o */
        public class OooO00o implements OooO0OO {
            public final C0297OooOOo OooO00o;

            public OooO00o(C0297OooOOo c0297OooOOo) {
                this.OooO00o = c0297OooOOo;
            }

            @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo.OooO0OO
            public void OooO0Oo() {
                OooO0O0.this.OooO0OO(this.OooO00o);
            }

            @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo.OooO0OO
            public int OooO0o(int i) {
                List<C0297OooOOo> arrayList = OooO0O0.this.OooO00o.get(i);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    OooO0O0.this.OooO00o.put(i, arrayList);
                }
                if (!arrayList.contains(this.OooO00o)) {
                    arrayList.add(this.OooO00o);
                }
                return i;
            }

            @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo.OooO0OO
            public int OooO0o0(int i) {
                return i;
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo
        @InterfaceC1485da
        public C0297OooOOo OooO00o(int i) {
            List<C0297OooOOo> list = this.OooO00o.get(i);
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i);
        }

        @Override // androidx.recyclerview.widget.InterfaceC0310OooOooo
        @InterfaceC1485da
        public OooO0OO OooO0O0(@InterfaceC1485da C0297OooOOo c0297OooOOo) {
            return new OooO00o(c0297OooOOo);
        }

        public void OooO0OO(@InterfaceC1485da C0297OooOOo c0297OooOOo) {
            for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
                List<C0297OooOOo> listValueAt = this.OooO00o.valueAt(size);
                if (listValueAt.remove(c0297OooOOo) && listValueAt.isEmpty()) {
                    this.OooO00o.removeAt(size);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOooo$OooO0OO */
    public interface OooO0OO {
        void OooO0Oo();

        int OooO0o(int i);

        int OooO0o0(int i);
    }

    @InterfaceC1485da
    C0297OooOOo OooO00o(int i);

    @InterfaceC1485da
    OooO0OO OooO0O0(@InterfaceC1485da C0297OooOOo c0297OooOOo);
}
