.class public Lcom/ninja/engine/Sl$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO00o0oO$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Sl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/Wl;
    .annotation build Lcom/ninja/engine/oo0ooo;
        value = "RequestManager.this"
    .end annotation
.end field

.field public final synthetic OooO0O0:Lcom/ninja/engine/Sl;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Sl;Lcom/ninja/engine/Wl;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Sl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Sl$OooO0OO;->OooO0O0:Lcom/ninja/engine/Sl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Sl$OooO0OO;->OooO00o:Lcom/ninja/engine/Wl;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/Sl$OooO0OO;->OooO0O0:Lcom/ninja/engine/Sl;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Sl$OooO0OO;->OooO00o:Lcom/ninja/engine/Wl;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/Wl;->OooO0oO()V

    .line 9
    .line 10
    .line 11
    monitor-exit p1

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    throw v0

    .line 16
    :cond_0
    :goto_0
    return-void
.end method
