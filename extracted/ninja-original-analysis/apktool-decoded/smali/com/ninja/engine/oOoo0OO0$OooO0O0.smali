.class public Lcom/ninja/engine/oOoo0OO0$OooO0O0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOoo0OO0;->OooO0OO(Landroid/view/View;FFFFF)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/view/View;

.field public final synthetic OooO0O0:F


# direct methods
.method public constructor <init>(Landroid/view/View;F)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOoo0OO0$OooO0O0;->OooO00o:Landroid/view/View;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/oOoo0OO0$OooO0O0;->OooO0O0:F

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOoo0OO0$OooO0O0;->OooO00o:Landroid/view/View;

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/oOoo0OO0$OooO0O0;->OooO0O0:F

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
