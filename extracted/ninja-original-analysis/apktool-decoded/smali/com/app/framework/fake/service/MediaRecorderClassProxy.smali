.class public Lcom/app/framework/fake/service/MediaRecorderClassProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$Reset;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$Release;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$Stop;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$Start;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$Prepare;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$SetOutputFile;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$SetAudioEncoder;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$SetOutputFormat;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$SetAudioSource;,
        Lcom/app/framework/fake/service/MediaRecorderClassProxy$Constructor;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "MediaRecorderClassProxy"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/app/framework/fake/hook/ClassInvocationStub;-><init>()V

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
