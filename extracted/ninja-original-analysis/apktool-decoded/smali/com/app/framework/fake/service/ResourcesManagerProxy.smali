.class public Lcom/app/framework/fake/service/ResourcesManagerProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/ResourcesManagerProxy$LoadOverlayFromPath;,
        Lcom/app/framework/fake/service/ResourcesManagerProxy$LoadApkAssets;
    }
.end annotation


# static fields
.field private static final RESOURCES_MANAGER_CLASS:Ljava/lang/String; = "android.app.ResourcesManager"

.field public static final TAG:Ljava/lang/String; = "ResourcesManagerProxy"


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    :try_start_0
    const-string v0, "android.app.ResourcesManager"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onBindMethod()V
    .locals 0

    invoke-super {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;->onBindMethod()V

    return-void
.end method
