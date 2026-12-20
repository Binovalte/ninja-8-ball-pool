.class public Landroidx/recyclerview/widget/OooO$OooO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/OooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o0:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO00o()I
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO:I

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    sub-int/2addr v0, v1

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0Oo:I

    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0
.end method

.method public OooO0O0()Z
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0Oo:I

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    sub-int/2addr v0, v1

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO:I

    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    sub-int/2addr v1, v2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0OO()Z
    .locals 3

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0Oo:I

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    sub-int/2addr v0, v1

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO:I

    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    sub-int/2addr v1, v2

    if-le v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public OooO0Oo()Landroidx/recyclerview/widget/OooO$OooO0Oo;
    .locals 4
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0o0:Z

    if-eqz v0, :cond_0

    new-instance v0, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o()I

    move-result v3

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/OooO$OooO0Oo;-><init>(III)V

    return-object v0

    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o()I

    move-result v3

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/OooO$OooO0Oo;-><init>(III)V

    return-object v0

    :cond_1
    new-instance v0, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    add-int/lit8 v1, v1, 0x1

    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o()I

    move-result v3

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/OooO$OooO0Oo;-><init>(III)V

    return-object v0

    :cond_2
    new-instance v0, Landroidx/recyclerview/widget/OooO$OooO0Oo;

    iget v1, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO00o:I

    iget v2, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0O0:I

    iget v3, p0, Landroidx/recyclerview/widget/OooO$OooO;->OooO0OO:I

    sub-int/2addr v3, v1

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/OooO$OooO0Oo;-><init>(III)V

    return-object v0
.end method
