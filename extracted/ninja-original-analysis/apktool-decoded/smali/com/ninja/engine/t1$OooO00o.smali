.class public Lcom/ninja/engine/t1$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/t1;->OooO0oo(Lcom/ninja/engine/o0O0oOO0;Landroid/animation/Animator$AnimatorListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/t1;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/t1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/t1$OooO00o;->OooO00o:Lcom/ninja/engine/t1;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/t1$OooO00o;->OooO00o:Lcom/ninja/engine/t1;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/ninja/engine/o1;->OooO0O0:Landroid/view/View;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/t1$OooO00o;->OooO00o:Lcom/ninja/engine/t1;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/ninja/engine/t1;->OooOO0O(F)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
