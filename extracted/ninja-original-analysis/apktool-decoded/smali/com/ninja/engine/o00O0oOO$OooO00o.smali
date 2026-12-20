.class public Lcom/ninja/engine/o00O0oOO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00O0oOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o00O0oOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00O0oOO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00O0oOO$OooO00o;->OooO00o:Lcom/ninja/engine/o00O0oOO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00O0oOO$OooO00o;->OooO00o:Lcom/ninja/engine/o00O0oOO;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iput-wide v1, v0, Lcom/ninja/engine/o00O0oOO;->OooO0o0:J

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/o00O0oOO$OooO00o;->OooO00o:Lcom/ninja/engine/o00O0oOO;

    .line 10
    .line 11
    iget-wide v1, v0, Lcom/ninja/engine/o00O0oOO;->OooO0o0:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/o00O0oOO;->OooO0OO(J)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/o00O0oOO$OooO00o;->OooO00o:Lcom/ninja/engine/o00O0oOO;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/ninja/engine/o00O0oOO;->OooO0O0:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/ninja/engine/o00O0oOO$OooO00o;->OooO00o:Lcom/ninja/engine/o00O0oOO;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/ninja/engine/o00O0oOO;->OooO0o()Lcom/ninja/engine/o00O0oOO$OooO0OO;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/ninja/engine/o00O0oOO$OooO0OO;->OooO00o()V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method
