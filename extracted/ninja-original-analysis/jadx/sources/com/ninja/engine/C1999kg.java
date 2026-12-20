package com.ninja.engine;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: renamed from: com.ninja.engine.kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1999kg extends AbstractC0900Oooo0OO {
    @Override // com.ninja.engine.AbstractC5369vk
    public double OooO(double d) {
        return ThreadLocalRandom.current().nextDouble(d);
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public int OooOOO(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public long OooOOOo(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // com.ninja.engine.AbstractC0900Oooo0OO
    @InterfaceC1993ka
    public Random OooOOo() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        C4897ooooo0.OooOOOO(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public long OooOOo0(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }
}
