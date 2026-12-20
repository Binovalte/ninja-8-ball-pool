.class Lcom/app/framework/utils/CrashMonitor$JavaExceptionRecovery;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/app/framework/utils/CrashMonitor$RecoveryStrategy;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/app/framework/utils/CrashMonitor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "JavaExceptionRecovery"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oO0o0Oo;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/app/framework/utils/CrashMonitor$JavaExceptionRecovery;-><init>()V

    return-void
.end method


# virtual methods
.method public attemptRecovery(Lcom/app/framework/utils/CrashMonitor$CrashInfo;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public canHandle(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    const-string p2, "JavaException"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "Java Exception Recovery"

    return-object v0
.end method

.method public getPriority()I
    .locals 1

    const/16 v0, 0x64

    return v0
.end method
