package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.oOO0ooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3548oOO0ooOo implements InterfaceC3538oOO0oo0.OooO00o {
    public final long OooO0OO;
    public final OooO0OO OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOo$OooO00o */
    public class OooO00o implements OooO0OO {
        public final /* synthetic */ String OooO00o;

        public OooO00o(String str) {
            this.OooO00o = str;
        }

        @Override // com.ninja.engine.C3548oOO0ooOo.OooO0OO
        public File OooO00o() {
            return new File(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOo$OooO0O0 */
    public class OooO0O0 implements OooO0OO {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooO0O0(String str, String str2) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
        }

        @Override // com.ninja.engine.C3548oOO0ooOo.OooO0OO
        public File OooO00o() {
            return new File(this.OooO00o, this.OooO0O0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOo$OooO0OO */
    public interface OooO0OO {
        File OooO00o();
    }

    public C3548oOO0ooOo(OooO0OO oooO0OO, long j) {
        this.OooO0OO = j;
        this.OooO0Oo = oooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC3538oOO0oo0.OooO00o
    public InterfaceC3538oOO0oo0 OooO00o() {
        File fileOooO00o = this.OooO0Oo.OooO00o();
        if (fileOooO00o == null) {
            return null;
        }
        if (fileOooO00o.isDirectory() || fileOooO00o.mkdirs()) {
            return C3550oOO0ooo0.OooO0Oo(fileOooO00o, this.OooO0OO);
        }
        return null;
    }

    public C3548oOO0ooOo(String str, long j) {
        this(new OooO00o(str), j);
    }

    public C3548oOO0ooOo(String str, String str2, long j) {
        this(new OooO0O0(str, str2), j);
    }
}
