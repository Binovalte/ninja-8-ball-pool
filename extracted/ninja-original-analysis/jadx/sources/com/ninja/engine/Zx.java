package com.ninja.engine;

/* JADX INFO: loaded from: classes2.dex */
public final class Zx extends Qx {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public final Runnable OooOo0;

    public Zx(@InterfaceC1993ka Runnable runnable, long j, @InterfaceC1993ka Rx rx) {
        super(j, rx);
        this.OooOo0 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.OooOo0.run();
        } finally {
            this.OooOo00.Oooo0OO();
        }
    }

    @InterfaceC1993ka
    public String toString() {
        return "Task[" + C3453oO0oooo0.OooO00o(this.OooOo0) + '@' + C3453oO0oooo0.OooO0O0(this.OooOo0) + ", " + this.OooOOoo + ", " + this.OooOo00 + ']';
    }
}
