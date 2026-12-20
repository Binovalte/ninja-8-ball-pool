.class public Lcom/app/framework/fake/service/IWindowSessionProxy$AddToDisplayAsUser;
.super Lcom/app/framework/fake/service/IWindowSessionProxy$AddToDisplay;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "addToDisplayAsUser"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IWindowSessionProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AddToDisplayAsUser"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/service/IWindowSessionProxy$AddToDisplay;-><init>()V

    return-void
.end method
