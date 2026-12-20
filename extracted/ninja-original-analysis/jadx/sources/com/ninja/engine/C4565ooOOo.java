package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.ninja.engine.ooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class C4565ooOOo {

    /* JADX INFO: renamed from: com.ninja.engine.ooOOo$OooO00o */
    public static final class OooO00o implements ImageDecoder.OnHeaderDecodedListener {
        public final /* synthetic */ InterfaceC4245oo0OOO00<ImageDecoder, ImageDecoder.ImageInfo, ImageDecoder.Source, C1736hE> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4245oo0OOO00<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, C1736hE> interfaceC4245oo0OOO00) {
            this.OooO00o = interfaceC4245oo0OOO00;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            this.OooO00o.OooOo0o(imageDecoder, imageInfo, source);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOOo$OooO0O0 */
    public static final class OooO0O0 implements ImageDecoder.OnHeaderDecodedListener {
        public final /* synthetic */ InterfaceC4245oo0OOO00<ImageDecoder, ImageDecoder.ImageInfo, ImageDecoder.Source, C1736hE> OooO00o;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0O0(InterfaceC4245oo0OOO00<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, C1736hE> interfaceC4245oo0OOO00) {
            this.OooO00o = interfaceC4245oo0OOO00;
        }

        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            this.OooO00o.OooOo0o(imageDecoder, imageInfo, source);
        }
    }

    @InterfaceC1300am(28)
    @InterfaceC1993ka
    public static final Bitmap OooO00o(@InterfaceC1993ka ImageDecoder.Source source, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, C1736hE> interfaceC4245oo0OOO00) {
        return ImageDecoder.decodeBitmap(source, C4573ooOOo0o.OooO00o(new OooO00o(interfaceC4245oo0OOO00)));
    }

    @InterfaceC1300am(28)
    @InterfaceC1993ka
    public static final Drawable OooO0O0(@InterfaceC1993ka ImageDecoder.Source source, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, C1736hE> interfaceC4245oo0OOO00) {
        return ImageDecoder.decodeDrawable(source, C4573ooOOo0o.OooO00o(new OooO0O0(interfaceC4245oo0OOO00)));
    }
}
