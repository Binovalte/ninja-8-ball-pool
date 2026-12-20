.class public final Lcom/ninja/engine/OooOooO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0Ooo0o;


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,199:1\n80#2:200\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n67#1:200\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,199:1\n80#2:200\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n67#1:200\n*E\n"
.end annotation


# instance fields
.field public final OooOOoo:J

.field public final OooOo0:J

.field public final OooOo00:Lcom/ninja/engine/OooOooO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLcom/ninja/engine/OooOooO;J)V
    .locals 1

    .line 1
    const-string v0, "timeSource"

    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    iput-object p3, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    iput-wide p4, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo0:J

    return-void
.end method

.method public synthetic constructor <init>(JLcom/ninja/engine/OooOooO;JLcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p5}, Lcom/ninja/engine/OooOooO$OooO00o;-><init>(JLcom/ninja/engine/OooOooO;J)V

    return-void
.end method


# virtual methods
.method public OooO(Lcom/ninja/engine/oO0Ooo0o;)I
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0Ooo0o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0Ooo0o$OooO00o;->OooO00o(Lcom/ninja/engine/oO0Ooo0o;Lcom/ninja/engine/oO0Ooo0o;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooO00o(J)Lcom/ninja/engine/oO0Ooo0o;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/oO0Ooo0o$OooO00o;->OooO0Oo(Lcom/ninja/engine/oO0Ooo0o;J)Lcom/ninja/engine/oO0Ooo0o;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic OooO00o(J)Lcom/ninja/engine/yz;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OooOooO$OooO00o;->OooO00o(J)Lcom/ninja/engine/oO0Ooo0o;

    move-result-object p1

    return-object p1
.end method

.method public OooO0O0(J)Lcom/ninja/engine/oO0Ooo0o;
    .locals 10
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    invoke-virtual {v0}, Lcom/ninja/engine/OooOooO;->OooO0Oo()Lcom/ninja/engine/oOOo0O0O;

    move-result-object v0

    invoke-static {p1, p2}, Lcom/ninja/engine/oOOo00o0;->OooooO0(J)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-wide v1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    invoke-static {v1, v2, v0, p1, p2}, Lcom/ninja/engine/oOOoO0o0;->OooO0Oo(JLcom/ninja/engine/oOOo0O0O;J)J

    move-result-wide v4

    new-instance p1, Lcom/ninja/engine/OooOooO$OooO00o;

    iget-object v6, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    sget-object p2, Lcom/ninja/engine/oOOo00o0;->OooOo00:Lcom/ninja/engine/oOOo00o0$OooO00o;

    invoke-virtual {p2}, Lcom/ninja/engine/oOOo00o0$OooO00o;->OoooOOO()J

    move-result-wide v7

    const/4 v9, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v9}, Lcom/ninja/engine/OooOooO$OooO00o;-><init>(JLcom/ninja/engine/OooOooO;JLcom/ninja/engine/oOO000oo;)V

    return-object p1

    :cond_0
    invoke-static {p1, p2, v0}, Lcom/ninja/engine/oOOo00o0;->o0OOO0o(JLcom/ninja/engine/oOOo0O0O;)J

    move-result-wide v1

    invoke-static {p1, p2, v1, v2}, Lcom/ninja/engine/oOOo00o0;->Oooooo0(JJ)J

    move-result-wide p1

    iget-wide v3, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo0:J

    invoke-static {p1, p2, v3, v4}, Lcom/ninja/engine/oOOo00o0;->Oooooo(JJ)J

    move-result-wide p1

    iget-wide v3, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    invoke-static {v3, v4, v0, v1, v2}, Lcom/ninja/engine/oOOoO0o0;->OooO0Oo(JLcom/ninja/engine/oOOo0O0O;J)J

    move-result-wide v1

    invoke-static {p1, p2, v0}, Lcom/ninja/engine/oOOo00o0;->o0OOO0o(JLcom/ninja/engine/oOOo0O0O;)J

    move-result-wide v3

    invoke-static {v1, v2, v0, v3, v4}, Lcom/ninja/engine/oOOoO0o0;->OooO0Oo(JLcom/ninja/engine/oOOo0O0O;J)J

    move-result-wide v1

    invoke-static {p1, p2, v3, v4}, Lcom/ninja/engine/oOOo00o0;->Oooooo0(JJ)J

    move-result-wide p1

    invoke-static {p1, p2}, Lcom/ninja/engine/oOOo00o0;->Oooo0oo(J)J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long v7, v1, v5

    if-eqz v7, :cond_1

    cmp-long v7, v3, v5

    if-eqz v7, :cond_1

    xor-long v7, v1, v3

    cmp-long v9, v7, v5

    if-gez v9, :cond_1

    invoke-static {v3, v4}, Lcom/ninja/engine/w5;->o000oOoO(J)I

    move-result v3

    invoke-static {v3, v0}, Lcom/ninja/engine/oOOo0O0;->o00O0O(ILcom/ninja/engine/oOOo0O0O;)J

    move-result-wide v3

    invoke-static {v1, v2, v0, v3, v4}, Lcom/ninja/engine/oOOoO0o0;->OooO0Oo(JLcom/ninja/engine/oOOo0O0O;J)J

    move-result-wide v1

    invoke-static {p1, p2, v3, v4}, Lcom/ninja/engine/oOOo00o0;->Oooooo0(JJ)J

    move-result-wide p1

    :cond_1
    const-wide/16 v3, 0x1

    sub-long v5, v1, v3

    or-long/2addr v3, v5

    const-wide v5, 0x7fffffffffffffffL

    cmp-long v0, v3, v5

    if-nez v0, :cond_2

    sget-object p1, Lcom/ninja/engine/oOOo00o0;->OooOo00:Lcom/ninja/engine/oOOo00o0$OooO00o;

    invoke-virtual {p1}, Lcom/ninja/engine/oOOo00o0$OooO00o;->OoooOOO()J

    move-result-wide p1

    :cond_2
    move-wide v4, p1

    new-instance p1, Lcom/ninja/engine/OooOooO$OooO00o;

    iget-object v3, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    const/4 v6, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/OooOooO$OooO00o;-><init>(JLcom/ninja/engine/OooOooO;JLcom/ninja/engine/oOO000oo;)V

    return-object p1
.end method

.method public bridge synthetic OooO0O0(J)Lcom/ninja/engine/yz;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OooOooO$OooO00o;->OooO0O0(J)Lcom/ninja/engine/oO0Ooo0o;

    move-result-object p1

    return-object p1
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0Ooo0o$OooO00o;->OooO0OO(Lcom/ninja/engine/oO0Ooo0o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooO0Oo()J
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/OooOooO;->OooO0O0(Lcom/ninja/engine/OooOooO;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    .line 8
    .line 9
    iget-object v4, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 10
    .line 11
    invoke-virtual {v4}, Lcom/ninja/engine/OooOooO;->OooO0Oo()Lcom/ninja/engine/oOOo0O0O;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-static {v0, v1, v2, v3, v4}, Lcom/ninja/engine/oOOoO0o0;->OooO0oo(JJLcom/ninja/engine/oOOo0O0O;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iget-wide v2, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo0:J

    .line 20
    .line 21
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/oOOo00o0;->Oooooo0(JJ)J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    return-wide v0
.end method

.method public OooO0o0()Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/oO0Ooo0o$OooO00o;->OooO0O0(Lcom/ninja/engine/oO0Ooo0o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooO0oO(Lcom/ninja/engine/oO0Ooo0o;)J
    .locals 6
    .param p1    # Lcom/ninja/engine/oO0Ooo0o;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "other"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/ninja/engine/OooOooO$OooO00o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 11
    .line 12
    move-object v1, p1

    .line 13
    check-cast v1, Lcom/ninja/engine/OooOooO$OooO00o;

    .line 14
    .line 15
    iget-object v2, v1, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 16
    .line 17
    invoke-static {v0, v2}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-wide v2, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    .line 24
    .line 25
    iget-wide v4, v1, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/ninja/engine/OooOooO;->OooO0Oo()Lcom/ninja/engine/oOOo0O0O;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {v2, v3, v4, v5, p1}, Lcom/ninja/engine/oOOoO0o0;->OooO0oo(JJLcom/ninja/engine/oOOo0O0O;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    iget-wide v4, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo0:J

    .line 38
    .line 39
    iget-wide v0, v1, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo0:J

    .line 40
    .line 41
    invoke-static {v4, v5, v0, v1}, Lcom/ninja/engine/oOOo00o0;->Oooooo0(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    invoke-static {v2, v3, v0, v1}, Lcom/ninja/engine/oOOo00o0;->Oooooo(JJ)J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    return-wide v0

    .line 50
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v2, "Subtracting or comparing time marks from different time sources is not possible: "

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v2, " and "

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0Ooo0o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOooO$OooO00o;->OooO(Lcom/ninja/engine/oO0Ooo0o;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/OooOooO$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 6
    .line 7
    move-object v1, p1

    .line 8
    check-cast v1, Lcom/ninja/engine/OooOooO$OooO00o;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    check-cast p1, Lcom/ninja/engine/oO0Ooo0o;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOooO$OooO00o;->OooO0oO(Lcom/ninja/engine/oO0Ooo0o;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    sget-object p1, Lcom/ninja/engine/oOOo00o0;->OooOo00:Lcom/ninja/engine/oOOo00o0$OooO00o;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/oOOo00o0$OooO00o;->OoooOOO()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/oOOo00o0;->OooOOo(JJ)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p1, 0x0

    .line 39
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo0:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lcom/ninja/engine/oOOo00o0;->OoooOoO(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x25

    .line 8
    .line 9
    iget-wide v1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    .line 10
    .line 11
    invoke-static {v1, v2}, Lcom/ninja/engine/oo00000;->OooO00o(J)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "LongTimeMark("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-wide v1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOOoo:J

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/ninja/engine/OooOooO;->OooO0Oo()Lcom/ninja/engine/oOOo0O0O;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lcom/ninja/engine/oOOo0OO;->OooO0oo(Lcom/ninja/engine/oOOo0O0O;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, " + "

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-wide v1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo0:J

    .line 35
    .line 36
    invoke-static {v1, v2}, Lcom/ninja/engine/oOOo00o0;->o0ooOO0(J)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", "

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/ninja/engine/OooOooO$OooO00o;->OooOo00:Lcom/ninja/engine/OooOooO;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const/16 v1, 0x29

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    return-object v0
.end method
