.class public interface abstract Lcom/app/framework/core/system/pm/IBPackageInstallerService;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/IInterface;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/core/system/pm/IBPackageInstallerService$_Parcel;,
        Lcom/app/framework/core/system/pm/IBPackageInstallerService$Stub;,
        Lcom/app/framework/core/system/pm/IBPackageInstallerService$Default;
    }
.end annotation


# static fields
.field public static final DESCRIPTOR:Ljava/lang/String; = "com.app.framework.core.system.pm.IBPackageInstallerService"


# virtual methods
.method public abstract clearPackage(Lcom/app/framework/core/system/pm/BPackageSettings;I)I
.end method

.method public abstract installPackageAsUser(Lcom/app/framework/core/system/pm/BPackageSettings;I)I
.end method

.method public abstract uninstallPackageAsUser(Lcom/app/framework/core/system/pm/BPackageSettings;ZI)I
.end method

.method public abstract updatePackage(Lcom/app/framework/core/system/pm/BPackageSettings;)I
.end method
