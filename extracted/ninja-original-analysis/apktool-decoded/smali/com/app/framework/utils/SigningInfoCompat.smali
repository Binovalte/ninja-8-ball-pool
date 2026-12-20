.class public Lcom/app/framework/utils/SigningInfoCompat;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final SIGNATURE_SCHEME_JAR:I = 0x1

.field private static final SIGNING_DETAILS_CLASSES:[Ljava/lang/String;

.field private static final TAG:Ljava/lang/String; = "SigningInfoCompat"

.field private static volatile sResolved:Z

.field private static volatile sSigningDetailsClass:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "android.content.pm.SigningDetails"

    const-string v1, "android.content.pm.PackageParser$SigningDetails"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/app/framework/utils/SigningInfoCompat;->SIGNING_DETAILS_CLASSES:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static create([Landroid/content/pm/Signature;)Landroid/content/pm/SigningInfo;
    .locals 2

    const/4 v0, 0x0

    if-eqz p0, :cond_2

    array-length v1, p0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lcom/app/framework/utils/SigningInfoCompat;->createSigningDetails([Landroid/content/pm/Signature;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_1

    return-object v0

    :cond_1
    invoke-static {p0}, Lcom/app/framework/utils/SigningInfoCompat;->wrapInSigningInfo(Ljava/lang/Object;)Landroid/content/pm/SigningInfo;

    move-result-object p0

    return-object p0

    :cond_2
    :goto_0
    return-object v0
.end method

.method private static createSigningDetails([Landroid/content/pm/Signature;)Ljava/lang/Object;
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x2

    const/4 v2, 0x1

    invoke-static {}, Lcom/app/framework/utils/SigningInfoCompat;->signingDetailsClass()Ljava/lang/Class;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    return-object v4

    :cond_0
    :try_start_0
    new-array v5, v1, [Ljava/lang/Class;

    const-class v6, [Landroid/content/pm/Signature;

    aput-object v6, v5, v0

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v2

    invoke-virtual {v3, v5}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v1, v1, [Ljava/lang/Object;

    aput-object p0, v1, v0

    aput-object v5, v1, v2

    invoke-virtual {v3, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    return-object v4
.end method

.method public static isAvailable()Z
    .locals 1

    invoke-static {}, Lcom/app/framework/utils/SigningInfoCompat;->signingDetailsClass()Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private static signingDetailsClass()Ljava/lang/Class;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    sget-boolean v2, Lcom/app/framework/utils/SigningInfoCompat;->sResolved:Z

    if-eqz v2, :cond_0

    sget-object v0, Lcom/app/framework/utils/SigningInfoCompat;->sSigningDetailsClass:Ljava/lang/Class;

    return-object v0

    :cond_0
    const-class v2, Lcom/app/framework/utils/SigningInfoCompat;

    monitor-enter v2

    :try_start_0
    sget-boolean v3, Lcom/app/framework/utils/SigningInfoCompat;->sResolved:Z

    if-nez v3, :cond_2

    sget-object v3, Lcom/app/framework/utils/SigningInfoCompat;->SIGNING_DETAILS_CLASSES:[Ljava/lang/String;

    array-length v4, v3

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_1

    aget-object v6, v3, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const/4 v7, 0x2

    new-array v7, v7, [Ljava/lang/Class;

    const-class v8, [Landroid/content/pm/Signature;

    aput-object v8, v7, v0

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v8, v7, v1

    invoke-virtual {v6, v7}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    sput-object v6, Lcom/app/framework/utils/SigningInfoCompat;->sSigningDetailsClass:Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    add-int/2addr v5, v1

    goto :goto_0

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_1
    :try_start_2
    sput-boolean v1, Lcom/app/framework/utils/SigningInfoCompat;->sResolved:Z

    :cond_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    sget-object v0, Lcom/app/framework/utils/SigningInfoCompat;->sSigningDetailsClass:Ljava/lang/Class;

    return-object v0

    :goto_2
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0
.end method

.method private static wrapInSigningInfo(Ljava/lang/Object;)Landroid/content/pm/SigningInfo;
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    invoke-static {}, Lcom/ninja/engine/ct;->OooO00o()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    new-array v4, v1, [Ljava/lang/Class;

    aput-object v3, v4, v0

    invoke-virtual {v2, v4}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    new-array v3, v1, [Ljava/lang/Object;

    aput-object p0, v3, v0

    invoke-virtual {v2, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/ninja/engine/dt;->OooO00o(Ljava/lang/Object;)Landroid/content/pm/SigningInfo;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    :try_start_1
    invoke-static {}, Lcom/ninja/engine/ft;->OooO00o()V

    invoke-static {}, Lcom/ninja/engine/et;->OooO00o()Landroid/content/pm/SigningInfo;

    move-result-object v0

    invoke-static {}, Lcom/ninja/engine/ct;->OooO00o()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "mSigningDetails"

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v2, v0, p0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-object v0

    :catchall_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    const/4 p0, 0x0

    return-object p0
.end method
