package com.ninja.engine;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.ninja.engine.o000ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2353o000ooo0 implements InterfaceC4889ooooOoO {
    public final int OooO0OO;
    public final InterfaceC4889ooooOoO OooO0Oo;

    public C2353o000ooo0(int i, InterfaceC4889ooooOoO interfaceC4889ooooOoO) {
        this.OooO0OO = i;
        this.OooO0Oo = interfaceC4889ooooOoO;
    }

    @InterfaceC1485da
    public static InterfaceC4889ooooOoO OooO0OO(@InterfaceC1485da Context context) {
        return new C2353o000ooo0(context.getResources().getConfiguration().uiMode & 48, C2541o00oOooo.OooO0OO(context));
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public void OooO0O0(@InterfaceC1485da MessageDigest messageDigest) {
        this.OooO0Oo.OooO0O0(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.OooO0OO).array());
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public boolean equals(Object obj) {
        if (!(obj instanceof C2353o000ooo0)) {
            return false;
        }
        C2353o000ooo0 c2353o000ooo0 = (C2353o000ooo0) obj;
        return this.OooO0OO == c2353o000ooo0.OooO0OO && this.OooO0Oo.equals(c2353o000ooo0.OooO0Oo);
    }

    @Override // com.ninja.engine.InterfaceC4889ooooOoO
    public int hashCode() {
        return C1465dF.OooOOo(this.OooO0Oo, this.OooO0OO);
    }
}
