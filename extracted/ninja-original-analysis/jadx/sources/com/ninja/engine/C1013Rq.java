package com.ninja.engine;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.Rq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1013Rq extends o0OO00OO<C0759Lq, Path> {
    public final C0759Lq OooO;
    public final Path OooOO0;

    public C1013Rq(List<O0<C0759Lq>> list) {
        super(list);
        this.OooO = new C0759Lq();
        this.OooOO0 = new Path();
    }

    @Override // com.ninja.engine.o0OO00OO
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public Path OooO(O0<C0759Lq> o0, float f) {
        this.OooO.OooO0OO(o0.OooO0O0, o0.OooO0OO, f);
        A6.OooO(this.OooO, this.OooOO0);
        return this.OooOO0;
    }
}
