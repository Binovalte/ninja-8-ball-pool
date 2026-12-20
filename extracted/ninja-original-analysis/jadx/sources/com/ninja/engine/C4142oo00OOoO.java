package com.ninja.engine;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.ninja.engine.oo00OOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4142oo00OOoO {

    /* JADX INFO: renamed from: com.ninja.engine.oo00OOoO$OooO00o */
    public interface OooO00o<T> {
        void OooO00o(T t, Rect rect);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OOoO$OooO0O0 */
    public interface OooO0O0<T, V> {
        V OooO00o(T t, int i);

        int OooO0O0(T t);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo00OOoO$OooO0OO */
    public static class OooO0OO<T> implements Comparator<T> {
        public final Rect OooO00o = new Rect();
        public final Rect OooO0O0 = new Rect();
        public final boolean OooO0OO;
        public final OooO00o<T> OooO0Oo;

        public OooO0OO(boolean z, OooO00o<T> oooO00o) {
            this.OooO0OO = z;
            this.OooO0Oo = oooO00o;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t2) {
            Rect rect = this.OooO00o;
            Rect rect2 = this.OooO0O0;
            this.OooO0Oo.OooO00o(t, rect);
            this.OooO0Oo.OooO00o(t2, rect2);
            int i = rect.top;
            int i2 = rect2.top;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            int i3 = rect.left;
            int i4 = rect2.left;
            if (i3 < i4) {
                return this.OooO0OO ? 1 : -1;
            }
            if (i3 > i4) {
                return this.OooO0OO ? -1 : 1;
            }
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if (i5 < i6) {
                return -1;
            }
            if (i5 > i6) {
                return 1;
            }
            int i7 = rect.right;
            int i8 = rect2.right;
            if (i7 < i8) {
                return this.OooO0OO ? 1 : -1;
            }
            if (i7 > i8) {
                return this.OooO0OO ? -1 : 1;
            }
            return 0;
        }
    }

    public static boolean OooO(@InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2, int i) {
        if (i == 17) {
            int i2 = rect.right;
            int i3 = rect2.right;
            return (i2 > i3 || rect.left >= i3) && rect.left > rect2.left;
        }
        if (i == 33) {
            int i4 = rect.bottom;
            int i5 = rect2.bottom;
            return (i4 > i5 || rect.top >= i5) && rect.top > rect2.top;
        }
        if (i == 66) {
            int i6 = rect.left;
            int i7 = rect2.left;
            return (i6 < i7 || rect.right <= i7) && rect.right < rect2.right;
        }
        if (i != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        return (i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom;
    }

    public static boolean OooO00o(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2, @InterfaceC1485da Rect rect3) {
        boolean zOooO0O0 = OooO0O0(i, rect, rect2);
        if (OooO0O0(i, rect, rect3) || !zOooO0O0) {
            return false;
        }
        return !OooOO0(i, rect, rect3) || i == 17 || i == 66 || OooOO0O(i, rect, rect2) < OooOOO0(i, rect, rect3);
    }

    public static boolean OooO0O0(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[SYNTHETIC] */
    public static <L, T> T OooO0OO(@InterfaceC1485da L l, @InterfaceC1485da OooO0O0<L, T> oooO0O0, @InterfaceC1485da OooO00o<T> oooO00o, @InterfaceC0711Ka T t, @InterfaceC1485da Rect rect, int i) {
        int iWidth;
        int iOooO0O0;
        Rect rect2;
        T t2;
        T tOooO00o;
        int iHeight;
        Rect rect3 = new Rect(rect);
        if (i != 17) {
            if (i == 33) {
                iHeight = rect.height() + 1;
            } else if (i == 66) {
                iWidth = -(rect.width() + 1);
            } else {
                if (i != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                iHeight = -(rect.height() + 1);
            }
            rect3.offset(0, iHeight);
            iOooO0O0 = oooO0O0.OooO0O0(l);
            rect2 = new Rect();
            t2 = null;
            for (int i2 = 0; i2 < iOooO0O0; i2++) {
                tOooO00o = oooO0O0.OooO00o(l, i2);
                if (tOooO00o == t) {
                    oooO00o.OooO00o(tOooO00o, rect2);
                    if (OooO0oo(i, rect, rect2, rect3)) {
                        rect3.set(rect2);
                        t2 = tOooO00o;
                    }
                }
            }
            return t2;
        }
        iWidth = rect.width() + 1;
        rect3.offset(iWidth, 0);
        iOooO0O0 = oooO0O0.OooO0O0(l);
        rect2 = new Rect();
        t2 = null;
        while (i2 < iOooO0O0) {
            tOooO00o = oooO0O0.OooO00o(l, i2);
            if (tOooO00o == t) {
                oooO00o.OooO00o(tOooO00o, rect2);
                if (OooO0oo(i, rect, rect2, rect3)) {
                    rect3.set(rect2);
                    t2 = tOooO00o;
                }
            }
        }
        return t2;
    }

    public static <L, T> T OooO0Oo(@InterfaceC1485da L l, @InterfaceC1485da OooO0O0<L, T> oooO0O0, @InterfaceC1485da OooO00o<T> oooO00o, @InterfaceC0711Ka T t, int i, boolean z, boolean z2) {
        int iOooO0O0 = oooO0O0.OooO0O0(l);
        ArrayList arrayList = new ArrayList(iOooO0O0);
        for (int i2 = 0; i2 < iOooO0O0; i2++) {
            arrayList.add(oooO0O0.OooO00o(l, i2));
        }
        Collections.sort(arrayList, new OooO0OO(z, oooO00o));
        if (i == 1) {
            return (T) OooO0o(t, arrayList, z2);
        }
        if (i == 2) {
            return (T) OooO0o0(t, arrayList, z2);
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
    }

    public static <T> T OooO0o(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int iIndexOf = (t == null ? size : arrayList.indexOf(t)) - 1;
        if (iIndexOf >= 0) {
            return arrayList.get(iIndexOf);
        }
        if (!z || size <= 0) {
            return null;
        }
        return arrayList.get(size - 1);
    }

    public static <T> T OooO0o0(T t, ArrayList<T> arrayList, boolean z) {
        int size = arrayList.size();
        int iLastIndexOf = (t == null ? -1 : arrayList.lastIndexOf(t)) + 1;
        if (iLastIndexOf < size) {
            return arrayList.get(iLastIndexOf);
        }
        if (!z || size <= 0) {
            return null;
        }
        return arrayList.get(0);
    }

    public static int OooO0oO(int i, int i2) {
        return (i * 13 * i) + (i2 * i2);
    }

    public static boolean OooO0oo(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2, @InterfaceC1485da Rect rect3) {
        if (!OooO(rect, rect2, i)) {
            return false;
        }
        if (OooO(rect, rect3, i) && !OooO00o(i, rect, rect2, rect3)) {
            return !OooO00o(i, rect, rect3, rect2) && OooO0oO(OooOO0O(i, rect, rect2), OooOOOO(i, rect, rect2)) < OooO0oO(OooOO0O(i, rect, rect3), OooOOOO(i, rect, rect3));
        }
        return true;
    }

    public static boolean OooOO0(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        if (i == 17) {
            return rect.left >= rect2.right;
        }
        if (i == 33) {
            return rect.top >= rect2.bottom;
        }
        if (i == 66) {
            return rect.right <= rect2.left;
        }
        if (i == 130) {
            return rect.bottom <= rect2.top;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    public static int OooOO0O(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        return Math.max(0, OooOO0o(i, rect, rect2));
    }

    public static int OooOO0o(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i2 = rect2.top;
            i3 = rect.bottom;
        }
        return i2 - i3;
    }

    public static int OooOOO(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.left;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.top;
        } else if (i == 66) {
            i2 = rect2.right;
            i3 = rect.right;
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i2 = rect2.bottom;
            i3 = rect.bottom;
        }
        return i2 - i3;
    }

    public static int OooOOO0(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        return Math.max(1, OooOOO(i, rect, rect2));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public static int OooOOOO(int i, @InterfaceC1485da Rect rect, @InterfaceC1485da Rect rect2) {
        int iHeight;
        int i2;
        int iHeight2;
        if (i == 17) {
            iHeight = rect.top + (rect.height() / 2);
            i2 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i != 33) {
                if (i == 66) {
                    iHeight = rect.top + (rect.height() / 2);
                    i2 = rect2.top;
                    iHeight2 = rect2.height();
                } else if (i != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
            }
            iHeight = rect.left + (rect.width() / 2);
            i2 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - (i2 + (iHeight2 / 2)));
    }
}
