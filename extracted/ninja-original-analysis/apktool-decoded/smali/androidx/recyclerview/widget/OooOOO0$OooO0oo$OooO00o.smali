.class public Landroidx/recyclerview/widget/OooOOO0$OooO0oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/recyclerview/widget/OooOOO0$OooO0oo;-><init>(Landroidx/recyclerview/widget/RecyclerView$Oooo00o;IIFFFF)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroidx/recyclerview/widget/OooOOO0$OooO0oo;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/OooOOO0$OooO0oo;)V
    .locals 0

    iput-object p1, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOO0$OooO0oo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    iget-object v0, p0, Landroidx/recyclerview/widget/OooOOO0$OooO0oo$OooO00o;->OooO00o:Landroidx/recyclerview/widget/OooOOO0$OooO0oo;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/OooOOO0$OooO0oo;->OooO0OO(F)V

    return-void
.end method
