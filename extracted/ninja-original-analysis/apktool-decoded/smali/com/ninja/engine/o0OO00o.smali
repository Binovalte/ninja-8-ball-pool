.class public abstract Lcom/ninja/engine/o0OO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooOO0o:Landroid/content/Context;

.field public OooOOO:Lcom/ninja/engine/gt;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gt<",
            "Lcom/ninja/engine/Tw;",
            "Landroid/view/SubMenu;",
            ">;"
        }
    .end annotation
.end field

.field public OooOOO0:Lcom/ninja/engine/gt;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/gt<",
            "Lcom/ninja/engine/Rw;",
            "Landroid/view/MenuItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0OO00o;->OooOO0o:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final OooO(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/gt;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/ninja/engine/gt;->OooO(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/ninja/engine/Rw;

    .line 22
    .line 23
    invoke-interface {v1}, Landroid/view/MenuItem;->getItemId()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v1, p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lcom/ninja/engine/gt;->OooOO0O(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    :goto_1
    return-void
.end method

.method public final OooO0o(Landroid/view/SubMenu;)Landroid/view/SubMenu;
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/Tw;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/Tw;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO:Lcom/ninja/engine/gt;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/gt;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/gt;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO:Lcom/ninja/engine/gt;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO:Lcom/ninja/engine/gt;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/view/SubMenu;

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    new-instance v0, Lcom/ninja/engine/zw;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOO0o:Landroid/content/Context;

    .line 31
    .line 32
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/zw;-><init>(Landroid/content/Context;Lcom/ninja/engine/Tw;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO:Lcom/ninja/engine/gt;

    .line 36
    .line 37
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_1
    return-object v0

    .line 41
    :cond_2
    return-object p1
.end method

.method public final OooO0o0(Landroid/view/MenuItem;)Landroid/view/MenuItem;
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/Rw;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/Rw;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/ninja/engine/gt;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/ninja/engine/gt;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/ninja/engine/gt;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/view/MenuItem;

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    new-instance v0, Lcom/ninja/engine/e6;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOO0o:Landroid/content/Context;

    .line 31
    .line 32
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/e6;-><init>(Landroid/content/Context;Lcom/ninja/engine/Rw;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 36
    .line 37
    invoke-virtual {v1, p1, v0}, Lcom/ninja/engine/gt;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_1
    return-object v0

    .line 41
    :cond_2
    return-object p1
.end method

.method public final OooO0oO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/gt;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO:Lcom/ninja/engine/gt;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/gt;->clear()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final OooO0oo(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/ninja/engine/gt;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_2

    .line 14
    .line 15
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/ninja/engine/gt;->OooO(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/ninja/engine/Rw;

    .line 22
    .line 23
    invoke-interface {v1}, Landroid/view/MenuItem;->getGroupId()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v1, p1, :cond_1

    .line 28
    .line 29
    iget-object v1, p0, Lcom/ninja/engine/o0OO00o;->OooOOO0:Lcom/ninja/engine/gt;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lcom/ninja/engine/gt;->OooOO0O(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, v0, -0x1

    .line 35
    .line 36
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    return-void
.end method
