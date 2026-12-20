.class public Lcom/google/android/material/search/OooO00o$OooO00o;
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
.field public final synthetic OooO00o:Lcom/google/android/material/search/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/OooO00o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/search/OooO00o$OooO00o;->OooO00o:Lcom/google/android/material/search/OooO00o;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/search/OooO00o$OooO00o;->OooO00o:Lcom/google/android/material/search/OooO00o;

    new-instance v0, Lcom/ninja/engine/ep;

    invoke-direct {v0}, Lcom/ninja/engine/ep;-><init>()V

    invoke-static {p1, v0}, Lcom/google/android/material/search/OooO00o;->OooO0Oo(Lcom/google/android/material/search/OooO00o;Lcom/google/android/material/search/OooO00o$OooO0oO;)V

    return-void
.end method
