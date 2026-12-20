.class public Lcom/app/framework/utils/UIDSpoofingHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "UIDSpoofingHelper"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getBestUIDForOperation(Ljava/lang/String;Ljava/lang/String;)I
    .locals 5

    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x4

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "package_operation"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x4

    goto :goto_1

    :sswitch_1
    const-string v0, "job_schedule"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x0

    goto :goto_1

    :sswitch_2
    const-string v0, "content_provider"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x2

    goto :goto_1

    :sswitch_3
    const-string v0, "settings_access"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x3

    goto :goto_1

    :sswitch_4
    const-string v0, "job_enqueue"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_1

    :cond_0
    :goto_0
    const/4 p0, -0x1

    :goto_1
    if-eqz p0, :cond_4

    if-eq p0, v1, :cond_4

    if-eq p0, v3, :cond_3

    if-eq p0, v2, :cond_3

    if-eq p0, v4, :cond_2

    invoke-static {p1}, Lcom/app/framework/utils/UIDSpoofingHelper;->getPackageUID(Ljava/lang/String;)I

    move-result p0

    if-lez p0, :cond_1

    return p0

    :cond_1
    invoke-static {}, Lcom/app/framework/utils/UIDSpoofingHelper;->getSystemUID()I

    move-result p0

    return p0

    :cond_2
    invoke-static {p1}, Lcom/app/framework/utils/UIDSpoofingHelper;->getPackageUID(Ljava/lang/String;)I

    move-result p0

    return p0

    :cond_3
    invoke-static {}, Lcom/app/framework/utils/UIDSpoofingHelper;->getSystemUID()I

    move-result p0

    return p0

    :cond_4
    invoke-static {p1}, Lcom/app/framework/utils/UIDSpoofingHelper;->getJobSchedulingUID(Ljava/lang/String;)I

    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    invoke-static {}, Lcom/app/framework/utils/UIDSpoofingHelper;->getSystemUID()I

    move-result p0

    return p0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7dba3c7a -> :sswitch_4
        -0x4e6d6700 -> :sswitch_3
        -0x2e9d0509 -> :sswitch_2
        0x1ea10cd9 -> :sswitch_1
        0x2ad8e4ae -> :sswitch_0
    .end sparse-switch
.end method

.method public static getJobSchedulingUID(Ljava/lang/String;)I
    .locals 0

    :try_start_0
    invoke-static {p0}, Lcom/app/framework/utils/UIDSpoofingHelper;->getPackageUID(Ljava/lang/String;)I

    move-result p0

    if-lez p0, :cond_0

    return p0

    :cond_0
    invoke-static {}, Lcom/app/framework/utils/UIDSpoofingHelper;->getSystemUID()I

    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    invoke-static {}, Lcom/app/framework/utils/UIDSpoofingHelper;->getSystemUID()I

    move-result p0

    return p0
.end method

.method public static getPackageUID(Ljava/lang/String;)I
    .locals 2

    :try_start_0
    invoke-static {}, Lcom/app/framework/BlackBoxCore;->getContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-static {v0, p0, v1}, Lcom/ninja/engine/oD;->OooO00o(Landroid/content/pm/PackageManager;Ljava/lang/String;I)I

    move-result p0

    if-lez p0, :cond_0

    return p0

    :cond_0
    invoke-static {}, Lcom/app/framework/utils/UIDSpoofingHelper;->getSystemUID()I

    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    invoke-static {}, Lcom/app/framework/utils/UIDSpoofingHelper;->getSystemUID()I

    move-result p0

    return p0
.end method

.method public static getSystemUID()I
    .locals 1

    const/16 v0, 0x3e8

    return v0
.end method

.method public static logUIDInfo(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    :try_start_0
    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v0

    invoke-static {p0, p1}, Lcom/app/framework/utils/UIDSpoofingHelper;->getBestUIDForOperation(Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    invoke-static {p0, p1}, Lcom/app/framework/utils/UIDSpoofingHelper;->needsUIDSpoofing(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    const-string v3, "UID Info - Operation: %s, Package: %s, Current: %d, Best: %d, NeedsSpoofing: %s"

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const/4 v4, 0x5

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object p0, v4, v5

    const/4 p0, 0x1

    aput-object p1, v4, p0

    const/4 p0, 0x2

    aput-object v0, v4, p0

    const/4 p0, 0x3

    aput-object v1, v4, p0

    const/4 p0, 0x4

    aput-object v2, v4, p0

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public static needsUIDSpoofing(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    const/4 p0, 0x1

    :try_start_0
    invoke-static {}, Landroid/os/Process;->myUid()I

    move-result v0

    invoke-static {p1}, Lcom/app/framework/utils/UIDSpoofingHelper;->getPackageUID(Ljava/lang/String;)I

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eq v0, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :catch_0
    :goto_0
    return p0
.end method
