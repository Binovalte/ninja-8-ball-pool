.class public Lcom/app/framework/fake/service/ITelephonyManagerProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetNeighboringCellInfo;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetNetworkTypeForSubscriber;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetNetworkOperator;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetAllCellInfo;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetCellLocation;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetDeviceIdWithFeature;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetSubscriberId;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$getLine1NumberForDisplay;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$IsUserDataEnabled;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetMeidForSlot;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$getImeiForSlot;,
        Lcom/app/framework/fake/service/ITelephonyManagerProxy$GetDeviceId;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "ITelephonyManagerProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "phone"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 4

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "phone"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-class v3, Lcom/ninja/engine/zx;

    invoke-static {v3, v1, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ninja/engine/zx;

    invoke-interface {v1, v0}, Lcom/ninja/engine/zx;->asInterface(Landroid/os/IBinder;)Landroid/os/IInterface;

    move-result-object v0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "phone"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
