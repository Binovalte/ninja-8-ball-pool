.class public final Lcom/ninja/engine/q1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOo00:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/q1$OooO0O0;,
        Lcom/ninja/engine/q1$OooO0OO;,
        Lcom/ninja/engine/q1$OooO0Oo;
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/q1$OooO0Oo;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/p1;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooO0OO:Landroid/view/View;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroid/view/View;",
            ":",
            "Lcom/ninja/engine/p1;",
            ">(TT;)V"
        }
    .end annotation

    .line 1
    move-object v0, p1

    check-cast v0, Lcom/ninja/engine/p1;

    invoke-direct {p0, v0, p1}, Lcom/ninja/engine/q1;-><init>(Lcom/ninja/engine/p1;Landroid/view/View;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/p1;Landroid/view/View;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/p1;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lcom/ninja/engine/q1;->OooO00o()Lcom/ninja/engine/q1$OooO0Oo;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/q1;->OooO00o:Lcom/ninja/engine/q1$OooO0Oo;

    iput-object p1, p0, Lcom/ninja/engine/q1;->OooO0O0:Lcom/ninja/engine/p1;

    iput-object p2, p0, Lcom/ninja/engine/q1;->OooO0OO:Landroid/view/View;

    return-void
.end method

.method public static OooO00o()Lcom/ninja/engine/q1$OooO0Oo;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/ninja/engine/q1$OooO0OO;

    .line 9
    .line 10
    invoke-direct {v0, v2}, Lcom/ninja/engine/q1$OooO0OO;-><init>(Lcom/ninja/engine/q1$OooO00o;)V

    .line 11
    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    const/16 v1, 0x21

    .line 15
    .line 16
    if-lt v0, v1, :cond_1

    .line 17
    .line 18
    new-instance v0, Lcom/ninja/engine/q1$OooO0O0;

    .line 19
    .line 20
    invoke-direct {v0, v2}, Lcom/ninja/engine/q1$OooO0O0;-><init>(Lcom/ninja/engine/q1$OooO00o;)V

    .line 21
    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    return-object v2
.end method


# virtual methods
.method public OooO0O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q1;->OooO00o:Lcom/ninja/engine/q1$OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/q1;->OooO0Oo(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final OooO0Oo(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q1;->OooO00o:Lcom/ninja/engine/q1$OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/q1;->OooO0O0:Lcom/ninja/engine/p1;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/ninja/engine/q1;->OooO0OO:Landroid/view/View;

    .line 8
    .line 9
    invoke-interface {v0, v1, v2, p1}, Lcom/ninja/engine/q1$OooO0Oo;->OooO0O0(Lcom/ninja/engine/p1;Landroid/view/View;Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public OooO0o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/q1;->OooO00o:Lcom/ninja/engine/q1$OooO0Oo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/ninja/engine/q1;->OooO0OO:Landroid/view/View;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/ninja/engine/q1$OooO0Oo;->OooO00o(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public OooO0o0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/q1;->OooO0Oo(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
