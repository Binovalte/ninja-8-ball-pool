package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.qz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5056qz implements InterfaceC0849Ol, InterfaceC0751Ll {

    @InterfaceC0711Ka
    public final InterfaceC0849Ol OooO00o;
    public final Object OooO0O0;
    public volatile InterfaceC0751Ll OooO0OO;
    public volatile InterfaceC0751Ll OooO0Oo;

    @InterfaceC4385oo0ooo("requestLock")
    public InterfaceC0849Ol.OooO00o OooO0o;

    @InterfaceC4385oo0ooo("requestLock")
    public InterfaceC0849Ol.OooO00o OooO0o0;

    @InterfaceC4385oo0ooo("requestLock")
    public boolean OooO0oO;

    public C5056qz(Object obj, @InterfaceC0711Ka InterfaceC0849Ol interfaceC0849Ol) {
        InterfaceC0849Ol.OooO00o oooO00o = InterfaceC0849Ol.OooO00o.CLEARED;
        this.OooO0o0 = oooO00o;
        this.OooO0o = oooO00o;
        this.OooO0O0 = obj;
        this.OooO00o = interfaceC0849Ol;
    }

    @InterfaceC4385oo0ooo("requestLock")
    private boolean OooOOO() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO00o;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO(this);
    }

    @InterfaceC4385oo0ooo("requestLock")
    private boolean OooOOO0() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO00o;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO0oo(this);
    }

    @InterfaceC4385oo0ooo("requestLock")
    private boolean OooOOOO() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO00o;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO0oO(this);
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public boolean OooO(InterfaceC0751Ll interfaceC0751Ll) {
        boolean z;
        synchronized (this.OooO0O0) {
            try {
                z = OooOOO() && interfaceC0751Ll.equals(this.OooO0OO) && !OooO00o();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol, com.ninja.engine.InterfaceC0751Ll
    public boolean OooO00o() {
        boolean z;
        synchronized (this.OooO0O0) {
            try {
                z = this.OooO0Oo.OooO00o() || this.OooO0OO.OooO00o();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public void OooO0O0(InterfaceC0751Ll interfaceC0751Ll) {
        synchronized (this.OooO0O0) {
            try {
                if (!interfaceC0751Ll.equals(this.OooO0OO)) {
                    this.OooO0o = InterfaceC0849Ol.OooO00o.FAILED;
                    return;
                }
                this.OooO0o0 = InterfaceC0849Ol.OooO00o.FAILED;
                InterfaceC0849Ol interfaceC0849Ol = this.OooO00o;
                if (interfaceC0849Ol != null) {
                    interfaceC0849Ol.OooO0O0(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public void OooO0OO(InterfaceC0751Ll interfaceC0751Ll) {
        synchronized (this.OooO0O0) {
            try {
                if (interfaceC0751Ll.equals(this.OooO0Oo)) {
                    this.OooO0o = InterfaceC0849Ol.OooO00o.SUCCESS;
                    return;
                }
                this.OooO0o0 = InterfaceC0849Ol.OooO00o.SUCCESS;
                InterfaceC0849Ol interfaceC0849Ol = this.OooO00o;
                if (interfaceC0849Ol != null) {
                    interfaceC0849Ol.OooO0OO(this);
                }
                if (!this.OooO0o.OooO0Oo()) {
                    this.OooO0Oo.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooO0Oo(InterfaceC0751Ll interfaceC0751Ll) {
        if (!(interfaceC0751Ll instanceof C5056qz)) {
            return false;
        }
        C5056qz c5056qz = (C5056qz) interfaceC0751Ll;
        if (this.OooO0OO == null) {
            if (c5056qz.OooO0OO != null) {
                return false;
            }
        } else if (!this.OooO0OO.OooO0Oo(c5056qz.OooO0OO)) {
            return false;
        }
        if (this.OooO0Oo == null) {
            if (c5056qz.OooO0Oo != null) {
                return false;
            }
        } else if (!this.OooO0Oo.OooO0Oo(c5056qz.OooO0Oo)) {
            return false;
        }
        return true;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void OooO0o() {
        synchronized (this.OooO0O0) {
            try {
                if (!this.OooO0o.OooO0Oo()) {
                    this.OooO0o = InterfaceC0849Ol.OooO00o.PAUSED;
                    this.OooO0Oo.OooO0o();
                }
                if (!this.OooO0o0.OooO0Oo()) {
                    this.OooO0o0 = InterfaceC0849Ol.OooO00o.PAUSED;
                    this.OooO0OO.OooO0o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public InterfaceC0849Ol OooO0o0() {
        InterfaceC0849Ol interfaceC0849OlOooO0o0;
        synchronized (this.OooO0O0) {
            try {
                InterfaceC0849Ol interfaceC0849Ol = this.OooO00o;
                interfaceC0849OlOooO0o0 = interfaceC0849Ol != null ? interfaceC0849Ol.OooO0o0() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0849OlOooO0o0;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public boolean OooO0oO(InterfaceC0751Ll interfaceC0751Ll) {
        boolean z;
        synchronized (this.OooO0O0) {
            try {
                z = OooOOOO() && (interfaceC0751Ll.equals(this.OooO0OO) || this.OooO0o0 != InterfaceC0849Ol.OooO00o.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public boolean OooO0oo(InterfaceC0751Ll interfaceC0751Ll) {
        boolean z;
        synchronized (this.OooO0O0) {
            try {
                z = OooOOO0() && interfaceC0751Ll.equals(this.OooO0OO) && this.OooO0o0 != InterfaceC0849Ol.OooO00o.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooOO0() {
        boolean z;
        synchronized (this.OooO0O0) {
            z = this.OooO0o0 == InterfaceC0849Ol.OooO00o.CLEARED;
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void OooOO0O() {
        synchronized (this.OooO0O0) {
            try {
                this.OooO0oO = true;
                try {
                    if (this.OooO0o0 != InterfaceC0849Ol.OooO00o.SUCCESS) {
                        InterfaceC0849Ol.OooO00o oooO00o = this.OooO0o;
                        InterfaceC0849Ol.OooO00o oooO00o2 = InterfaceC0849Ol.OooO00o.RUNNING;
                        if (oooO00o != oooO00o2) {
                            this.OooO0o = oooO00o2;
                            this.OooO0Oo.OooOO0O();
                        }
                    }
                    if (this.OooO0oO) {
                        InterfaceC0849Ol.OooO00o oooO00o3 = this.OooO0o0;
                        InterfaceC0849Ol.OooO00o oooO00o4 = InterfaceC0849Ol.OooO00o.RUNNING;
                        if (oooO00o3 != oooO00o4) {
                            this.OooO0o0 = oooO00o4;
                            this.OooO0OO.OooOO0O();
                        }
                    }
                    this.OooO0oO = false;
                } catch (Throwable th) {
                    this.OooO0oO = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooOO0o() {
        boolean z;
        synchronized (this.OooO0O0) {
            z = this.OooO0o0 == InterfaceC0849Ol.OooO00o.SUCCESS;
        }
        return z;
    }

    public void OooOOOo(InterfaceC0751Ll interfaceC0751Ll, InterfaceC0751Ll interfaceC0751Ll2) {
        this.OooO0OO = interfaceC0751Ll;
        this.OooO0Oo = interfaceC0751Ll2;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void clear() {
        synchronized (this.OooO0O0) {
            this.OooO0oO = false;
            InterfaceC0849Ol.OooO00o oooO00o = InterfaceC0849Ol.OooO00o.CLEARED;
            this.OooO0o0 = oooO00o;
            this.OooO0o = oooO00o;
            this.OooO0Oo.clear();
            this.OooO0OO.clear();
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean isRunning() {
        boolean z;
        synchronized (this.OooO0O0) {
            z = this.OooO0o0 == InterfaceC0849Ol.OooO00o.RUNNING;
        }
        return z;
    }
}
