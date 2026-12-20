.class public Lcom/ninja/engine/o0OO0o00$OooO0O0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0OO0o00;->OooOoo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0OO0o00;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OO0o00;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0OO0o00$OooO0O0;->OooO00o:Lcom/ninja/engine/o0OO0o00;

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
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/o0OO0o00$OooO0O0;->OooO00o:Lcom/ninja/engine/o0OO0o00;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/qH;->OooOOO0(Landroid/view/View;)Lcom/ninja/engine/MG;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/ninja/engine/o0OO0o00$OooO0O0;->OooO00o:Lcom/ninja/engine/o0OO0o00;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/ninja/engine/o0OO0o00;->OooO0O0(Lcom/ninja/engine/o0OO0o00;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/ninja/engine/tA;

    .line 31
    .line 32
    invoke-interface {p1, v1}, Lcom/ninja/engine/MG;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-void
.end method
