.class Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$FakeGamesServiceBinder;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FakeGamesServiceBinder"
.end annotation


# static fields
.field private static final FTAG:Ljava/lang/String; = "FakeGamesSvc"


# instance fields
.field private final mDesc:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    iput-object p1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$FakeGamesServiceBinder;->mDesc:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getInterfaceDescriptor()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$FakeGamesServiceBinder;->mDesc:Ljava/lang/String;

    return-object v0
.end method

.method public isBinderAlive()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    .locals 0
    .param p1    # Landroid/os/IBinder$DeathRecipient;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    return-void
.end method

.method public onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 0
    .param p2    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    if-eqz p3, :cond_3

    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    const/16 p2, 0x1394

    if-eq p1, p2, :cond_2

    const/16 p2, 0x2f03

    if-eq p1, p2, :cond_1

    const/16 p2, 0x2f04

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    goto :goto_1

    :cond_0
    const p1, 0xc8000

    goto :goto_0

    :cond_1
    const/high16 p1, 0x300000

    goto :goto_0

    :cond_2
    const-string p1, "fakePlayerId"

    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    :cond_3
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public pingBinder()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 p1, 0x0

    return-object p1
.end method

.method public unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z
    .locals 0
    .param p1    # Landroid/os/IBinder$DeathRecipient;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    const/4 p1, 0x1

    return p1
.end method
