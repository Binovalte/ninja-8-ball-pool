package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.ColorSpace;

/* JADX INFO: renamed from: com.ninja.engine.oO0OOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3320oO0OOooO {
    public static final int OooO(@InterfaceC3158oO0000O int i) {
        return (i >> 8) & 255;
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooO00o(long j) {
        return Color.red(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooO0O0(@InterfaceC1993ka Color color) {
        return color.getComponent(0);
    }

    public static final int OooO0OO(@InterfaceC3158oO0000O int i) {
        return (i >> 24) & 255;
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooO0Oo(long j) {
        return Color.green(j);
    }

    public static final int OooO0o(@InterfaceC3158oO0000O int i) {
        return (i >> 16) & 255;
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooO0o0(@InterfaceC1993ka Color color) {
        return color.getComponent(1);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooO0oO(long j) {
        return Color.blue(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooO0oo(@InterfaceC1993ka Color color) {
        return color.getComponent(2);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOO0(long j) {
        return Color.alpha(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOO0O(@InterfaceC1993ka Color color) {
        return color.getComponent(3);
    }

    public static final int OooOO0o(@InterfaceC3158oO0000O int i) {
        return i & 255;
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final long OooOOO(@InterfaceC3158oO0000O int i, @InterfaceC1993ka ColorSpace colorSpace) {
        return Color.convert(i, colorSpace);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final long OooOOO0(@InterfaceC3158oO0000O int i, @InterfaceC1993ka ColorSpace.Named named) {
        return Color.convert(i, ColorSpace.get(named));
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final long OooOOOO(long j, @InterfaceC1993ka ColorSpace.Named named) {
        return Color.convert(j, ColorSpace.get(named));
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final long OooOOOo(long j, @InterfaceC1993ka ColorSpace colorSpace) {
        return Color.convert(j, colorSpace);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    @SuppressLint({"ClassVerificationFailure"})
    public static final Color OooOOo(@InterfaceC1993ka Color color, @InterfaceC1993ka ColorSpace colorSpace) {
        return color.convert(colorSpace);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    @SuppressLint({"ClassVerificationFailure"})
    public static final Color OooOOo0(@InterfaceC1993ka Color color, @InterfaceC1993ka ColorSpace.Named named) {
        return color.convert(ColorSpace.get(named));
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOOoo(long j) {
        return Color.alpha(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOo(long j) {
        return Color.green(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOo0(long j) {
        return Color.blue(j);
    }

    public static final int OooOo00(@InterfaceC3158oO0000O int i) {
        return (i >> 24) & 255;
    }

    public static final int OooOo0O(@InterfaceC3158oO0000O int i) {
        return i & 255;
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    @SuppressLint({"ClassVerificationFailure"})
    public static final ColorSpace OooOo0o(long j) {
        return Color.colorSpace(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOoO(@InterfaceC3158oO0000O int i) {
        return Color.luminance(i);
    }

    public static final int OooOoO0(@InterfaceC3158oO0000O int i) {
        return (i >> 8) & 255;
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOoOO(long j) {
        return Color.luminance(j);
    }

    public static final int OooOoo(@InterfaceC3158oO0000O int i) {
        return (i >> 16) & 255;
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final float OooOoo0(long j) {
        return Color.red(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final boolean OooOooO(long j) {
        return Color.isSrgb(j);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final boolean OooOooo(long j) {
        return Color.isWideGamut(j);
    }

    @InterfaceC1300am(26)
    @InterfaceC3158oO0000O
    @SuppressLint({"ClassVerificationFailure"})
    public static final int Oooo0(long j) {
        return Color.toArgb(j);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    @SuppressLint({"ClassVerificationFailure"})
    public static final Color Oooo000(@InterfaceC1993ka Color color, @InterfaceC1993ka Color color2) {
        return C3179oO000o0o.OooOo0o(color2, color);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    @SuppressLint({"ClassVerificationFailure"})
    public static final Color Oooo00O(@InterfaceC3158oO0000O int i) {
        return Color.valueOf(i);
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    @SuppressLint({"ClassVerificationFailure"})
    public static final Color Oooo00o(long j) {
        return Color.valueOf(j);
    }

    @InterfaceC3158oO0000O
    public static final int Oooo0O0(@InterfaceC1993ka String str) {
        return Color.parseColor(str);
    }

    @InterfaceC1300am(26)
    @SuppressLint({"ClassVerificationFailure"})
    public static final long Oooo0OO(@InterfaceC3158oO0000O int i) {
        return Color.pack(i);
    }
}
