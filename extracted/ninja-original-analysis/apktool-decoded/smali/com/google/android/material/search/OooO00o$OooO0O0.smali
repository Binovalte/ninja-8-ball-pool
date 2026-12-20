.class public Lcom/google/android/material/search/OooO00o$OooO0O0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/search/OooO00o;->Oooo0O0(Lcom/google/android/material/search/SearchBar;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/view/View;

.field public final synthetic OooO0O0:Landroid/animation/Animator;

.field public final synthetic OooO0OO:Lcom/google/android/material/search/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/OooO00o;Landroid/view/View;Landroid/animation/Animator;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/search/OooO00o$OooO0O0;->OooO0OO:Lcom/google/android/material/search/OooO00o;

    iput-object p2, p0, Lcom/google/android/material/search/OooO00o$OooO0O0;->OooO00o:Landroid/view/View;

    iput-object p3, p0, Lcom/google/android/material/search/OooO00o$OooO0O0;->OooO0O0:Landroid/animation/Animator;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/search/OooO00o$OooO0O0;->OooO00o:Landroid/view/View;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, Lcom/google/android/material/search/OooO00o$OooO0O0;->OooO0O0:Landroid/animation/Animator;

    invoke-virtual {p1}, Landroid/animation/Animator;->start()V

    return-void
.end method
