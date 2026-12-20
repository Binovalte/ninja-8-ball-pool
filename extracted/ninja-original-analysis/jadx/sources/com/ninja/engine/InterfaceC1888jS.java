package com.ninja.engine;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageParser;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.util.DisplayMetrics;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.jS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2648o0O0Oooo("android.content.pm.PackageParser")
public interface InterfaceC1888jS {

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO00o */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$Activity")
    public interface OooO00o {
        @InterfaceC2644o0O0OoOo
        ActivityInfo info();
    }

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO0O0 */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$Component")
    public interface OooO0O0 {
        @InterfaceC2644o0O0OoOo
        String className();

        @InterfaceC2644o0O0OoOo
        ComponentName componentName();

        @InterfaceC2644o0O0OoOo
        List<IntentFilter> intents();
    }

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO0OO */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$Package")
    public interface OooO0OO {
        @InterfaceC2644o0O0OoOo
        List activities();

        @InterfaceC2644o0O0OoOo
        Bundle mAppMetaData();

        @InterfaceC2644o0O0OoOo
        String mSharedUserId();

        @InterfaceC2644o0O0OoOo
        Signature[] mSignatures();

        @InterfaceC2644o0O0OoOo
        Object mSigningDetails();

        @InterfaceC2644o0O0OoOo
        Integer mVersionCode();

        @InterfaceC2644o0O0OoOo
        String packageName();

        @InterfaceC2644o0O0OoOo
        List permissionGroups();

        @InterfaceC2644o0O0OoOo
        List permissions();

        @InterfaceC2644o0O0OoOo
        List<String> protectedBroadcasts();

        @InterfaceC2644o0O0OoOo
        List providers();

        @InterfaceC2644o0O0OoOo
        List receivers();

        @InterfaceC2644o0O0OoOo
        List<String> requestedPermissions();

        @InterfaceC2644o0O0OoOo
        List services();
    }

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$Permission")
    public interface InterfaceC1889OooO0Oo {
        @InterfaceC2644o0O0OoOo
        PermissionInfo info();
    }

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO0o */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$Provider")
    public interface OooO0o {
        @InterfaceC2644o0O0OoOo
        ProviderInfo info();
    }

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$PermissionGroup")
    public interface InterfaceC1890OooO0o0 {
        @InterfaceC2644o0O0OoOo
        PermissionGroupInfo info();
    }

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$Service")
    public interface InterfaceC1891OooO0oO {
        @InterfaceC2644o0O0OoOo
        ServiceInfo info();
    }

    /* JADX INFO: renamed from: com.ninja.engine.jS$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC2648o0O0Oooo("android.content.pm.PackageParser$SigningDetails")
    public interface InterfaceC1892OooO0oo {
        @InterfaceC2653o0O0o00O
        Boolean hasPastSigningCertificates();

        @InterfaceC2653o0O0o00O
        Boolean hasSignatures();

        @InterfaceC2644o0O0OoOo
        Signature[] pastSigningCertificates();

        @InterfaceC2644o0O0OoOo
        Signature[] signatures();
    }

    @InterfaceC4258oo0OOoo
    PackageParser _new(String str);

    @InterfaceC2653o0O0o00O
    void collectCertificates(PackageParser.Package r1, int i);

    @InterfaceC2653o0O0o00O
    PackageParser.Package parsePackage(File file, String str, DisplayMetrics displayMetrics, int i);
}
