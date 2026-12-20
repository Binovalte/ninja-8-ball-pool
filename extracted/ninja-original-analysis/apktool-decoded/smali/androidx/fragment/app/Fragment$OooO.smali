.class public Landroidx/fragment/app/Fragment$OooO;
.super Landroidx/fragment/app/Fragment$OooOOO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/Fragment;->o000OOo0(Lcom/ninja/engine/o000OooO;Lcom/ninja/engine/oo0OOo0;Lcom/ninja/engine/o000OoOo;)Lcom/ninja/engine/o000o00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oo0OOo0;

.field public final synthetic OooO0O0:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic OooO0OO:Lcom/ninja/engine/o000OooO;

.field public final synthetic OooO0Oo:Lcom/ninja/engine/o000OoOo;

.field public final synthetic OooO0o0:Landroidx/fragment/app/Fragment;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/Fragment;Lcom/ninja/engine/oo0OOo0;Ljava/util/concurrent/atomic/AtomicReference;Lcom/ninja/engine/o000OooO;Lcom/ninja/engine/o000OoOo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0o0:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/fragment/app/Fragment$OooO;->OooO00o:Lcom/ninja/engine/oo0OOo0;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0O0:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0OO:Lcom/ninja/engine/o000OooO;

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0Oo:Lcom/ninja/engine/o000OoOo;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Landroidx/fragment/app/Fragment$OooOOO0;-><init>(Landroidx/fragment/app/Fragment$OooO0O0;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0o0:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->OooOO0()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/Fragment$OooO;->OooO00o:Lcom/ninja/engine/oo0OOo0;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Lcom/ninja/engine/oo0OOo0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/activity/result/ActivityResultRegistry;

    iget-object v2, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0O0:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v3, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0o0:Landroidx/fragment/app/Fragment;

    iget-object v4, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0OO:Lcom/ninja/engine/o000OooO;

    iget-object v5, p0, Landroidx/fragment/app/Fragment$OooO;->OooO0Oo:Lcom/ninja/engine/o000OoOo;

    invoke-virtual {v1, v0, v3, v4, v5}, Landroidx/activity/result/ActivityResultRegistry;->OooOO0(Ljava/lang/String;Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/o000OooO;Lcom/ninja/engine/o000OoOo;)Lcom/ninja/engine/o000o00O;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method
