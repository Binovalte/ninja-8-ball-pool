.class public Lcom/google/android/material/search/OooO0O0$OooO0Oo;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/OooO0O0;->Ooooo0o()Landroid/animation/AnimatorSet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/search/OooO0O0;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/OooO0O0;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/search/OooO0O0$OooO0Oo;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0$OooO0Oo;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/search/OooO0O0;->OooO0oO(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    move-result-object p1

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0$OooO0Oo;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/search/OooO0O0;->OooO0o(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/search/SearchView;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->OooOo()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0$OooO0Oo;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/search/OooO0O0;->OooO0o(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/search/SearchView;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/search/SearchView;->OooOo00()V

    :cond_0
    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0$OooO0Oo;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/search/OooO0O0;->OooO0o(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/search/SearchView;

    move-result-object p1

    sget-object v0, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOo00:Lcom/google/android/material/search/SearchView$OooO0Oo;

    invoke-virtual {p1, v0}, Lcom/google/android/material/search/SearchView;->setTransitionState(Lcom/google/android/material/search/SearchView$OooO0Oo;)V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/search/OooO0O0$OooO0Oo;->OooO00o:Lcom/google/android/material/search/OooO0O0;

    invoke-static {p1}, Lcom/google/android/material/search/OooO0O0;->OooO0o(Lcom/google/android/material/search/OooO0O0;)Lcom/google/android/material/search/SearchView;

    move-result-object p1

    sget-object v0, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOOoo:Lcom/google/android/material/search/SearchView$OooO0Oo;

    invoke-virtual {p1, v0}, Lcom/google/android/material/search/SearchView;->setTransitionState(Lcom/google/android/material/search/SearchView$OooO0Oo;)V

    return-void
.end method
