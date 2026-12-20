package com.ninja.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5491xm implements InterfaceC3416oO0oOo0O, InterfaceC3414oO0oOo0.OooO00o<Object> {
    public final InterfaceC3416oO0oOo0O.OooO00o OooOOoo;
    public List<G6<File, ?>> OooOo;
    public int OooOo0;
    public final C3153oO<?> OooOo00;
    public int OooOo0O = -1;
    public InterfaceC4889ooooOoO OooOo0o;
    public volatile G6.OooO00o<?> OooOoO;
    public int OooOoO0;
    public File OooOoOO;
    public C5565ym OooOoo0;

    public C5491xm(C3153oO<?> c3153oO, InterfaceC3416oO0oOo0O.OooO00o oooO00o) {
        this.OooOo00 = c3153oO;
        this.OooOOoo = oooO00o;
    }

    private boolean OooO0O0() {
        return this.OooOoO0 < this.OooOo.size();
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O
    public boolean OooO00o() {
        C4331oo0o0oOO.OooO00o("ResourceCacheGenerator.startNext");
        try {
            List<InterfaceC4889ooooOoO> listOooO0OO = this.OooOo00.OooO0OO();
            boolean z = false;
            if (listOooO0OO.isEmpty()) {
                C4331oo0o0oOO.OooO0o();
                return false;
            }
            List<Class<?>> listOooOOO0 = this.OooOo00.OooOOO0();
            if (listOooOOO0.isEmpty()) {
                if (File.class.equals(this.OooOo00.OooOOo())) {
                    C4331oo0o0oOO.OooO0o();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.OooOo00.OooO() + " to " + this.OooOo00.OooOOo());
            }
            while (true) {
                if (this.OooOo != null && OooO0O0()) {
                    this.OooOoO = null;
                    while (!z && OooO0O0()) {
                        List<G6<File, ?>> list = this.OooOo;
                        int i = this.OooOoO0;
                        this.OooOoO0 = i + 1;
                        this.OooOoO = list.get(i).OooO0O0(this.OooOoOO, this.OooOo00.OooOo00(), this.OooOo00.OooO0o(), this.OooOo00.OooOO0O());
                        if (this.OooOoO != null && this.OooOo00.OooOo0(this.OooOoO.OooO0OO.OooO00o())) {
                            this.OooOoO.OooO0OO.OooO0o(this.OooOo00.OooOO0o(), this);
                            z = true;
                        }
                    }
                    C4331oo0o0oOO.OooO0o();
                    return z;
                }
                int i2 = this.OooOo0O + 1;
                this.OooOo0O = i2;
                if (i2 >= listOooOOO0.size()) {
                    int i3 = this.OooOo0 + 1;
                    this.OooOo0 = i3;
                    if (i3 >= listOooO0OO.size()) {
                        C4331oo0o0oOO.OooO0o();
                        return false;
                    }
                    this.OooOo0O = 0;
                }
                InterfaceC4889ooooOoO interfaceC4889ooooOoO = listOooO0OO.get(this.OooOo0);
                Class<?> cls = listOooOOO0.get(this.OooOo0O);
                this.OooOoo0 = new C5565ym(this.OooOo00.OooO0O0(), interfaceC4889ooooOoO, this.OooOo00.OooOOOo(), this.OooOo00.OooOo00(), this.OooOo00.OooO0o(), this.OooOo00.OooOOoo(cls), cls, this.OooOo00.OooOO0O());
                File fileOooO0OO = this.OooOo00.OooO0Oo().OooO0OO(this.OooOoo0);
                this.OooOoOO = fileOooO0OO;
                if (fileOooO0OO != null) {
                    this.OooOo0o = interfaceC4889ooooOoO;
                    this.OooOo = this.OooOo00.OooOO0(fileOooO0OO);
                    this.OooOoO0 = 0;
                }
            }
        } catch (Throwable th) {
            C4331oo0o0oOO.OooO0o();
            throw th;
        }
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
    public void OooO0OO(@InterfaceC1485da Exception exc) {
        this.OooOOoo.OooO0OO(this.OooOoo0, exc, this.OooOoO.OooO0OO, EnumC3413oO0oOo.RESOURCE_DISK_CACHE);
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
    public void OooO0o0(Object obj) {
        this.OooOOoo.OooO0o0(this.OooOo0o, obj, this.OooOoO.OooO0OO, EnumC3413oO0oOo.RESOURCE_DISK_CACHE, this.OooOoo0);
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O
    public void cancel() {
        G6.OooO00o<?> oooO00o = this.OooOoO;
        if (oooO00o != null) {
            oooO00o.OooO0OO.cancel();
        }
    }
}
