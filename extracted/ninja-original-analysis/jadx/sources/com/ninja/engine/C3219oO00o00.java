package com.ninja.engine;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oO00o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3219oO00o00 {
    public List<KB> OooO00o = new ArrayList();

    public void OooO00o(KB kb) {
        this.OooO00o.add(kb);
    }

    public void OooO0O0(Path path) {
        for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
            C1862jF.OooO0O0(path, this.OooO00o.get(size));
        }
    }
}
