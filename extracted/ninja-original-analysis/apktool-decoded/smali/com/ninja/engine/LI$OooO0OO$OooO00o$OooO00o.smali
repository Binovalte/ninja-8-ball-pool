.class public Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/LI$OooO0OO$OooO00o;->onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/LI;

.field public final synthetic OooO0O0:Lcom/ninja/engine/mJ;

.field public final synthetic OooO0OO:Lcom/ninja/engine/mJ;

.field public final synthetic OooO0Oo:I

.field public final synthetic OooO0o:Lcom/ninja/engine/LI$OooO0OO$OooO00o;

.field public final synthetic OooO0o0:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/LI$OooO0OO$OooO00o;Lcom/ninja/engine/LI;Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;ILandroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null,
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
    iput-object p1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0o:Lcom/ninja/engine/LI$OooO0OO$OooO00o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/LI;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0OO:Lcom/ninja/engine/mJ;

    .line 8
    .line 9
    iput p5, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0Oo:I

    .line 10
    .line 11
    iput-object p6, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0o0:Landroid/view/View;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/LI;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {v0, p1}, Lcom/ninja/engine/LI;->OooO(F)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0OO:Lcom/ninja/engine/mJ;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/LI;

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/ninja/engine/LI;->OooO0Oo()F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget v2, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0Oo:I

    .line 21
    .line 22
    invoke-static {p1, v0, v1, v2}, Lcom/ninja/engine/LI$OooO0OO;->OooOOoo(Lcom/ninja/engine/mJ;Lcom/ninja/engine/mJ;FI)Lcom/ninja/engine/mJ;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/LI;

    .line 27
    .line 28
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/ninja/engine/LI$OooO0OO$OooO00o$OooO00o;->OooO0o0:Landroid/view/View;

    .line 33
    .line 34
    invoke-static {v1, p1, v0}, Lcom/ninja/engine/LI$OooO0OO;->OooOOOO(Landroid/view/View;Lcom/ninja/engine/mJ;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
