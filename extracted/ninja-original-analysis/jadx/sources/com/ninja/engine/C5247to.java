package com.ninja.engine;

import java.io.IOException;

/* JADX INFO: renamed from: com.ninja.engine.to, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5247to implements AF<C5185so> {
    public static final C5247to OooO00o = new C5247to();

    @Override // com.ninja.engine.AF
    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C5185so OooO00o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, float f) throws IOException {
        boolean z = abstractC4798oooOOoo0.OooOoOO() == AbstractC4798oooOOoo0.OooO0O0.BEGIN_ARRAY;
        if (z) {
            abstractC4798oooOOoo0.OooO0O0();
        }
        float fOooOO0o = (float) abstractC4798oooOOoo0.OooOO0o();
        float fOooOO0o2 = (float) abstractC4798oooOOoo0.OooOO0o();
        while (abstractC4798oooOOoo0.OooOO0()) {
            abstractC4798oooOOoo0.OoooO0O();
        }
        if (z) {
            abstractC4798oooOOoo0.OooO0Oo();
        }
        return new C5185so((fOooOO0o / 100.0f) * f, (fOooOO0o2 / 100.0f) * f);
    }
}
