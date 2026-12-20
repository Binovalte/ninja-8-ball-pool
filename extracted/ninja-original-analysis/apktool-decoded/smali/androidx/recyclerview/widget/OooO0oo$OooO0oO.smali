.class public Landroidx/recyclerview/widget/OooO0oo$OooO0oO;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooO0oo;->OoooOoo(Landroidx/recyclerview/widget/OooO0oo$OooO;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/OooO0oo$OooO;

.field public final synthetic OooO0O0:Landroid/view/ViewPropertyAnimator;

.field public final synthetic OooO0OO:Landroid/view/View;

.field public final synthetic OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0oo;Landroidx/recyclerview/widget/OooO0oo$OooO;Landroid/view/ViewPropertyAnimator;Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0oo$OooO;

    iput-object p3, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0O0:Landroid/view/ViewPropertyAnimator;

    iput-object p4, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0OO:Landroid/view/View;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0O0:Landroid/view/ViewPropertyAnimator;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0OO:Landroid/view/View;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0OO:Landroid/view/View;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationX(F)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0OO:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0oo$OooO;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0oo$OooO;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroidx/recyclerview/widget/OooOo;->Oooo0O0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iget-object p1, p1, Landroidx/recyclerview/widget/OooO0oo;->OooOoO0:Ljava/util/ArrayList;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0oo$OooO;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0oo$OooO;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooO0oo;->OooooOO()V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 2

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0oO;->OooO00o:Landroidx/recyclerview/widget/OooO0oo$OooO;

    iget-object v0, v0, Landroidx/recyclerview/widget/OooO0oo$OooO;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroidx/recyclerview/widget/OooOo;->Oooo0OO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Z)V

    return-void
.end method
