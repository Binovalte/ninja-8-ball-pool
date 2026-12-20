.class public Lcom/ninja/engine/oOoOOoo0$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOoOOoo0;->OooOO0()Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOoOOoo0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOoOOoo0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOoOOoo0$OooO00o;->OooO00o:Lcom/ninja/engine/oOoOOoo0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOoOOoo0$OooO00o;->OooO00o:Lcom/ninja/engine/oOoOOoo0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/oOoOOoo0;->OooO0O0(Lcom/ninja/engine/oOoOOoo0;)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
