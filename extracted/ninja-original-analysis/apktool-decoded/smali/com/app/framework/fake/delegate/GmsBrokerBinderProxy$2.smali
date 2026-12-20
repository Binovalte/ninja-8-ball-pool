.class Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$2;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->wrapCallbackForLogging(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$realBinder:Landroid/os/IBinder;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$2;->val$realBinder:Landroid/os/IBinder;

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    return-void
.end method


# virtual methods
.method public getInterfaceDescriptor()Ljava/lang/String;
    .locals 1

    :try_start_0
    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$2;->val$realBinder:Landroid/os/IBinder;

    invoke-interface {v0}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const-string v0, "com.google.android.gms.common.internal.IGmsCallbacks"

    return-object v0
.end method

.method public onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 8
    .param p2    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const-string v0, "com.google.android.gms.common.internal.IGmsCallbacks"

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq p1, v1, :cond_1

    const/4 v1, 0x3

    if-ne p1, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$2;->val$realBinder:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2, p3, p4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    move-result p1

    return p1

    :cond_1
    :goto_0
    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p2, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p2, v0}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result v3

    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v4

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v5

    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v6
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz v5, :cond_3

    if-nez v3, :cond_3

    :try_start_1
    invoke-interface {v5}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-object v0, v1

    :goto_1
    :try_start_2
    new-instance v3, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;

    invoke-direct {v3, v5, v0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    if-eqz v0, :cond_2

    const-string v5, "games.internal.connect"

    invoke-virtual {v0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {v3}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;->OooO0O0(Landroid/os/IBinder;)V

    goto :goto_2

    :catch_1
    move-exception v0

    move-object v3, v1

    goto :goto_5

    :cond_2
    :goto_2
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    :try_start_3
    invoke-virtual {v0, p2, v2, v4}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    invoke-virtual {v0, v3}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    move-result v3

    sub-int/2addr v3, v6

    if-lez v3, :cond_5

    invoke-virtual {v0, p2, v6, v3}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_4

    :catch_2
    move-exception v3

    move-object v7, v3

    move-object v3, v0

    move-object v0, v7

    goto :goto_5

    :cond_3
    if-eqz v3, :cond_7

    if-nez v5, :cond_7

    :try_start_4
    const-string v3, "com.google.android.gms.games.internal.IGamesService"

    new-instance v4, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$FakeGamesServiceBinder;

    invoke-direct {v4, v3}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$FakeGamesServiceBinder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    :try_start_5
    invoke-virtual {p2, v2}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p2, v0}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v0

    invoke-virtual {v3, p2, v2, v0}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    invoke-virtual {v3, v2}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {v3, v4}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v0

    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    move-result v4

    sub-int/2addr v4, v0

    if-lez v4, :cond_4

    invoke-virtual {v3, p2, v0, v4}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_3

    :catch_3
    move-exception v0

    goto :goto_5

    :cond_4
    :goto_3
    move-object v0, v3

    :cond_5
    :goto_4
    :try_start_6
    invoke-virtual {v0, v2}, Landroid/os/Parcel;->setDataPosition(I)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2

    move-object v1, v0

    goto :goto_6

    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    goto :goto_6

    :cond_6
    move-object v1, v3

    :cond_7
    :goto_6
    if-eqz v1, :cond_0

    :try_start_7
    iget-object p2, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$2;->val$realBinder:Landroid/os/IBinder;

    invoke-interface {p2, p1, v1, p3, p4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    move-result p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    return p1

    :catchall_0
    move-exception p1

    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    throw p1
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
