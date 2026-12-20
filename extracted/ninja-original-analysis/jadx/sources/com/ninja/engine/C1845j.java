package com.ninja.engine;

import java.io.File;

/* JADX INFO: renamed from: com.ninja.engine.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1845j {

    @InterfaceC0711Ka
    public final InterfaceC5385w OooO00o;

    @InterfaceC0711Ka
    public final InterfaceC5324v OooO0O0;
    public final boolean OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.j$OooO0O0 */
    public static final class OooO0O0 {

        @InterfaceC0711Ka
        public InterfaceC5385w OooO00o;

        @InterfaceC0711Ka
        public InterfaceC5324v OooO0O0;
        public boolean OooO0OO = false;

        /* JADX INFO: renamed from: com.ninja.engine.j$OooO0O0$OooO00o */
        public class OooO00o implements InterfaceC5324v {
            public final /* synthetic */ File OooO00o;

            public OooO00o(File file) {
                this.OooO00o = file;
            }

            @Override // com.ninja.engine.InterfaceC5324v
            @InterfaceC1485da
            public File OooO00o() {
                if (this.OooO00o.isDirectory()) {
                    return this.OooO00o;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.j$OooO0O0$OooO0O0, reason: collision with other inner class name */
        public class C0082OooO0O0 implements InterfaceC5324v {
            public final /* synthetic */ InterfaceC5324v OooO00o;

            public C0082OooO0O0(InterfaceC5324v interfaceC5324v) {
                this.OooO00o = interfaceC5324v;
            }

            @Override // com.ninja.engine.InterfaceC5324v
            @InterfaceC1485da
            public File OooO00o() {
                File fileOooO00o = this.OooO00o.OooO00o();
                if (fileOooO00o.isDirectory()) {
                    return fileOooO00o;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        @InterfaceC1485da
        public C1845j OooO00o() {
            return new C1845j(this.OooO00o, this.OooO0O0, this.OooO0OO);
        }

        @InterfaceC1485da
        public OooO0O0 OooO0O0(boolean z) {
            this.OooO0OO = z;
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0OO(@InterfaceC1485da File file) {
            if (this.OooO0O0 != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.OooO0O0 = new OooO00o(file);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0Oo(@InterfaceC1485da InterfaceC5324v interfaceC5324v) {
            if (this.OooO0O0 != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.OooO0O0 = new C0082OooO0O0(interfaceC5324v);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0o0(@InterfaceC1485da InterfaceC5385w interfaceC5385w) {
            this.OooO00o = interfaceC5385w;
            return this;
        }
    }

    public C1845j(@InterfaceC0711Ka InterfaceC5385w interfaceC5385w, @InterfaceC0711Ka InterfaceC5324v interfaceC5324v, boolean z) {
        this.OooO00o = interfaceC5385w;
        this.OooO0O0 = interfaceC5324v;
        this.OooO0OO = z;
    }
}
