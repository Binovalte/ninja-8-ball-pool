.class public Lcom/app/framework/fake/service/AudioPermissionProxy;
.super Lcom/app/framework/fake/hook/BinderInvocationStub;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/app/framework/fake/service/AudioPermissionProxy$IsBluetoothScoOn;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$SetBluetoothScoOn;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$IsSpeakerphoneOn;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$SetSpeakerphoneOn;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$IsStreamMute;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$SetStreamMute;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$GetStreamMaxVolume;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$GetStreamVolume;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$SetStreamVolume;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$GetMode;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$SetMode;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$AbandonAudioFocus;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$UnregisterAudioFocusClient;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$RegisterAudioFocusClient;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$RequestAudioFocus;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$GetRecordingStateForUser;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$GetRecordingState;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$IsRecordingActive;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$StopRecording;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$StartRecording;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$SetMicrophoneMuteForUser;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$IsMicrophoneMutedForUser;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$SetMicrophoneMute;,
        Lcom/app/framework/fake/service/AudioPermissionProxy$IsMicrophoneMuted;
    }
.end annotation


# static fields
.field public static final TAG:Ljava/lang/String; = "AudioPermissionProxy"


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
    .locals 8

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {}, Lcom/ninja/engine/oo0Oo00O;->OooO00o()Lcom/ninja/engine/CR;

    move-result-object v2

    const-string v3, "audio"

    invoke-interface {v2, v3}, Lcom/ninja/engine/CR;->getService(Ljava/lang/String;)Landroid/os/IBinder;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    return-object v3

    :cond_0
    :try_start_0
    const-string v4, "android.media.IAudioService$Stub"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const-string v5, "asInterface"

    new-array v6, v1, [Ljava/lang/Class;

    const-class v7, Landroid/os/IBinder;

    aput-object v7, v6, v0

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v2, v1, v0

    invoke-virtual {v4, v3, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_1

    return-object v0

    :catch_0
    :cond_1
    return-object v3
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
