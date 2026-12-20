.class public final Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/OnBackPressedDispatcher$OooO0oO;->OooO00o(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OO00o;)Landroid/window/OnBackInvokedCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oo0OO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Lcom/ninja/engine/o0O0oOO0;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Lcom/ninja/engine/oo0OO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Lcom/ninja/engine/o0O0oOO0;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooO0OO:Lcom/ninja/engine/oo0OO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooO0Oo:Lcom/ninja/engine/oo0OO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OO00o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/o0O0oOO0;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Lcom/ninja/engine/o0O0oOO0;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oo0OO00o<",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO00o:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO0OO:Lcom/ninja/engine/oo0OO00o;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO0Oo:Lcom/ninja/engine/oo0OO00o;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onBackCancelled()V
    .locals 1

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO0Oo:Lcom/ninja/engine/oo0OO00o;

    invoke-interface {v0}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    return-void
.end method

.method public onBackInvoked()V
    .locals 1

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO0OO:Lcom/ninja/engine/oo0OO00o;

    invoke-interface {v0}, Lcom/ninja/engine/oo0OO00o;->OooOO0O()Ljava/lang/Object;

    return-void
.end method

.method public onBackProgressed(Landroid/window/BackEvent;)V
    .locals 2
    .param p1    # Landroid/window/BackEvent;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "backEvent"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    new-instance v1, Lcom/ninja/engine/o0O0oOO0;

    invoke-direct {v1, p1}, Lcom/ninja/engine/o0O0oOO0;-><init>(Landroid/window/BackEvent;)V

    invoke-interface {v0, v1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onBackStarted(Landroid/window/BackEvent;)V
    .locals 2
    .param p1    # Landroid/window/BackEvent;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "backEvent"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher$OooO0oO$OooO00o;->OooO00o:Lcom/ninja/engine/oo0OO00;

    new-instance v1, Lcom/ninja/engine/o0O0oOO0;

    invoke-direct {v1, p1}, Lcom/ninja/engine/o0O0oOO0;-><init>(Landroid/window/BackEvent;)V

    invoke-interface {v0, v1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
