.class public Lcom/app/framework/fake/service/MediaRecorderProxy;
.super Lcom/app/framework/fake/hook/ClassInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetOnInfoListener;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetOnErrorListener;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetMaxFileSize;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetMaxDuration;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetAudioEncodingBitRate;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetAudioChannels;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetAudioSamplingRate;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$Reset;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$Release;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$Stop;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$Start;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$Prepare;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetOutputFile;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetAudioEncoder;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetOutputFormat;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$SetAudioSource;,
        Lcom/app/framework/fake/service/MediaRecorderProxy$Constructor;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "MediaRecorderProxy"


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
