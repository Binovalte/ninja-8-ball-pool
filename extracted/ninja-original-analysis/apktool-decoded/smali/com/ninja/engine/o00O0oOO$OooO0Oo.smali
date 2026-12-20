.class public Lcom/ninja/engine/o00O0oOO$OooO0Oo;
.super Lcom/ninja/engine/o00O0oOO$OooO0OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00O0oOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final OooO0O0:Ljava/lang/Runnable;

.field public final OooO0OO:Landroid/os/Handler;

.field public OooO0Oo:J


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00O0oOO$OooO00o;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00O0oOO$OooO0OO;-><init>(Lcom/ninja/engine/o00O0oOO$OooO00o;)V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo;->OooO0Oo:J

    .line 7
    .line 8
    new-instance p1, Lcom/ninja/engine/o00O0oOO$OooO0Oo$OooO00o;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lcom/ninja/engine/o00O0oOO$OooO0Oo$OooO00o;-><init>(Lcom/ninja/engine/o00O0oOO$OooO0Oo;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo;->OooO0O0:Ljava/lang/Runnable;

    .line 14
    .line 15
    new-instance p1, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo;->OooO0OO:Landroid/os/Handler;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo;->OooO0Oo:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0xa

    .line 9
    .line 10
    sub-long/2addr v2, v0

    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iget-object v2, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo;->OooO0OO:Landroid/os/Handler;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/ninja/engine/o00O0oOO$OooO0Oo;->OooO0O0:Ljava/lang/Runnable;

    .line 20
    .line 21
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method
