package com.ninja.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOo0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2835o0OoOo0O implements InterfaceC0478Bm<ByteBuffer, C4304oo0o00O0> {
    public static final String OooO0o = "BufferGifDecoder";
    public static final OooO00o OooO0oO = new OooO00o();
    public static final OooO0O0 OooO0oo = new OooO0O0();
    public final Context OooO00o;
    public final List<ImageHeaderParser> OooO0O0;
    public final OooO0O0 OooO0OO;
    public final OooO00o OooO0Oo;
    public final C4302oo0o000o OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOo0O$OooO00o */
    @PH
    public static class OooO00o {
        public InterfaceC4298oo0o00 OooO00o(InterfaceC4298oo0o00.OooO00o oooO00o, C4313oo0o0O00 c4313oo0o0O00, ByteBuffer byteBuffer, int i) {
            return new Tu(oooO00o, c4313oo0o0O00, byteBuffer, i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOo0O$OooO0O0 */
    @PH
    public static class OooO0O0 {
        public final Queue<C4315oo0o0O0o> OooO00o = C1465dF.OooO0oO(0);

        public synchronized C4315oo0o0O0o OooO00o(ByteBuffer byteBuffer) {
            C4315oo0o0O0o c4315oo0o0O0oPoll;
            try {
                c4315oo0o0O0oPoll = this.OooO00o.poll();
                if (c4315oo0o0O0oPoll == null) {
                    c4315oo0o0O0oPoll = new C4315oo0o0O0o();
                }
            } catch (Throwable th) {
                throw th;
            }
            return c4315oo0o0O0oPoll.OooOOo0(byteBuffer);
        }

        public synchronized void OooO0O0(C4315oo0o0O0o c4315oo0o0O0o) {
            c4315oo0o0O0o.OooO00o();
            this.OooO00o.offer(c4315oo0o0O0o);
        }
    }

    public C2835o0OoOo0O(Context context) {
        this(context, com.bumptech.glide.OooO00o.OooO0o0(context).OooOOO().OooO0oO(), com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oo(), com.bumptech.glide.OooO00o.OooO0o0(context).OooO0oO());
    }

    public static int OooO0o0(C4313oo0o0O00 c4313oo0o0O00, int i, int i2) {
        int iMin = Math.min(c4313oo0o0O00.OooO00o() / i2, c4313oo0o0O00.OooO0Oo() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable(OooO0o, 2) && iMax > 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("Downsampling GIF, sampleSize: ");
            sb.append(iMax);
            sb.append(", target dimens: [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("], actual dimens: [");
            sb.append(c4313oo0o0O00.OooO0Oo());
            sb.append("x");
            sb.append(c4313oo0o0O00.OooO00o());
            sb.append("]");
        }
        return iMax;
    }

    @InterfaceC0711Ka
    public final C4306oo0o00Oo OooO0OO(ByteBuffer byteBuffer, int i, int i2, C4315oo0o0O0o c4315oo0o0O0o, C0466Bc c0466Bc) {
        long jOooO0O0 = C4699ooo00O0.OooO0O0();
        try {
            C4313oo0o0O00 c4313oo0o0O00OooO0Oo = c4315oo0o0O0o.OooO0Oo();
            if (c4313oo0o0O00OooO0Oo.OooO0O0() > 0 && c4313oo0o0O00OooO0Oo.OooO0OO() == 0) {
                Bitmap.Config config = c0466Bc.OooO0OO(C4325oo0o0o.OooO00o) == EnumC3454oO0ooooo.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC4298oo0o00 interfaceC4298oo0o00OooO00o = this.OooO0Oo.OooO00o(this.OooO0o0, c4313oo0o0O00OooO0Oo, byteBuffer, OooO0o0(c4313oo0o0O00OooO0Oo, i, i2));
                interfaceC4298oo0o00OooO00o.OooO(config);
                interfaceC4298oo0o00OooO00o.OooO0Oo();
                Bitmap bitmapOooO0OO = interfaceC4298oo0o00OooO00o.OooO0OO();
                if (bitmapOooO0OO == null) {
                    return null;
                }
                return new C4306oo0o00Oo(new C4304oo0o00O0(this.OooO00o, interfaceC4298oo0o00OooO00o, C2104mE.OooO0OO(), i, i2, bitmapOooO0OO));
            }
            return null;
        } finally {
            if (Log.isLoggable(OooO0o, 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Decoded GIF from stream in ");
                sb.append(C4699ooo00O0.OooO00o(jOooO0O0));
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public C4306oo0o00Oo OooO00o(@InterfaceC1485da ByteBuffer byteBuffer, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        C4315oo0o0O0o c4315oo0o0O0oOooO00o = this.OooO0OO.OooO00o(byteBuffer);
        try {
            return OooO0OO(byteBuffer, i, i2, c4315oo0o0O0oOooO00o, c0466Bc);
        } finally {
            this.OooO0OO.OooO0O0(c4315oo0o0O0oOooO00o);
        }
    }

    @Override // com.ninja.engine.InterfaceC0478Bm
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public boolean OooO0O0(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da C0466Bc c0466Bc) throws IOException {
        return !((Boolean) c0466Bc.OooO0OO(C4325oo0o0o.OooO0O0)).booleanValue() && com.bumptech.glide.load.OooO00o.OooO0oO(this.OooO0O0, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public C2835o0OoOo0O(Context context, List<ImageHeaderParser> list, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC2573o00oooOO interfaceC2573o00oooOO) {
        this(context, list, interfaceC2734o0OOOo0, interfaceC2573o00oooOO, OooO0oo, OooO0oO);
    }

    @PH
    public C2835o0OoOo0O(Context context, List<ImageHeaderParser> list, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC2573o00oooOO interfaceC2573o00oooOO, OooO0O0 oooO0O0, OooO00o oooO00o) {
        this.OooO00o = context.getApplicationContext();
        this.OooO0O0 = list;
        this.OooO0Oo = oooO00o;
        this.OooO0o0 = new C4302oo0o000o(interfaceC2734o0OOOo0, interfaceC2573o00oooOO);
        this.OooO0OO = oooO0O0;
    }
}
