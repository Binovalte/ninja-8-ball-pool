package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.ninja.engine.wI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC4324oo0o0Ooo
public class C5404wI extends O00oOoO0 {
    @Override // com.ninja.engine.O00oOoO0, com.ninja.engine.InterfaceC5244tl
    public void OooO0O0(Context context, com.bumptech.glide.OooO00o oooO00o, C5302ul c5302ul) {
        Resources resources = context.getResources();
        InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0OooO0oo = oooO00o.OooO0oo();
        InterfaceC2573o00oooOO interfaceC2573o00oooOOOooO0oO = oooO00o.OooO0oO();
        C3147oI c3147oI = new C3147oI(c5302ul.OooO0oO(), resources.getDisplayMetrics(), interfaceC2734o0OOOo0OooO0oo, interfaceC2573o00oooOOOooO0oO);
        C2386o00O0o c2386o00O0o = new C2386o00O0o(interfaceC2573o00oooOOOooO0oO, interfaceC2734o0OOOo0OooO0oo);
        C2829o0OoOOo0 c2829o0OoOOo0 = new C2829o0OoOOo0(c3147oI);
        Cv cv = new Cv(c3147oI, interfaceC2573o00oooOOOooO0oO);
        C2842o0OoOoo0 c2842o0OoOoo0 = new C2842o0OoOoo0(context, interfaceC2573o00oooOOOooO0oO, interfaceC2734o0OOOo0OooO0oo);
        c5302ul.OooOOoo(C5302ul.OooOOO0, ByteBuffer.class, Bitmap.class, c2829o0OoOOo0).OooOOoo(C5302ul.OooOOO0, InputStream.class, Bitmap.class, cv).OooOOoo(C5302ul.OooOOO, ByteBuffer.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, c2829o0OoOOo0)).OooOOoo(C5302ul.OooOOO, InputStream.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, cv)).OooOOoo(C5302ul.OooOOO0, ByteBuffer.class, Bitmap.class, new C2825o0OoOOO0(c2386o00O0o)).OooOOoo(C5302ul.OooOOO0, InputStream.class, Bitmap.class, new C5633zv(c2386o00O0o)).OooOOo(ByteBuffer.class, C4953pI.class, c2842o0OoOoo0).OooOOo(InputStream.class, C4953pI.class, new Iv(c2842o0OoOoo0, interfaceC2573o00oooOOOooO0oO)).OooOOOo(C4953pI.class, new C5016qI());
    }
}
