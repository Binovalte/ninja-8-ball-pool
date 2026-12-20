.class public final Lcom/ninja/engine/CD;
.super Lcom/ninja/engine/AD;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0ooo00O;
.implements Lcom/ninja/engine/nc;


# annotations
.annotation build Lcom/ninja/engine/fI;
    markerClass = {
        Lcom/ninja/engine/oOooooOO;
    }
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.5"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/CD$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/AD;",
        "Lcom/ninja/engine/o0ooo00O<",
        "Lcom/ninja/engine/wD;",
        ">;",
        "Lcom/ninja/engine/nc<",
        "Lcom/ninja/engine/wD;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:Lcom/ninja/engine/CD;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo0o:Lcom/ninja/engine/CD$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/ninja/engine/CD$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/CD$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/CD;->OooOo0o:Lcom/ninja/engine/CD$OooO00o;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/CD;

    .line 10
    .line 11
    const-wide/16 v5, 0x0

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    const-wide/16 v3, -0x1

    .line 15
    .line 16
    move-object v2, v0

    .line 17
    invoke-direct/range {v2 .. v7}, Lcom/ninja/engine/CD;-><init>(JJLcom/ninja/engine/oOO000oo;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lcom/ninja/engine/CD;->OooOo:Lcom/ninja/engine/CD;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(JJ)V
    .locals 8

    const-wide/16 v5, 0x1

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    .line 1
    invoke-direct/range {v0 .. v7}, Lcom/ninja/engine/AD;-><init>(JJJLcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public synthetic constructor <init>(JJLcom/ninja/engine/oOO000oo;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ninja/engine/CD;-><init>(JJ)V

    return-void
.end method

.method public static final synthetic OooOO0O()Lcom/ninja/engine/CD;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/CD;->OooOo:Lcom/ninja/engine/CD;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooOOO()V
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/ooOOOooo;
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        message = "Can throw an exception when it\'s impossible to represent the value with ULong type, for example, when the range includes MAX_VALUE. It\'s recommended to use \'endInclusive\' property that doesn\'t throw."
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Comparable;)Z
    .locals 2

    .line 1
    check-cast p1, Lcom/ninja/engine/wD;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/wD;->ooOO()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/CD;->OooOO0o(J)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public bridge synthetic OooO0O0()Ljava/lang/Comparable;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/CD;->OooOOOo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic OooO0o0()Ljava/lang/Comparable;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/CD;->OooOOO0()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bridge synthetic OooO0oO()Ljava/lang/Comparable;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/CD;->OooOOOO()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooO0Oo(J)Lcom/ninja/engine/wD;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOO0o(J)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-gtz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-static {p1, p2, v0, v1}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-gtz p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method

.method public OooOOO0()J
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-eqz v4, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    const/4 v2, 0x1

    .line 16
    int-to-long v2, v2

    .line 17
    const-wide v4, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v2, v4

    .line 23
    invoke-static {v2, v3}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    add-long/2addr v0, v2

    .line 28
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    return-wide v0

    .line 33
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v1, "Cannot return the exclusive upper bound of a range that includes MAX_VALUE."

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw v0
.end method

.method public OooOOOO()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public OooOOOo()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/CD;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/CD;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    check-cast v0, Lcom/ninja/engine/CD;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/CD;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    check-cast p1, Lcom/ninja/engine/CD;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    cmp-long v4, v0, v2

    .line 31
    .line 32
    if-nez v4, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 35
    .line 36
    .line 37
    move-result-wide v0

    .line 38
    invoke-virtual {p1}, Lcom/ninja/engine/AD;->OooO()J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    cmp-long p1, v0, v2

    .line 43
    .line 44
    if-nez p1, :cond_2

    .line 45
    .line 46
    :cond_1
    const/4 p1, 0x1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 p1, 0x0

    .line 49
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/CD;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    const/16 v4, 0x20

    .line 18
    .line 19
    ushr-long/2addr v2, v4

    .line 20
    invoke-static {v2, v3}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    xor-long/2addr v0, v2

    .line 25
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 26
    .line 27
    .line 28
    move-result-wide v0

    .line 29
    long-to-int v1, v0

    .line 30
    mul-int/lit8 v1, v1, 0x1f

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 37
    .line 38
    .line 39
    move-result-wide v5

    .line 40
    ushr-long v4, v5, v4

    .line 41
    .line 42
    invoke-static {v4, v5}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 43
    .line 44
    .line 45
    move-result-wide v4

    .line 46
    xor-long/2addr v2, v4

    .line 47
    invoke-static {v2, v3}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 48
    .line 49
    .line 50
    move-result-wide v2

    .line 51
    long-to-int v0, v2

    .line 52
    add-int/2addr v0, v1

    .line 53
    :goto_0
    return v0
.end method

.method public isEmpty()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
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
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO0oo()J

    .line 7
    .line 8
    .line 9
    move-result-wide v1

    .line 10
    invoke-static {v1, v2}, Lcom/ninja/engine/wD;->Oooooo0(J)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ".."

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/ninja/engine/AD;->OooO()J

    .line 23
    .line 24
    .line 25
    move-result-wide v1

    .line 26
    invoke-static {v1, v2}, Lcom/ninja/engine/wD;->Oooooo0(J)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method
