package com.ninja.engine;

import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oooooOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4906oooooOO0 {

    /* JADX INFO: renamed from: com.ninja.engine.oooooOO0$OooO00o */
    public static class OooO00o {
        public static final int OooO0Oo = 999;
        public int[] OooO00o = new int[101];
        public C3359oO0o[] OooO0O0 = new C3359oO0o[101];
        public int OooO0OO;

        public OooO00o() {
            OooO0O0();
        }

        public void OooO00o(int i, C3359oO0o c3359oO0o) {
            if (this.OooO0O0[i] != null) {
                OooO0o0(i);
            }
            this.OooO0O0[i] = c3359oO0o;
            int[] iArr = this.OooO00o;
            int i2 = this.OooO0OO;
            this.OooO0OO = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void OooO0O0() {
            Arrays.fill(this.OooO00o, 999);
            Arrays.fill(this.OooO0O0, (Object) null);
            this.OooO0OO = 0;
        }

        public void OooO0OO() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.OooO00o, this.OooO0OO)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.OooO0OO) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(OooO0oO(i));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int OooO0Oo(int i) {
            return this.OooO00o[i];
        }

        public int OooO0o() {
            return this.OooO0OO;
        }

        public void OooO0o0(int i) {
            this.OooO0O0[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.OooO0OO;
                if (i2 >= i4) {
                    this.OooO0OO = i4 - 1;
                    return;
                }
                int[] iArr = this.OooO00o;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public C3359oO0o OooO0oO(int i) {
            return this.OooO0O0[this.OooO00o[i]];
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooooOO0$OooO0O0 */
    public static class OooO0O0 {
        public static final int OooO0Oo = 999;
        public int[] OooO00o = new int[101];
        public C3392oO0oO00o[] OooO0O0 = new C3392oO0oO00o[101];
        public int OooO0OO;

        public OooO0O0() {
            OooO0O0();
        }

        public void OooO00o(int i, C3392oO0oO00o c3392oO0oO00o) {
            if (this.OooO0O0[i] != null) {
                OooO0o0(i);
            }
            this.OooO0O0[i] = c3392oO0oO00o;
            int[] iArr = this.OooO00o;
            int i2 = this.OooO0OO;
            this.OooO0OO = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void OooO0O0() {
            Arrays.fill(this.OooO00o, 999);
            Arrays.fill(this.OooO0O0, (Object) null);
            this.OooO0OO = 0;
        }

        public void OooO0OO() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.OooO00o, this.OooO0OO)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.OooO0OO) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(OooO0oO(i));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int OooO0Oo(int i) {
            return this.OooO00o[i];
        }

        public int OooO0o() {
            return this.OooO0OO;
        }

        public void OooO0o0(int i) {
            this.OooO0O0[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.OooO0OO;
                if (i2 >= i4) {
                    this.OooO0OO = i4 - 1;
                    return;
                }
                int[] iArr = this.OooO00o;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public C3392oO0oO00o OooO0oO(int i) {
            return this.OooO0O0[this.OooO00o[i]];
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oooooOO0$OooO0OO */
    public static class OooO0OO {
        public static final int OooO0Oo = 999;
        public int[] OooO00o = new int[101];
        public float[][] OooO0O0 = new float[101][];
        public int OooO0OO;

        public OooO0OO() {
            OooO0O0();
        }

        public void OooO00o(int i, float[] fArr) {
            if (this.OooO0O0[i] != null) {
                OooO0o0(i);
            }
            this.OooO0O0[i] = fArr;
            int[] iArr = this.OooO00o;
            int i2 = this.OooO0OO;
            this.OooO0OO = i2 + 1;
            iArr[i2] = i;
            Arrays.sort(iArr);
        }

        public void OooO0O0() {
            Arrays.fill(this.OooO00o, 999);
            Arrays.fill(this.OooO0O0, (Object) null);
            this.OooO0OO = 0;
        }

        public void OooO0OO() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.OooO00o, this.OooO0OO)));
            printStream.print("K: [");
            int i = 0;
            while (i < this.OooO0OO) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "" : ", ");
                sb.append(Arrays.toString(OooO0oO(i)));
                printStream2.print(sb.toString());
                i++;
            }
            System.out.println("]");
        }

        public int OooO0Oo(int i) {
            return this.OooO00o[i];
        }

        public int OooO0o() {
            return this.OooO0OO;
        }

        public void OooO0o0(int i) {
            this.OooO0O0[i] = null;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = this.OooO0OO;
                if (i2 >= i4) {
                    this.OooO0OO = i4 - 1;
                    return;
                }
                int[] iArr = this.OooO00o;
                if (i == iArr[i2]) {
                    iArr[i2] = 999;
                    i3++;
                }
                if (i2 != i3) {
                    iArr[i2] = iArr[i3];
                }
                i3++;
                i2++;
            }
        }

        public float[] OooO0oO(int i) {
            return this.OooO0O0[this.OooO00o[i]];
        }
    }
}
