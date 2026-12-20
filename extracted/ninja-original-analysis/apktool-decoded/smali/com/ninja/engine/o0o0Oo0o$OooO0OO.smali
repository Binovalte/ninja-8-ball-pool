.class public Lcom/ninja/engine/o0o0Oo0o$OooO0OO;
.super Lcom/ninja/engine/qB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o0Oo0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# instance fields
.field public OooO00o:Landroid/view/View;

.field public OooO0O0:Lcom/ninja/engine/oo0Oooo;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/ninja/engine/oo0Oooo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/qB;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0OO;->OooO00o:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/oo0Oooo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/VA;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/oo0Oooo;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0Oooo;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooOOOO(Lcom/ninja/engine/VA;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0OO;->OooO0O0:Lcom/ninja/engine/oo0Oooo;

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    invoke-interface {p1, v0}, Lcom/ninja/engine/oo0Oooo;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/VA;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1, p0}, Lcom/ninja/engine/VA;->oo0o0Oo(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0OO;->OooO00o:Landroid/view/View;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/ninja/engine/oo0o000O;->OooO0O0(Landroid/view/View;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0OO;->OooO00o:Landroid/view/View;

    .line 10
    .line 11
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooOOO0:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/ninja/engine/o0o0Oo0o$OooO0OO;->OooO00o:Landroid/view/View;

    .line 18
    .line 19
    sget v0, Lcom/ninja/engine/Lj$OooO00o;->OooO0OO:I

    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
