.class public final Lcom/ninja/engine/ooooOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.1"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooooOO0$OooO00o;,
        Lcom/ninja/engine/ooooOO0$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO0OO:Lcom/ninja/engine/ooooOO0$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0Oo:Lcom/ninja/engine/ooooOO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/ooooOO0o;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/ooooO0Oo;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/ooooOO0$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/ooooOO0$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/ooooOO0;->OooO0OO:Lcom/ninja/engine/ooooOO0$OooO00o;

    .line 8
    .line 9
    new-instance v0, Lcom/ninja/engine/ooooOO0;

    .line 10
    .line 11
    invoke-direct {v0, v1, v1}, Lcom/ninja/engine/ooooOO0;-><init>(Lcom/ninja/engine/ooooOO0o;Lcom/ninja/engine/ooooO0Oo;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/ninja/engine/ooooOO0;->OooO0Oo:Lcom/ninja/engine/ooooOO0;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/ooooOO0o;Lcom/ninja/engine/ooooO0Oo;)V
    .locals 3
    .param p1    # Lcom/ninja/engine/ooooOO0o;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/ooooO0Oo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-nez p2, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    :cond_1
    if-ne v2, v0, :cond_2

    .line 19
    .line 20
    return-void

    .line 21
    :cond_2
    if-nez p1, :cond_3

    .line 22
    .line 23
    const-string p1, "Star projection must have no type specified."

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v0, "The projection variance "

    .line 32
    .line 33
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string p1, " requires type to be specified."

    .line 40
    .line 41
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p2
.end method

.method public static final OooO(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;
    .locals 1
    .param p0    # Lcom/ninja/engine/ooooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooooOO0;->OooO0OO:Lcom/ninja/engine/ooooOO0$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooooOO0$OooO00o;->OooO0o0(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0OO(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;
    .locals 1
    .param p0    # Lcom/ninja/engine/ooooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooooOO0;->OooO0OO:Lcom/ninja/engine/ooooOO0$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooooOO0$OooO00o;->OooO00o(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final OooO0o(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;
    .locals 1
    .param p0    # Lcom/ninja/engine/ooooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooooOO0;->OooO0OO:Lcom/ninja/engine/ooooOO0$OooO00o;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/ninja/engine/ooooOO0$OooO00o;->OooO0O0(Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic OooO0o0(Lcom/ninja/engine/ooooOO0;Lcom/ninja/engine/ooooOO0o;Lcom/ninja/engine/ooooO0Oo;ILjava/lang/Object;)Lcom/ninja/engine/ooooOO0;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/ooooOO0;->OooO0Oo(Lcom/ninja/engine/ooooOO0o;Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final OooO00o()Lcom/ninja/engine/ooooOO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0O0()Lcom/ninja/engine/ooooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0Oo(Lcom/ninja/engine/ooooOO0o;Lcom/ninja/engine/ooooO0Oo;)Lcom/ninja/engine/ooooOO0;
    .locals 1
    .param p1    # Lcom/ninja/engine/ooooOO0o;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/ooooO0Oo;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooooOO0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/ooooOO0;-><init>(Lcom/ninja/engine/ooooOO0o;Lcom/ninja/engine/ooooO0Oo;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final OooO0oO()Lcom/ninja/engine/ooooO0Oo;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0oo()Lcom/ninja/engine/ooooOO0o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/ninja/engine/ooooOO0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/ninja/engine/ooooOO0;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 23
    .line 24
    invoke-static {v1, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    :goto_1
    add-int/2addr v0, v1

    .line 24
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooooOO0;->OooO00o:Lcom/ninja/engine/ooooOO0o;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, -0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v2, Lcom/ninja/engine/ooooOO0$OooO0O0;->OooO00o:[I

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    aget v0, v2, v0

    .line 15
    .line 16
    :goto_0
    if-eq v0, v1, :cond_4

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_3

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    if-eq v0, v1, :cond_2

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v1, "out "

    .line 33
    .line 34
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    new-instance v0, Lcom/ninja/engine/Y9;

    .line 48
    .line 49
    invoke-direct {v0}, Lcom/ninja/engine/Y9;-><init>()V

    .line 50
    .line 51
    .line 52
    throw v0

    .line 53
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v1, "in "

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/ooooOO0;->OooO0O0:Lcom/ninja/engine/ooooO0Oo;

    .line 62
    .line 63
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    goto :goto_2

    .line 68
    :cond_4
    const-string v0, "*"

    .line 69
    .line 70
    :goto_2
    return-object v0
.end method
