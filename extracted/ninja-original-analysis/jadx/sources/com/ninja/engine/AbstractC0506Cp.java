package com.ninja.engine;

import com.ninja.engine.AbstractC0506Cp;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: com.ninja.engine.Cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0506Cp<S extends AbstractC0506Cp<S>> extends AbstractC3309oO0OOOoo<S> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater OooO0Oo = AtomicIntegerFieldUpdater.newUpdater(AbstractC0506Cp.class, "cleanedAndPointers");
    public final long OooO0OO;

    @InterfaceC1993ka
    private volatile /* synthetic */ int cleanedAndPointers;

    public AbstractC0506Cp(long j, @InterfaceC0687Ja S s, int i) {
        super(s);
        this.OooO0OO = j;
        this.cleanedAndPointers = i << 16;
    }

    @Override // com.ninja.engine.AbstractC3309oO0OOOoo
    public boolean OooO0oO() {
        return this.cleanedAndPointers == OooOOOo() && !OooO();
    }

    public final boolean OooOOO() {
        return OooO0Oo.addAndGet(this, -65536) == OooOOOo() && !OooO();
    }

    public final long OooOOOO() {
        return this.OooO0OO;
    }

    public abstract int OooOOOo();

    public final boolean OooOOo() {
        int i;
        do {
            i = this.cleanedAndPointers;
            if (i == OooOOOo() && !OooO()) {
                return false;
            }
        } while (!OooO0Oo.compareAndSet(this, i, 65536 + i));
        return true;
    }

    public final void OooOOo0() {
        if (OooO0Oo.incrementAndGet(this) != OooOOOo() || OooO()) {
            return;
        }
        OooOO0o();
    }
}
