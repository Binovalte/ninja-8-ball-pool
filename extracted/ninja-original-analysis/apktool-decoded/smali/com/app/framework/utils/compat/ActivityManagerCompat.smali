.class public Lcom/app/framework/utils/compat/ActivityManagerCompat;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final INTENT_SENDER_ACTIVITY:I = 0x2

.field public static final INTENT_SENDER_ACTIVITY_RESULT:I = 0x3

.field public static final INTENT_SENDER_BROADCAST:I = 0x1

.field public static final INTENT_SENDER_SERVICE:I = 0x4

.field public static final SERVICE_DONE_EXECUTING_ANON:I = 0x0

.field public static final SERVICE_DONE_EXECUTING_START:I = 0x1

.field public static final SERVICE_DONE_EXECUTING_STOP:I = 0x2

.field public static final START_FLAG_DEBUG:I = 0x2

.field public static final START_FLAG_NATIVE_DEBUGGING:I = 0x8

.field public static final START_FLAG_TRACK_ALLOCATION:I = 0x4

.field public static final USER_OP_SUCCESS:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static finishActivity(Landroid/os/IBinder;ILandroid/content/Intent;)Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    const/4 v2, 0x0

    if-lt v0, v1, :cond_0

    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/hQ;->getDefault()Landroid/os/IInterface;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/rS;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/rS;

    invoke-interface {v0, p0, p1, p2, v2}, Lcom/ninja/engine/rS;->finishActivity(Landroid/os/IBinder;ILandroid/content/Intent;I)Ljava/lang/Boolean;

    move-result-object p0

    :goto_0
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0

    :cond_0
    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/hQ;->getDefault()Landroid/os/IInterface;

    move-result-object v0

    const-class v1, Lcom/ninja/engine/rR;

    invoke-static {v1, v0, v2}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/rR;

    invoke-interface {v0, p0, p1, p2, v2}, Lcom/ninja/engine/rR;->finishActivity(Landroid/os/IBinder;ILandroid/content/Intent;Z)Ljava/lang/Boolean;

    move-result-object p0

    goto :goto_0
.end method

.method public static setActivityOrientation(Landroid/app/Activity;I)V
    .locals 3

    :try_start_0
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    const-class v0, Lcom/ninja/engine/yN;

    const/4 v1, 0x0

    invoke-static {v0, p0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/yN;

    invoke-interface {p0}, Lcom/ninja/engine/yN;->mParent()Landroid/app/Activity;

    move-result-object p0

    :goto_0
    invoke-static {v0, p0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/yN;

    invoke-interface {v2}, Lcom/ninja/engine/yN;->mParent()Landroid/app/Activity;

    move-result-object v2

    if-eqz v2, :cond_0

    move-object p0, v2

    goto :goto_0

    :cond_0
    invoke-static {v0, p0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/ninja/engine/yN;

    invoke-interface {p0}, Lcom/ninja/engine/yN;->mToken()Landroid/os/IBinder;

    move-result-object p0

    :try_start_1
    invoke-static {}, Lcom/ninja/engine/oOOo0o;->OooO00o()Lcom/ninja/engine/hQ;

    move-result-object v0

    invoke-interface {v0}, Lcom/ninja/engine/hQ;->getDefault()Landroid/os/IInterface;

    move-result-object v0

    const-class v2, Lcom/ninja/engine/vQ;

    invoke-static {v2, v0, v1}, Lcom/ninja/engine/o0OOoOO;->create(Ljava/lang/Class;Ljava/lang/Object;Z)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/vQ;

    invoke-interface {v0, p0, p1}, Lcom/ninja/engine/vQ;->setRequestedOrientation(Landroid/os/IBinder;I)Ljava/lang/Void;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_1
    return-void
.end method
