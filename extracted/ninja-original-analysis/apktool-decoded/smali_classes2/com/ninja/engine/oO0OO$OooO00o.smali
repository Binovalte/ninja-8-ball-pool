.class public final Lcom/ninja/engine/oO0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO0OO;->o00O0O0o(Landroid/os/Bundle;)Landroid/app/Dialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oO0OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/oO0OO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/oO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/oO0OO;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/ninja/engine/oO0OO;->o00O0o0O(Lcom/ninja/engine/oO0OO;)Lcom/roger/catloadinglibrary/EyelidView;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x0

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const-string p1, "eyelidLeft"

    .line 16
    .line 17
    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    move-object p1, v0

    .line 21
    :cond_0
    invoke-virtual {p1}, Lcom/roger/catloadinglibrary/EyelidView;->OooO0Oo()V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/oO0OO$OooO00o;->OooO00o:Lcom/ninja/engine/oO0OO;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/ninja/engine/oO0OO;->o00O0o0o(Lcom/ninja/engine/oO0OO;)Lcom/roger/catloadinglibrary/EyelidView;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    const-string p1, "eyelidRight"

    .line 33
    .line 34
    invoke-static {p1}, Lcom/ninja/engine/ooooo0;->OoooO0O(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    move-object v0, p1

    .line 39
    :goto_0
    invoke-virtual {v0}, Lcom/roger/catloadinglibrary/EyelidView;->OooO0Oo()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 1

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
