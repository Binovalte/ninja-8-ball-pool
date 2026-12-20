package com.ninja.engine;

import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.ninja.engine.kI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1977kI extends AbstractC3380oO0o0o0O {

    @InterfaceC1993ka
    public static final C1977kI OooO00o = new C1977kI();

    @InterfaceC1993ka
    public static final ReentrantReadWriteLock OooO0O0 = new ReentrantReadWriteLock();

    @InterfaceC1993ka
    public static final WeakHashMap<Class<? extends Throwable>, InterfaceC4234oo0OO00<Throwable, Throwable>> OooO0OO = new WeakHashMap<>();

    @Override // com.ninja.engine.AbstractC3380oO0o0o0O
    @InterfaceC1993ka
    public InterfaceC4234oo0OO00<Throwable, Throwable> OooO00o(@InterfaceC1993ka Class<? extends Throwable> cls) {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0O0;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            InterfaceC4234oo0OO00<Throwable, Throwable> interfaceC4234oo0OO00 = OooO0OO.get(cls);
            lock.unlock();
            if (interfaceC4234oo0OO00 != null) {
                return interfaceC4234oo0OO00;
            }
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock2.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                WeakHashMap<Class<? extends Throwable>, InterfaceC4234oo0OO00<Throwable, Throwable>> weakHashMap = OooO0OO;
                InterfaceC4234oo0OO00<Throwable, Throwable> interfaceC4234oo0OO01 = weakHashMap.get(cls);
                if (interfaceC4234oo0OO01 != null) {
                    while (i < readHoldCount) {
                        lock2.lock();
                        i++;
                    }
                    writeLock.unlock();
                    return interfaceC4234oo0OO01;
                }
                InterfaceC4234oo0OO00<Throwable, Throwable> interfaceC4234oo0OO00OooO0O0 = C3836oOoOOO0.OooO0O0(cls);
                weakHashMap.put(cls, interfaceC4234oo0OO00OooO0O0);
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                return interfaceC4234oo0OO00OooO0O0;
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }
}
