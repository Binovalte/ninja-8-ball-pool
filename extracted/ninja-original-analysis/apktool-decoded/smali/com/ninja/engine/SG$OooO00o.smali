.class public Lcom/ninja/engine/SG$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/SG;->OooOo0O(Landroid/view/View;Lcom/ninja/engine/UG;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/UG;

.field public final synthetic OooO0O0:Landroid/view/View;

.field public final synthetic OooO0OO:Lcom/ninja/engine/SG;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/SG;Lcom/ninja/engine/UG;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/SG$OooO00o;->OooO0OO:Lcom/ninja/engine/SG;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/SG$OooO00o;->OooO00o:Lcom/ninja/engine/UG;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/SG$OooO00o;->OooO0O0:Landroid/view/View;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/SG$OooO00o;->OooO00o:Lcom/ninja/engine/UG;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/SG$OooO00o;->OooO0O0:Landroid/view/View;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/UG;->OooO00o(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/SG$OooO00o;->OooO00o:Lcom/ninja/engine/UG;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/SG$OooO00o;->OooO0O0:Landroid/view/View;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/UG;->OooO0O0(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/SG$OooO00o;->OooO00o:Lcom/ninja/engine/UG;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/SG$OooO00o;->OooO0O0:Landroid/view/View;

    .line 4
    .line 5
    invoke-interface {p1, v0}, Lcom/ninja/engine/UG;->OooO0OO(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
