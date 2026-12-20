.class public Lcom/app/framework/core/system/pm/BPackage$ActivityIntentInfo;
.super Lcom/app/framework/core/system/pm/BPackage$IntentInfo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/core/system/pm/BPackage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ActivityIntentInfo"
.end annotation


# instance fields
.field public activity:Lcom/app/framework/core/system/pm/BPackage$Activity;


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
