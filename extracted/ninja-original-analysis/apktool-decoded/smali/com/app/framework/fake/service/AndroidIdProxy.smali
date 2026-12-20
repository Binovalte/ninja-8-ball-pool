.class public Lcom/app/framework/fake/service/AndroidIdProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/AndroidIdProxy$Read;,
        Lcom/app/framework/fake/service/AndroidIdProxy$Get;,
        Lcom/app/framework/fake/service/AndroidIdProxy$GetLong;,
        Lcom/app/framework/fake/service/AndroidIdProxy$GetString;,
        Lcom/app/framework/fake/service/AndroidIdProxy$GetAndroidId;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "AndroidIdProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/AndroidIdProxy;->generateMockAndroidId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static bridge synthetic OooO0O0()Ljava/lang/Long;
    .locals 1

    .line 1
    invoke-static {}, Lcom/app/framework/fake/service/AndroidIdProxy;->generateMockAndroidIdLong()Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method

.method private static generateMockAndroidId()Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0x10

    if-ge v1, v2, :cond_0

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v2

    const-wide/high16 v4, 0x4030000000000000L    # 16.0

    mul-double v2, v2, v4

    double-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static generateMockAndroidIdLong()Ljava/lang/Long;
    .locals 4

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v0

    const-wide/high16 v2, 0x43e0000000000000L    # 9.223372036854776E18

    mul-double v0, v0, v2

    double-to-long v0, v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0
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
