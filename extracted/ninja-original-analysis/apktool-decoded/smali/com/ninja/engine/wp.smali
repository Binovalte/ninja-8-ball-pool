.class public final synthetic Lcom/ninja/engine/wp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOOOoOoO;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOOoOoO;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/wp;->OooO00o:Lcom/ninja/engine/oOOOoOoO;

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/wp;->OooO00o:Lcom/ninja/engine/oOOOoOoO;

    invoke-static {v0, p1}, Lcom/google/android/material/search/OooO0O0;->OooO0OO(Lcom/ninja/engine/oOOOoOoO;Landroid/animation/ValueAnimator;)V

    return-void
.end method
