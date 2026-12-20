.class public Lcom/app/framework/core/system/notification/BNotificationManagerService;
.super Lcom/app/framework/core/system/notification/IBNotificationManagerService$Stub;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/core/system/ISystemService;


# static fields
.field public static final CHANNEL_BLACK:Ljava/lang/String; = "@black-"

.field public static final GROUP_BLACK:Ljava/lang/String; = "@black-group-"

.field private static final sService:Lcom/app/framework/core/system/notification/BNotificationManagerService;


# instance fields
.field private mNotificationChannelManager:Lcom/app/framework/core/system/notification/NotificationChannelManager;

.field private final mNotificationRecords:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/app/framework/core/system/notification/NotificationRecord;",
            ">;"
        }
    .end annotation
.end field

.field private final mRealNotificationManager:Landroid/app/NotificationManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/app/framework/core/system/notification/BNotificationManagerService;

    invoke-direct {v0}, Lcom/app/framework/core/system/notification/BNotificationManagerService;-><init>()V

    sput-object v0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->sService:Lcom/app/framework/core/system/notification/BNotificationManagerService;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/app/framework/core/system/notification/IBNotificationManagerService$Stub;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mNotificationRecords:Ljava/util/Map;

    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "notification"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    iput-object v0, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    return-void
.end method

.method public static get()Lcom/app/framework/core/system/notification/BNotificationManagerService;
    .locals 1

    sget-object v0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->sService:Lcom/app/framework/core/system/notification/BNotificationManagerService;

    return-object v0
.end method

.method private getBlackChannelId(Ljava/lang/String;I)Ljava/lang/String;
    .locals 2

    if-eqz p1, :cond_1

    const-string v0, "@black-"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_1
    :goto_0
    return-object p1
.end method

.method private getBlackGroupId(Ljava/lang/String;I)Ljava/lang/String;
    .locals 2

    if-eqz p1, :cond_1

    const-string v0, "@black-group-"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_1
    :goto_0
    return-object p1
.end method

.method public static getNotificationId(IILjava/lang/String;)I
    .locals 1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result p0

    return p0
.end method

.method private getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "-"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mNotificationRecords:Ljava/util/Map;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mNotificationRecords:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/framework/core/system/notification/NotificationRecord;

    if-nez v0, :cond_0

    new-instance v0, Lcom/app/framework/core/system/notification/NotificationRecord;

    invoke-direct {v0}, Lcom/app/framework/core/system/notification/NotificationRecord;-><init>()V

    iget-object v1, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mNotificationRecords:Ljava/util/Map;

    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p2

    return-object v0

    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private getRealChannelId(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    if-eqz p1, :cond_1

    const-string v0, "@black-"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    aget-object p1, p1, v0

    :cond_1
    :goto_0
    return-object p1
.end method

.method private getRealGroupId(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    if-eqz p1, :cond_1

    const-string v0, "@black-group-"

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    aget-object p1, p1, v0

    :cond_1
    :goto_0
    return-object p1
.end method

.method private handleNotificationChannel(Landroid/app/NotificationChannel;I)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    const-class v0, Lcom/ninja/engine/oooO0Ooo;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oooO0Ooo;

    invoke-interface {v0}, Lcom/ninja/engine/oooO0Ooo;->mId()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackChannelId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/oooO0Ooo;->_set_mId(Ljava/lang/Object;)V

    invoke-static {p1}, Lcom/ninja/engine/o0O0o0;->OooO00o(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackGroupId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/ninja/engine/o0O0o0O;->OooO00o(Landroid/app/NotificationChannel;Ljava/lang/String;)V

    return-void
.end method

.method private handleNotificationGroup(Landroid/app/NotificationChannelGroup;I)V
    .locals 2

    const-class v0, Lcom/ninja/engine/O000Oo;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/O000Oo;

    invoke-interface {p1}, Lcom/ninja/engine/O000Oo;->mId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackGroupId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/ninja/engine/O000Oo;->_set_mId(Ljava/lang/Object;)V

    invoke-interface {p1}, Lcom/ninja/engine/O000Oo;->mChannels()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/oa;->OooO00o(Ljava/lang/Object;)Landroid/app/NotificationChannel;

    move-result-object v0

    invoke-virtual {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->createNotificationChannel(Landroid/app/NotificationChannel;I)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method private removeNotificationRecord(Ljava/lang/String;I)V
    .locals 1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "-"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mNotificationRecords:Ljava/util/Map;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mNotificationRecords:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit p2

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private resetNotificationChannel(Landroid/app/NotificationChannel;)V
    .locals 2

    const-class v0, Lcom/ninja/engine/oooO0Ooo;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oooO0Ooo;

    invoke-interface {p1}, Lcom/ninja/engine/oooO0Ooo;->mId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getRealChannelId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/ninja/engine/oooO0Ooo;->_set_mId(Ljava/lang/Object;)V

    return-void
.end method

.method private resetNotificationGroup(Landroid/app/NotificationChannelGroup;)V
    .locals 2

    const-class v0, Lcom/ninja/engine/O000Oo;

    const/4 v1, 0x0

    invoke-static {v0, p1, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/O000Oo;

    invoke-interface {p1}, Lcom/ninja/engine/O000Oo;->mId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getRealGroupId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/ninja/engine/O000Oo;->_set_mId(Ljava/lang/Object;)V

    invoke-interface {p1}, Lcom/ninja/engine/O000Oo;->mChannels()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/oa;->OooO00o(Ljava/lang/Object;)Landroid/app/NotificationChannel;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->resetNotificationChannel(Landroid/app/NotificationChannel;)V

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public cancelNotificationWithTag(ILjava/lang/String;I)V
    .locals 1

    invoke-static {}, Lcom/app/framework/core/system/BProcessManagerService;->get()Lcom/app/framework/core/system/BProcessManagerService;

    move-result-object p2

    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    move-result v0

    invoke-virtual {p2, v0}, Lcom/app/framework/core/system/BProcessManagerService;->findProcessByPid(I)Lcom/app/framework/core/system/ProcessRecord;

    move-result-object p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p2}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, p1, v0}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationId(IILjava/lang/String;)I

    move-result p1

    iget-object v0, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-virtual {v0, p1}, Landroid/app/NotificationManager;->cancel(I)V

    invoke-virtual {p2}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2, p3}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object p2

    iget-object p3, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mIds:Ljava/util/Set;

    monitor-enter p3

    :try_start_0
    iget-object p2, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mIds:Ljava/util/Set;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    monitor-exit p3

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public createNotificationChannel(Landroid/app/NotificationChannel;I)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    move-result v0

    invoke-static {}, Lcom/app/framework/core/system/BProcessManagerService;->get()Lcom/app/framework/core/system/BProcessManagerService;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/app/framework/core/system/BProcessManagerService;->findProcessByPid(I)Lcom/app/framework/core/system/ProcessRecord;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->handleNotificationChannel(Landroid/app/NotificationChannel;I)V

    iget-object v1, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-static {v1, p1}, Lcom/ninja/engine/o0OOo0Oo;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannel;)V

    invoke-direct {p0, p1}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->resetNotificationChannel(Landroid/app/NotificationChannel;)V

    invoke-virtual {v0}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object p2

    iget-object v0, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    monitor-enter v0

    :try_start_0
    iget-object p2, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    invoke-static {p1}, Lcom/ninja/engine/o0O0o0o0;->OooO00o(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public createNotificationChannelGroup(Landroid/app/NotificationChannelGroup;I)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    move-result v0

    invoke-static {}, Lcom/app/framework/core/system/BProcessManagerService;->get()Lcom/app/framework/core/system/BProcessManagerService;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/app/framework/core/system/BProcessManagerService;->findProcessByPid(I)Lcom/app/framework/core/system/ProcessRecord;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->handleNotificationGroup(Landroid/app/NotificationChannelGroup;I)V

    iget-object v1, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-static {v1, p1}, Lcom/ninja/engine/o0oOo0O0;->OooO00o(Landroid/app/NotificationManager;Landroid/app/NotificationChannelGroup;)V

    invoke-direct {p0, p1}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->resetNotificationGroup(Landroid/app/NotificationChannelGroup;)V

    invoke-virtual {v0}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object p2

    iget-object v0, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannelGroups:Ljava/util/Map;

    monitor-enter v0

    :try_start_0
    iget-object p2, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannelGroups:Ljava/util/Map;

    invoke-static {p1}, Lcom/ninja/engine/o0O0o0OO;->OooO00o(Landroid/app/NotificationChannelGroup;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public deleteNotificationChannel(Ljava/lang/String;I)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    move-result v0

    invoke-static {}, Lcom/app/framework/core/system/BProcessManagerService;->get()Lcom/app/framework/core/system/BProcessManagerService;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/app/framework/core/system/BProcessManagerService;->findProcessByPid(I)Lcom/app/framework/core/system/ProcessRecord;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object v0

    iget-object v1, v0, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/oa;->OooO00o(Ljava/lang/Object;)Landroid/app/NotificationChannel;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {p1}, Lcom/ninja/engine/o0O0o0o0;->OooO00o(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackChannelId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-static {p2, p1}, Lcom/ninja/engine/o0O0o0o;->OooO00o(Landroid/app/NotificationManager;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public deleteNotificationChannelGroup(Ljava/lang/String;I)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    move-result v0

    invoke-static {}, Lcom/app/framework/core/system/BProcessManagerService;->get()Lcom/app/framework/core/system/BProcessManagerService;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/app/framework/core/system/BProcessManagerService;->findProcessByPid(I)Lcom/app/framework/core/system/ProcessRecord;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object v0

    iget-object v1, v0, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannelGroups:Ljava/util/Map;

    monitor-enter v1

    :try_start_0
    iget-object v0, v0, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannelGroups:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/Da;->OooO00o(Ljava/lang/Object;)Landroid/app/NotificationChannelGroup;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {p1}, Lcom/ninja/engine/o0O0o0OO;->OooO00o(Landroid/app/NotificationChannelGroup;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackGroupId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-static {p2, p1}, Lcom/ninja/engine/o0O0o0Oo;->OooO00o(Landroid/app/NotificationManager;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public deletePackageNotification(Ljava/lang/String;I)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object v0

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v0, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannelGroups:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/Da;->OooO00o(Ljava/lang/Object;)Landroid/app/NotificationChannelGroup;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/o0O0o0OO;->OooO00o(Landroid/app/NotificationChannelGroup;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackGroupId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-static {v3, v2}, Lcom/ninja/engine/o0O0o0Oo;->OooO00o(Landroid/app/NotificationManager;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget-object v1, v0, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/oa;->OooO00o(Ljava/lang/Object;)Landroid/app/NotificationChannel;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/o0O0o0o0;->OooO00o(Landroid/app/NotificationChannel;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackChannelId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-static {v3, v2}, Lcom/ninja/engine/o0O0o0o;->OooO00o(Landroid/app/NotificationManager;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v0, v0, Lcom/app/framework/core/system/notification/NotificationRecord;->mIds:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    iget-object v2, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v2, v1}, Landroid/app/NotificationManager;->cancel(I)V

    goto :goto_2

    :cond_2
    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->removeNotificationRecord(Ljava/lang/String;I)V

    return-void
.end method

.method public enqueueNotificationWithTag(ILjava/lang/String;Landroid/app/Notification;I)V
    .locals 2

    invoke-static {}, Lcom/app/framework/core/system/BProcessManagerService;->get()Lcom/app/framework/core/system/BProcessManagerService;

    move-result-object p2

    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    move-result v0

    invoke-virtual {p2, v0}, Lcom/app/framework/core/system/BProcessManagerService;->findProcessByPid(I)Lcom/app/framework/core/system/ProcessRecord;

    move-result-object p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p2}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p4, p1, v0}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationId(IILjava/lang/String;)I

    move-result p1

    invoke-static {}, Lcom/app/framework/utils/compat/BuildCompat;->isOreo()Z

    move-result v0

    if-eqz v0, :cond_2

    const-class v0, Lcom/ninja/engine/TL;

    const/4 v1, 0x0

    invoke-static {v0, p3, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/TL;

    invoke-interface {v0}, Lcom/ninja/engine/TL;->_check_mChannelId()Ljava/lang/reflect/Field;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Lcom/ninja/engine/TL;->mChannelId()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, p4}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackChannelId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/TL;->_set_mChannelId(Ljava/lang/Object;)V

    :cond_1
    invoke-interface {v0}, Lcom/ninja/engine/TL;->_check_mGroupKey()Ljava/lang/reflect/Field;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Lcom/ninja/engine/TL;->mGroupKey()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, p4}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getBlackGroupId(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/TL;->_set_mGroupKey(Ljava/lang/Object;)V

    :cond_2
    invoke-virtual {p2}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2, p4}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object p2

    iget-object p4, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mIds:Ljava/util/Set;

    monitor-enter p4

    :try_start_0
    iget-object p2, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mIds:Ljava/util/Set;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    monitor-exit p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p2, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mRealNotificationManager:Landroid/app/NotificationManager;

    invoke-virtual {p2, p1, p3}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public getNotificationChannel(Ljava/lang/String;I)Landroid/app/NotificationChannel;
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1a
    .end annotation

    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    move-result v0

    invoke-static {}, Lcom/app/framework/core/system/BProcessManagerService;->get()Lcom/app/framework/core/system/BProcessManagerService;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/app/framework/core/system/BProcessManagerService;->findProcessByPid(I)Lcom/app/framework/core/system/ProcessRecord;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {v0}, Lcom/app/framework/core/system/ProcessRecord;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object p2

    iget-object v0, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    monitor-enter v0

    :try_start_0
    iget-object p2, p2, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Lcom/ninja/engine/oa;->OooO00o(Ljava/lang/Object;)Landroid/app/NotificationChannel;

    move-result-object p1

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public getNotificationChannelGroups(Ljava/lang/String;I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannelGroup;",
            ">;"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object p1

    iget-object p2, p1, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannelGroups:Ljava/util/Map;

    monitor-enter p2

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object p1, p1, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannelGroups:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    monitor-exit p2

    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public getNotificationChannels(Ljava/lang/String;I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Landroid/app/NotificationChannel;",
            ">;"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Lcom/app/framework/core/system/notification/BNotificationManagerService;->getNotificationRecord(Ljava/lang/String;I)Lcom/app/framework/core/system/notification/NotificationRecord;

    move-result-object p1

    iget-object p2, p1, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    monitor-enter p2

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object p1, p1, Lcom/app/framework/core/system/notification/NotificationRecord;->mNotificationChannels:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    monitor-exit p2

    return-object v0

    :catchall_0
    move-exception p1

    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public systemReady()V
    .locals 1

    invoke-static {}, Lcom/app/framework/core/system/notification/NotificationChannelManager;->get()Lcom/app/framework/core/system/notification/NotificationChannelManager;

    move-result-object v0

    iput-object v0, p0, Lcom/app/framework/core/system/notification/BNotificationManagerService;->mNotificationChannelManager:Lcom/app/framework/core/system/notification/NotificationChannelManager;

    return-void
.end method
