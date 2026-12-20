.class public Lcom/ninja/engine/oO0OoooO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0OoooO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oO0OoooO$OooO0o;

.field public OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

.field public OooO0OO:I

.field public OooO0Oo:I

.field public final synthetic OooO0o0:Lcom/ninja/engine/oO0OoooO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoooO;Lcom/ninja/engine/oO0OoooO$OooO0o;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x0
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0o0:Lcom/ninja/engine/oO0OoooO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 8
    .line 9
    const/high16 p1, -0x80000000

    .line 10
    .line 11
    iput p1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 12
    .line 13
    iput-object p2, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o:Lcom/ninja/engine/oO0OoooO$OooO0o;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o:Lcom/ninja/engine/oO0OoooO$OooO0o;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v0, ":"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ",\n"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public OooO0O0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0o0:Lcom/ninja/engine/oO0OoooO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oO0OoooO;->OooO00o(Lcom/ninja/engine/oO0OoooO;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/oO0OoooO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0o0:Lcom/ninja/engine/oO0OoooO;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "["

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const-string v1, "\'"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v2, "\',"

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0O0:Lcom/ninja/engine/oO0OoooO$OooO00o;

    .line 35
    .line 36
    iget-object v2, v2, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO00o:Lcom/ninja/engine/oO0OoooO$OooO0o;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    :cond_0
    iget v1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 53
    .line 54
    const-string v2, ","

    .line 55
    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget v1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    :cond_1
    iget v1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 67
    .line 68
    const/high16 v3, -0x80000000

    .line 69
    .line 70
    if-eq v1, v3, :cond_3

    .line 71
    .line 72
    iget v1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0OO:I

    .line 73
    .line 74
    if-nez v1, :cond_2

    .line 75
    .line 76
    const-string v1, ",0,"

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    :goto_0
    iget v1, p0, Lcom/ninja/engine/oO0OoooO$OooO00o;->OooO0Oo:I

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    :goto_1
    const-string v1, "]"

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    return-object v0
.end method
