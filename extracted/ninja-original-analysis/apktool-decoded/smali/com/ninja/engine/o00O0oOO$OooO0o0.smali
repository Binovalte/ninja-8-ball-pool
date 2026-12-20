.class public Lcom/ninja/engine/o00O0oOO$OooO0o0;
.super Lcom/ninja/engine/o00O0oOO$OooO0OO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x10
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00O0oOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0o0"
.end annotation


# instance fields
.field public final OooO0O0:Landroid/view/Choreographer;

.field public final OooO0OO:Landroid/view/Choreographer$FrameCallback;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00O0oOO$OooO00o;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/o00O0oOO$OooO0OO;-><init>(Lcom/ninja/engine/o00O0oOO$OooO00o;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/ninja/engine/o00O0oOO$OooO0o0;->OooO0O0:Landroid/view/Choreographer;

    .line 9
    .line 10
    new-instance p1, Lcom/ninja/engine/o00O0oOO$OooO0o0$OooO00o;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Lcom/ninja/engine/o00O0oOO$OooO0o0$OooO00o;-><init>(Lcom/ninja/engine/o00O0oOO$OooO0o0;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/o00O0oOO$OooO0o0;->OooO0OO:Landroid/view/Choreographer$FrameCallback;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00O0oOO$OooO0o0;->OooO0O0:Landroid/view/Choreographer;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o00O0oOO$OooO0o0;->OooO0OO:Landroid/view/Choreographer$FrameCallback;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
