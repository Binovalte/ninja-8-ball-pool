.class public abstract Landroidx/lifecycle/OooO00o;
.super Landroidx/lifecycle/OooOo0O$OooO0Oo;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/OooOo0O$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/OooO00o$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO0o:Ljava/lang/String; = "androidx.lifecycle.savedstate.vm.tag"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o0:Landroidx/lifecycle/OooO00o$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# instance fields
.field public OooO0O0:Landroidx/savedstate/OooO00o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0OO:Landroidx/lifecycle/OooO0oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0Oo:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/lifecycle/OooO00o$OooO00o;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/lifecycle/OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Landroidx/lifecycle/OooO00o;->OooO0o0:Landroidx/lifecycle/OooO00o$OooO00o;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/OooOo0O$OooO0Oo;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/jo;Landroid/os/Bundle;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/jo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 2
    const-string v0, "owner"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Landroidx/lifecycle/OooOo0O$OooO0Oo;-><init>()V

    invoke-interface {p1}, Lcom/ninja/engine/jo;->OooOo()Landroidx/savedstate/OooO00o;

    move-result-object v0

    iput-object v0, p0, Landroidx/lifecycle/OooO00o;->OooO0O0:Landroidx/savedstate/OooO00o;

    invoke-interface {p1}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    move-result-object p1

    iput-object p1, p0, Landroidx/lifecycle/OooO00o;->OooO0OO:Landroidx/lifecycle/OooO0oo;

    iput-object p2, p0, Landroidx/lifecycle/OooO00o;->OooO0Oo:Landroid/os/Bundle;

    return-void
.end method

.method private final OooO0Oo(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/zG;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/OooO00o;->OooO0O0:Landroidx/savedstate/OooO00o;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/lifecycle/OooO00o;->OooO0OO:Landroidx/lifecycle/OooO0oo;

    .line 7
    .line 8
    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Landroidx/lifecycle/OooO00o;->OooO0Oo:Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-static {v0, v1, p1, v2}, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO0O0(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandleController;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/lifecycle/SavedStateHandleController;->OooO0o()Landroidx/lifecycle/OooOOo;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, p1, p2, v1}, Landroidx/lifecycle/OooO00o;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/OooOOo;)Lcom/ninja/engine/zG;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string p2, "androidx.lifecycle.savedstate.vm.tag"

    .line 26
    .line 27
    invoke-virtual {p1, p2, v0}, Lcom/ninja/engine/zG;->OooO0o(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-object p1
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Class;)Lcom/ninja/engine/zG;
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Landroidx/lifecycle/OooO00o;->OooO0OO:Landroidx/lifecycle/OooO0oo;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-direct {p0, v0, p1}, Landroidx/lifecycle/OooO00o;->OooO0Oo(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 22
    .line 23
    const-string v0, "AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1

    .line 29
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 30
    .line 31
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 32
    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method public OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/oO0o0o0;)Lcom/ninja/engine/zG;
    .locals 2
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0o0o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/ninja/engine/oO0o0o0;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "modelClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "extras"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Landroidx/lifecycle/OooOo0O$OooO0OO;->OooO0Oo:Lcom/ninja/engine/oO0o0o0$OooO0O0;

    .line 12
    .line 13
    invoke-virtual {p2, v0}, Lcom/ninja/engine/oO0o0o0;->OooO00o(Lcom/ninja/engine/oO0o0o0$OooO0O0;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v1, p0, Landroidx/lifecycle/OooO00o;->OooO0O0:Landroidx/savedstate/OooO00o;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-direct {p0, v0, p1}, Landroidx/lifecycle/OooO00o;->OooO0Oo(Ljava/lang/String;Ljava/lang/Class;)Lcom/ninja/engine/zG;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {p2}, Landroidx/lifecycle/OooOOoo;->OooO00o(Lcom/ninja/engine/oO0o0o0;)Landroidx/lifecycle/OooOOo;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p0, v0, p1, p2}, Landroidx/lifecycle/OooO00o;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/OooOOo;)Lcom/ninja/engine/zG;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :goto_0
    return-object p1

    .line 39
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string p2, "VIEW_MODEL_KEY must always be provided by ViewModelProvider"

    .line 42
    .line 43
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1
.end method

.method public OooO0OO(Lcom/ninja/engine/zG;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/zG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Um;
        value = {
            .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
        }
    .end annotation

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/lifecycle/OooO00o;->OooO0O0:Landroidx/savedstate/OooO00o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {v0}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Landroidx/lifecycle/OooO00o;->OooO0OO:Landroidx/lifecycle/OooO0oo;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0, v1}, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO00o(Lcom/ninja/engine/zG;Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public abstract OooO0o0(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/OooOOo;)Lcom/ninja/engine/zG;
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Landroidx/lifecycle/OooOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/ninja/engine/zG;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Landroidx/lifecycle/OooOOo;",
            ")TT;"
        }
    .end annotation
.end method
