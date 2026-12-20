.class public Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOo(Lcom/google/android/material/floatingactionbutton/OooO00o$OooOO0O;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Z

.field public final synthetic OooO0O0:Z

.field public final synthetic OooO0OO:Lcom/google/android/material/floatingactionbutton/OooO00o$OooOO0O;

.field public final synthetic OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;


# direct methods
.method public constructor <init>(Lcom/google/android/material/floatingactionbutton/OooO00o;ZLcom/google/android/material/floatingactionbutton/OooO00o$OooOO0O;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iput-boolean p2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0O0:Z

    iput-object p3, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0OO:Lcom/google/android/material/floatingactionbutton/OooO00o$OooOO0O;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO00o:Z

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 2

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooO00o(Lcom/google/android/material/floatingactionbutton/OooO00o;I)I

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooO0O0(Lcom/google/android/material/floatingactionbutton/OooO00o;Landroid/animation/Animator;)Landroid/animation/Animator;

    iget-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO00o:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget-object p1, p1, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOo0o:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iget-boolean v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0O0:Z

    if-eqz v0, :cond_0

    const/16 v1, 0x8

    goto :goto_0

    :cond_0
    const/4 v1, 0x4

    :goto_0
    invoke-virtual {p1, v1, v0}, Lcom/ninja/engine/NH;->OooO0OO(IZ)V

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0OO:Lcom/google/android/material/floatingactionbutton/OooO00o$OooOO0O;

    if-eqz p1, :cond_1

    invoke-interface {p1}, Lcom/google/android/material/floatingactionbutton/OooO00o$OooOO0O;->OooO0O0()V

    :cond_1
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 3

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;

    iget-object v0, v0, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooOo0o:Lcom/google/android/material/floatingactionbutton/FloatingActionButton;

    iget-boolean v1, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0O0:Z

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Lcom/ninja/engine/NH;->OooO0OO(IZ)V

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooO00o(Lcom/google/android/material/floatingactionbutton/OooO00o;I)I

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/OooO00o;

    invoke-static {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO00o;->OooO0O0(Lcom/google/android/material/floatingactionbutton/OooO00o;Landroid/animation/Animator;)Landroid/animation/Animator;

    iput-boolean v2, p0, Lcom/google/android/material/floatingactionbutton/OooO00o$OooO00o;->OooO00o:Z

    return-void
.end method
