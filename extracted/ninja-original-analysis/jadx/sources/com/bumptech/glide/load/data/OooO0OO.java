package com.bumptech.glide.load.data;

import com.ninja.engine.C1634fl;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2573o00oooOO;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0OO implements com.bumptech.glide.load.data.OooO00o<InputStream> {
    public static final int OooO0O0 = 5242880;
    public final C1634fl OooO00o;

    public static final class OooO00o implements com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<InputStream> {
        public final InterfaceC2573o00oooOO OooO00o;

        public OooO00o(InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
            this.OooO00o = interfaceC2573o00oooOO;
        }

        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        public Class<InputStream> OooO00o() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public com.bumptech.glide.load.data.OooO00o<InputStream> OooO0O0(InputStream inputStream) {
            return new OooO0OO(inputStream, this.OooO00o);
        }
    }

    public OooO0OO(InputStream inputStream, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        C1634fl c1634fl = new C1634fl(inputStream, interfaceC2573o00oooOO);
        this.OooO00o = c1634fl;
        c1634fl.mark(5242880);
    }

    public void OooO00o() {
        this.OooO00o.OooO0O0();
    }

    @Override // com.bumptech.glide.load.data.OooO00o
    public void OooO0O0() {
        this.OooO00o.OooO0OO();
    }

    @Override // com.bumptech.glide.load.data.OooO00o
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public InputStream OooO0OO() throws IOException {
        this.OooO00o.reset();
        return this.OooO00o;
    }
}
