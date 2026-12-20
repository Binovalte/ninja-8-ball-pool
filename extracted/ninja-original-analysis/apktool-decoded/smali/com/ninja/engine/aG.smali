.class public Lcom/ninja/engine/aG;
.super Lcom/ninja/engine/EI;
.source "SourceFile"


# static fields
.field public static final OooOOO0:Z = true


# instance fields
.field public OooOO0O:Lcom/ninja/engine/oOO0O0o0;

.field public OooOO0o:Lcom/ninja/engine/oOO0oO0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOO0;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/EI;-><init>(Lcom/ninja/engine/oO00oOO0;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/ninja/engine/oOO0O0o0;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/ninja/engine/oOO0O0o0;-><init>(Lcom/ninja/engine/EI;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/ninja/engine/aG;->OooOO0o:Lcom/ninja/engine/oOO0oO0O;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 15
    .line 16
    sget-object v1, Lcom/ninja/engine/oOO0O0o0$OooO00o;->OooOo:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 17
    .line 18
    iput-object v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 21
    .line 22
    sget-object v1, Lcom/ninja/engine/oOO0O0o0$OooO00o;->OooOoO0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 23
    .line 24
    iput-object v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 25
    .line 26
    sget-object v0, Lcom/ninja/engine/oOO0O0o0$OooO00o;->OooOoO:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 27
    .line 28
    iput-object v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o0:Lcom/ninja/engine/oOO0O0o0$OooO00o;

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    iput p1, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oOO0O0OO;)V
    .locals 6

    .line 1
    sget-object v0, Lcom/ninja/engine/aG$OooO00o;->OooO00o:[I

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooOO0:Lcom/ninja/engine/EI$OooO0O0;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eq v0, v3, :cond_2

    if-eq v0, v2, :cond_1

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {p0, p1, v1, v0, v3}, Lcom/ninja/engine/EI;->OooOOo0(Lcom/ninja/engine/oOO0O0OO;Lcom/ninja/engine/oOo00ooO;Lcom/ninja/engine/oOo00ooO;I)V

    return-void

    :cond_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/EI;->OooOOo(Lcom/ninja/engine/oOO0O0OO;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p0, p1}, Lcom/ninja/engine/EI;->OooOOoo(Lcom/ninja/engine/oOO0O0OO;)V

    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    const/high16 v4, 0x3f000000    # 0.5f

    const/4 v5, 0x0

    if-eqz v0, :cond_7

    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez p1, :cond_7

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne p1, v0, :cond_7

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v0, p1, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    if-eq v0, v2, :cond_6

    if-eq v0, v1, :cond_3

    goto :goto_3

    :cond_3
    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v0, :cond_7

    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOoo0()I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_4

    if-eqz p1, :cond_5

    if-eq p1, v3, :cond_4

    const/4 p1, 0x0

    goto :goto_2

    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    int-to-float v0, v0

    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result p1

    div-float/2addr v0, p1

    :goto_1
    add-float/2addr v0, v4

    float-to-int p1, v0

    goto :goto_2

    :cond_5
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    int-to-float v0, v0

    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result p1

    mul-float v0, v0, p1

    goto :goto_1

    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto :goto_3

    :cond_6
    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object p1

    if-eqz p1, :cond_7

    iget-object p1, p1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object p1, p1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz v0, :cond_7

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v0, v0, Lcom/ninja/engine/oO00oOO0;->OooOooo:F

    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    int-to-float p1, p1

    mul-float p1, p1, v0

    add-float/2addr p1, v4

    float-to-int p1, p1

    goto :goto_2

    :cond_7
    :goto_3
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-eqz v0, :cond_f

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    if-nez v1, :cond_8

    goto/16 :goto_5

    :cond_8
    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz p1, :cond_9

    iget-boolean p1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz p1, :cond_9

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-eqz p1, :cond_9

    return-void

    :cond_9
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez p1, :cond_a

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne p1, v0, :cond_a

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v0, p1, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-nez v0, :cond_a

    invoke-virtual {p1}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    move-result p1

    if-nez p1, :cond_a

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr p1, v2

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v0, v2

    sub-int v2, v0, p1

    invoke-virtual {v1, p1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p1, v2}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    return-void

    :cond_a
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez p1, :cond_c

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v0, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne p1, v0, :cond_c

    iget p1, p0, Lcom/ninja/engine/EI;->OooO00o:I

    if-ne p1, v3, :cond_c

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_c

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_c

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr p1, v1

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v0, v1

    sub-int/2addr v0, p1

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v1, p1, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    if-ge v0, v1, :cond_b

    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto :goto_4

    :cond_b
    invoke-virtual {p1, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :cond_c
    :goto_4
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez p1, :cond_d

    return-void

    :cond_d
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_f

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_f

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ninja/engine/oOO0O0o0;

    iget v1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v1, v2

    iget v2, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget v3, v3, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    add-int/2addr v2, v3

    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v3}, Lcom/ninja/engine/oO00oOO0;->Oooooo0()F

    move-result v3

    if-ne p1, v0, :cond_e

    iget v1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget v2, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    const/high16 v3, 0x3f000000    # 0.5f

    :cond_e
    sub-int/2addr v2, v1

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    sub-int/2addr v2, p1

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    int-to-float v0, v1

    add-float/2addr v0, v4

    int-to-float v1, v2

    mul-float v1, v1, v3

    add-float/2addr v0, v1

    float-to-int v0, v0

    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    add-int/2addr v0, v1

    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    :cond_f
    :goto_5
    return-void
.end method

.method public OooO0Oo()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-boolean v1, v0, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v0

    invoke-virtual {v1, v0}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lcom/ninja/engine/o0OO0oO;

    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OO0oO;-><init>(Lcom/ninja/engine/EI;)V

    iput-object v0, p0, Lcom/ninja/engine/aG;->OooOO0o:Lcom/ninja/engine/oOO0oO0O;

    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-eq v0, v1, :cond_4

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v1

    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, v2, :cond_2

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v1

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    sub-int/2addr v1, v2

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    sub-int/2addr v1, v2

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v3, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v3, v3, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v4, v4, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v4}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v4

    invoke-virtual {p0, v2, v3, v4}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v3

    neg-int v3, v3

    invoke-virtual {p0, v2, v0, v3}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    return-void

    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v1, :cond_4

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOooO()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0O:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v1, :cond_4

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->Ooooooo()Lcom/ninja/engine/oO00oOO0$OooO0O0;

    move-result-object v1

    sget-object v2, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, v2, :cond_4

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v2, v2, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v3, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v3, v3, Lcom/ninja/engine/oO00oOO0;->OoooO0:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v3

    invoke-virtual {p0, v1, v2, v3}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooO:Lcom/ninja/engine/oOo00ooO;

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    return-void

    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    const/4 v2, 0x0

    const/4 v3, 0x4

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x3

    if-eqz v1, :cond_d

    iget-object v7, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-boolean v8, v7, Lcom/ninja/engine/oO00oOO0;->OooO00o:Z

    if-eqz v8, :cond_d

    iget-object v0, v7, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v1, v0, v4

    iget-object v8, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v8, :cond_8

    aget-object v9, v0, v6

    iget-object v9, v9, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v9, :cond_8

    invoke-virtual {v7}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v1, v1, v4

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v1

    iput v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v1, v1, v6

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v1

    neg-int v1, v1

    iput v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    goto :goto_1

    :cond_5
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v0, v0, v4

    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_6

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v2, v2, v4

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    :cond_6
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v0, v0, v6

    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_7

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v2, v2, v6

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iput-boolean v5, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0O0:Z

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iput-boolean v5, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0O0:Z

    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1e

    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOo00()I

    move-result v2

    :goto_3
    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    goto/16 :goto_b

    :cond_8
    if-eqz v8, :cond_9

    invoke-virtual {p0, v1}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_1e

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v2, v2, v4

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1e

    goto :goto_2

    :cond_9
    aget-object v1, v0, v6

    iget-object v4, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v4, :cond_b

    invoke-virtual {p0, v1}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_a

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v2, v2, v6

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    neg-int v2, v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    :cond_a
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1e

    goto :goto_2

    :cond_b
    aget-object v0, v0, v3

    iget-object v1, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v1, :cond_c

    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_1e

    iget-object v1, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->OooOo00()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    goto/16 :goto_3

    :cond_c
    instance-of v0, v7, Lcom/ninja/engine/ooO0OO0O;

    if-nez v0, :cond_1e

    invoke-virtual {v7}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    if-eqz v0, :cond_1e

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    sget-object v1, Lcom/ninja/engine/oOo00ooO$OooO00o;->OooOoO0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    invoke-virtual {v0, v1}, Lcom/ninja/engine/oO00oOO0;->OooOOo(Lcom/ninja/engine/oOo00ooO$OooO00o;)Lcom/ninja/engine/oOo00ooO;

    move-result-object v0

    iget-object v0, v0, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-nez v0, :cond_1e

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    move-result v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    invoke-virtual {p0, v0, v1, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1e

    goto/16 :goto_2

    :cond_d
    if-nez v1, :cond_12

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v7, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v1, v7, :cond_12

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v1, v0, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    if-eq v1, v4, :cond_10

    if-eq v1, v6, :cond_e

    goto :goto_5

    :cond_e
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    move-result v0

    if-nez v0, :cond_13

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget v1, v0, Lcom/ninja/engine/oO00oOO0;->OooOo0o:I

    if-ne v1, v6, :cond_f

    goto :goto_5

    :cond_f
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    :goto_4
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-object v1, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iput-boolean v5, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0O0:Z

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_10
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    if-nez v0, :cond_11

    goto :goto_5

    :cond_11
    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    goto :goto_4

    :cond_12
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0O0o0;->OooO0O0(Lcom/ninja/engine/oOO0O0OO;)V

    :cond_13
    :goto_5
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v7, v1, v4

    iget-object v8, v7, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v8, :cond_17

    aget-object v9, v1, v6

    iget-object v9, v9, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v9, :cond_17

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o000000()Z

    move-result v0

    if-eqz v0, :cond_14

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v1, v1, v4

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v1

    iput v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v1, v1, v6

    invoke-virtual {v1}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v1

    neg-int v1, v1

    iput v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    goto :goto_6

    :cond_14
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v0, v0, v4

    invoke-virtual {p0, v0}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v1, v1, v6

    invoke-virtual {p0, v1}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v1

    if-eqz v0, :cond_15

    invoke-virtual {v0, p0}, Lcom/ninja/engine/oOO0O0o0;->OooO0O0(Lcom/ninja/engine/oOO0O0OO;)V

    :cond_15
    if-eqz v1, :cond_16

    invoke-virtual {v1, p0}, Lcom/ninja/engine/oOO0O0o0;->OooO0O0(Lcom/ninja/engine/oOO0O0OO;)V

    :cond_16
    sget-object v0, Lcom/ninja/engine/EI$OooO0O0;->OooOo0O:Lcom/ninja/engine/EI$OooO0O0;

    iput-object v0, p0, Lcom/ninja/engine/EI;->OooOO0:Lcom/ninja/engine/EI$OooO0O0;

    :goto_6
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1d

    :goto_7
    iget-object v0, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/aG;->OooOO0o:Lcom/ninja/engine/oOO0oO0O;

    :goto_8
    invoke-virtual {p0, v0, v1, v5, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    goto/16 :goto_a

    :cond_17
    const/4 v9, 0x0

    if-eqz v8, :cond_19

    invoke-virtual {p0, v7}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_1d

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v2, v2, v4

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p0, v0, v1, v5, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_18

    iget-object v0, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/aG;->OooOO0o:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p0, v0, v1, v5, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    :cond_18
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v1, :cond_1d

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    cmpl-float v0, v0, v9

    if-lez v0, :cond_1d

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v2, v0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v2, v1, :cond_1d

    goto/16 :goto_9

    :cond_19
    aget-object v4, v1, v6

    iget-object v7, v4, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    const/4 v8, -0x1

    if-eqz v7, :cond_1a

    invoke-virtual {p0, v4}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_1d

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v2, v2, Lcom/ninja/engine/oO00oOO0;->OoooOo0:[Lcom/ninja/engine/oOo00ooO;

    aget-object v2, v2, v6

    invoke-virtual {v2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    move-result v2

    neg-int v2, v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p0, v0, v1, v8, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1d

    goto/16 :goto_7

    :cond_1a
    aget-object v1, v1, v3

    iget-object v3, v1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    if-eqz v3, :cond_1b

    invoke-virtual {p0, v1}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    move-result-object v0

    if-eqz v0, :cond_1d

    iget-object v1, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/aG;->OooOO0o:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p0, v0, v1, v8, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    goto/16 :goto_8

    :cond_1b
    instance-of v1, v0, Lcom/ninja/engine/ooO0OO0O;

    if-nez v1, :cond_1d

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    if-eqz v0, :cond_1d

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    move-result-object v0

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v2}, Lcom/ninja/engine/oO00oOO0;->o00o0O()I

    move-result v2

    invoke-virtual {p0, v1, v0, v2}, Lcom/ninja/engine/EI;->OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p0, v0, v1, v5, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->o00ooo()Z

    move-result v0

    if-eqz v0, :cond_1c

    iget-object v0, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    iget-object v2, p0, Lcom/ninja/engine/aG;->OooOO0o:Lcom/ninja/engine/oOO0oO0O;

    invoke-virtual {p0, v0, v1, v5, v2}, Lcom/ninja/engine/EI;->OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V

    :cond_1c
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v0, v1, :cond_1d

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    move-result v0

    cmpl-float v0, v0, v9

    if-lez v0, :cond_1d

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v0, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v2, v0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    if-ne v2, v1, :cond_1d

    :goto_9
    iget-object v0, v0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    iget-object v1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    iget-object v1, v1, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iput-object p0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO00o:Lcom/ninja/engine/oOO0O0OO;

    :cond_1d
    :goto_a
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_1e

    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    iput-boolean v5, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0OO:Z

    :cond_1e
    :goto_b
    return-void
.end method

.method public OooO0o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0OO:Lcom/ninja/engine/Cn;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 26
    .line 27
    return-void
.end method

.method public OooO0o0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 8
    .line 9
    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oO00oOO0;->o000oo00(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public OooOOO()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 10
    .line 11
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 19
    .line 20
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 21
    .line 22
    iget-object v1, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0OO()V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 28
    .line 29
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 32
    .line 33
    iput-boolean v0, v1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 34
    .line 35
    return-void
.end method

.method public OooOOOo()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 9
    .line 10
    iget v0, v0, Lcom/ninja/engine/oO00oOO0;->OooOo:I

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_1
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "VerticalRun "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/ninja/engine/oO00oOO0;->OooOoO0()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method
