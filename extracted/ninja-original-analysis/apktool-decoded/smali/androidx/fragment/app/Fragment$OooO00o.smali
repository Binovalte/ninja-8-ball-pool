.class public Landroidx/fragment/app/Fragment$OooO00o;
.super Lcom/ninja/engine/o000o00O;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/Fragment;->o000OOo0(Lcom/ninja/engine/o000OooO;Lcom/ninja/engine/oo0OOo0;Lcom/ninja/engine/o000OoOo;)Lcom/ninja/engine/o000o00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o000o00O<",
        "TI;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic OooO0O0:Lcom/ninja/engine/o000OooO;

.field public final synthetic OooO0OO:Landroidx/fragment/app/Fragment;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/Fragment;Ljava/util/concurrent/atomic/AtomicReference;Lcom/ninja/engine/o000OooO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/Fragment$OooO00o;->OooO0OO:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/fragment/app/Fragment$OooO00o;->OooO00o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/fragment/app/Fragment$OooO00o;->OooO0O0:Lcom/ninja/engine/o000OooO;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/ninja/engine/o000o00O;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/o000OooO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o000OooO<",
            "TI;*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/Fragment$OooO00o;->OooO0O0:Lcom/ninja/engine/o000OooO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/o000Oo0o;)V
    .locals 1
    .param p2    # Lcom/ninja/engine/o000Oo0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;",
            "Lcom/ninja/engine/o000Oo0o;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/Fragment$OooO00o;->OooO00o:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/ninja/engine/o000o00O;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/o000o00O;->OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/o000Oo0o;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p2, "Operation cannot be started before fragment is in created state"

    .line 18
    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p1
.end method

.method public OooO0Oo()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/Fragment$OooO00o;->OooO00o:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/o000o00O;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ninja/engine/o000o00O;->OooO0Oo()V

    :cond_0
    return-void
.end method
