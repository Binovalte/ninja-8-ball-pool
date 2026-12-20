.class public Lcom/app/framework/core/system/pm/BPackage$ServiceIntentInfo;
.super Lcom/app/framework/core/system/pm/BPackage$IntentInfo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/core/system/pm/BPackage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ServiceIntentInfo"
.end annotation


# instance fields
.field public service:Lcom/app/framework/core/system/pm/BPackage$Service;


# direct methods
.method public constructor <init>(Landroid/content/pm/PackageParser$IntentInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/app/framework/core/system/pm/BPackage$IntentInfo;-><init>(Landroid/content/pm/PackageParser$IntentInfo;)V

    return-void
.end method

.method public constructor <init>(Lcom/app/framework/core/system/pm/BPackage$IntentInfo;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/app/framework/core/system/pm/BPackage$IntentInfo;-><init>(Lcom/app/framework/core/system/pm/BPackage$IntentInfo;)V

    return-void
.end method
