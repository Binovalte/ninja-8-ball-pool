.class public Lcom/ninja/engine/o000o0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOo;
.implements Ljava/io/Serializable;


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.4"
.end annotation


# instance fields
.field public final OooOOoo:Ljava/lang/Object;

.field public final OooOo:I

.field public final OooOo0:Ljava/lang/String;

.field public final OooOo00:Ljava/lang/Class;

.field public final OooOo0O:Ljava/lang/String;

.field public final OooOo0o:Z

.field public final OooOoO0:I


# direct methods
.method public constructor <init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 7

    .line 1
    sget-object v2, Lcom/ninja/engine/o0o000O;->OooOoO0:Ljava/lang/Object;

    move-object v0, p0

    move v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/o000o0Oo;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/ninja/engine/o000o0Oo;->OooOOoo:Ljava/lang/Object;

    iput-object p3, p0, Lcom/ninja/engine/o000o0Oo;->OooOo00:Ljava/lang/Class;

    iput-object p4, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0:Ljava/lang/String;

    iput-object p5, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0O:Ljava/lang/String;

    and-int/lit8 p2, p6, 0x1

    const/4 p3, 0x1

    if-ne p2, p3, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    iput-boolean p2, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0o:Z

    iput p1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo:I

    shr-int/lit8 p1, p6, 0x1

    iput p1, p0, Lcom/ninja/engine/o000o0Oo;->OooOoO0:I

    return-void
.end method


# virtual methods
.method public OooO0OO()Lcom/ninja/engine/oooo0o00;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000o0Oo;->OooOo00:Ljava/lang/Class;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-boolean v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0o:Z

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/jl;->OooO0oO(Ljava/lang/Class;)Lcom/ninja/engine/oooo0o00;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/jl;->OooO0Oo(Ljava/lang/Class;)Lcom/ninja/engine/oooo0Oo0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    return-object v0
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o000o0Oo;->OooOo:I

    .line 2
    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/ninja/engine/o000o0Oo;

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
    check-cast p1, Lcom/ninja/engine/o000o0Oo;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0o:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lcom/ninja/engine/o000o0Oo;->OooOo0o:Z

    .line 16
    .line 17
    if-ne v1, v3, :cond_2

    .line 18
    .line 19
    iget v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo:I

    .line 20
    .line 21
    iget v3, p1, Lcom/ninja/engine/o000o0Oo;->OooOo:I

    .line 22
    .line 23
    if-ne v1, v3, :cond_2

    .line 24
    .line 25
    iget v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOoO0:I

    .line 26
    .line 27
    iget v3, p1, Lcom/ninja/engine/o000o0Oo;->OooOoO0:I

    .line 28
    .line 29
    if-ne v1, v3, :cond_2

    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOOoo:Ljava/lang/Object;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/ninja/engine/o000o0Oo;->OooOOoo:Ljava/lang/Object;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo00:Ljava/lang/Class;

    .line 42
    .line 43
    iget-object v3, p1, Lcom/ninja/engine/o000o0Oo;->OooOo00:Ljava/lang/Class;

    .line 44
    .line 45
    invoke-static {v1, v3}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    iget-object v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v3, p1, Lcom/ninja/engine/o000o0Oo;->OooOo0:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    iget-object v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0O:Ljava/lang/String;

    .line 62
    .line 63
    iget-object p1, p1, Lcom/ninja/engine/o000o0Oo;->OooOo0O:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    const/4 v0, 0x0

    .line 73
    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o000o0Oo;->OooOOoo:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/ninja/engine/o000o0Oo;->OooOo00:Ljava/lang/Class;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    :cond_1
    add-int/2addr v0, v1

    .line 23
    mul-int/lit8 v0, v0, 0x1f

    .line 24
    .line 25
    iget-object v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    add-int/2addr v0, v1

    .line 32
    mul-int/lit8 v0, v0, 0x1f

    .line 33
    .line 34
    iget-object v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0O:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    add-int/2addr v0, v1

    .line 41
    mul-int/lit8 v0, v0, 0x1f

    .line 42
    .line 43
    iget-boolean v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo0o:Z

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    const/16 v1, 0x4cf

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/16 v1, 0x4d5

    .line 51
    .line 52
    :goto_1
    add-int/2addr v0, v1

    .line 53
    mul-int/lit8 v0, v0, 0x1f

    .line 54
    .line 55
    iget v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOo:I

    .line 56
    .line 57
    add-int/2addr v0, v1

    .line 58
    mul-int/lit8 v0, v0, 0x1f

    .line 59
    .line 60
    iget v1, p0, Lcom/ninja/engine/o000o0Oo;->OooOoO0:I

    .line 61
    .line 62
    add-int/2addr v0, v1

    .line 63
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooOo0o(Lcom/ninja/engine/oo0OOo;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
