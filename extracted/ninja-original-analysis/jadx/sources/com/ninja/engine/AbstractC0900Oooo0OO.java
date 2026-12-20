package com.ninja.engine;

import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.Oooo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPlatformRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformRandom.kt\nkotlin/random/AbstractPlatformRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public abstract class AbstractC0900Oooo0OO extends AbstractC5369vk {
    @Override // com.ninja.engine.AbstractC5369vk
    public int OooO0O0(int i) {
        return C5427wk.OooOO0(OooOOo().nextInt(), i);
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public boolean OooO0OO() {
        return OooOOo().nextBoolean();
    }

    @Override // com.ninja.engine.AbstractC5369vk
    @InterfaceC1993ka
    public byte[] OooO0o0(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "array");
        OooOOo().nextBytes(bArr);
        return bArr;
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public double OooO0oo() {
        return OooOOo().nextDouble();
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public float OooOO0O() {
        return OooOOo().nextFloat();
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public int OooOO0o() {
        return OooOOo().nextInt();
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public int OooOOO0(int i) {
        return OooOOo().nextInt(i);
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public long OooOOOO() {
        return OooOOo().nextLong();
    }

    @InterfaceC1993ka
    public abstract Random OooOOo();
}
