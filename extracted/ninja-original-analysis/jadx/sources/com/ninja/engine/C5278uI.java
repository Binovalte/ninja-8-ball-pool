package com.ninja.engine;

import com.bumptech.glide.integration.webp.WebpFrame;

/* JADX INFO: renamed from: com.ninja.engine.uI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5278uI {
    public final int OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;
    public final int OooO0Oo;
    public final int OooO0o;
    public final int OooO0o0;
    public final boolean OooO0oO;
    public final boolean OooO0oo;

    public C5278uI(int i, WebpFrame webpFrame) {
        this.OooO00o = i;
        this.OooO0O0 = webpFrame.getXOffest();
        this.OooO0OO = webpFrame.getYOffest();
        this.OooO0Oo = webpFrame.getWidth();
        this.OooO0o0 = webpFrame.getHeight();
        this.OooO0o = webpFrame.getDurationMs();
        this.OooO0oO = webpFrame.isBlendWithPreviousFrame();
        this.OooO0oo = webpFrame.shouldDisposeToBackgroundColor();
    }

    public String toString() {
        return "frameNumber=" + this.OooO00o + ", xOffset=" + this.OooO0O0 + ", yOffset=" + this.OooO0OO + ", width=" + this.OooO0Oo + ", height=" + this.OooO0o0 + ", duration=" + this.OooO0o + ", blendPreviousFrame=" + this.OooO0oO + ", disposeBackgroundColor=" + this.OooO0oo;
    }
}
