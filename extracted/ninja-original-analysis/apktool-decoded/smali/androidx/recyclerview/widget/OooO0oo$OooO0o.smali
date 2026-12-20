.class public Landroidx/recyclerview/widget/OooO0oo$OooO0o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooO0oo;->Ooooo00(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

.field public final synthetic OooO0O0:I

.field public final synthetic OooO0OO:Landroid/view/View;

.field public final synthetic OooO0Oo:I

.field public final synthetic OooO0o:Landroidx/recyclerview/widget/OooO0oo;

.field public final synthetic OooO0o0:Landroid/view/ViewPropertyAnimator;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0oo;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;ILandroid/view/View;ILandroid/view/ViewPropertyAnimator;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0o:Landroidx/recyclerview/widget/OooO0oo;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iput p3, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0O0:I

    iput-object p4, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0OO:Landroid/view/View;

    iput p5, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0Oo:I

    iput-object p6, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0o0:Landroid/view/ViewPropertyAnimator;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    iget p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0O0:I

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0OO:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    :cond_0
    iget p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0Oo:I

    if-eqz p1, :cond_1

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0OO:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    :cond_1
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0o0:Landroid/view/ViewPropertyAnimator;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0o:Landroidx/recyclerview/widget/OooO0oo;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/OooOo;->Oooo0o0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0o:Landroidx/recyclerview/widget/OooO0oo;

    iget-object p1, p1, Landroidx/recyclerview/widget/OooO0oo;->OooOo0o:Ljava/util/ArrayList;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0o:Landroidx/recyclerview/widget/OooO0oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooO0oo;->OooooOO()V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO0o:Landroidx/recyclerview/widget/OooO0oo;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/OooOo;->Oooo0o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method
