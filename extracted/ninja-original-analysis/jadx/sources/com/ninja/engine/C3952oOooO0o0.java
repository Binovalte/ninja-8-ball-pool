package com.ninja.engine;

import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3952oOooO0o0 {

    @InterfaceC1993ka
    public final File OooO00o;

    @InterfaceC1993ka
    public final List<File> OooO0O0;

    /* JADX WARN: Multi-variable type inference failed */
    public C3952oOooO0o0(@InterfaceC1993ka File file, @InterfaceC1993ka List<? extends File> list) {
        C4897ooooo0.OooOOOo(file, "root");
        C4897ooooo0.OooOOOo(list, "segments");
        this.OooO00o = file;
        this.OooO0O0 = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C3952oOooO0o0 OooO0Oo(C3952oOooO0o0 c3952oOooO0o0, File file, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            file = c3952oOooO0o0.OooO00o;
        }
        if ((i & 2) != 0) {
            list = c3952oOooO0o0.OooO0O0;
        }
        return c3952oOooO0o0.OooO0OO(file, list);
    }

    public final boolean OooO() {
        String path = this.OooO00o.getPath();
        C4897ooooo0.OooOOOO(path, "getPath(...)");
        return path.length() > 0;
    }

    @InterfaceC1993ka
    public final File OooO00o() {
        return this.OooO00o;
    }

    @InterfaceC1993ka
    public final List<File> OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC1993ka
    public final C3952oOooO0o0 OooO0OO(@InterfaceC1993ka File file, @InterfaceC1993ka List<? extends File> list) {
        C4897ooooo0.OooOOOo(file, "root");
        C4897ooooo0.OooOOOo(list, "segments");
        return new C3952oOooO0o0(file, list);
    }

    @InterfaceC1993ka
    public final String OooO0o() {
        String path = this.OooO00o.getPath();
        C4897ooooo0.OooOOOO(path, "getPath(...)");
        return path;
    }

    @InterfaceC1993ka
    public final File OooO0o0() {
        return this.OooO00o;
    }

    @InterfaceC1993ka
    public final List<File> OooO0oO() {
        return this.OooO0O0;
    }

    public final int OooO0oo() {
        return this.OooO0O0.size();
    }

    @InterfaceC1993ka
    public final File OooOO0(int i, int i2) {
        if (i < 0 || i > i2 || i2 > OooO0oo()) {
            throw new IllegalArgumentException();
        }
        List<File> listSubList = this.OooO0O0.subList(i, i2);
        String str = File.separator;
        C4897ooooo0.OooOOOO(str, "separator");
        return new File(C3124o0ooooo0.o00OO00o(listSubList, str, null, null, 0, null, null, 62, null));
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3952oOooO0o0)) {
            return false;
        }
        C3952oOooO0o0 c3952oOooO0o0 = (C3952oOooO0o0) obj;
        return C4897ooooo0.OooO0oO(this.OooO00o, c3952oOooO0o0.OooO00o) && C4897ooooo0.OooO0oO(this.OooO0O0, c3952oOooO0o0.OooO0O0);
    }

    public int hashCode() {
        return (this.OooO00o.hashCode() * 31) + this.OooO0O0.hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return "FilePathComponents(root=" + this.OooO00o + ", segments=" + this.OooO0O0 + ')';
    }
}
