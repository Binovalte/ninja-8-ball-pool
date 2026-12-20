.class public Lcom/ninja/engine/o0oo0OO$OooO00o;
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
    iput-object p1, p0, Lcom/ninja/engine/o0oo0OO$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo0OO;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/animation/AnimatorListenerAdapter;->onAnimationRepeat(Landroid/animation/Animator;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/o0oo0OO$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo0OO;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/o0oo0OO;->OooOO0O(Lcom/ninja/engine/o0oo0OO;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    add-int/lit8 v0, v0, 0x4

    .line 11
    .line 12
    iget-object v1, p0, Lcom/ninja/engine/o0oo0OO$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo0OO;

    .line 13
    .line 14
    invoke-static {v1}, Lcom/ninja/engine/o0oo0OO;->OooOOO0(Lcom/ninja/engine/o0oo0OO;)Lcom/ninja/engine/o0OO0OoO;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v1, v1, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    .line 19
    .line 20
    array-length v1, v1

    .line 21
    rem-int/2addr v0, v1

    .line 22
    invoke-static {p1, v0}, Lcom/ninja/engine/o0oo0OO;->OooOO0o(Lcom/ninja/engine/o0oo0OO;I)I

    .line 23
    .line 24
    .line 25
    return-void
.end method
