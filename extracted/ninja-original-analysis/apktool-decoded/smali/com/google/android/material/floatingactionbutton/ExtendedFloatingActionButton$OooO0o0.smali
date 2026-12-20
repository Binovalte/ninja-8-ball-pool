.class public Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;->Oooo0o(ILcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public OooO00o:Z

.field public final synthetic OooO0O0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

.field public final synthetic OooO0OO:Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;

.field public final synthetic OooO0Oo:Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;


# direct methods
.method public constructor <init>(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Lcom/google/android/material/floatingactionbutton/OooO0O0;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0Oo:Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;

    iput-object p2, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0O0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    iput-object p3, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0OO:Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO00o:Z

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0O0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO0O0()V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0O0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooO00o()V

    iget-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO00o:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0O0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0OO:Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;

    invoke-interface {p1, v0}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->OooOOO0(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooOO0o;)V

    :cond_0
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO0O0:Lcom/google/android/material/floatingactionbutton/OooO0O0;

    invoke-interface {v0, p1}, Lcom/google/android/material/floatingactionbutton/OooO0O0;->onAnimationStart(Landroid/animation/Animator;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton$OooO0o0;->OooO00o:Z

    return-void
.end method
