package com.ninja.engine;

import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class oOOOO000 extends FutureTask<oOOOO0O0> implements Comparable<oOOOO000> {
    public final oOOOO0O0 OooOOoo;

    public oOOOO000(oOOOO0O0 ooooo0o0) {
        super(ooooo0o0, null);
        this.OooOOoo = ooooo0o0;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public int compareTo(oOOOO000 ooooo000) {
        oOOOO0O0 ooooo0o0 = this.OooOOoo;
        EnumC0573Fh enumC0573Fh = ooooo0o0.OooOOoo;
        oOOOO0O0 ooooo0o1 = ooooo000.OooOOoo;
        EnumC0573Fh enumC0573Fh2 = ooooo0o1.OooOOoo;
        return enumC0573Fh == enumC0573Fh2 ? ooooo0o0.OooOo00 - ooooo0o1.OooOo00 : enumC0573Fh2.ordinal() - enumC0573Fh.ordinal();
    }
}
