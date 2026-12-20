.class public Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0000o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/behavior/SwipeDismissBehavior;->Ooooo00(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/google/android/material/behavior/SwipeDismissBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/behavior/SwipeDismissBehavior;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0O0;->OooO00o:Lcom/google/android/material/behavior/SwipeDismissBehavior;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;Lcom/ninja/engine/o0000o$OooO00o;)Z
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0000o$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object p2, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0O0;->OooO00o:Lcom/google/android/material/behavior/SwipeDismissBehavior;

    .line 2
    .line 3
    invoke-virtual {p2, p1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->Oooo0oo(Landroid/view/View;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p2, :cond_5

    .line 9
    .line 10
    invoke-static {p1}, Lcom/ninja/engine/jG;->Ooooo0o(Landroid/view/View;)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne p2, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    :cond_0
    iget-object p2, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0O0;->OooO00o:Lcom/google/android/material/behavior/SwipeDismissBehavior;

    .line 19
    .line 20
    iget p2, p2, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOoO0:I

    .line 21
    .line 22
    if-nez p2, :cond_1

    .line 23
    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    :cond_1
    if-ne p2, v1, :cond_3

    .line 27
    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    neg-int p2, p2

    .line 35
    goto :goto_0

    .line 36
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    :goto_0
    invoke-static {p1, p2}, Lcom/ninja/engine/jG;->o0000oO0(Landroid/view/View;I)V

    .line 41
    .line 42
    .line 43
    const/4 p2, 0x0

    .line 44
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 45
    .line 46
    .line 47
    iget-object p2, p0, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0O0;->OooO00o:Lcom/google/android/material/behavior/SwipeDismissBehavior;

    .line 48
    .line 49
    iget-object p2, p2, Lcom/google/android/material/behavior/SwipeDismissBehavior;->OooOo00:Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;

    .line 50
    .line 51
    if-eqz p2, :cond_4

    .line 52
    .line 53
    invoke-interface {p2, p1}, Lcom/google/android/material/behavior/SwipeDismissBehavior$OooO0OO;->OooO00o(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_4
    return v1

    .line 57
    :cond_5
    return v0
.end method
