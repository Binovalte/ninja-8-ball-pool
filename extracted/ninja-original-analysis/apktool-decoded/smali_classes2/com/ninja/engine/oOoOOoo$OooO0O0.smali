.class public Lcom/ninja/engine/oOoOOoo$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoOOoo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:Z

.field public final synthetic OooO0OO:Lcom/ninja/engine/oOoOOoo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOoOOoo;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO0OO:Lcom/ninja/engine/oOoOOoo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO00o:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO0O0:Z

    .line 3
    .line 4
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO0O0:Z

    .line 2
    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO0OO:Lcom/ninja/engine/oOoOOoo;

    .line 6
    .line 7
    iget v0, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO00o:I

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x3

    .line 14
    :goto_0
    invoke-static {p1, v0}, Lcom/ninja/engine/oOoOOoo;->OooO00o(Lcom/ninja/engine/oOoOOoo;I)I

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO0OO:Lcom/ninja/engine/oOoOOoo;

    .line 18
    .line 19
    iget v0, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO00o:I

    .line 20
    .line 21
    int-to-float v0, v0

    .line 22
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOoOOoo;->setExpansion(F)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO0OO:Lcom/ninja/engine/oOoOOoo;

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oOoOOoo$OooO0O0;->OooO00o:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x2

    .line 10
    :goto_0
    invoke-static {p1, v0}, Lcom/ninja/engine/oOoOOoo;->OooO00o(Lcom/ninja/engine/oOoOOoo;I)I

    .line 11
    .line 12
    .line 13
    return-void
.end method
