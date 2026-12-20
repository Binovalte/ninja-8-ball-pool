package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOoO0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3821oOoO0ooo implements InterfaceC0849Ol, InterfaceC0751Ll {
    public final Object OooO00o;

    @InterfaceC0711Ka
    public final InterfaceC0849Ol OooO0O0;
    public volatile InterfaceC0751Ll OooO0OO;
    public volatile InterfaceC0751Ll OooO0Oo;

    @InterfaceC4385oo0ooo("requestLock")
    public InterfaceC0849Ol.OooO00o OooO0o;

    @InterfaceC4385oo0ooo("requestLock")
    public InterfaceC0849Ol.OooO00o OooO0o0;

    public C3821oOoO0ooo(Object obj, @InterfaceC0711Ka InterfaceC0849Ol interfaceC0849Ol) {
        InterfaceC0849Ol.OooO00o oooO00o = InterfaceC0849Ol.OooO00o.CLEARED;
        this.OooO0o0 = oooO00o;
        this.OooO0o = oooO00o;
        this.OooO00o = obj;
        this.OooO0O0 = interfaceC0849Ol;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public boolean OooO(InterfaceC0751Ll interfaceC0751Ll) {
        boolean z;
        synchronized (this.OooO00o) {
            try {
                z = OooOOOO() && OooOOO0(interfaceC0751Ll);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol, com.ninja.engine.InterfaceC0751Ll
    public boolean OooO00o() {
        boolean z;
        synchronized (this.OooO00o) {
            try {
                z = this.OooO0OO.OooO00o() || this.OooO0Oo.OooO00o();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public void OooO0O0(InterfaceC0751Ll interfaceC0751Ll) {
        synchronized (this.OooO00o) {
            try {
                if (interfaceC0751Ll.equals(this.OooO0Oo)) {
                    this.OooO0o = InterfaceC0849Ol.OooO00o.FAILED;
                    InterfaceC0849Ol interfaceC0849Ol = this.OooO0O0;
                    if (interfaceC0849Ol != null) {
                        interfaceC0849Ol.OooO0O0(this);
                    }
                    return;
                }
                this.OooO0o0 = InterfaceC0849Ol.OooO00o.FAILED;
                InterfaceC0849Ol.OooO00o oooO00o = this.OooO0o;
                InterfaceC0849Ol.OooO00o oooO00o2 = InterfaceC0849Ol.OooO00o.RUNNING;
                if (oooO00o != oooO00o2) {
                    this.OooO0o = oooO00o2;
                    this.OooO0Oo.OooOO0O();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public void OooO0OO(InterfaceC0751Ll interfaceC0751Ll) {
        synchronized (this.OooO00o) {
            try {
                if (interfaceC0751Ll.equals(this.OooO0OO)) {
                    this.OooO0o0 = InterfaceC0849Ol.OooO00o.SUCCESS;
                } else if (interfaceC0751Ll.equals(this.OooO0Oo)) {
                    this.OooO0o = InterfaceC0849Ol.OooO00o.SUCCESS;
                }
                InterfaceC0849Ol interfaceC0849Ol = this.OooO0O0;
                if (interfaceC0849Ol != null) {
                    interfaceC0849Ol.OooO0OO(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooO0Oo(InterfaceC0751Ll interfaceC0751Ll) {
        if (!(interfaceC0751Ll instanceof C3821oOoO0ooo)) {
            return false;
        }
        C3821oOoO0ooo c3821oOoO0ooo = (C3821oOoO0ooo) interfaceC0751Ll;
        return this.OooO0OO.OooO0Oo(c3821oOoO0ooo.OooO0OO) && this.OooO0Oo.OooO0Oo(c3821oOoO0ooo.OooO0Oo);
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void OooO0o() {
        synchronized (this.OooO00o) {
            try {
                InterfaceC0849Ol.OooO00o oooO00o = this.OooO0o0;
                InterfaceC0849Ol.OooO00o oooO00o2 = InterfaceC0849Ol.OooO00o.RUNNING;
                if (oooO00o == oooO00o2) {
                    this.OooO0o0 = InterfaceC0849Ol.OooO00o.PAUSED;
                    this.OooO0OO.OooO0o();
                }
                if (this.OooO0o == oooO00o2) {
                    this.OooO0o = InterfaceC0849Ol.OooO00o.PAUSED;
                    this.OooO0Oo.OooO0o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public InterfaceC0849Ol OooO0o0() {
        InterfaceC0849Ol interfaceC0849OlOooO0o0;
        synchronized (this.OooO00o) {
            try {
                InterfaceC0849Ol interfaceC0849Ol = this.OooO0O0;
                interfaceC0849OlOooO0o0 = interfaceC0849Ol != null ? interfaceC0849Ol.OooO0o0() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0849OlOooO0o0;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public boolean OooO0oO(InterfaceC0751Ll interfaceC0751Ll) {
        boolean zOooOOOo;
        synchronized (this.OooO00o) {
            zOooOOOo = OooOOOo();
        }
        return zOooOOOo;
    }

    @Override // com.ninja.engine.InterfaceC0849Ol
    public boolean OooO0oo(InterfaceC0751Ll interfaceC0751Ll) {
        boolean z;
        synchronized (this.OooO00o) {
            try {
                z = OooOOO() && interfaceC0751Ll.equals(this.OooO0OO);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooOO0() {
        boolean z;
        synchronized (this.OooO00o) {
            try {
                InterfaceC0849Ol.OooO00o oooO00o = this.OooO0o0;
                InterfaceC0849Ol.OooO00o oooO00o2 = InterfaceC0849Ol.OooO00o.CLEARED;
                z = oooO00o == oooO00o2 && this.OooO0o == oooO00o2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void OooOO0O() {
        synchronized (this.OooO00o) {
            try {
                InterfaceC0849Ol.OooO00o oooO00o = this.OooO0o0;
                InterfaceC0849Ol.OooO00o oooO00o2 = InterfaceC0849Ol.OooO00o.RUNNING;
                if (oooO00o != oooO00o2) {
                    this.OooO0o0 = oooO00o2;
                    this.OooO0OO.OooOO0O();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean OooOO0o() {
        boolean z;
        synchronized (this.OooO00o) {
            try {
                InterfaceC0849Ol.OooO00o oooO00o = this.OooO0o0;
                InterfaceC0849Ol.OooO00o oooO00o2 = InterfaceC0849Ol.OooO00o.SUCCESS;
                z = oooO00o == oooO00o2 || this.OooO0o == oooO00o2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooOOO() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0O0;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO0oo(this);
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooOOO0(InterfaceC0751Ll interfaceC0751Ll) {
        InterfaceC0849Ol.OooO00o oooO00o;
        InterfaceC0849Ol.OooO00o oooO00o2 = this.OooO0o0;
        InterfaceC0849Ol.OooO00o oooO00o3 = InterfaceC0849Ol.OooO00o.FAILED;
        if (oooO00o2 != oooO00o3) {
            return interfaceC0751Ll.equals(this.OooO0OO);
        }
        return interfaceC0751Ll.equals(this.OooO0Oo) && ((oooO00o = this.OooO0o) == InterfaceC0849Ol.OooO00o.SUCCESS || oooO00o == oooO00o3);
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooOOOO() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0O0;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO(this);
    }

    @InterfaceC4385oo0ooo("requestLock")
    public final boolean OooOOOo() {
        InterfaceC0849Ol interfaceC0849Ol = this.OooO0O0;
        return interfaceC0849Ol == null || interfaceC0849Ol.OooO0oO(this);
    }

    public void OooOOo0(InterfaceC0751Ll interfaceC0751Ll, InterfaceC0751Ll interfaceC0751Ll2) {
        this.OooO0OO = interfaceC0751Ll;
        this.OooO0Oo = interfaceC0751Ll2;
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public void clear() {
        synchronized (this.OooO00o) {
            try {
                InterfaceC0849Ol.OooO00o oooO00o = InterfaceC0849Ol.OooO00o.CLEARED;
                this.OooO0o0 = oooO00o;
                this.OooO0OO.clear();
                if (this.OooO0o != oooO00o) {
                    this.OooO0o = oooO00o;
                    this.OooO0Oo.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0751Ll
    public boolean isRunning() {
        boolean z;
        synchronized (this.OooO00o) {
            try {
                InterfaceC0849Ol.OooO00o oooO00o = this.OooO0o0;
                InterfaceC0849Ol.OooO00o oooO00o2 = InterfaceC0849Ol.OooO00o.RUNNING;
                z = oooO00o == oooO00o2 || this.OooO0o == oooO00o2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
