.class public final Lcom/ninja/engine/de;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/bq;


# annotations
.annotation build Lcom/ninja/engine/oOoOo0oo;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/bq<",
        "Ljava/nio/file/Path;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Ljava/nio/file/Path;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0O0:[Lcom/ninja/engine/je;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/nio/file/Path;[Lcom/ninja/engine/je;)V
    .locals 1
    .param p1    # Ljava/nio/file/Path;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # [Lcom/ninja/engine/je;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "start"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "options"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/ninja/engine/de;->OooO00o:Ljava/nio/file/Path;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/ninja/engine/de;->OooO0O0:[Lcom/ninja/engine/je;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic OooO0OO(Lcom/ninja/engine/de;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/de;->OooO()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0Oo(Lcom/ninja/engine/de;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/de;->OooOO0()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic OooO0o(Lcom/ninja/engine/de;)Ljava/nio/file/Path;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/de;->OooO00o:Ljava/nio/file/Path;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/de;)[Ljava/nio/file/LinkOption;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/de;->OooOO0O()[Ljava/nio/file/LinkOption;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final OooO()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/de;->OooO0O0:[Lcom/ninja/engine/je;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/je;->OooOo0:Lcom/ninja/engine/je;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/o0OoOoOo;->o0OO0OoO([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final OooO0oO()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/nio/file/Path;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/de$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/de$OooO00o;-><init>(Lcom/ninja/engine/de;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO00o(Lcom/ninja/engine/oo0OO0oo;)Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final OooO0oo()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/nio/file/Path;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/de$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/de$OooO0O0;-><init>(Lcom/ninja/engine/de;Lcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/eq;->OooO00o(Lcom/ninja/engine/oo0OO0oo;)Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final OooOO0()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/de;->OooO0O0:[Lcom/ninja/engine/je;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/je;->OooOOoo:Lcom/ninja/engine/je;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/o0OoOoOo;->o0OO0OoO([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final OooOO0O()[Ljava/nio/file/LinkOption;
    .locals 2

    .line 1
    sget-object v0, Lcom/ninja/engine/O0OO0;->OooO00o:Lcom/ninja/engine/O0OO0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/de;->OooO()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/O0OO0;->OooO00o(Z)[Ljava/nio/file/LinkOption;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final OooOO0o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/de;->OooO0O0:[Lcom/ninja/engine/je;

    .line 2
    .line 3
    sget-object v1, Lcom/ninja/engine/je;->OooOo00:Lcom/ninja/engine/je;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/o0OoOoOo;->o0OO0OoO([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public final OooOOO0(Lcom/ninja/engine/dq;Lcom/ninja/engine/Md;Lcom/ninja/engine/oOO0oOoo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/dq<",
            "-",
            "Ljava/nio/file/Path;",
            ">;",
            "Lcom/ninja/engine/Md;",
            "Lcom/ninja/engine/oOO0oOoo;",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Md;",
            ">;",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/Md;->OooO0Oo()Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/de;->OooO0o0(Lcom/ninja/engine/de;)[Ljava/nio/file/LinkOption;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    array-length v2, v1

    .line 10
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, [Ljava/nio/file/LinkOption;

    .line 15
    .line 16
    array-length v2, v1

    .line 17
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, [Ljava/nio/file/LinkOption;

    .line 22
    .line 23
    invoke-static {v0, v1}, Lcom/ninja/engine/oOO00;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x1

    .line 28
    const/4 v3, 0x0

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    invoke-static {p2}, Lcom/ninja/engine/he;->OooO00o(Lcom/ninja/engine/Md;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    invoke-static {p0}, Lcom/ninja/engine/de;->OooO0Oo(Lcom/ninja/engine/de;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0, p5}, Lcom/ninja/engine/dq;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    invoke-static {v2}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/de;->OooO0o0(Lcom/ninja/engine/de;)[Ljava/nio/file/LinkOption;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    array-length p5, p1

    .line 57
    invoke-static {p1, p5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, [Ljava/nio/file/LinkOption;

    .line 62
    .line 63
    array-length p5, p1

    .line 64
    invoke-static {p1, p5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, [Ljava/nio/file/LinkOption;

    .line 69
    .line 70
    invoke-static {v0, p1}, Lcom/ninja/engine/oOO00;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    invoke-virtual {p3, p2}, Lcom/ninja/engine/oOO0oOoo;->OooO0OO(Lcom/ninja/engine/Md;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-interface {p4, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    invoke-static {}, Lcom/ninja/engine/ce;->OooO00o()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {p1}, Lcom/ninja/engine/be;->OooO00o(Ljava/lang/String;)Ljava/nio/file/FileSystemLoopException;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    throw p1

    .line 96
    :cond_2
    new-array p2, v2, [Ljava/nio/file/LinkOption;

    .line 97
    .line 98
    invoke-static {}, Lcom/ninja/engine/oOO00O00;->OooO00o()Ljava/nio/file/LinkOption;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    aput-object p3, p2, v3

    .line 103
    .line 104
    invoke-static {p2, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, [Ljava/nio/file/LinkOption;

    .line 109
    .line 110
    invoke-static {v0, p2}, Lcom/ninja/engine/ae;->OooO00o(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_3

    .line 115
    .line 116
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v0, p5}, Lcom/ninja/engine/dq;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    invoke-static {v2}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 123
    .line 124
    .line 125
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 126
    .line 127
    return-object p1

    .line 128
    :cond_3
    :goto_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 129
    .line 130
    return-object p1
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/nio/file/Path;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/de;->OooOO0o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/de;->OooO0oO()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/de;->OooO0oo()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    return-object v0
.end method
