.class public interface abstract Lcom/ninja/engine/iL;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/o0O0OoO0;
    value = "android.app.ActivityThread"
.end annotation


# virtual methods
.method public abstract _check_currentActivityThread()Ljava/lang/reflect/Method;
    .annotation runtime Lcom/ninja/engine/o0O0o00o;
    .end annotation
.end method

.method public abstract _check_currentApplication()Ljava/lang/reflect/Method;
    .annotation runtime Lcom/ninja/engine/o0O0o00o;
    .end annotation
.end method

.method public abstract _check_currentPackageName()Ljava/lang/reflect/Method;
    .annotation runtime Lcom/ninja/engine/o0O0o00o;
    .end annotation
.end method

.method public abstract _check_sPackageManager()Ljava/lang/reflect/Field;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo0;
    .end annotation
.end method

.method public abstract _check_sPermissionManager()Ljava/lang/reflect/Field;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo0;
    .end annotation
.end method

.method public abstract _set_sPackageManager(Ljava/lang/Object;)V
    .annotation runtime Lcom/ninja/engine/o0O0OooO;
    .end annotation
.end method

.method public abstract _set_sPermissionManager(Ljava/lang/Object;)V
    .annotation runtime Lcom/ninja/engine/o0O0OooO;
    .end annotation
.end method

.method public abstract currentActivityThread()Ljava/lang/Object;
.end method

.method public abstract currentApplication()Landroid/app/Application;
.end method

.method public abstract currentPackageName()Ljava/lang/String;
.end method

.method public abstract sPackageManager()Landroid/os/IInterface;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo;
    .end annotation
.end method

.method public abstract sPermissionManager()Landroid/os/IInterface;
    .annotation runtime Lcom/ninja/engine/o0O0Ooo;
    .end annotation
.end method
