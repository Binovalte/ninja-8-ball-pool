.class public Lcom/app/framework/fake/service/IAudioServiceProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/IAudioServiceProxy$AbandonAudioFocus;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$UnregisterAudioFocusClient;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$RegisterAudioFocusClient;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$RequestAudioFocus;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$GetRecordingStateForUser;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$SetMicrophoneMuteForUser;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$IsMicrophoneMutedForUser;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$GetRecordingState;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$IsRecordingActive;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$StopRecording;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$StartRecording;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$SetMicrophoneMute;,
        Lcom/app/framework/fake/service/IAudioServiceProxy$IsMicrophoneMuted;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "AudioServiceProxy"


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v0

    const-string v1, "audio"

    invoke-interface {v0, v1}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/framework/fake/hook/BinderInvocationStub;-><init>(Landroid/os/IBinder;)V

    return-void
.end method


# virtual methods
.method public getWho()Ljava/lang/Object;
    .locals 9

    const/4 v0, 0x2

    const-string v1, "android.media.IAudioService$Stub"

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v4, "asInterface"

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v5

    const-string v6, "audio"

    invoke-interface {v5, v6}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v5

    const/4 v6, 0x0

    if-nez v5, :cond_0

    return-object v6

    :cond_0
    :try_start_0
    invoke-static {v1}, Lcom/app/framework/utils/Reflector;->on(Ljava/lang/String;)Lcom/app/framework/utils/Reflector;

    move-result-object v7

    new-array v8, v0, [Ljava/lang/Object;

    aput-object v4, v8, v3

    aput-object v5, v8, v2

    invoke-virtual {v7, v8}, Lcom/app/framework/utils/Reflector;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v7

    :try_start_1
    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    :try_start_2
    const-string v7, "android.media.IAudioService"

    invoke-static {v7}, Lcom/app/framework/utils/Reflector;->on(Ljava/lang/String;)Lcom/app/framework/utils/Reflector;

    move-result-object v7

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v4, v0, v3

    aput-object v5, v0, v2

    invoke-virtual {v7, v0}, Lcom/app/framework/utils/Reflector;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    :try_start_4
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Class;

    const-class v7, Landroid/os/IBinder;

    aput-object v7, v1, v3

    invoke-virtual {v0, v4, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    aput-object v5, v1, v3

    invoke-virtual {v0, v6, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    :goto_0
    if-eqz v0, :cond_1

    :try_start_5
    check-cast v0, Landroid/os/IInterface;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    return-object v0

    :catch_2
    :cond_1
    return-object v6
.end method

.method public inject(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    const-string p1, "audio"

    invoke-virtual {p0, p1}, Lcom/app/framework/fake/hook/BinderInvocationStub;->replaceSystemService(Ljava/lang/String;)V

    return-void
.end method

.method public isBadEnv()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
