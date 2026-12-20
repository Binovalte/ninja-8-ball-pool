.class public Lcom/app/framework/closecode/EightBallPoolHook;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "8BallHook"

.field private static final TARGET_PACKAGE:Ljava/lang/String; = "com.miniclip.eightballpool"

.field private static volatile sBypassApplied:Z = false

.field private static sChd218:Ljava/lang/Class; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private static sCurrentActivitiesCount:Ljava/lang/reflect/Field; = null

.field private static sCurrentActivityField:Ljava/lang/reflect/Field; = null

.field private static sGameClassLoader:Ljava/lang/ClassLoader; = null

.field private static sHnbiw1:Ljava/lang/Class; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private static volatile sHooked:Z = false

.field private static sI8WqJ1:Ljava/lang/Class; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private static volatile sInitialized:Z = false

.field private static sIsExitingField:Ljava/lang/reflect/Field; = null

.field private static sIsRegisterNativesDone:Ljava/lang/reflect/Field; = null

.field private static sMsgNext:Ljava/lang/reflect/Field; = null

.field private static sMsgQueueMessages:Ljava/lang/reflect/Field; = null

.field private static sMsgTarget:Ljava/lang/reflect/Field; = null

.field private static sMsgWhen:Ljava/lang/reflect/Field; = null

.field private static sPendingPopupField:Ljava/lang/reflect/Field; = null

.field private static sRtmAllowCancellationsField:Ljava/lang/reflect/Field; = null

.field private static sRtmClass:Ljava/lang/Class; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private static sRtmInstanceField:Ljava/lang/reflect/Field; = null

.field private static volatile sRtmNeutralized:Z = false

.field private static sShouldFinishActivities:Ljava/lang/reflect/Field;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static bridge synthetic OooO00o()Ljava/lang/reflect/Field;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivitiesCount:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public static bridge synthetic OooO0O0()Ljava/lang/reflect/Field;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivityField:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public static bridge synthetic OooO0OO()Ljava/lang/reflect/Field;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sIsExitingField:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public static bridge synthetic OooO0Oo()Ljava/lang/reflect/Field;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sPendingPopupField:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public static bridge synthetic OooO0o()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->neutralizeRTM()V

    return-void
.end method

.method public static bridge synthetic OooO0o0()Ljava/lang/reflect/Field;
    .locals 1

    .line 1
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sShouldFinishActivities:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public static afterActivityOnCreate(Landroid/app/Activity;)V
    .locals 0

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    if-eqz p0, :cond_1

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->nullCurrentActivity()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static afterActivityOnResume(Landroid/app/Activity;)V
    .locals 0

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    if-eqz p0, :cond_1

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->nullCurrentActivity()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static afterActivityOnStart(Landroid/app/Activity;)V
    .locals 0

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    if-eqz p0, :cond_1

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->nullCurrentActivity()V

    :cond_1
    :goto_0
    return-void
.end method

.method public static applyBypassForActivity(Landroid/app/Activity;)V
    .locals 2

    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-nez v0, :cond_1

    if-eqz p0, :cond_1

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, Lcom/app/framework/closecode/EightBallPoolHook;->installHooksWithClassLoader(Ljava/lang/ClassLoader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_1
    :goto_0
    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-eqz v0, :cond_6

    if-nez p0, :cond_2

    goto :goto_3

    :cond_2
    :try_start_1
    sget-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sIsExitingField:Ljava/lang/reflect/Field;

    const/4 v0, 0x0

    if-eqz p0, :cond_3

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :catch_1
    move-exception p0

    goto :goto_2

    :cond_3
    :goto_1
    sget-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sShouldFinishActivities:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_4

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_4
    sget-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sPendingPopupField:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_5

    invoke-virtual {p0, v0, v0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_5
    const/4 p0, 0x1

    sput-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sBypassApplied:Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_6
    :goto_3
    return-void
.end method

.method private static applyPreemptiveBypass()V
    .locals 3

    :try_start_0
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sIsExitingField:Ljava/lang/reflect/Field;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sShouldFinishActivities:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_1
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivitiesCount:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_2

    const/16 v2, 0x3e7

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivityField:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v1, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_3
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sPendingPopupField:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_4

    invoke-virtual {v0, v1, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_4
    const/4 v0, 0x1

    sput-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sBypassApplied:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public static beforeActivityOnDestroy(Landroid/app/Activity;)V
    .locals 2

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    if-eqz p0, :cond_1

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    sget-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivitiesCount:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_1

    const/16 v0, 0x3e7

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p0, v1, v0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method public static beforeOnResume(Landroid/app/Activity;)V
    .locals 2

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    if-eqz p0, :cond_3

    sget-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-nez p0, :cond_0

    goto :goto_2

    :cond_0
    :try_start_0
    sget-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sIsExitingField:Ljava/lang/reflect/Field;

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_1
    :goto_0
    sget-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sShouldFinishActivities:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_2

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    sget-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sPendingPopupField:Ljava/lang/reflect/Field;

    if-eqz p0, :cond_3

    invoke-virtual {p0, v0, v0}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_3
    :goto_2
    return-void
.end method

.method private static cacheFields()Z
    .locals 3

    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHnbiw1:Ljava/lang/Class;

    const-string v1, "q1r2s3t4u5v6w7x8y9z0"

    invoke-static {v0, v1}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivityField:Ljava/lang/reflect/Field;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHnbiw1:Ljava/lang/Class;

    const-string v2, "g1h2i3j4k5l6m7n8o9p0"

    invoke-static {v0, v2}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sIsExitingField:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_4

    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHnbiw1:Ljava/lang/Class;

    const-string v1, "w1x2y3z4a5b6c7d8e9f0"

    invoke-static {v0, v1}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sPendingPopupField:Ljava/lang/reflect/Field;

    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sChd218:Ljava/lang/Class;

    if-eqz v0, :cond_1

    const-string v1, "shouldFinishActivities"

    invoke-static {v0, v1}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sShouldFinishActivities:Ljava/lang/reflect/Field;

    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sChd218:Ljava/lang/Class;

    const-string v1, "currentActivitiesCount"

    invoke-static {v0, v1}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivitiesCount:Ljava/lang/reflect/Field;

    :cond_1
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sI8WqJ1:Ljava/lang/Class;

    if-eqz v0, :cond_2

    const-string v1, "isRegisterNativesDone"

    invoke-static {v0, v1}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sIsRegisterNativesDone:Ljava/lang/reflect/Field;

    :cond_2
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmClass:Ljava/lang/Class;

    if-eqz v0, :cond_3

    const-string v1, "instance"

    invoke-static {v0, v1}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmInstanceField:Ljava/lang/reflect/Field;

    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmClass:Ljava/lang/Class;

    const-string v1, "sAllowCancellations"

    invoke-static {v0, v1}, Lcom/app/framework/closecode/EightBallPoolHook;->getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmAllowCancellationsField:Ljava/lang/reflect/Field;

    :cond_3
    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->cacheMessageQueueFields()V

    const/4 v0, 0x1

    return v0

    :cond_4
    return v1
.end method

.method private static cacheMessageQueueFields()V
    .locals 3

    :try_start_0
    const-class v0, Landroid/os/MessageQueue;

    const-string v1, "mMessages"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sMsgQueueMessages:Ljava/lang/reflect/Field;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const-string v0, "android.os.Message"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v2, "next"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    sput-object v2, Lcom/app/framework/closecode/EightBallPoolHook;->sMsgNext:Ljava/lang/reflect/Field;

    invoke-virtual {v2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const-string v2, "when"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    sput-object v2, Lcom/app/framework/closecode/EightBallPoolHook;->sMsgWhen:Ljava/lang/reflect/Field;

    invoke-virtual {v2, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const-string v2, "target"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sMsgTarget:Ljava/lang/reflect/Field;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private static getField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Field;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V
    :try_end_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    return-object v0
.end method

.method public static initIfNeeded(Ljava/lang/String;)V
    .locals 1

    const-string v0, "com.miniclip.eightballpool"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    return-void

    :cond_0
    const/4 p0, 0x1

    sput-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    invoke-static {}, Landroid/os/Process;->myPid()I

    return-void
.end method

.method public static installHooksWithClassLoader(Ljava/lang/ClassLoader;)V
    .locals 1

    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    if-eqz v0, :cond_2

    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    if-nez v0, :cond_2

    if-nez p0, :cond_0

    goto :goto_1

    :cond_0
    sput-object p0, Lcom/app/framework/closecode/EightBallPoolHook;->sGameClassLoader:Ljava/lang/ClassLoader;

    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->loadClasses()Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->cacheFields()Z

    move-result v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz p0, :cond_2

    if-eqz v0, :cond_2

    const/4 p0, 0x1

    sput-boolean p0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->applyPreemptiveBypass()V

    invoke-static {}, Lcom/app/framework/closecode/EightBallPoolHook;->startProtectionWatchdog()V

    :cond_2
    :goto_1
    return-void
.end method

.method public static isBypassApplied()Z
    .locals 1

    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sBypassApplied:Z

    return v0
.end method

.method public static isHooked()Z
    .locals 1

    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHooked:Z

    return v0
.end method

.method public static isInitialized()Z
    .locals 1

    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    return v0
.end method

.method public static isTargetPackage()Z
    .locals 1

    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sInitialized:Z

    return v0
.end method

.method private static loadClasses()Z
    .locals 3

    :try_start_0
    const-string v0, "i77S72.k19qF1.ezS222.hnbiw1"

    sget-object v1, Lcom/app/framework/closecode/EightBallPoolHook;->sGameClassLoader:Ljava/lang/ClassLoader;

    const/4 v2, 0x1

    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sHnbiw1:Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_3

    :try_start_1
    const-string v0, "i77S72.k19qF1.ezS222.chd218"

    sget-object v1, Lcom/app/framework/closecode/EightBallPoolHook;->sGameClassLoader:Ljava/lang/ClassLoader;

    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sChd218:Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :try_start_2
    const-string v0, "i77S72.k19qF1.ezS222.i8WqJ1"

    sget-object v1, Lcom/app/framework/closecode/EightBallPoolHook;->sGameClassLoader:Ljava/lang/ClassLoader;

    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sI8WqJ1:Ljava/lang/Class;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_1

    :catch_1
    :try_start_3
    const-string v0, "com.miniclip.eightballpool.rtm.ResponseTimeMonitor"

    sget-object v1, Lcom/app/framework/closecode/EightBallPoolHook;->sGameClassLoader:Ljava/lang/ClassLoader;

    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmClass:Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_2

    :catch_2
    return v2

    :catch_3
    const/4 v0, 0x0

    return v0
.end method

.method private static neutralizeRTM()V
    .locals 7

    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmInstanceField:Ljava/lang/reflect/Field;

    if-nez v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmAllowCancellationsField:Ljava/lang/reflect/Field;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_4

    :cond_1
    :goto_0
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmInstanceField:Ljava/lang/reflect/Field;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    return-void

    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "mSupervisorRunnable"

    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_3

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v4, "mCheckInterval"

    invoke-virtual {v2, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    const v4, 0x7fffffff

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v2, v0, v5}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v5, "mTimeoutCheck"

    invoke-virtual {v2, v5}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v2, v0, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v2

    :try_start_2
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :goto_1
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v4, "stop"

    invoke-virtual {v2, v4, v1}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v2, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_2

    :catch_2
    move-exception v2

    :try_start_4
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :goto_2
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-string v4, "mKillExecutor"

    invoke-virtual {v2, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v2, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    const-string v6, "shutdownNow"

    invoke-virtual {v5, v6, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    invoke-virtual {v5, v4, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_3

    :catch_3
    move-exception v0

    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_3
    :goto_3
    sget-boolean v0, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmNeutralized:Z

    if-nez v0, :cond_4

    sput-boolean v3, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmNeutralized:Z
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    goto :goto_5

    :goto_4
    sget-boolean v1, Lcom/app/framework/closecode/EightBallPoolHook;->sRtmNeutralized:Z

    if-nez v1, :cond_4

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :cond_4
    :goto_5
    return-void
.end method

.method private static nullCurrentActivity()V
    .locals 2

    :try_start_0
    sget-object v0, Lcom/app/framework/closecode/EightBallPoolHook;->sCurrentActivityField:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method

.method private static startProtectionWatchdog()V
    .locals 3

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/app/framework/closecode/EightBallPoolHook$1;

    invoke-direct {v1}, Lcom/app/framework/closecode/EightBallPoolHook$1;-><init>()V

    const-string v2, "8BP-ProtectionWatchdog"

    invoke-direct {v0, v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method
