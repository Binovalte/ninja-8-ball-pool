.class public Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/WindowInsetsAnimationControlListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/QJ$OooO0Oo;->OooO0O0(IJLandroid/view/animation/Interpolator;Landroid/os/CancellationSignal;Lcom/ninja/engine/ZI;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/kJ;

.field public final synthetic OooO0O0:Lcom/ninja/engine/ZI;

.field public final synthetic OooO0OO:Lcom/ninja/engine/QJ$OooO0Oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/QJ$OooO0Oo;Lcom/ninja/engine/ZI;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO0OO:Lcom/ninja/engine/QJ$OooO0Oo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO0O0:Lcom/ninja/engine/ZI;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/kJ;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public onCancelled(Landroid/view/WindowInsetsAnimationController;)V
    .locals 1
    .param p1    # Landroid/view/WindowInsetsAnimationController;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO0O0:Lcom/ninja/engine/ZI;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/kJ;

    .line 8
    .line 9
    :goto_0
    invoke-interface {v0, p1}, Lcom/ninja/engine/ZI;->OooO0O0(Lcom/ninja/engine/kJ;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onFinished(Landroid/view/WindowInsetsAnimationController;)V
    .locals 1
    .param p1    # Landroid/view/WindowInsetsAnimationController;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO0O0:Lcom/ninja/engine/ZI;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/kJ;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/ZI;->OooO00o(Lcom/ninja/engine/kJ;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onReady(Landroid/view/WindowInsetsAnimationController;I)V
    .locals 1
    .param p1    # Landroid/view/WindowInsetsAnimationController;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/ninja/engine/kJ;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/kJ;-><init>(Landroid/view/WindowInsetsAnimationController;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO00o:Lcom/ninja/engine/kJ;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/ninja/engine/QJ$OooO0Oo$OooO00o;->OooO0O0:Lcom/ninja/engine/ZI;

    .line 9
    .line 10
    invoke-interface {p1, v0, p2}, Lcom/ninja/engine/ZI;->OooO0OO(Lcom/ninja/engine/kJ;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
