.class public Lcom/ninja/engine/oOOo00O$OooO00o;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oOOo00O;->Oooo000()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oOOo00O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOo00O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOo00O$OooO00o;->OooO00o:Lcom/ninja/engine/oOOo00O;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O$OooO00o;->OooO00o:Lcom/ninja/engine/oOOo00O;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oOo00O0;->OooOOo()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/oOOo00O$OooO00o;->OooO00o:Lcom/ninja/engine/oOOo00O;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/ninja/engine/oOOo00O;->OooOoo(Lcom/ninja/engine/oOOo00O;)Landroid/animation/ValueAnimator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
