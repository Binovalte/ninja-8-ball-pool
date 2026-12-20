package com.ninja.engine;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.ninja.engine.oOo000oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nLocks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Locks.kt\nkotlin/concurrent/LocksKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
@InterfaceC4821oooOooO0(name = "LocksKt")
public final class C3777oOo000oO {
    @InterfaceC4629ooOoO0
    public static final <T> T OooO00o(ReentrantReadWriteLock reentrantReadWriteLock, InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(reentrantReadWriteLock, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "action");
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            lock.unlock();
            C4631ooOoO000.OooO0OO(1);
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooO0O0(Lock lock, InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(lock, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "action");
        lock.lock();
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            lock.unlock();
            C4631ooOoO000.OooO0OO(1);
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> T OooO0OO(ReentrantReadWriteLock reentrantReadWriteLock, InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(reentrantReadWriteLock, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "action");
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            C4631ooOoO000.OooO0OO(1);
        }
    }
}
