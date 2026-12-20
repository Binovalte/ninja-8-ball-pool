package com.ninja.engine;

import android.graphics.Color;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.oO0OoOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3342oO0OoOoO implements AF<Integer> {
    public static final C3342oO0OoOoO OooO00o = new C3342oO0OoOoO();

    @Override // com.ninja.engine.AF
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public Integer OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        boolean z = abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY;
        if (z) {
            abstractC4798oooOOoo0.OooO0O0();
        }
        double dOooOO0o = abstractC4798oooOOoo0.OooOO0o();
        double dOooOO0o2 = abstractC4798oooOOoo0.OooOO0o();
        double dOooOO0o3 = abstractC4798oooOOoo0.OooOO0o();
        double dOooOO0o4 = abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.NUMBER ? abstractC4798oooOOoo0.OooOO0o() : 1.0d;
        if (z) {
            abstractC4798oooOOoo0.OooO0Oo();
        }
        if (dOooOO0o <= 1.0d && dOooOO0o2 <= 1.0d && dOooOO0o3 <= 1.0d) {
            dOooOO0o *= 255.0d;
            dOooOO0o2 *= 255.0d;
            dOooOO0o3 *= 255.0d;
            if (dOooOO0o4 <= 1.0d) {
                dOooOO0o4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dOooOO0o4, (int) dOooOO0o, (int) dOooOO0o2, (int) dOooOO0o3));
    }
}
