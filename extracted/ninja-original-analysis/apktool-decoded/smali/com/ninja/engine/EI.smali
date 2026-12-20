.class public abstract Lcom/ninja/engine/EI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOO0O0OO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/EI$OooO0O0;
    }
.end annotation


# instance fields
.field public OooO:Lcom/ninja/engine/oOO0O0o0;

.field public OooO00o:I

.field public OooO0O0:Lcom/ninja/engine/oO00oOO0;

.field public OooO0OO:Lcom/ninja/engine/Cn;

.field public OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

.field public OooO0o:I

.field public OooO0o0:Lcom/ninja/engine/oOO0oO0O;

.field public OooO0oO:Z

.field public OooO0oo:Lcom/ninja/engine/oOO0O0o0;

.field public OooOO0:Lcom/ninja/engine/EI$OooO0O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOO0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oOO0oO0O;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOO0oO0O;-><init>(Lcom/ninja/engine/EI;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lcom/ninja/engine/EI;->OooO0o:I

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/oOO0O0o0;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOO0O0o0;-><init>(Lcom/ninja/engine/EI;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 22
    .line 23
    new-instance v0, Lcom/ninja/engine/oOO0O0o0;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/ninja/engine/oOO0O0o0;-><init>(Lcom/ninja/engine/EI;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 29
    .line 30
    sget-object v0, Lcom/ninja/engine/EI$OooO0O0;->OooOOoo:Lcom/ninja/engine/EI$OooO0O0;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/ninja/engine/EI;->OooOO0:Lcom/ninja/engine/EI$OooO0O0;

    .line 33
    .line 34
    iput-object p1, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/oOo00ooO;I)Lcom/ninja/engine/oOO0O0o0;
    .locals 2

    .line 1
    iget-object p1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    iget-object p2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    iget-object p2, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 15
    .line 16
    :goto_0
    iget-object p1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 17
    .line 18
    sget-object v1, Lcom/ninja/engine/EI$OooO00o;->OooO00o:[I

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    aget p1, v1, p1

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    if-eq p1, v1, :cond_3

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    if-eq p1, v1, :cond_2

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    if-eq p1, v1, :cond_3

    .line 34
    .line 35
    const/4 v1, 0x5

    .line 36
    if-eq p1, v1, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    iget-object v0, p2, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_3
    iget-object v0, p2, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 43
    .line 44
    :goto_1
    return-object v0
.end method

.method public OooO00o(Lcom/ninja/engine/oOO0O0OO;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooO0O0(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;I)V
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iput p3, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 7
    .line 8
    iget-object p2, p2, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final OooO0OO(Lcom/ninja/engine/oOO0O0o0;Lcom/ninja/engine/oOO0O0o0;ILcom/ninja/engine/oOO0oO0O;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 9
    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iput p3, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oo:I

    .line 14
    .line 15
    iput-object p4, p1, Lcom/ninja/engine/oOO0O0o0;->OooO:Lcom/ninja/engine/oOO0oO0O;

    .line 16
    .line 17
    iget-object p2, p2, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object p2, p4, Lcom/ninja/engine/oOO0O0o0;->OooOO0O:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public abstract OooO0Oo()V
.end method

.method public abstract OooO0o()V
.end method

.method public abstract OooO0o0()V
.end method

.method public final OooO0oO(II)I
    .locals 1

    .line 1
    if-nez p2, :cond_1

    .line 2
    .line 3
    iget-object p2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 4
    .line 5
    iget v0, p2, Lcom/ninja/engine/oO00oOO0;->OooOoOO:I

    .line 6
    .line 7
    iget p2, p2, Lcom/ninja/engine/oO00oOO0;->OooOoO:I

    .line 8
    .line 9
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    :cond_0
    if-eq p2, p1, :cond_3

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 23
    .line 24
    iget v0, p2, Lcom/ninja/engine/oO00oOO0;->OooOooO:I

    .line 25
    .line 26
    iget p2, p2, Lcom/ninja/engine/oO00oOO0;->OooOoo:I

    .line 27
    .line 28
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-lez v0, :cond_2

    .line 33
    .line 34
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    :cond_2
    if-eq p2, p1, :cond_3

    .line 39
    .line 40
    :goto_0
    move p1, p2

    .line 41
    :cond_3
    return p1
.end method

.method public final OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;
    .locals 3

    .line 1
    iget-object p1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0o:Lcom/ninja/engine/oOo00ooO;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0Oo:Lcom/ninja/engine/oO00oOO0;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/oOo00ooO;->OooO0o0:Lcom/ninja/engine/oOo00ooO$OooO00o;

    .line 10
    .line 11
    sget-object v2, Lcom/ninja/engine/EI$OooO00o;->OooO00o:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    aget p1, v2, p1

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    if-eq p1, v2, :cond_5

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq p1, v2, :cond_4

    .line 24
    .line 25
    const/4 v2, 0x3

    .line 26
    if-eq p1, v2, :cond_3

    .line 27
    .line 28
    const/4 v2, 0x4

    .line 29
    if-eq p1, v2, :cond_2

    .line 30
    .line 31
    const/4 v2, 0x5

    .line 32
    if-eq p1, v2, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    iget-object p1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 36
    .line 37
    :goto_0
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    iget-object p1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 41
    .line 42
    iget-object v0, p1, Lcom/ninja/engine/aG;->OooOO0O:Lcom/ninja/engine/oOO0O0o0;

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    iget-object p1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 46
    .line 47
    :goto_1
    iget-object v0, p1, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_4
    iget-object p1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_5
    iget-object p1, v1, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :goto_2
    return-object v0
.end method

.method public OooOO0()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 8
    .line 9
    int-to-long v0, v0

    .line 10
    return-wide v0

    .line 11
    :cond_0
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    return-wide v0
.end method

.method public OooOO0O()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_1

    .line 13
    .line 14
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 15
    .line 16
    iget-object v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, Lcom/ninja/engine/oOO0O0o0;

    .line 23
    .line 24
    iget-object v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo:Lcom/ninja/engine/EI;

    .line 25
    .line 26
    if-eq v4, p0, :cond_0

    .line 27
    .line 28
    add-int/lit8 v3, v3, 0x1

    .line 29
    .line 30
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 34
    .line 35
    iget-object v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v2, 0x0

    .line 42
    :goto_1
    if-ge v2, v0, :cond_3

    .line 43
    .line 44
    iget-object v4, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 45
    .line 46
    iget-object v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooOO0o:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    check-cast v4, Lcom/ninja/engine/oOO0O0o0;

    .line 53
    .line 54
    iget-object v4, v4, Lcom/ninja/engine/oOO0O0o0;->OooO0Oo:Lcom/ninja/engine/EI;

    .line 55
    .line 56
    if-eq v4, p0, :cond_2

    .line 57
    .line 58
    add-int/lit8 v3, v3, 0x1

    .line 59
    .line 60
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    const/4 v0, 0x2

    .line 64
    if-lt v3, v0, :cond_4

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    :cond_4
    return v1
.end method

.method public OooOO0o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 2
    .line 3
    iget-boolean v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 4
    .line 5
    return v0
.end method

.method public abstract OooOOO()V
.end method

.method public OooOOO0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/EI;->OooO0oO:Z

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOOO(II)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/ninja/engine/EI;->OooO00o:I

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_7

    .line 7
    .line 8
    const/4 p2, 0x2

    .line 9
    const/high16 v2, 0x3f000000    # 0.5f

    .line 10
    .line 11
    if-eq v0, p2, :cond_4

    .line 12
    .line 13
    const/4 p2, 0x3

    .line 14
    if-eq v0, p2, :cond_0

    .line 15
    .line 16
    goto/16 :goto_5

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 19
    .line 20
    iget-object v3, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 21
    .line 22
    iget-object v4, v3, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 23
    .line 24
    sget-object v5, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 25
    .line 26
    if-ne v4, v5, :cond_1

    .line 27
    .line 28
    iget v4, v3, Lcom/ninja/engine/EI;->OooO00o:I

    .line 29
    .line 30
    if-ne v4, p2, :cond_1

    .line 31
    .line 32
    iget-object v4, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 33
    .line 34
    iget-object v6, v4, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 35
    .line 36
    if-ne v6, v5, :cond_1

    .line 37
    .line 38
    iget v4, v4, Lcom/ninja/engine/EI;->OooO00o:I

    .line 39
    .line 40
    if-ne v4, p2, :cond_1

    .line 41
    .line 42
    goto :goto_5

    .line 43
    :cond_1
    if-nez p1, :cond_2

    .line 44
    .line 45
    iget-object v3, v0, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 46
    .line 47
    :cond_2
    iget-object p2, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 48
    .line 49
    iget-boolean p2, p2, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 50
    .line 51
    if-eqz p2, :cond_9

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/ninja/engine/oO00oOO0;->OooOoOO()F

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    if-ne p1, v1, :cond_3

    .line 58
    .line 59
    iget-object p1, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 60
    .line 61
    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 62
    .line 63
    int-to-float p1, p1

    .line 64
    div-float/2addr p1, p2

    .line 65
    add-float/2addr p1, v2

    .line 66
    float-to-int p1, p1

    .line 67
    goto :goto_0

    .line 68
    :cond_3
    iget-object p1, v3, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 69
    .line 70
    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 71
    .line 72
    int-to-float p1, p1

    .line 73
    mul-float p2, p2, p1

    .line 74
    .line 75
    add-float/2addr p2, v2

    .line 76
    float-to-int p1, p2

    .line 77
    :goto_0
    iget-object p2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 78
    .line 79
    invoke-virtual {p2, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    .line 80
    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_4
    iget-object p2, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 84
    .line 85
    invoke-virtual {p2}, Lcom/ninja/engine/oO00oOO0;->OoooOO0()Lcom/ninja/engine/oO00oOO0;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    if-eqz p2, :cond_9

    .line 90
    .line 91
    if-nez p1, :cond_5

    .line 92
    .line 93
    iget-object p2, p2, Lcom/ninja/engine/oO00oOO0;->OooO0o0:Lcom/ninja/engine/ooOO00O0;

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    iget-object p2, p2, Lcom/ninja/engine/oO00oOO0;->OooO0o:Lcom/ninja/engine/aG;

    .line 97
    .line 98
    :goto_1
    iget-object p2, p2, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 99
    .line 100
    iget-boolean v0, p2, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 101
    .line 102
    if-eqz v0, :cond_9

    .line 103
    .line 104
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 105
    .line 106
    if-nez p1, :cond_6

    .line 107
    .line 108
    iget v0, v0, Lcom/ninja/engine/oO00oOO0;->OooOoo0:F

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_6
    iget v0, v0, Lcom/ninja/engine/oO00oOO0;->OooOooo:F

    .line 112
    .line 113
    :goto_2
    iget p2, p2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 114
    .line 115
    int-to-float p2, p2

    .line 116
    mul-float p2, p2, v0

    .line 117
    .line 118
    add-float/2addr p2, v2

    .line 119
    float-to-int p2, p2

    .line 120
    goto :goto_4

    .line 121
    :cond_7
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 122
    .line 123
    iget v0, v0, Lcom/ninja/engine/oOO0oO0O;->OooOOO0:I

    .line 124
    .line 125
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 130
    .line 131
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    :goto_3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOO0oO0O;->OooO0o0(I)V

    .line 136
    .line 137
    .line 138
    goto :goto_5

    .line 139
    :cond_8
    :goto_4
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 140
    .line 141
    invoke-virtual {p0, p2, p1}, Lcom/ninja/engine/EI;->OooO0oO(II)I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    goto :goto_3

    .line 146
    :cond_9
    :goto_5
    return-void
.end method

.method public abstract OooOOOo()Z
.end method

.method public OooOOo(Lcom/ninja/engine/oOO0O0OO;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/oOO0O0OO;Lcom/ninja/engine/oOo00ooO;Lcom/ninja/engine/oOo00ooO;I)V
    .locals 4

    .line 1
    invoke-virtual {p0, p2}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p3}, Lcom/ninja/engine/EI;->OooO0oo(Lcom/ninja/engine/oOo00ooO;)Lcom/ninja/engine/oOO0O0o0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-boolean v1, p1, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 10
    .line 11
    if-eqz v1, :cond_6

    .line 12
    .line 13
    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    iget v1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    add-int/2addr v1, p2

    .line 25
    iget p2, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 26
    .line 27
    invoke-virtual {p3}, Lcom/ninja/engine/oOo00ooO;->OooO0oO()I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    sub-int/2addr p2, p3

    .line 32
    sub-int p3, p2, v1

    .line 33
    .line 34
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 35
    .line 36
    iget-boolean v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 37
    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0Oo:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 41
    .line 42
    sget-object v3, Lcom/ninja/engine/oO00oOO0$OooO0O0;->OooOo0:Lcom/ninja/engine/oO00oOO0$OooO0O0;

    .line 43
    .line 44
    if-ne v2, v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0, p4, p3}, Lcom/ninja/engine/EI;->OooOOOO(II)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 50
    .line 51
    iget-boolean v3, v2, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 52
    .line 53
    if-nez v3, :cond_2

    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 57
    .line 58
    if-ne v2, p3, :cond_3

    .line 59
    .line 60
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 61
    .line 62
    invoke-virtual {p1, v1}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 66
    .line 67
    :goto_0
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_3
    iget-object p3, p0, Lcom/ninja/engine/EI;->OooO0O0:Lcom/ninja/engine/oO00oOO0;

    .line 72
    .line 73
    if-nez p4, :cond_4

    .line 74
    .line 75
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->OooOooo()F

    .line 76
    .line 77
    .line 78
    move-result p3

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    invoke-virtual {p3}, Lcom/ninja/engine/oO00oOO0;->Oooooo0()F

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    :goto_1
    const/high16 p4, 0x3f000000    # 0.5f

    .line 85
    .line 86
    if-ne p1, v0, :cond_5

    .line 87
    .line 88
    iget v1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 89
    .line 90
    iget p2, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 91
    .line 92
    const/high16 p3, 0x3f000000    # 0.5f

    .line 93
    .line 94
    :cond_5
    sub-int/2addr p2, v1

    .line 95
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 96
    .line 97
    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 98
    .line 99
    sub-int/2addr p2, p1

    .line 100
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 101
    .line 102
    int-to-float v0, v1

    .line 103
    add-float/2addr v0, p4

    .line 104
    int-to-float p2, p2

    .line 105
    mul-float p2, p2, p3

    .line 106
    .line 107
    add-float/2addr v0, p2

    .line 108
    float-to-int p2, v0

    .line 109
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oOO0O0o0;->OooO0o0(I)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 113
    .line 114
    iget-object p2, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 115
    .line 116
    iget p2, p2, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 117
    .line 118
    iget-object p3, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 119
    .line 120
    iget p3, p3, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 121
    .line 122
    add-int/2addr p2, p3

    .line 123
    goto :goto_0

    .line 124
    :cond_6
    :goto_2
    return-void
.end method

.method public OooOOoo(Lcom/ninja/engine/oOO0O0OO;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOo00(I)J
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/EI;->OooO0o0:Lcom/ninja/engine/oOO0oO0O;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/ninja/engine/oOO0O0o0;->OooOO0:Z

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    iget v0, v0, Lcom/ninja/engine/oOO0O0o0;->OooO0oO:I

    .line 8
    .line 9
    int-to-long v0, v0

    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/EI;->OooOO0O()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 17
    .line 18
    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 19
    .line 20
    iget-object v2, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 21
    .line 22
    iget v2, v2, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 23
    .line 24
    sub-int/2addr p1, v2

    .line 25
    :goto_0
    int-to-long v2, p1

    .line 26
    add-long/2addr v0, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    if-nez p1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO0oo:Lcom/ninja/engine/oOO0O0o0;

    .line 31
    .line 32
    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/EI;->OooO:Lcom/ninja/engine/oOO0O0o0;

    .line 36
    .line 37
    iget p1, p1, Lcom/ninja/engine/oOO0O0o0;->OooO0o:I

    .line 38
    .line 39
    int-to-long v2, p1

    .line 40
    sub-long/2addr v0, v2

    .line 41
    :goto_1
    return-wide v0

    .line 42
    :cond_2
    const-wide/16 v0, 0x0

    .line 43
    .line 44
    return-wide v0
.end method
