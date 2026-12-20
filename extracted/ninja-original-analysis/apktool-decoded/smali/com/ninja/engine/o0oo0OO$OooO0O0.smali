.class public Lcom/ninja/engine/o0oo0OO$OooO0O0;
.super Landroid/animation/AnimatorListenerAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0oo0OO;->OooOOoo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0oo0OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0oo0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oo0OO$OooO0O0;->OooO00o:Lcom/ninja/engine/o0oo0OO;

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
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationEnd(Landroid/animation/Animator;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/o0oo0OO$OooO0O0;->OooO00o:Lcom/ninja/engine/o0oo0OO;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/o0oo0OO;->OooO00o()V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/o0oo0OO$OooO0O0;->OooO00o:Lcom/ninja/engine/o0oo0OO;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/ninja/engine/o0oo0OO;->OooOO0:Lcom/ninja/engine/o0O0ooO$OooO00o;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p1, p1, Lcom/ninja/engine/ooOo00oo;->OooO00o:Lcom/ninja/engine/ooOo0;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
