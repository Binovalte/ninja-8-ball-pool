.class Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LoggingServiceBinder"
.end annotation


# static fields
.field private static final LTAG:Ljava/lang/String; = "GmsSvcProxy"


# instance fields
.field private final mDesc:Ljava/lang/String;

.field private final mReal:Landroid/os/IBinder;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    iput-object p1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mReal:Landroid/os/IBinder;

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    const-string p2, "unknown"

    :goto_0
    iput-object p2, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    return-void
.end method

.method public static synthetic OooO00o(I)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->lambda$onTransact$0(I)Z

    move-result p0

    return p0
.end method

.method private static synthetic lambda$onTransact$0(I)Z
    .locals 1

    const/16 v0, 0x20

    if-lt p0, v0, :cond_0

    const/16 v0, 0x7f

    if-lt p0, v0, :cond_1

    :cond_0
    const/16 v0, 0x2e

    if-ne p0, v0, :cond_2

    :cond_1
    const/4 p0, 0x1

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private static readSafeParcelStatusCode(Landroid/os/Parcel;)I
    .locals 5

    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result v0

    const v1, -0xb0bb

    const/4 v2, -0x1

    if-eq v0, v1, :cond_0

    return v2

    :cond_0
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result v0

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v1

    add-int/2addr v1, v0

    :goto_0
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v0

    if-ge v0, v1, :cond_3

    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result v0

    const v3, 0xffff

    and-int v4, v0, v3

    ushr-int/lit8 v0, v0, 0x10

    and-int/2addr v0, v3

    if-ne v0, v3, :cond_1

    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result v0

    :cond_1
    const/4 v3, 0x1

    if-ne v4, v3, :cond_2

    const/4 v3, 0x4

    if-ne v0, v3, :cond_2

    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result v2

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v3

    add-int/2addr v3, v0

    invoke-virtual {p0, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    goto :goto_0

    :cond_3
    invoke-virtual {p0, v1}, Landroid/os/Parcel;->setDataPosition(I)V

    return v2
.end method

.method private static writeSafeParcelGameRunToken(Landroid/os/Parcel;Ljava/lang/String;)V
    .locals 5

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v0

    const v1, -0xb0bb

    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v2

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v3

    const v4, -0xffff

    invoke-virtual {p0, v4}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v1

    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result p1

    add-int/lit8 v3, v3, 0x4

    invoke-virtual {p0, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    sub-int v1, p1, v1

    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0, p1}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result p1

    add-int/lit8 v0, v0, 0x4

    invoke-virtual {p0, v0}, Landroid/os/Parcel;->setDataPosition(I)V

    sub-int v0, p1, v2

    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0, p1}, Landroid/os/Parcel;->setDataPosition(I)V

    return-void
.end method

.method private static writeSafeParcelStatus(Landroid/os/Parcel;I)V
    .locals 3

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v0

    const v1, -0xb0bb

    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result v1

    const v2, 0x40001

    invoke-virtual {p0, v2}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0, p1}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0}, Landroid/os/Parcel;->dataPosition()I

    move-result p1

    add-int/lit8 v0, v0, 0x4

    invoke-virtual {p0, v0}, Landroid/os/Parcel;->setDataPosition(I)V

    sub-int v0, p1, v1

    invoke-virtual {p0, v0}, Landroid/os/Parcel;->writeInt(I)V

    invoke-virtual {p0, p1}, Landroid/os/Parcel;->setDataPosition(I)V

    return-void
.end method


# virtual methods
.method public getInterfaceDescriptor()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    return-object v0
.end method

.method public isBinderAlive()Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mReal:Landroid/os/IBinder;

    invoke-interface {v0}, Landroid/os/IBinder;->isBinderAlive()Z

    move-result v0

    return v0
.end method

.method public linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    .locals 1
    .param p1    # Landroid/os/IBinder$DeathRecipient;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    :try_start_0
    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public onTransact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    .locals 11
    .param p2    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    const/4 v0, 0x1

    iget-object v1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    const-string v2, "IGamesConnectService"

    const/4 v3, 0x2

    const/4 v4, 0x0

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    const-string v5, "callback"

    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_7

    if-ne p1, v3, :cond_7

    :cond_0
    :try_start_0
    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v1

    invoke-virtual {p2, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    move-result v6

    const/16 v7, 0x190

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    const/4 v7, 0x0

    :goto_0
    const/16 v8, 0x20

    if-ge v7, v6, :cond_2

    invoke-virtual {p2, v7}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    move-result v9

    if-lez v9, :cond_1

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_1
    const-string v8, "%08x"

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result v9

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    new-array v10, v0, [Ljava/lang/Object;

    aput-object v9, v10, v4

    invoke-static {v8, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v7, v7, 0x4

    goto :goto_0

    :catch_0
    nop

    goto/16 :goto_3

    :cond_2
    invoke-virtual {p2, v4}, Landroid/os/Parcel;->setDataPosition(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    move-result v5

    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v6

    sub-int/2addr v5, v6

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v7, 0x0

    :goto_1
    const/16 v9, 0x28

    invoke-static {v5, v9}, Ljava/lang/Math;->min(II)I

    move-result v9

    if-ge v7, v9, :cond_4

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    move-result v9

    if-lez v9, :cond_3

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result v9

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    add-int/lit8 v7, v7, 0x4

    goto :goto_1

    :catch_1
    :cond_4
    :try_start_2
    invoke-virtual {p2, v4}, Landroid/os/Parcel;->setDataPosition(I)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    const/4 v5, 0x0

    :goto_2
    :try_start_3
    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    move-result v6

    add-int/lit8 v6, v6, -0x4

    if-ge v5, v6, :cond_6

    invoke-virtual {p2, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result v6

    if-le v6, v3, :cond_5

    const/16 v7, 0xc8

    if-ge v6, v7, :cond_5

    add-int/lit8 v7, v5, 0x4

    mul-int/lit8 v6, v6, 0x2

    add-int/2addr v6, v7

    add-int/2addr v6, v3

    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    move-result v7
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    if-gt v6, v7, :cond_5

    :try_start_4
    invoke-virtual {p2, v5}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_5

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-le v7, v3, :cond_5

    invoke-static {v6}, Lcom/ninja/engine/oo0o;->OooO00o(Ljava/lang/String;)Ljava/util/stream/IntStream;

    move-result-object v6

    new-instance v7, Lcom/app/framework/fake/delegate/OooO00o;

    invoke-direct {v7}, Lcom/app/framework/fake/delegate/OooO00o;-><init>()V

    invoke-static {v6, v7}, Lcom/ninja/engine/oo0oO000;->OooO00o(Ljava/util/stream/IntStream;Ljava/util/function/IntPredicate;)Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    :catch_2
    :cond_5
    add-int/lit8 v5, v5, 0x4

    goto :goto_2

    :catch_3
    :cond_6
    :try_start_5
    invoke-virtual {p2, v1}, Landroid/os/Parcel;->setDataPosition(I)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    :cond_7
    :goto_3
    iget-object v1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    if-eqz v1, :cond_9

    const-string v5, "IGamesConnectCallbacks"

    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_9

    if-ne p1, v3, :cond_9

    :try_start_6
    invoke-virtual {p2, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    invoke-virtual {p2, v1}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    move-result v1

    if-eqz v1, :cond_8

    invoke-static {p2}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->readSafeParcelStatusCode(Landroid/os/Parcel;)I

    move-result v1

    if-eqz v1, :cond_8

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "bb-grtoken-"

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v5
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    :try_start_7
    const-string v6, "com.google.android.gms.games.internal.connect.IGamesConnectCallbacks"

    invoke-virtual {v5, v6}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Landroid/os/Parcel;->writeInt(I)V

    invoke-static {v5, v4}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->writeSafeParcelStatus(Landroid/os/Parcel;I)V

    invoke-virtual {v5, v0}, Landroid/os/Parcel;->writeInt(I)V

    invoke-static {v5, v1}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->writeSafeParcelGameRunToken(Landroid/os/Parcel;Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v1, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mReal:Landroid/os/IBinder;

    invoke-interface {v1, p1, v5, p3, p4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :try_start_8
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_4

    :catch_4
    const/4 v1, 0x1

    goto :goto_4

    :catchall_0
    move-exception v1

    :try_start_9
    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    throw v1
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_5

    :catch_5
    :cond_8
    const/4 v1, 0x0

    :goto_4
    invoke-virtual {p2, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    goto :goto_5

    :cond_9
    const/4 v1, 0x0

    :goto_5
    const/4 v5, 0x0

    if-nez v1, :cond_d

    iget-object v6, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    if-eqz v6, :cond_d

    invoke-virtual {v6, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_d

    if-ne p1, v3, :cond_d

    :try_start_a
    invoke-virtual {p2, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v2, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mDesc:Ljava/lang/String;

    invoke-virtual {p2, v2}, Landroid/os/Parcel;->enforceInterface(Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v2

    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    move-result-object v3

    invoke-virtual {p2}, Landroid/os/Parcel;->dataPosition()I

    move-result v6
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_8

    if-eqz v3, :cond_d

    :try_start_b
    invoke-interface {v3}, Landroid/os/IBinder;->getInterfaceDescriptor()Ljava/lang/String;

    move-result-object v7
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6

    goto :goto_6

    :catch_6
    move-object v7, v5

    :goto_6
    :try_start_c
    new-instance v8, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;

    if-eqz v7, :cond_a

    goto :goto_7

    :cond_a
    const-string v7, "games-auth-callback"

    :goto_7
    invoke-direct {v8, v3, v7}, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v3
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_8

    :try_start_d
    invoke-virtual {v3, p2, v4, v2}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    invoke-virtual {v3, v8}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    invoke-virtual {p2}, Landroid/os/Parcel;->dataSize()I

    move-result v2

    sub-int/2addr v2, v6

    if-lez v2, :cond_b

    invoke-virtual {v3, p2, v6, v2}, Landroid/os/Parcel;->appendFrom(Landroid/os/Parcel;II)V

    goto :goto_8

    :catch_7
    nop

    goto :goto_9

    :cond_b
    :goto_8
    invoke-virtual {v3, v4}, Landroid/os/Parcel;->setDataPosition(I)V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_7

    :cond_c
    move-object v5, v3

    goto :goto_a

    :catch_8
    nop

    move-object v3, v5

    :goto_9
    if-eqz v3, :cond_c

    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    :cond_d
    :goto_a
    if-eqz v1, :cond_e

    return v0

    :cond_e
    if-eqz v5, :cond_f

    move-object p2, v5

    :cond_f
    :try_start_e
    invoke-virtual {p2, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2, p3, p4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    move-result p1

    if-eqz p3, :cond_10

    invoke-virtual {p3}, Landroid/os/Parcel;->dataSize()I

    move-result p2

    if-lez p2, :cond_10

    invoke-virtual {p3}, Landroid/os/Parcel;->dataPosition()I

    move-result p2
    :try_end_e
    .catch Landroid/os/RemoteException; {:try_start_e .. :try_end_e} :catch_a
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    :try_start_f
    invoke-virtual {p3, v4}, Landroid/os/Parcel;->setDataPosition(I)V

    invoke-virtual {p3}, Landroid/os/Parcel;->readInt()I
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_9
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    :catch_9
    :try_start_10
    invoke-virtual {p3, p2}, Landroid/os/Parcel;->setDataPosition(I)V

    goto :goto_b

    :catchall_1
    move-exception p1

    goto :goto_d

    :catch_a
    move-exception p1

    goto :goto_c

    :catchall_2
    move-exception p1

    invoke-virtual {p3, p2}, Landroid/os/Parcel;->setDataPosition(I)V

    throw p1
    :try_end_10
    .catch Landroid/os/RemoteException; {:try_start_10 .. :try_end_10} :catch_a
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    :cond_10
    :goto_b
    if-eqz v5, :cond_11

    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    :cond_11
    return p1

    :goto_c
    :try_start_11
    throw p1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    :goto_d
    if-eqz v5, :cond_12

    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    :cond_12
    throw p1
.end method

.method public pingBinder()Z
    .locals 1

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mReal:Landroid/os/IBinder;

    invoke-interface {v0}, Landroid/os/IBinder;->pingBinder()Z

    move-result v0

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
    .locals 1
    .param p1    # Landroid/os/IBinder$DeathRecipient;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object v0, p0, Lcom/app/framework/fake/delegate/GmsBrokerBinderProxy$LoggingServiceBinder;->mReal:Landroid/os/IBinder;

    invoke-interface {v0, p1, p2}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    move-result p1

    return p1
.end method
