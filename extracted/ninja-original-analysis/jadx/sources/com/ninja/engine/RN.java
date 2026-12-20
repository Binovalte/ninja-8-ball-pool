package com.ninja.engine;

import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("mirror.android.content.pm.PackageInstaller")
public interface RN {

    @InterfaceC2648o0O0Oooo("android.content.pm.PackageInstaller$SessionInfo")
    public interface OooO00o {
        @InterfaceC4258oo0OOoo
        OooO00o _new();

        @InterfaceC2644o0O0OoOo
        boolean active();

        @InterfaceC2644o0O0OoOo
        Bitmap appIcon();

        @InterfaceC2644o0O0OoOo
        CharSequence appLabel();

        @InterfaceC2644o0O0OoOo
        String appPackageName();

        @InterfaceC2644o0O0OoOo
        String installerPackageName();

        @InterfaceC2644o0O0OoOo
        int mode();

        @InterfaceC2644o0O0OoOo
        float progress();

        @InterfaceC2644o0O0OoOo
        String resolvedBaseCodePath();

        @InterfaceC2644o0O0OoOo
        boolean sealed();

        @InterfaceC2644o0O0OoOo
        int sessionId();

        @InterfaceC2644o0O0OoOo
        long sizeBytes();
    }

    @InterfaceC2648o0O0Oooo("android.content.pm.PackageInstaller$SessionParams")
    public interface OooO0O0 {
        @InterfaceC2644o0O0OoOo
        String abiOverride();

        @InterfaceC2644o0O0OoOo
        Bitmap appIcon();

        @InterfaceC2644o0O0OoOo
        long appIconLastModified();

        @InterfaceC2644o0O0OoOo
        String appLabel();

        @InterfaceC2644o0O0OoOo
        String appPackageName();

        @InterfaceC2644o0O0OoOo
        int installFlags();

        @InterfaceC2644o0O0OoOo
        int installLocation();

        @InterfaceC2644o0O0OoOo
        int mode();

        @InterfaceC2644o0O0OoOo
        Uri originatingUri();

        @InterfaceC2644o0O0OoOo
        Uri referrerUri();

        @InterfaceC2644o0O0OoOo
        long sizeBytes();
    }

    @InterfaceC2648o0O0Oooo("android.content.pm.PackageInstaller$SessionParams")
    public interface OooO0OO {
        @InterfaceC2644o0O0OoOo
        String abiOverride();

        @InterfaceC2644o0O0OoOo
        Bitmap appIcon();

        @InterfaceC2644o0O0OoOo
        long appIconLastModified();

        @InterfaceC2644o0O0OoOo
        String appLabel();

        @InterfaceC2644o0O0OoOo
        String appPackageName();

        @InterfaceC2644o0O0OoOo
        String[] grantedRuntimePermissions();

        @InterfaceC2644o0O0OoOo
        int installFlags();

        @InterfaceC2644o0O0OoOo
        int installLocation();

        @InterfaceC2644o0O0OoOo
        int mode();

        @InterfaceC2644o0O0OoOo
        Uri originatingUri();

        @InterfaceC2644o0O0OoOo
        Uri referrerUri();

        @InterfaceC2644o0O0OoOo
        long sizeBytes();

        @InterfaceC2644o0O0OoOo
        String volumeUuid();
    }
}
