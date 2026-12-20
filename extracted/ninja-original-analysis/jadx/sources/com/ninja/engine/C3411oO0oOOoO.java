package com.ninja.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oO0oOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3411oO0oOOoO implements InterfaceC3416oO0oOo0O, InterfaceC3414oO0oOo0.OooO00o<Object> {
    public final List<InterfaceC4889ooooOoO> OooOOoo;
    public List<G6<File, ?>> OooOo;
    public final InterfaceC3416oO0oOo0O.OooO00o OooOo0;
    public final C3153oO<?> OooOo00;
    public int OooOo0O;
    public InterfaceC4889ooooOoO OooOo0o;
    public volatile G6.OooO00o<?> OooOoO;
    public int OooOoO0;
    public File OooOoOO;

    public C3411oO0oOOoO(C3153oO<?> c3153oO, InterfaceC3416oO0oOo0O.OooO00o oooO00o) {
        this(c3153oO.OooO0OO(), c3153oO, oooO00o);
    }

    private boolean OooO0O0() {
        return this.OooOoO0 < this.OooOo.size();
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O
    public boolean OooO00o() {
        C4331oo0o0oOO.OooO00o("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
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
                if (i2 >= this.OooOOoo.size()) {
                    C4331oo0o0oOO.OooO0o();
                    return false;
                }
                InterfaceC4889ooooOoO interfaceC4889ooooOoO = this.OooOOoo.get(this.OooOo0O);
                File fileOooO0OO = this.OooOo00.OooO0Oo().OooO0OO(new C3412oO0oOOoo(interfaceC4889ooooOoO, this.OooOo00.OooOOOo()));
                this.OooOoOO = fileOooO0OO;
                if (fileOooO0OO != null) {
                    this.OooOo0o = interfaceC4889ooooOoO;
                    this.OooOo = this.OooOo00.OooOO0(fileOooO0OO);
                    this.OooOoO0 = 0;
                }
            } catch (Throwable th) {
                C4331oo0o0oOO.OooO0o();
                throw th;
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
    public void OooO0OO(@InterfaceC1485da Exception exc) {
        this.OooOo0.OooO0OO(this.OooOo0o, exc, this.OooOoO.OooO0OO, EnumC3413oO0oOo.DATA_DISK_CACHE);
    }

    @Override // com.ninja.engine.InterfaceC3414oO0oOo0.OooO00o
    public void OooO0o0(Object obj) {
        this.OooOo0.OooO0o0(this.OooOo0o, obj, this.OooOoO.OooO0OO, EnumC3413oO0oOo.DATA_DISK_CACHE, this.OooOo0o);
    }

    @Override // com.ninja.engine.InterfaceC3416oO0oOo0O
    public void cancel() {
        G6.OooO00o<?> oooO00o = this.OooOoO;
        if (oooO00o != null) {
            oooO00o.OooO0OO.cancel();
        }
    }

    public C3411oO0oOOoO(List<InterfaceC4889ooooOoO> list, C3153oO<?> c3153oO, InterfaceC3416oO0oOo0O.OooO00o oooO00o) {
        this.OooOo0O = -1;
        this.OooOOoo = list;
        this.OooOo00 = c3153oO;
        this.OooOo0 = oooO00o;
    }
}
