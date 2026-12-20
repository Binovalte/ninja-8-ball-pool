package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0299OooOOoo {
    public final OooO00o OooO00o;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOOoo$OooO00o */
    public interface OooO00o {
        void OooO00o(androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0);

        androidx.recyclerview.widget.OooO00o.OooO0O0 OooO0O0(int i, int i2, int i3, Object obj);
    }

    public C0299OooOOoo(OooO00o oooO00o) {
        this.OooO00o = oooO00o;
    }

    public final int OooO00o(List<androidx.recyclerview.widget.OooO00o.OooO0O0> list) {
        boolean z = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).OooO00o != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }

    public void OooO0O0(List<androidx.recyclerview.widget.OooO00o.OooO0O0> list) {
        while (true) {
            int iOooO00o = OooO00o(list);
            if (iOooO00o == -1) {
                return;
            } else {
                OooO0Oo(list, iOooO00o, iOooO00o + 1);
            }
        }
    }

    public final void OooO0OO(List<androidx.recyclerview.widget.OooO00o.OooO0O0> list, int i, androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0, int i2, androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O1) {
        int i3 = oooO0O0.OooO0Oo;
        int i4 = oooO0O1.OooO0O0;
        int i5 = i3 < i4 ? -1 : 0;
        int i6 = oooO0O0.OooO0O0;
        if (i6 < i4) {
            i5++;
        }
        if (i4 <= i6) {
            oooO0O0.OooO0O0 = i6 + oooO0O1.OooO0Oo;
        }
        int i7 = oooO0O1.OooO0O0;
        if (i7 <= i3) {
            oooO0O0.OooO0Oo = i3 + oooO0O1.OooO0Oo;
        }
        oooO0O1.OooO0O0 = i7 + i5;
        list.set(i, oooO0O1);
        list.set(i2, oooO0O0);
    }

    public final void OooO0Oo(List<androidx.recyclerview.widget.OooO00o.OooO0O0> list, int i, int i2) {
        androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0 = list.get(i);
        androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O1 = list.get(i2);
        int i3 = oooO0O1.OooO00o;
        if (i3 == 1) {
            OooO0OO(list, i, oooO0O0, i2, oooO0O1);
        } else if (i3 == 2) {
            OooO0o0(list, i, oooO0O0, i2, oooO0O1);
        } else {
            if (i3 != 4) {
                return;
            }
            OooO0o(list, i, oooO0O0, i2, oooO0O1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    public void OooO0o(List<androidx.recyclerview.widget.OooO00o.OooO0O0> list, int i, androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0, int i2, androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O1) {
        androidx.recyclerview.widget.OooO00o.OooO0O0 OooO0O0;
        int i3;
        int i4;
        int i5;
        int i6 = oooO0O0.OooO0Oo;
        int i7 = oooO0O1.OooO0O0;
        androidx.recyclerview.widget.OooO00o.OooO0O0 OooO0O1 = null;
        if (i6 >= i7) {
            int i8 = oooO0O1.OooO0Oo;
            if (i6 < i7 + i8) {
                oooO0O1.OooO0Oo = i8 - 1;
                OooO0O0 = this.OooO00o.OooO0O0(4, oooO0O0.OooO0O0, 1, oooO0O1.OooO0OO);
            }
            i3 = oooO0O0.OooO0O0;
            i4 = oooO0O1.OooO0O0;
            if (i3 <= i4) {
                oooO0O1.OooO0O0 = i4 + 1;
            } else {
                i5 = oooO0O1.OooO0Oo;
                if (i3 < i4 + i5) {
                    int i9 = (i4 + i5) - i3;
                    OooO0O1 = this.OooO00o.OooO0O0(4, i3 + 1, i9, oooO0O1.OooO0OO);
                    oooO0O1.OooO0Oo -= i9;
                }
            }
            list.set(i2, oooO0O0);
            if (oooO0O1.OooO0Oo > 0) {
                list.set(i, oooO0O1);
            } else {
                list.remove(i);
                this.OooO00o.OooO00o(oooO0O1);
            }
            if (OooO0O0 != null) {
                list.add(i, OooO0O0);
            }
            if (OooO0O1 != null) {
                list.add(i, OooO0O1);
            }
        }
        oooO0O1.OooO0O0 = i7 - 1;
        OooO0O0 = null;
        i3 = oooO0O0.OooO0O0;
        i4 = oooO0O1.OooO0O0;
        if (i3 <= i4) {
            oooO0O1.OooO0O0 = i4 + 1;
        } else {
            i5 = oooO0O1.OooO0Oo;
            if (i3 < i4 + i5) {
                int i10 = (i4 + i5) - i3;
                OooO0O1 = this.OooO00o.OooO0O0(4, i3 + 1, i10, oooO0O1.OooO0OO);
                oooO0O1.OooO0Oo -= i10;
            }
        }
        list.set(i2, oooO0O0);
        if (oooO0O1.OooO0Oo > 0) {
            list.set(i, oooO0O1);
        } else {
            list.remove(i);
            this.OooO00o.OooO00o(oooO0O1);
        }
        if (OooO0O0 != null) {
            list.add(i, OooO0O0);
        }
        if (OooO0O1 != null) {
            list.add(i, OooO0O1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009f A[PHI: r0
      0x009f: PHI (r0v13 int) = (r0v6 int), (r0v16 int) binds: [B:59:0x00cc, B:46:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    public void OooO0o0(List<androidx.recyclerview.widget.OooO00o.OooO0O0> list, int i, androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O0, int i2, androidx.recyclerview.widget.OooO00o.OooO0O0 oooO0O1) {
        boolean z;
        int i3;
        int i4 = oooO0O0.OooO0O0;
        int i5 = oooO0O0.OooO0Oo;
        boolean z2 = false;
        int i6 = oooO0O1.OooO0O0;
        if (i4 < i5) {
            if (i6 == i4 && oooO0O1.OooO0Oo == i5 - i4) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (i6 == i5 + 1 && oooO0O1.OooO0Oo == i4 - i5) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        int i7 = oooO0O1.OooO0O0;
        if (i5 < i7) {
            oooO0O1.OooO0O0 = i7 - 1;
        } else {
            int i8 = oooO0O1.OooO0Oo;
            if (i5 < i7 + i8) {
                oooO0O1.OooO0Oo = i8 - 1;
                oooO0O0.OooO00o = 2;
                oooO0O0.OooO0Oo = 1;
                if (oooO0O1.OooO0Oo == 0) {
                    list.remove(i2);
                    this.OooO00o.OooO00o(oooO0O1);
                    return;
                }
                return;
            }
        }
        int i9 = oooO0O0.OooO0O0;
        int i10 = oooO0O1.OooO0O0;
        androidx.recyclerview.widget.OooO00o.OooO0O0 OooO0O0 = null;
        if (i9 <= i10) {
            oooO0O1.OooO0O0 = i10 + 1;
        } else {
            int i11 = oooO0O1.OooO0Oo;
            if (i9 < i10 + i11) {
                OooO0O0 = this.OooO00o.OooO0O0(2, i9 + 1, (i10 + i11) - i9, null);
                oooO0O1.OooO0Oo = oooO0O0.OooO0O0 - oooO0O1.OooO0O0;
            }
        }
        if (z2) {
            list.set(i, oooO0O1);
            list.remove(i2);
            this.OooO00o.OooO00o(oooO0O0);
            return;
        }
        if (z) {
            if (OooO0O0 != null) {
                int i12 = oooO0O0.OooO0O0;
                if (i12 > OooO0O0.OooO0O0) {
                    oooO0O0.OooO0O0 = i12 - OooO0O0.OooO0Oo;
                }
                int i13 = oooO0O0.OooO0Oo;
                if (i13 > OooO0O0.OooO0O0) {
                    oooO0O0.OooO0Oo = i13 - OooO0O0.OooO0Oo;
                }
            }
            int i14 = oooO0O0.OooO0O0;
            if (i14 > oooO0O1.OooO0O0) {
                oooO0O0.OooO0O0 = i14 - oooO0O1.OooO0Oo;
            }
            i3 = oooO0O0.OooO0Oo;
            if (i3 > oooO0O1.OooO0O0) {
                oooO0O0.OooO0Oo = i3 - oooO0O1.OooO0Oo;
            }
        } else {
            if (OooO0O0 != null) {
                int i15 = oooO0O0.OooO0O0;
                if (i15 >= OooO0O0.OooO0O0) {
                    oooO0O0.OooO0O0 = i15 - OooO0O0.OooO0Oo;
                }
                int i16 = oooO0O0.OooO0Oo;
                if (i16 >= OooO0O0.OooO0O0) {
                    oooO0O0.OooO0Oo = i16 - OooO0O0.OooO0Oo;
                }
            }
            int i17 = oooO0O0.OooO0O0;
            if (i17 >= oooO0O1.OooO0O0) {
                oooO0O0.OooO0O0 = i17 - oooO0O1.OooO0Oo;
            }
            i3 = oooO0O0.OooO0Oo;
            if (i3 >= oooO0O1.OooO0O0) {
                oooO0O0.OooO0Oo = i3 - oooO0O1.OooO0Oo;
            }
        }
        list.set(i, oooO0O1);
        if (oooO0O0.OooO0O0 != oooO0O0.OooO0Oo) {
            list.set(i2, oooO0O0);
        } else {
            list.remove(i2);
        }
        if (OooO0O0 != null) {
            list.add(i, OooO0O0);
        }
    }
}
