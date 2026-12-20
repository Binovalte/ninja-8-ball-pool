.class public Lcom/ninja/engine/Pl$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Pl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# instance fields
.field public OooOOoo:Ljava/util/concurrent/Callable;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TT;>;"
        }
    .end annotation
.end field

.field public OooOo0:Landroid/os/Handler;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo00:Lcom/ninja/engine/oOo00oO0;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00oO0<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Handler;Ljava/util/concurrent/Callable;Lcom/ninja/engine/oOo00oO0;)V
    .locals 0
    .param p1    # Landroid/os/Handler;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Callable;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Handler;",
            "Ljava/util/concurrent/Callable<",
            "TT;>;",
            "Lcom/ninja/engine/oOo00oO0<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/ninja/engine/Pl$OooO0OO;->OooOOoo:Ljava/util/concurrent/Callable;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/ninja/engine/Pl$OooO0OO;->OooOo00:Lcom/ninja/engine/oOo00oO0;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/ninja/engine/Pl$OooO0OO;->OooOo0:Landroid/os/Handler;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Pl$OooO0OO;->OooOOoo:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/Pl$OooO0OO;->OooOo00:Lcom/ninja/engine/oOo00oO0;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/ninja/engine/Pl$OooO0OO;->OooOo0:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v3, Lcom/ninja/engine/Pl$OooO0OO$OooO00o;

    .line 14
    .line 15
    invoke-direct {v3, p0, v1, v0}, Lcom/ninja/engine/Pl$OooO0OO$OooO00o;-><init>(Lcom/ninja/engine/Pl$OooO0OO;Lcom/ninja/engine/oOo00oO0;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
