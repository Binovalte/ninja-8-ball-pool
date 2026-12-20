.class public Lcom/ninja/engine/oo0O0o0$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/transition/Transition$TransitionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo0O0o0;->OooOOoo(Landroidx/fragment/app/Fragment;Ljava/lang/Object;Lcom/ninja/engine/o0o00oo0;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/lang/Runnable;

.field public final synthetic OooO0O0:Lcom/ninja/engine/oo0O0o0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0O0o0;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0O0o0$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oo0O0o0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo0O0o0$OooO0Oo;->OooO00o:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onTransitionCancel(Landroid/transition/Transition;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTransitionEnd(Landroid/transition/Transition;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo0O0o0$OooO0Oo;->OooO00o:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onTransitionPause(Landroid/transition/Transition;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTransitionResume(Landroid/transition/Transition;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onTransitionStart(Landroid/transition/Transition;)V
    .locals 0

    .line 1
    return-void
.end method
