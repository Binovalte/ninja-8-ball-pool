package com.ninja.engine;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* JADX INFO: renamed from: com.ninja.engine.oOO00oOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(api = 28)
public final class C3485oOO00oOo implements ImageDecoder.OnHeaderDecodedListener {
    public static final String OooO0oo = "ImageDecoder";
    public final C4420ooO00o0O OooO00o = C4420ooO00o0O.OooO0OO();
    public final int OooO0O0;
    public final int OooO0OO;
    public final EnumC3454oO0ooooo OooO0Oo;
    public final boolean OooO0o;
    public final AbstractC3591oOOOO0Oo OooO0o0;
    public final EnumC5298uh OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.oOO00oOo$OooO00o */
    public class OooO00o implements ImageDecoder.OnPartialImageListener {
        public OooO00o() {
        }

        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public boolean onPartialImage(@InterfaceC1485da ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public C3485oOO00oOo(int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        this.OooO0O0 = i;
        this.OooO0OO = i2;
        this.OooO0Oo = (EnumC3454oO0ooooo) c0466Bc.OooO0OO(C3587oOOOO.OooO0oO);
        this.OooO0o0 = (AbstractC3591oOOOO0Oo) c0466Bc.OooO0OO(AbstractC3591oOOOO0Oo.OooO0oo);
        C5293uc<Boolean> c5293uc = C3587oOOOO.OooOO0O;
        this.OooO0o = c0466Bc.OooO0OO(c5293uc) != null && ((Boolean) c0466Bc.OooO0OO(c5293uc)).booleanValue();
        this.OooO0oO = (EnumC5298uh) c0466Bc.OooO0OO(C3587oOOOO.OooO0oo);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public void onHeaderDecoded(@InterfaceC1485da ImageDecoder imageDecoder, @InterfaceC1485da ImageDecoder.ImageInfo imageInfo, @InterfaceC1485da ImageDecoder.Source source) {
        ColorSpace.Named named;
        imageDecoder.setAllocator(this.OooO00o.OooO0oO(this.OooO0O0, this.OooO0OO, this.OooO0o, false) ? 3 : 1);
        if (this.OooO0Oo == EnumC3454oO0ooooo.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new OooO00o());
        Size size = imageInfo.getSize();
        int width = this.OooO0O0;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.OooO0OO;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fOooO0O0 = this.OooO0o0.OooO0O0(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fOooO0O0);
        int iRound2 = Math.round(size.getHeight() * fOooO0O0);
        if (Log.isLoggable(OooO0oo, 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Resizing from [");
            sb.append(size.getWidth());
            sb.append("x");
            sb.append(size.getHeight());
            sb.append("] to [");
            sb.append(iRound);
            sb.append("x");
            sb.append(iRound2);
            sb.append("] scaleFactor: ");
            sb.append(fOooO0O0);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        EnumC5298uh enumC5298uh = this.OooO0oO;
        if (enumC5298uh != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                if (enumC5298uh == EnumC5298uh.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    named = ColorSpace.Named.DISPLAY_P3;
                }
                imageDecoder.setTargetColorSpace(ColorSpace.get(named));
            }
            if (i < 26) {
                return;
            }
            named = ColorSpace.Named.SRGB;
            imageDecoder.setTargetColorSpace(ColorSpace.get(named));
        }
    }
}
