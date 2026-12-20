package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oO0oOo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3415oO0oOo00<DataType> implements InterfaceC3538oOO0oo0.OooO0O0 {
    public final InterfaceC3767oOo0000<DataType> OooO00o;
    public final DataType OooO0O0;
    public final C0466Bc OooO0OO;

    public C3415oO0oOo00(InterfaceC3767oOo0000<DataType> interfaceC3767oOo0000, DataType datatype, C0466Bc c0466Bc) {
        this.OooO00o = interfaceC3767oOo0000;
        this.OooO0O0 = datatype;
        this.OooO0OO = c0466Bc;
    }

    @Override // com.ninja.engine.InterfaceC3538oOO0oo0.OooO0O0
    public boolean OooO00o(@InterfaceC1485da File file) {
        return this.OooO00o.OooO0O0(this.OooO0O0, file, this.OooO0OO);
    }
}
