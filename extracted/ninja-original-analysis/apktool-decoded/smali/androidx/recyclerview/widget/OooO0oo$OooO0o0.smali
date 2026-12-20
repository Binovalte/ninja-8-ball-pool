.class public Landroidx/recyclerview/widget/OooO0oo$OooO0o0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooO0oo;->OoooOoO(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

.field public final synthetic OooO0O0:Landroid/view/View;

.field public final synthetic OooO0OO:Landroid/view/ViewPropertyAnimator;

.field public final synthetic OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooO0oo;Landroidx/recyclerview/widget/RecyclerView$Oooo00o;Landroid/view/View;Landroid/view/ViewPropertyAnimator;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iput-object p2, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    iput-object p3, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0O0:Landroid/view/View;

    iput-object p4, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0OO:Landroid/view/ViewPropertyAnimator;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0O0:Landroid/view/View;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0OO:Landroid/view/ViewPropertyAnimator;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/OooOo;->Oooo00o(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iget-object p1, p1, Landroidx/recyclerview/widget/OooO0oo;->OooOo0O:Ljava/util/ArrayList;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/OooO0oo;->OooooOO()V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO0Oo:Landroidx/recyclerview/widget/OooO0oo;

    iget-object v0, p0, Landroidx/recyclerview/widget/OooO0oo$OooO0o0;->OooO00o:Landroidx/recyclerview/widget/RecyclerView$Oooo00o;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/OooOo;->Oooo0(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;)V

    return-void
.end method
