.class public interface abstract Lcom/ninja/engine/OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/o0O0Oooo;
    value = "android.app.ActivityThread"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/OooO0OO$OooO00o;,
        Lcom/ninja/engine/OooO0OO$OooO0o0;,
        Lcom/ninja/engine/OooO0OO$OooO0oO;,
        Lcom/ninja/engine/OooO0OO$OooO0o;,
        Lcom/ninja/engine/OooO0OO$OooO0oo;,
        Lcom/ninja/engine/OooO0OO$OooO0O0;,
        Lcom/ninja/engine/OooO0OO$OooO0Oo;,
        Lcom/ninja/engine/OooO0OO$OooO0OO;
    }
.end annotation


# virtual methods
.method public abstract currentActivityThread()Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract currentApplication()Landroid/app/Application;
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract currentPackageName()Ljava/lang/String;
    .annotation runtime Lcom/ninja/engine/o0O0oO0o;
    .end annotation
.end method

.method public abstract getActivityClient(Landroid/os/IBinder;)Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract getApplicationThread()Landroid/os/IBinder;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract getHandler()Landroid/os/Handler;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract getLaunchingActivity(Landroid/os/IBinder;)Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract getPackageInfo(Landroid/content/pm/ApplicationInfo;Ljava/lang/Object;I)Ljava/lang/Object;
    .param p2    # Ljava/lang/Object;
        .annotation runtime Lcom/ninja/engine/o0O0oO0;
            value = "android.content.res.CompatibilityInfo"
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract getProcessName()Ljava/lang/String;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract getSystemContext()Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract mActivities()Ljava/util/Map;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Landroid/os/IBinder;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method

.method public abstract mAppThread()Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation
.end method

.method public abstract mBoundApplication()Ljava/lang/Object;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation
.end method

.method public abstract mH()Landroid/os/Handler;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation
.end method

.method public abstract mInitialApplication()Landroid/app/Application;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation
.end method

.method public abstract mInstrumentation()Landroid/app/Instrumentation;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation
.end method

.method public abstract mLocalProvidersByName()Ljava/util/Map;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end method

.method public abstract mPackages()Ljava/util/Map;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/ref/WeakReference<",
            "*>;>;"
        }
    .end annotation
.end method

.method public abstract mProviderMap()Ljava/util/Map;
    .annotation runtime Lcom/ninja/engine/o0O0OoOo;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "**>;"
        }
    .end annotation
.end method

.method public abstract performNewIntents(Landroid/os/IBinder;Ljava/util/List;)V
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract sPackageManager()Landroid/os/IInterface;
    .annotation runtime Lcom/ninja/engine/o0O0oO0O;
    .end annotation
.end method

.method public abstract sPermissionManager()Landroid/os/IInterface;
    .annotation runtime Lcom/ninja/engine/o0O0oO0O;
    .end annotation
.end method

.method public abstract sendActivityResult(Landroid/os/IBinder;Ljava/lang/String;IILandroid/content/Intent;)V
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method
