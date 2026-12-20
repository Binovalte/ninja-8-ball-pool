.class public final Landroidx/lifecycle/LegacySavedStateHandleController;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/LegacySavedStateHandleController$OooO00o;
    }
.end annotation


# static fields
.field public static final OooO00o:Landroidx/lifecycle/LegacySavedStateHandleController;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Ljava/lang/String; = "androidx.lifecycle.savedstate.vm.tag"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/lifecycle/LegacySavedStateHandleController;

    invoke-direct {v0}, Landroidx/lifecycle/LegacySavedStateHandleController;-><init>()V

    sput-object v0, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO00o:Landroidx/lifecycle/LegacySavedStateHandleController;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final OooO00o(Lcom/ninja/engine/zG;Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V
    .locals 1
    .param p0    # Lcom/ninja/engine/zG;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroidx/savedstate/OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "registry"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "lifecycle"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "androidx.lifecycle.savedstate.vm.tag"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/ninja/engine/zG;->OooO0Oo(Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Landroidx/lifecycle/SavedStateHandleController;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/lifecycle/SavedStateHandleController;->OooO0oO()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/SavedStateHandleController;->OooO0o0(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO00o:Landroidx/lifecycle/LegacySavedStateHandleController;

    .line 36
    .line 37
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO0OO(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public static final OooO0O0(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandleController;
    .locals 2
    .param p0    # Landroidx/savedstate/OooO00o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "registry"

    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycle"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    invoke-virtual {p0, p2}, Landroidx/savedstate/OooO00o;->OooO0O0(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    sget-object v1, Landroidx/lifecycle/OooOOo;->OooO0o:Landroidx/lifecycle/OooOOo$OooO00o;

    invoke-virtual {v1, v0, p3}, Landroidx/lifecycle/OooOOo$OooO00o;->OooO00o(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/OooOOo;

    move-result-object p3

    new-instance v0, Landroidx/lifecycle/SavedStateHandleController;

    invoke-direct {v0, p2, p3}, Landroidx/lifecycle/SavedStateHandleController;-><init>(Ljava/lang/String;Landroidx/lifecycle/OooOOo;)V

    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/SavedStateHandleController;->OooO0o0(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V

    sget-object p2, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO00o:Landroidx/lifecycle/LegacySavedStateHandleController;

    invoke-virtual {p2, p0, p1}, Landroidx/lifecycle/LegacySavedStateHandleController;->OooO0OO(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V

    return-object v0
.end method


# virtual methods
.method public final OooO0OO(Landroidx/savedstate/OooO00o;Landroidx/lifecycle/OooO0oo;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    move-result-object v0

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo00:Landroidx/lifecycle/OooO0oo$OooO0O0;

    if-eq v0, v1, :cond_1

    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOo0O:Landroidx/lifecycle/OooO0oo$OooO0O0;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooO0Oo(Landroidx/lifecycle/OooO0oo$OooO0O0;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/lifecycle/LegacySavedStateHandleController$tryToAddRecreator$1;

    invoke-direct {v0, p2, p1}, Landroidx/lifecycle/LegacySavedStateHandleController$tryToAddRecreator$1;-><init>(Landroidx/lifecycle/OooO0oo;Landroidx/savedstate/OooO00o;)V

    invoke-virtual {p2, v0}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    goto :goto_1

    :cond_1
    :goto_0
    const-class p2, Landroidx/lifecycle/LegacySavedStateHandleController$OooO00o;

    invoke-virtual {p1, p2}, Landroidx/savedstate/OooO00o;->OooOO0O(Ljava/lang/Class;)V

    :goto_1
    return-void
.end method
