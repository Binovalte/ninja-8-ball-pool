.class public Lcom/ninja/engine/oo000o0O$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oo000o0O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooOOoo:Landroid/os/Handler;

.field public OooOo0:F

.field public OooOo00:F

.field public OooOo0O:J

.field public final synthetic OooOo0o:Lcom/ninja/engine/oo000o0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000o0O;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0o:Lcom/ninja/engine/oo000o0O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/os/Handler;

    .line 7
    .line 8
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOOoo:Landroid/os/Handler;

    .line 16
    .line 17
    return-void
.end method

.method public static bridge synthetic OooO00o(Lcom/ninja/engine/oo000o0O$OooO0O0;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooO0OO()V

    return-void
.end method


# virtual methods
.method public OooO0O0(FF)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo00:F

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0:F

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide p1

    .line 9
    iput-wide p1, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0O:J

    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOOoo:Landroid/os/Handler;

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final OooO0OO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOOoo:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0o:Lcom/ninja/engine/oo000o0O;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0o:Lcom/ninja/engine/oo000o0O;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    iget-wide v2, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0O:J

    .line 27
    .line 28
    sub-long/2addr v0, v2

    .line 29
    long-to-float v0, v0

    .line 30
    const/high16 v1, 0x43c80000    # 400.0f

    .line 31
    .line 32
    div-float/2addr v0, v1

    .line 33
    const/high16 v1, 0x3f800000    # 1.0f

    .line 34
    .line 35
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget v2, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo00:F

    .line 40
    .line 41
    iget-object v3, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0o:Lcom/ninja/engine/oo000o0O;

    .line 42
    .line 43
    invoke-virtual {v3}, Landroid/view/View;->getX()F

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    sub-float/2addr v2, v3

    .line 48
    mul-float v2, v2, v0

    .line 49
    .line 50
    iget v3, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0:F

    .line 51
    .line 52
    iget-object v4, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0o:Lcom/ninja/engine/oo000o0O;

    .line 53
    .line 54
    invoke-virtual {v4}, Landroid/view/View;->getY()F

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    sub-float/2addr v3, v4

    .line 59
    mul-float v3, v3, v0

    .line 60
    .line 61
    iget-object v4, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOo0o:Lcom/ninja/engine/oo000o0O;

    .line 62
    .line 63
    invoke-static {v4, v2, v3}, Lcom/ninja/engine/oo000o0O;->OooO0O0(Lcom/ninja/engine/oo000o0O;FF)V

    .line 64
    .line 65
    .line 66
    cmpg-float v0, v0, v1

    .line 67
    .line 68
    if-gez v0, :cond_1

    .line 69
    .line 70
    iget-object v0, p0, Lcom/ninja/engine/oo000o0O$OooO0O0;->OooOOoo:Landroid/os/Handler;

    .line 71
    .line 72
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 73
    .line 74
    .line 75
    :cond_1
    :goto_0
    return-void
.end method
