.class public Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSenderWithSourceToken;
.super Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSender;
.source "SourceFile"


# annotations
.annotation runtime Lcom/app/framework/fake/hook/ProxyMethod;
    value = "getIntentSenderWithSourceToken"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/service/IActivityManagerProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "GetIntentSenderWithSourceToken"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/service/IActivityManagerProxy$GetIntentSender;-><init>()V

    return-void
.end method
