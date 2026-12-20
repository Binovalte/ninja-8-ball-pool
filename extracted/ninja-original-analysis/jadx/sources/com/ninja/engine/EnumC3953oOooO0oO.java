package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOooO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3953oOooO0oO {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    public final long OooOOoo;

    EnumC3953oOooO0oO(long j) {
        this.OooOOoo = j;
    }

    public static EnumC3953oOooO0oO OooO0Oo(long j) {
        EnumC3953oOooO0oO[] enumC3953oOooO0oOArrValues = values();
        for (int i = 0; i < enumC3953oOooO0oOArrValues.length; i++) {
            if (enumC3953oOooO0oOArrValues[i].OooO0o0() == j) {
                return enumC3953oOooO0oOArrValues[i];
            }
        }
        throw new IllegalArgumentException("Unsupported FileSection Type " + j);
    }

    public long OooO0o0() {
        return this.OooOOoo;
    }
}
