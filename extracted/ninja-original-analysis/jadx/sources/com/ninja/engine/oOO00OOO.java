package com.ninja.engine;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class oOO00OOO implements InterfaceC3849oOoOOOoo {
    public static final int OooO0Oo = (Runtime.getRuntime().availableProcessors() * 2) + 1;
    public final oOOOO0OO OooO00o = new oOOOO0OO(OooO0Oo, new ThreadFactoryC0657Ih(10));
    public final Executor OooO0O0 = Executors.newSingleThreadExecutor();
    public final Executor OooO0OO = new ExecutorC5260u0();

    @Override // com.ninja.engine.InterfaceC3849oOoOOOoo
    public Executor OooO00o() {
        return this.OooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC3849oOoOOOoo
    public oOOOO0OO OooO0O0() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3849oOoOOOoo
    public Executor OooO0OO() {
        return this.OooO0OO;
    }
}
