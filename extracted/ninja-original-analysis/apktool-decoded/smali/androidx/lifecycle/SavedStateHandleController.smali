.class public final Landroidx/lifecycle/SavedStateHandleController;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/OooOO0O;


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nSavedStateHandleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleController.kt\nandroidx/lifecycle/SavedStateHandleController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSavedStateHandleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleController.kt\nandroidx/lifecycle/SavedStateHandleController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR$\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Landroidx/lifecycle/SavedStateHandleController;",
        "Landroidx/lifecycle/OooOO0O;",
        "",
        "key",
        "Landroidx/lifecycle/OooOOo;",
        "handle",
        "<init>",
        "(Ljava/lang/String;Landroidx/lifecycle/OooOOo;)V",
        "Landroidx/savedstate/OooO00o;",
        "registry",
        "Landroidx/lifecycle/OooO0oo;",
        "lifecycle",
        "Lcom/ninja/engine/hE;",
        "OooO0o0",
        "(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V",
        "Lcom/ninja/engine/O0O000O;",
        "source",
        "Landroidx/lifecycle/OooO0oo$OooO00o;",
        "event",
        "OooO0Oo",
        "(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V",
        "OooOOoo",
        "Ljava/lang/String;",
        "OooOo00",
        "Landroidx/lifecycle/OooOOo;",
        "OooO0o",
        "()Landroidx/lifecycle/OooOOo;",
        "",
        "<set-?>",
        "OooOo0",
        "Z",
        "OooO0oO",
        "()Z",
        "isAttached",
        "lifecycle-viewmodel-savedstate_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field public final OooOOoo:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public OooOo0:Z

.field public final OooOo00:Landroidx/lifecycle/OooOOo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/lifecycle/OooOOo;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "key"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handle"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOOoo:Ljava/lang/String;

    iput-object p2, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOo00:Landroidx/lifecycle/OooOOo;

    return-void
.end method


# virtual methods
.method public OooO0Oo(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "event"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_DESTROY:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 12
    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    iput-boolean p2, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOo0:Z

    .line 17
    .line 18
    invoke-interface {p1}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, p0}, Landroidx/lifecycle/OooO0oo;->OooO0Oo(Lcom/ninja/engine/o0o0000O;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final OooO0o()Landroidx/lifecycle/OooOOo;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOo00:Landroidx/lifecycle/OooOOo;

    return-object v0
.end method

.method public final OooO0o0(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V
    .locals 2
    .param p1    # Landroidx/savedstate/OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "registry"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycle"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOo0:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOo0:Z

    invoke-virtual {p2, p0}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    iget-object p2, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOOoo:Ljava/lang/String;

    iget-object v0, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOo00:Landroidx/lifecycle/OooOOo;

    invoke-virtual {v0}, Landroidx/lifecycle/OooOOo;->OooOOOO()Landroidx/savedstate/OooO00o$OooO0OO;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroidx/savedstate/OooO00o;->OooOO0(Ljava/lang/String;Landroidx/savedstate/OooO00o$OooO0OO;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Already attached to lifecycleOwner"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooO0oO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/lifecycle/SavedStateHandleController;->OooOo0:Z

    return v0
.end method
