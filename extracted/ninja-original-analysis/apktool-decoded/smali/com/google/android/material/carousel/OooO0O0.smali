.class public final Lcom/google/android/material/carousel/OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/carousel/OooO0O0$OooO0OO;,
        Lcom/google/android/material/carousel/OooO0O0$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:F

.field public final OooO0O0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0$OooO0OO;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:I

.field public final OooO0Oo:I


# direct methods
.method public constructor <init>(FLjava/util/List;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0$OooO0OO;",
            ">;II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO00o:F

    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    iput p3, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO:I

    iput p4, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0Oo:I

    return-void
.end method

.method public synthetic constructor <init>(FLjava/util/List;IILcom/google/android/material/carousel/OooO0O0$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/android/material/carousel/OooO0O0;-><init>(FLjava/util/List;II)V

    return-void
.end method

.method public static OooOOO(Lcom/google/android/material/carousel/OooO0O0;F)Lcom/google/android/material/carousel/OooO0O0;
    .locals 11

    .line 1
    new-instance v6, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    invoke-direct {v6, v0, p1}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;-><init>(FF)V

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0O0:F

    sub-float/2addr p1, v0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v0

    iget v0, v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    const/high16 v7, 0x40000000    # 2.0f

    div-float/2addr v0, v7

    sub-float/2addr p1, v0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v8, 0x1

    sub-int/2addr v0, v8

    move v9, v0

    :goto_0
    if-ltz v9, :cond_1

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget v0, v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    div-float/2addr v0, v7

    add-float v1, p1, v0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v0

    if-lt v9, v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v0

    if-gt v9, v0, :cond_0

    const/4 v4, 0x1

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    const/4 v4, 0x0

    :goto_1
    iget v2, v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0OO:F

    iget v3, v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    iget-boolean v5, v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    move-object v0, v6

    invoke-virtual/range {v0 .. v5}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO0Oo(FFFZZ)Lcom/google/android/material/carousel/OooO0O0$OooO0O0;

    iget v0, v10, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0Oo:F

    add-float/2addr p1, v0

    add-int/lit8 v9, v9, -0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v6}, Lcom/google/android/material/carousel/OooO0O0$OooO0O0;->OooO()Lcom/google/android/material/carousel/OooO0O0;

    move-result-object p0

    return-object p0
.end method

.method public static OooOOO0(Lcom/google/android/material/carousel/OooO0O0;Lcom/google/android/material/carousel/OooO0O0;F)Lcom/google/android/material/carousel/OooO0O0;
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v0

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result v1

    cmpl-float v0, v0, v1

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    if-ne v2, v3, :cond_1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v3, 0x0

    :goto_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0oO()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_0

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    invoke-static {v4, v5, p2}, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO00o(Lcom/google/android/material/carousel/OooO0O0$OooO0OO;Lcom/google/android/material/carousel/OooO0O0$OooO0OO;F)Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v0

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0()I

    move-result v1

    invoke-static {v0, v1, p2}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    move-result v0

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result v1

    invoke-virtual {p1}, Lcom/google/android/material/carousel/OooO0O0;->OooO()I

    move-result p1

    invoke-static {v1, p1, p2}, Lcom/ninja/engine/o00O0oOo;->OooO0OO(IIF)I

    move-result p1

    new-instance p2, Lcom/google/android/material/carousel/OooO0O0;

    invoke-virtual {p0}, Lcom/google/android/material/carousel/OooO0O0;->OooO0o()F

    move-result p0

    invoke-direct {p2, p0, v2, v0, p1}, Lcom/google/android/material/carousel/OooO0O0;-><init>(FLjava/util/List;II)V

    return-object p2

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Keylines being linearly interpolated must have the same number of keylines."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Keylines being linearly interpolated must have the same item size."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0Oo:I

    return v0
.end method

.method public OooO00o()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    iget v1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    return-object v0
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO:I

    return v0
.end method

.method public OooO0OO()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    return-object v0
.end method

.method public OooO0Oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-boolean v2, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    if-nez v2, :cond_0

    return-object v1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooO0o()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO00o:F

    return v0
.end method

.method public OooO0o0()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0$OooO0OO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    iget v1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0OO:I

    iget v2, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0Oo:I

    add-int/lit8 v2, v2, 0x1

    invoke-interface {v0, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public OooO0oO()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/android/material/carousel/OooO0O0$OooO0OO;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    return-object v0
.end method

.method public OooO0oo()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    iget v1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0Oo:I

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    return-object v0
.end method

.method public OooOO0()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    return-object v0
.end method

.method public OooOO0O()Lcom/google/android/material/carousel/OooO0O0$OooO0OO;
    .locals 3
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_1

    iget-object v1, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-boolean v2, v1, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    if-nez v2, :cond_0

    return-object v1

    :cond_0
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public OooOO0o()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;

    iget-boolean v2, v2, Lcom/google/android/material/carousel/OooO0O0$OooO0OO;->OooO0o0:Z

    if-eqz v2, :cond_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/google/android/material/carousel/OooO0O0;->OooO0O0:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    sub-int/2addr v0, v1

    return v0
.end method
