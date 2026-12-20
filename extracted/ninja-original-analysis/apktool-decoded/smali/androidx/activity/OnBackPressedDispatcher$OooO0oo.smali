.class public final Landroidx/activity/OnBackPressedDispatcher$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o00Ooo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/activity/OnBackPressedDispatcher;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0oo"
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/Gb;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final synthetic OooOo00:Landroidx/activity/OnBackPressedDispatcher;


# direct methods
.method public constructor <init>(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/Gb;)V
    .locals 1
    .param p1    # Landroidx/activity/OnBackPressedDispatcher;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Gb;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "onBackPressedCallback"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOo00:Landroidx/activity/OnBackPressedDispatcher;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOOoo:Lcom/ninja/engine/Gb;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 2

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOo00:Landroidx/activity/OnBackPressedDispatcher;

    invoke-static {v0}, Landroidx/activity/OnBackPressedDispatcher;->OooO0O0(Landroidx/activity/OnBackPressedDispatcher;)Lcom/ninja/engine/o00ooOO0;

    move-result-object v0

    iget-object v1, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOOoo:Lcom/ninja/engine/Gb;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/o00ooOO0;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOo00:Landroidx/activity/OnBackPressedDispatcher;

    invoke-static {v0}, Landroidx/activity/OnBackPressedDispatcher;->OooO00o(Landroidx/activity/OnBackPressedDispatcher;)Lcom/ninja/engine/Gb;

    move-result-object v0

    iget-object v1, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOOoo:Lcom/ninja/engine/Gb;

    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOOoo:Lcom/ninja/engine/Gb;

    invoke-virtual {v0}, Lcom/ninja/engine/Gb;->OooO0OO()V

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOo00:Landroidx/activity/OnBackPressedDispatcher;

    invoke-static {v0, v1}, Landroidx/activity/OnBackPressedDispatcher;->OooO0o(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/Gb;)V

    :cond_0
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOOoo:Lcom/ninja/engine/Gb;

    invoke-virtual {v0, p0}, Lcom/ninja/engine/Gb;->OooO(Lcom/ninja/engine/o0o00Ooo;)V

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOOoo:Lcom/ninja/engine/Gb;

    invoke-virtual {v0}, Lcom/ninja/engine/Gb;->OooO0O0()Lcom/ninja/engine/oo0OO00o;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    :cond_1
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;->OooOOoo:Lcom/ninja/engine/Gb;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/Gb;->OooOO0O(Lcom/ninja/engine/oo0OO00o;)V

    return-void
.end method
