.class public Lcom/ninja/engine/o9$OooO00o;
.super Lcom/ninja/engine/oOOOoo0O$OooO0oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o9;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o9$OooO00o;->OooO00o:Lcom/ninja/engine/o9;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/oOOOoo0O$OooO0oo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9$OooO00o;->OooO00o:Lcom/ninja/engine/o9;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o9;->OooOO0(Lcom/ninja/engine/o9;)Lcom/ninja/engine/q1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/n9;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Lcom/ninja/engine/n9;-><init>(Lcom/ninja/engine/q1;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public OooO0O0(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o9$OooO00o;->OooO00o:Lcom/ninja/engine/o9;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Lcom/ninja/engine/o9;->OooOO0(Lcom/ninja/engine/o9;)Lcom/ninja/engine/q1;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/q1;->OooO0o()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/ninja/engine/o9$OooO00o;->OooO00o:Lcom/ninja/engine/o9;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/ninja/engine/o9;->OooOO0O(Lcom/ninja/engine/o9;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
