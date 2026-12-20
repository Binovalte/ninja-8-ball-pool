.class public Lcom/ninja/engine/hd$OooO00o;
.super Landroid/database/DataSetObserver;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/NG$OooOO0;
.implements Lcom/ninja/engine/NG$OooO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/hd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public OooOOoo:I

.field public final synthetic OooOo00:Lcom/ninja/engine/hd;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/hd;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(IFI)V
    .locals 1

    .line 1
    const/high16 p3, 0x3f000000    # 0.5f

    .line 2
    .line 3
    cmpl-float p3, p2, p3

    .line 4
    .line 5
    if-lez p3, :cond_0

    .line 6
    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    :cond_0
    iget-object p3, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p3, p1, p2, v0}, Lcom/ninja/engine/hd;->OooO0Oo(IFZ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooO0O0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/hd$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0OO(I)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/ninja/engine/hd$OooO00o;->OooOOoo:I

    .line 2
    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 6
    .line 7
    iget-object v0, p1, Lcom/ninja/engine/hd;->OooOOoo:Lcom/ninja/engine/NG;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/NG;->getCurrentItem()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/ninja/engine/hd;->OooOOoo:Lcom/ninja/engine/NG;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/ninja/engine/NG;->getAdapter()Lcom/ninja/engine/fd;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p1, v0, v1}, Lcom/ninja/engine/hd;->OooO0OO(ILcom/ninja/engine/fd;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 25
    .line 26
    iget v0, p1, Lcom/ninja/engine/hd;->OooOo:F

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    cmpl-float v2, v0, v1

    .line 30
    .line 31
    if-ltz v2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    :goto_0
    iget-object v1, p1, Lcom/ninja/engine/hd;->OooOOoo:Lcom/ninja/engine/NG;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/ninja/engine/NG;->getCurrentItem()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-virtual {p1, v1, v0, v2}, Lcom/ninja/engine/hd;->OooO0Oo(IFZ)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/NG;Lcom/ninja/engine/fd;Lcom/ninja/engine/fd;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3}, Lcom/ninja/engine/hd;->OooO0O0(Lcom/ninja/engine/fd;Lcom/ninja/engine/fd;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onChanged()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/ninja/engine/hd;->OooOOoo:Lcom/ninja/engine/NG;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/ninja/engine/NG;->getCurrentItem()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 10
    .line 11
    iget-object v2, v2, Lcom/ninja/engine/hd;->OooOOoo:Lcom/ninja/engine/NG;

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/ninja/engine/NG;->getAdapter()Lcom/ninja/engine/fd;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/hd;->OooO0OO(ILcom/ninja/engine/fd;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/hd$OooO00o;->OooOo00:Lcom/ninja/engine/hd;

    .line 21
    .line 22
    iget v1, v0, Lcom/ninja/engine/hd;->OooOo:F

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    cmpl-float v3, v1, v2

    .line 26
    .line 27
    if-ltz v3, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :goto_0
    iget-object v2, v0, Lcom/ninja/engine/hd;->OooOOoo:Lcom/ninja/engine/NG;

    .line 32
    .line 33
    invoke-virtual {v2}, Lcom/ninja/engine/NG;->getCurrentItem()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-virtual {v0, v2, v1, v3}, Lcom/ninja/engine/hd;->OooO0Oo(IFZ)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
