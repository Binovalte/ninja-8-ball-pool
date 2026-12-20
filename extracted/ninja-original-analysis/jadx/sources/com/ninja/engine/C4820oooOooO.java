package com.ninja.engine;

import android.graphics.Color;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oooOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4820oooOooO implements AF<C4360oo0oOooo> {
    public int OooO00o;

    public C4820oooOooO(int i) {
        this.OooO00o = i;
    }

    public final void OooO0O0(C4360oo0oOooo c4360oo0oOooo, List<Float> list) {
        int i = this.OooO00o * 4;
        if (list.size() <= i) {
            return;
        }
        int size = (list.size() - i) / 2;
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int i2 = 0;
        while (i < list.size()) {
            if (i % 2 == 0) {
                dArr[i2] = list.get(i).floatValue();
            } else {
                dArr2[i2] = list.get(i).floatValue();
                i2++;
            }
            i++;
        }
        for (int i3 = 0; i3 < c4360oo0oOooo.OooO0OO(); i3++) {
            int i4 = c4360oo0oOooo.OooO00o()[i3];
            c4360oo0oOooo.OooO00o()[i3] = Color.argb(OooO0OO(c4360oo0oOooo.OooO0O0()[i3], dArr, dArr2), Color.red(i4), Color.green(i4), Color.blue(i4));
        }
    }

    @InterfaceC4663ooOoOooO(from = 0, to = C5431wo.OooO0Oo)
    public final int OooO0OO(double d, double[] dArr, double[] dArr2) {
        double dOooOO0;
        for (int i = 1; i < dArr.length; i++) {
            int i2 = i - 1;
            double d2 = dArr[i2];
            double d3 = dArr[i];
            if (d3 >= d) {
                dOooOO0 = A6.OooOO0(dArr2[i2], dArr2[i], A6.OooO0O0((d - d2) / (d3 - d2), 0.0d, 1.0d));
                return (int) (dOooOO0 * 255.0d);
            }
        }
        dOooOO0 = dArr2[dArr2.length - 1];
        return (int) (dOooOO0 * 255.0d);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    @Override // com.ninja.engine.AF
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public C4360oo0oOooo OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z = abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY;
        if (z) {
            abstractC4798oooOOoo0.OooO0O0();
        }
        while (abstractC4798oooOOoo0.OooOO0()) {
            arrayList.add(Float.valueOf((float) abstractC4798oooOOoo0.OooOO0o()));
        }
        if (z) {
            abstractC4798oooOOoo0.OooO0Oo();
        }
        if (this.OooO00o == -1) {
            this.OooO00o = arrayList.size() / 4;
        }
        int i = this.OooO00o;
        float[] fArr = new float[i];
        int[] iArr = new int[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.OooO00o * 4; i4++) {
            int i5 = i4 / 4;
            double dFloatValue = arrayList.get(i4).floatValue();
            int i6 = i4 % 4;
            if (i6 != 0) {
                if (i6 == 1) {
                    i2 = (int) (dFloatValue * 255.0d);
                } else if (i6 == 2) {
                    i3 = (int) (dFloatValue * 255.0d);
                } else if (i6 == 3) {
                    iArr[i5] = Color.argb(255, i2, i3, (int) (dFloatValue * 255.0d));
                }
            } else if (i5 > 0) {
                float f2 = (float) dFloatValue;
                if (fArr[i5 - 1] >= f2) {
                    fArr[i5] = f2 + 0.01f;
                } else {
                    fArr[i5] = (float) dFloatValue;
                }
            } else {
                fArr[i5] = (float) dFloatValue;
            }
        }
        C4360oo0oOooo c4360oo0oOooo = new C4360oo0oOooo(fArr, iArr);
        OooO0O0(c4360oo0oOooo, arrayList);
        return c4360oo0oOooo;
    }
}
