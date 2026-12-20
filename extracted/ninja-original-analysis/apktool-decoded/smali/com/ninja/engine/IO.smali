.class public interface abstract Lcom/ninja/engine/IO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lcom/ninja/engine/o0O0Oooo;
    value = "android.app.IActivityManager"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/IO$OooO00o;,
        Lcom/ninja/engine/IO$OooO0O0;
    }
.end annotation


# virtual methods
.method public abstract getTaskForActivity(Landroid/os/IBinder;Z)Ljava/lang/Integer;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract overridePendingTransition(Landroid/os/IBinder;Ljava/lang/String;II)V
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract setRequestedOrientation(Landroid/os/IBinder;I)V
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract startActivities()Ljava/lang/Integer;
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method

.method public abstract startActivity(Ljava/lang/Object;Ljava/lang/String;Landroid/content/Intent;Ljava/lang/String;Landroid/os/IBinder;Ljava/lang/String;IILjava/lang/Object;Landroid/os/Bundle;)Ljava/lang/Integer;
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lcom/ninja/engine/o0O0oO0;
            value = "android.app.IApplicationThread"
        .end annotation
    .end param
    .param p9    # Ljava/lang/Object;
        .annotation runtime Lcom/ninja/engine/o0O0oO0;
            value = "android.app.ProfilerInfo"
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/o0O0o00O;
    .end annotation
.end method
