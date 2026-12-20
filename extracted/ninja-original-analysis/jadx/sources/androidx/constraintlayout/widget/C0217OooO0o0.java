package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0217OooO0o0 {
    public static final int OooO = 7;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 4;
    public static final int OooO0o0 = 3;
    public static final int OooO0oO = 5;
    public static final int OooO0oo = 6;
    public static final int OooOO0 = -1;
    public static final int OooOO0O = 0;
    public static final int OooOO0o = 0;
    public static final int OooOOO = 1;
    public static final int OooOOO0 = -2;
    public static final int OooOOOO = 0;
    public ConstraintLayout.OooO0O0 OooO00o;
    public View OooO0O0;

    public C0217OooO0o0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.OooO0O0)) {
            throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
        }
        this.OooO00o = (ConstraintLayout.OooO0O0) layoutParams;
        this.OooO0O0 = view;
    }

    public C0217OooO0o0 OooO(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i == 0) {
            i5 = 0;
            i2 = 6;
            i3 = 0;
            i6 = 0;
            i4 = 7;
        } else {
            i2 = 7;
            i3 = 0;
            i4 = 6;
            i5 = i;
            i6 = i;
        }
        OooO0o(i5, i2, i3, i6, i4, 0, 0.5f);
        return this;
    }

    public C0217OooO0o0 OooO00o(int i, int i2) {
        OooOOO0(1, i, i == 0 ? 1 : 2, 0);
        OooOOO0(2, i2, i2 == 0 ? 2 : 1, 0);
        if (i != 0) {
            new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i)).OooOOO0(2, this.OooO0O0.getId(), 1, 0);
        }
        if (i2 != 0) {
            new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i2)).OooOOO0(1, this.OooO0O0.getId(), 2, 0);
        }
        return this;
    }

    public C0217OooO0o0 OooO0O0(int i, int i2) {
        OooOOO0(6, i, i == 0 ? 6 : 7, 0);
        OooOOO0(7, i2, i2 == 0 ? 7 : 6, 0);
        if (i != 0) {
            new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i)).OooOOO0(7, this.OooO0O0.getId(), 6, 0);
        }
        if (i2 != 0) {
            new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i2)).OooOOO0(6, this.OooO0O0.getId(), 7, 0);
        }
        return this;
    }

    public C0217OooO0o0 OooO0OO(int i, int i2) {
        OooOOO0(3, i, i == 0 ? 3 : 4, 0);
        OooOOO0(4, i2, i2 == 0 ? 4 : 3, 0);
        if (i != 0) {
            new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i)).OooOOO0(4, this.OooO0O0.getId(), 3, 0);
        }
        if (i2 != 0) {
            new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i2)).OooOOO0(3, this.OooO0O0.getId(), 4, 0);
        }
        return this;
    }

    public C0217OooO0o0 OooO0Oo(float f) {
        this.OooO0O0.setAlpha(f);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c A[PHI: r0 r1
      0x002c: PHI (r0v6 int) = (r0v5 int), (r0v5 int), (r0v7 int), (r0v7 int) binds: [B:10:0x0013, B:11:0x0015, B:14:0x001a, B:15:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r1v1 int) = (r1v0 int), (r1v0 int), (r1v2 int), (r1v2 int) binds: [B:10:0x0013, B:11:0x0015, B:14:0x001a, B:15:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    public C0217OooO0o0 OooO0o(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        if (i3 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        int i7 = 2;
        int i8 = 1;
        if (i2 == 1 || i2 == 2) {
            OooOOO0(i8, i, i2, i3);
            OooOOO0(i7, i4, i5, i6);
            this.OooO00o.Oooo00O = f;
        } else {
            i7 = 7;
            i8 = 6;
            if (i2 == 6 || i2 == 7) {
                OooOOO0(i8, i, i2, i3);
                OooOOO0(i7, i4, i5, i6);
                this.OooO00o.Oooo00O = f;
            } else {
                OooOOO0(3, i, i2, i3);
                OooOOO0(4, i4, i5, i6);
                this.OooO00o.Oooo00o = f;
            }
        }
        return this;
    }

    public void OooO0o0() {
    }

    public C0217OooO0o0 OooO0oO(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i == 0) {
            i5 = 0;
            i2 = 1;
            i3 = 0;
            i6 = 0;
            i4 = 2;
        } else {
            i2 = 2;
            i3 = 0;
            i4 = 1;
            i5 = i;
            i6 = i;
        }
        OooO0o(i5, i2, i3, i6, i4, 0, 0.5f);
        return this;
    }

    public C0217OooO0o0 OooO0oo(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        OooOOO0(1, i, i2, i3);
        OooOOO0(2, i4, i5, i6);
        this.OooO00o.Oooo00O = f;
        return this;
    }

    public C0217OooO0o0 OooOO0(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        OooOOO0(6, i, i2, i3);
        OooOOO0(7, i4, i5, i6);
        this.OooO00o.Oooo00O = f;
        return this;
    }

    public C0217OooO0o0 OooOO0O(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i == 0) {
            i5 = 0;
            i2 = 3;
            i3 = 0;
            i6 = 0;
            i4 = 4;
        } else {
            i2 = 4;
            i3 = 0;
            i4 = 3;
            i5 = i;
            i6 = i;
        }
        OooO0o(i5, i2, i3, i6, i4, 0, 0.5f);
        return this;
    }

    public C0217OooO0o0 OooOO0o(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        OooOOO0(3, i, i2, i3);
        OooOOO0(4, i4, i5, i6);
        this.OooO00o.Oooo00o = f;
        return this;
    }

    public C0217OooO0o0 OooOOO(int i) {
        this.OooO00o.OoooO00 = i;
        return this;
    }

    public C0217OooO0o0 OooOOO0(int i, int i2, int i3, int i4) {
        ConstraintLayout.OooO0O0 oooO0O0;
        ConstraintLayout.OooO0O0 oooO0O1;
        ConstraintLayout.OooO0O0 oooO0O2;
        switch (i) {
            case 1:
                if (i3 == 1) {
                    ConstraintLayout.OooO0O0 oooO0O3 = this.OooO00o;
                    oooO0O3.OooO0o0 = i2;
                    oooO0O3.OooO0o = -1;
                } else {
                    if (i3 != 2) {
                        throw new IllegalArgumentException("Left to " + Oooo0OO(i3) + " undefined");
                    }
                    ConstraintLayout.OooO0O0 oooO0O4 = this.OooO00o;
                    oooO0O4.OooO0o = i2;
                    oooO0O4.OooO0o0 = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.OooO00o).leftMargin = i4;
                return this;
            case 2:
                if (i3 == 1) {
                    ConstraintLayout.OooO0O0 oooO0O5 = this.OooO00o;
                    oooO0O5.OooO0oO = i2;
                    oooO0O5.OooO0oo = -1;
                } else {
                    if (i3 != 2) {
                        throw new IllegalArgumentException("right to " + Oooo0OO(i3) + " undefined");
                    }
                    ConstraintLayout.OooO0O0 oooO0O6 = this.OooO00o;
                    oooO0O6.OooO0oo = i2;
                    oooO0O6.OooO0oO = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.OooO00o).rightMargin = i4;
                return this;
            case 3:
                if (i3 == 3) {
                    oooO0O0 = this.OooO00o;
                    oooO0O0.OooO = i2;
                    oooO0O0.OooOO0 = -1;
                } else {
                    if (i3 != 4) {
                        throw new IllegalArgumentException("right to " + Oooo0OO(i3) + " undefined");
                    }
                    oooO0O0 = this.OooO00o;
                    oooO0O0.OooOO0 = i2;
                    oooO0O0.OooO = -1;
                }
                oooO0O0.OooOOO0 = -1;
                oooO0O0.OooOOO = -1;
                oooO0O0.OooOOOO = -1;
                ((ViewGroup.MarginLayoutParams) this.OooO00o).topMargin = i4;
                return this;
            case 4:
                if (i3 == 4) {
                    oooO0O1 = this.OooO00o;
                    oooO0O1.OooOO0o = i2;
                    oooO0O1.OooOO0O = -1;
                } else {
                    if (i3 != 3) {
                        throw new IllegalArgumentException("right to " + Oooo0OO(i3) + " undefined");
                    }
                    oooO0O1 = this.OooO00o;
                    oooO0O1.OooOO0O = i2;
                    oooO0O1.OooOO0o = -1;
                }
                oooO0O1.OooOOO0 = -1;
                oooO0O1.OooOOO = -1;
                oooO0O1.OooOOOO = -1;
                ((ViewGroup.MarginLayoutParams) this.OooO00o).bottomMargin = i4;
                return this;
            case 5:
                if (i3 == 5) {
                    oooO0O2 = this.OooO00o;
                    oooO0O2.OooOOO0 = i2;
                } else if (i3 == 3) {
                    oooO0O2 = this.OooO00o;
                    oooO0O2.OooOOO = i2;
                } else {
                    if (i3 != 4) {
                        throw new IllegalArgumentException("right to " + Oooo0OO(i3) + " undefined");
                    }
                    oooO0O2 = this.OooO00o;
                    oooO0O2.OooOOOO = i2;
                }
                oooO0O2.OooOO0o = -1;
                oooO0O2.OooOO0O = -1;
                oooO0O2.OooO = -1;
                oooO0O2.OooOO0 = -1;
                this.OooO00o.OooOooO = i4;
                return this;
            case 6:
                if (i3 == 6) {
                    ConstraintLayout.OooO0O0 oooO0O7 = this.OooO00o;
                    oooO0O7.OooOo00 = i2;
                    oooO0O7.OooOOoo = -1;
                } else {
                    if (i3 != 7) {
                        throw new IllegalArgumentException("right to " + Oooo0OO(i3) + " undefined");
                    }
                    ConstraintLayout.OooO0O0 oooO0O8 = this.OooO00o;
                    oooO0O8.OooOOoo = i2;
                    oooO0O8.OooOo00 = -1;
                }
                this.OooO00o.setMarginStart(i4);
                return this;
            case 7:
                if (i3 == 7) {
                    ConstraintLayout.OooO0O0 oooO0O9 = this.OooO00o;
                    oooO0O9.OooOo0O = i2;
                    oooO0O9.OooOo0 = -1;
                } else {
                    if (i3 != 6) {
                        throw new IllegalArgumentException("right to " + Oooo0OO(i3) + " undefined");
                    }
                    ConstraintLayout.OooO0O0 oooO0O10 = this.OooO00o;
                    oooO0O10.OooOo0 = i2;
                    oooO0O10.OooOo0O = -1;
                }
                this.OooO00o.setMarginEnd(i4);
                return this;
            default:
                throw new IllegalArgumentException(Oooo0OO(i) + " to " + Oooo0OO(i3) + " unknown");
        }
    }

    public C0217OooO0o0 OooOOOO(int i) {
        this.OooO00o.Oooo = i;
        return this;
    }

    public C0217OooO0o0 OooOOOo(int i) {
        ((ViewGroup.MarginLayoutParams) this.OooO00o).height = i;
        return this;
    }

    public C0217OooO0o0 OooOOo(int i) {
        this.OooO00o.OoooO = i;
        return this;
    }

    public C0217OooO0o0 OooOOo0(int i) {
        this.OooO00o.OoooOO0 = i;
        return this;
    }

    public C0217OooO0o0 OooOOoo(int i) {
        this.OooO00o.OoooO0O = i;
        return this;
    }

    public C0217OooO0o0 OooOo(int i, int i2) {
        switch (i) {
            case 1:
                this.OooO00o.OooOo0o = i2;
                return this;
            case 2:
                this.OooO00o.OooOoO0 = i2;
                return this;
            case 3:
                this.OooO00o.OooOo = i2;
                return this;
            case 4:
                this.OooO00o.OooOoO = i2;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.OooO00o.OooOoOO = i2;
                return this;
            case 7:
                this.OooO00o.OooOoo0 = i2;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public C0217OooO0o0 OooOo0(int i) {
        ((ViewGroup.MarginLayoutParams) this.OooO00o).width = i;
        return this;
    }

    public C0217OooO0o0 OooOo00(int i) {
        this.OooO00o.OoooO0 = i;
        return this;
    }

    public C0217OooO0o0 OooOo0O(String str) {
        this.OooO00o.Oooo0 = str;
        return this;
    }

    public C0217OooO0o0 OooOo0o(float f) {
        this.OooO0O0.setElevation(f);
        return this;
    }

    public C0217OooO0o0 OooOoO(int i) {
        this.OooO00o.Oooo0oO = i;
        return this;
    }

    public C0217OooO0o0 OooOoO0(float f) {
        this.OooO00o.Oooo00O = f;
        return this;
    }

    public C0217OooO0o0 OooOoOO(float f) {
        this.OooO00o.Oooo0o0 = f;
        return this;
    }

    public C0217OooO0o0 OooOoo(int i) {
        switch (i) {
            case 1:
                ConstraintLayout.OooO0O0 oooO0O0 = this.OooO00o;
                oooO0O0.OooO0o = -1;
                oooO0O0.OooO0o0 = -1;
                ((ViewGroup.MarginLayoutParams) oooO0O0).leftMargin = -1;
                oooO0O0.OooOo0o = Integer.MIN_VALUE;
                return this;
            case 2:
                ConstraintLayout.OooO0O0 oooO0O1 = this.OooO00o;
                oooO0O1.OooO0oo = -1;
                oooO0O1.OooO0oO = -1;
                ((ViewGroup.MarginLayoutParams) oooO0O1).rightMargin = -1;
                oooO0O1.OooOoO0 = Integer.MIN_VALUE;
                return this;
            case 3:
                ConstraintLayout.OooO0O0 oooO0O2 = this.OooO00o;
                oooO0O2.OooOO0 = -1;
                oooO0O2.OooO = -1;
                ((ViewGroup.MarginLayoutParams) oooO0O2).topMargin = -1;
                oooO0O2.OooOo = Integer.MIN_VALUE;
                return this;
            case 4:
                ConstraintLayout.OooO0O0 oooO0O3 = this.OooO00o;
                oooO0O3.OooOO0O = -1;
                oooO0O3.OooOO0o = -1;
                ((ViewGroup.MarginLayoutParams) oooO0O3).bottomMargin = -1;
                oooO0O3.OooOoO = Integer.MIN_VALUE;
                return this;
            case 5:
                this.OooO00o.OooOOO0 = -1;
                return this;
            case 6:
                ConstraintLayout.OooO0O0 oooO0O4 = this.OooO00o;
                oooO0O4.OooOOoo = -1;
                oooO0O4.OooOo00 = -1;
                oooO0O4.setMarginStart(-1);
                this.OooO00o.OooOoOO = Integer.MIN_VALUE;
                return this;
            case 7:
                ConstraintLayout.OooO0O0 oooO0O5 = this.OooO00o;
                oooO0O5.OooOo0 = -1;
                oooO0O5.OooOo0O = -1;
                oooO0O5.setMarginEnd(-1);
                this.OooO00o.OooOoo0 = Integer.MIN_VALUE;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public C0217OooO0o0 OooOoo0(int i, int i2) {
        switch (i) {
            case 1:
                ((ViewGroup.MarginLayoutParams) this.OooO00o).leftMargin = i2;
                return this;
            case 2:
                ((ViewGroup.MarginLayoutParams) this.OooO00o).rightMargin = i2;
                return this;
            case 3:
                ((ViewGroup.MarginLayoutParams) this.OooO00o).topMargin = i2;
                return this;
            case 4:
                ((ViewGroup.MarginLayoutParams) this.OooO00o).bottomMargin = i2;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.OooO00o.setMarginStart(i2);
                return this;
            case 7:
                this.OooO00o.setMarginEnd(i2);
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public C0217OooO0o0 OooOooO() {
        ConstraintLayout.OooO0O0 oooO0O0 = this.OooO00o;
        int i = oooO0O0.OooO0o;
        int i2 = oooO0O0.OooO0oO;
        if (i == -1 && i2 == -1) {
            int i3 = oooO0O0.OooOOoo;
            int i4 = oooO0O0.OooOo0;
            if (i3 != -1 || i4 != -1) {
                C0217OooO0o0 c0217OooO0o0 = new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i3));
                C0217OooO0o0 c0217OooO0o1 = new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i4));
                ConstraintLayout.OooO0O0 oooO0O1 = this.OooO00o;
                if (i3 != -1 && i4 != -1) {
                    c0217OooO0o0.OooOOO0(7, i4, 6, 0);
                    c0217OooO0o1.OooOOO0(6, i, 7, 0);
                } else if (i != -1 || i4 != -1) {
                    int i5 = oooO0O1.OooO0oo;
                    if (i5 != -1) {
                        c0217OooO0o0.OooOOO0(7, i5, 7, 0);
                    } else {
                        int i6 = oooO0O1.OooO0o0;
                        if (i6 != -1) {
                            c0217OooO0o1.OooOOO0(6, i6, 6, 0);
                        }
                    }
                }
            }
            OooOoo(6);
            OooOoo(7);
        } else {
            C0217OooO0o0 c0217OooO0o2 = new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i));
            C0217OooO0o0 c0217OooO0o3 = new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i2));
            ConstraintLayout.OooO0O0 oooO0O2 = this.OooO00o;
            if (i != -1 && i2 != -1) {
                c0217OooO0o2.OooOOO0(2, i2, 1, 0);
                c0217OooO0o3.OooOOO0(1, i, 2, 0);
            } else if (i != -1 || i2 != -1) {
                int i7 = oooO0O2.OooO0oo;
                if (i7 != -1) {
                    c0217OooO0o2.OooOOO0(2, i7, 2, 0);
                } else {
                    int i8 = oooO0O2.OooO0o0;
                    if (i8 != -1) {
                        c0217OooO0o3.OooOOO0(1, i8, 1, 0);
                    }
                }
            }
            OooOoo(1);
            OooOoo(2);
        }
        return this;
    }

    public C0217OooO0o0 OooOooo() {
        ConstraintLayout.OooO0O0 oooO0O0 = this.OooO00o;
        int i = oooO0O0.OooOO0;
        int i2 = oooO0O0.OooOO0O;
        if (i != -1 || i2 != -1) {
            C0217OooO0o0 c0217OooO0o0 = new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i));
            C0217OooO0o0 c0217OooO0o1 = new C0217OooO0o0(((ViewGroup) this.OooO0O0.getParent()).findViewById(i2));
            ConstraintLayout.OooO0O0 oooO0O1 = this.OooO00o;
            if (i != -1 && i2 != -1) {
                c0217OooO0o0.OooOOO0(4, i2, 3, 0);
                c0217OooO0o1.OooOOO0(3, i, 4, 0);
            } else if (i != -1 || i2 != -1) {
                int i3 = oooO0O1.OooOO0o;
                if (i3 != -1) {
                    c0217OooO0o0.OooOOO0(4, i3, 4, 0);
                } else {
                    int i4 = oooO0O1.OooO;
                    if (i4 != -1) {
                        c0217OooO0o1.OooOOO0(3, i4, 3, 0);
                    }
                }
            }
        }
        OooOoo(3);
        OooOoo(4);
        return this;
    }

    public C0217OooO0o0 Oooo(float f) {
        this.OooO0O0.setTranslationX(f);
        return this;
    }

    public C0217OooO0o0 Oooo0(float f) {
        this.OooO0O0.setScaleY(f);
        return this;
    }

    public C0217OooO0o0 Oooo000(float f) {
        this.OooO0O0.setRotation(f);
        return this;
    }

    public C0217OooO0o0 Oooo00O(float f) {
        this.OooO0O0.setRotationX(f);
        return this;
    }

    public C0217OooO0o0 Oooo00o(float f) {
        this.OooO0O0.setRotationY(f);
        return this;
    }

    public C0217OooO0o0 Oooo0O0(float f) {
        return this;
    }

    public final String Oooo0OO(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public C0217OooO0o0 Oooo0o(float f) {
        this.OooO0O0.setPivotX(f);
        return this;
    }

    public C0217OooO0o0 Oooo0o0(float f, float f2) {
        this.OooO0O0.setPivotX(f);
        this.OooO0O0.setPivotY(f2);
        return this;
    }

    public C0217OooO0o0 Oooo0oO(float f) {
        this.OooO0O0.setPivotY(f);
        return this;
    }

    public C0217OooO0o0 Oooo0oo(float f, float f2) {
        this.OooO0O0.setTranslationX(f);
        this.OooO0O0.setTranslationY(f2);
        return this;
    }

    public C0217OooO0o0 OoooO(int i) {
        this.OooO00o.Oooo0oo = i;
        return this;
    }

    public C0217OooO0o0 OoooO0(float f) {
        this.OooO0O0.setTranslationZ(f);
        return this;
    }

    public C0217OooO0o0 OoooO00(float f) {
        this.OooO0O0.setTranslationY(f);
        return this;
    }

    public C0217OooO0o0 OoooO0O(float f) {
        this.OooO00o.Oooo00o = f;
        return this;
    }

    public C0217OooO0o0 OoooOO0(float f) {
        this.OooO00o.Oooo0o = f;
        return this;
    }

    public C0217OooO0o0 o000oOoO(int i) {
        this.OooO0O0.setVisibility(i);
        return this;
    }
}
