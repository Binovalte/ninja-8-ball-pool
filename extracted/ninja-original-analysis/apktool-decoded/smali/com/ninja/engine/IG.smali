.class public Lcom/ninja/engine/IG;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO00o:Landroid/view/View;

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:Z

.field public OooO0o0:I

.field public OooO0oO:Z


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/IG;->OooO0o:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/ninja/engine/IG;->OooO0oO:Z

    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/IG;->OooO00o:Landroid/view/View;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/IG;->OooO0oO:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooO00o()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/IG;->OooO00o:Landroid/view/View;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/IG;->OooO0Oo:I

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    iget v3, p0, Lcom/ninja/engine/IG;->OooO0O0:I

    .line 10
    .line 11
    sub-int/2addr v2, v3

    .line 12
    sub-int/2addr v1, v2

    .line 13
    invoke-static {v0, v1}, Lcom/ninja/engine/jG;->o0000oOO(Landroid/view/View;I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/IG;->OooO00o:Landroid/view/View;

    .line 17
    .line 18
    iget v1, p0, Lcom/ninja/engine/IG;->OooO0o0:I

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    iget v3, p0, Lcom/ninja/engine/IG;->OooO0OO:I

    .line 25
    .line 26
    sub-int/2addr v2, v3

    .line 27
    sub-int/2addr v1, v2

    .line 28
    invoke-static {v0, v1}, Lcom/ninja/engine/jG;->o0000oO0(Landroid/view/View;I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/IG;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/IG;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0Oo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/IG;->OooO0o0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/IG;->OooO0oO:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/IG;->OooO0Oo:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/IG;->OooO0o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0oo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/IG;->OooO00o:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iput v0, p0, Lcom/ninja/engine/IG;->OooO0O0:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/IG;->OooO00o:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/ninja/engine/IG;->OooO0OO:I

    .line 16
    .line 17
    return-void
.end method

.method public OooOO0(I)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/IG;->OooO0oO:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/IG;->OooO0o0:I

    .line 6
    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iput p1, p0, Lcom/ninja/engine/IG;->OooO0o0:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/IG;->OooO00o()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public OooOO0O(I)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/IG;->OooO0o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/IG;->OooO0Oo:I

    .line 6
    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    iput p1, p0, Lcom/ninja/engine/IG;->OooO0Oo:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/IG;->OooO00o()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public OooOO0o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/IG;->OooO0o:Z

    .line 2
    .line 3
    return-void
.end method
