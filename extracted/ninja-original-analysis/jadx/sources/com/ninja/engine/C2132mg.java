package com.ninja.engine;

import android.graphics.PointF;
import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.mg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2132mg implements AF<PointF> {
    public static final C2132mg OooO00o = new C2132mg();

    @Override // com.ninja.engine.AF
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public PointF OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        AbstractC4798oooOOoo0.OooO0O0 oooO0O0OooOoOO = abstractC4798oooOOoo0.OooOoOO();
        if (oooO0O0OooOoOO == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY) {
            return C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
        }
        if (oooO0O0OooOoOO == AbstractC4798oooOOoo0.OooO0O0.BEGIN_OBJECT) {
            return C4808oooOoOO.OooO0o0(abstractC4798oooOOoo0, f);
        }
        if (oooO0O0OooOoOO == AbstractC4798oooOOoo0.OooO0O0.NUMBER) {
            PointF pointF = new PointF(((float) abstractC4798oooOOoo0.OooOO0o()) * f, ((float) abstractC4798oooOOoo0.OooOO0o()) * f);
            while (abstractC4798oooOOoo0.OooOO0()) {
                abstractC4798oooOOoo0.OoooO0O();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + oooO0O0OooOoOO);
    }
}
