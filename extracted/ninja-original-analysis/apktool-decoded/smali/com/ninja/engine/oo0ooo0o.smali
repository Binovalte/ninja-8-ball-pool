.class public final Lcom/ninja/engine/oo0ooo0o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public OooO:I

.field public OooO00o:Lcom/ninja/engine/oOoOOOO;

.field public OooO0O0:Lcom/ninja/engine/ooOOO0OO;

.field public OooO0OO:Lcom/ninja/engine/oOoo;

.field public final OooO0Oo:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/reflect/Type;",
            "Lcom/ninja/engine/ooOoOOOo<",
            "*>;>;"
        }
    .end annotation
.end field

.field public final OooO0o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/QB;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0o0:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/QB;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0oO:Z

.field public OooO0oo:Ljava/lang/String;

.field public OooOO0:I

.field public OooOO0O:Z

.field public OooOO0o:Z

.field public OooOOO:Z

.field public OooOOO0:Z

.field public OooOOOO:Z

.field public OooOOOo:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/ninja/engine/oOoOOOO;->OooOoO:Lcom/ninja/engine/oOoOOOO;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 7
    .line 8
    sget-object v0, Lcom/ninja/engine/ooOOO0OO;->OooOOoo:Lcom/ninja/engine/ooOOO0OO;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0O0:Lcom/ninja/engine/ooOOO0OO;

    .line 11
    .line 12
    sget-object v0, Lcom/ninja/engine/oOoo0ooo;->OooOOoo:Lcom/ninja/engine/oOoo0ooo;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0OO:Lcom/ninja/engine/oOoo;

    .line 15
    .line 16
    new-instance v0, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0Oo:Ljava/util/Map;

    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o0:Ljava/util/List;

    .line 29
    .line 30
    new-instance v0, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o:Ljava/util/List;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0oO:Z

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    iput v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO:I

    .line 42
    .line 43
    iput v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0:I

    .line 44
    .line 45
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0O:Z

    .line 46
    .line 47
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0o:Z

    .line 48
    .line 49
    const/4 v1, 0x1

    .line 50
    iput-boolean v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOO0:Z

    .line 51
    .line 52
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOO:Z

    .line 53
    .line 54
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOOO:Z

    .line 55
    .line 56
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOOo:Z

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOoOOOO;->OooO()Lcom/ninja/engine/oOoOOOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 8
    .line 9
    return-object p0
.end method

.method public OooO00o(Lcom/ninja/engine/oOoOOOOo;)Lcom/ninja/engine/oo0ooo0o;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, p1, v1, v2}, Lcom/ninja/engine/oOoOOOO;->OooOo00(Lcom/ninja/engine/oOoOOOOo;ZZ)Lcom/ninja/engine/oOoOOOO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 10
    .line 11
    return-object p0
.end method

.method public OooO0O0(Lcom/ninja/engine/oOoOOOOo;)Lcom/ninja/engine/oo0ooo0o;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v0, p1, v1, v2}, Lcom/ninja/engine/oOoOOOO;->OooOo00(Lcom/ninja/engine/oOoOOOOo;ZZ)Lcom/ninja/engine/oOoOOOO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 10
    .line 11
    return-object p0
.end method

.method public final OooO0OO(Ljava/lang/String;IILjava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II",
            "Ljava/util/List<",
            "Lcom/ninja/engine/QB;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/sql/Date;

    .line 2
    .line 3
    const-class v1, Ljava/sql/Timestamp;

    .line 4
    .line 5
    const-class v2, Ljava/util/Date;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const-string v3, ""

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    new-instance p2, Lcom/ninja/engine/oOO00O0o;

    .line 22
    .line 23
    invoke-direct {p2, v2, p1}, Lcom/ninja/engine/oOO00O0o;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p3, Lcom/ninja/engine/oOO00O0o;

    .line 27
    .line 28
    invoke-direct {p3, v1, p1}, Lcom/ninja/engine/oOO00O0o;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Lcom/ninja/engine/oOO00O0o;

    .line 32
    .line 33
    invoke-direct {v3, v0, p1}, Lcom/ninja/engine/oOO00O0o;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p1, 0x2

    .line 38
    if-eq p2, p1, :cond_1

    .line 39
    .line 40
    if-eq p3, p1, :cond_1

    .line 41
    .line 42
    new-instance p1, Lcom/ninja/engine/oOO00O0o;

    .line 43
    .line 44
    invoke-direct {p1, v2, p2, p3}, Lcom/ninja/engine/oOO00O0o;-><init>(Ljava/lang/Class;II)V

    .line 45
    .line 46
    .line 47
    new-instance v3, Lcom/ninja/engine/oOO00O0o;

    .line 48
    .line 49
    invoke-direct {v3, v1, p2, p3}, Lcom/ninja/engine/oOO00O0o;-><init>(Ljava/lang/Class;II)V

    .line 50
    .line 51
    .line 52
    new-instance v4, Lcom/ninja/engine/oOO00O0o;

    .line 53
    .line 54
    invoke-direct {v4, v0, p2, p3}, Lcom/ninja/engine/oOO00O0o;-><init>(Ljava/lang/Class;II)V

    .line 55
    .line 56
    .line 57
    move-object p2, p1

    .line 58
    move-object p3, v3

    .line 59
    move-object v3, v4

    .line 60
    :goto_0
    invoke-static {v2, p2}, Lcom/ninja/engine/SB;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-interface {p4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    invoke-static {v1, p3}, Lcom/ninja/engine/SB;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    invoke-static {v0, v3}, Lcom/ninja/engine/SB;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-interface {p4, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method public OooO0Oo()Lcom/ninja/engine/oo0ooo0;
    .locals 14

    .line 1
    new-instance v12, Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o0:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    add-int/lit8 v0, v0, 0x3

    .line 17
    .line 18
    invoke-direct {v12, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o0:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v12, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 24
    .line 25
    .line 26
    invoke-static {v12}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o:Ljava/util/List;

    .line 30
    .line 31
    invoke-static {v0}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {v12, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0oo:Ljava/lang/String;

    .line 40
    .line 41
    iget v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO:I

    .line 42
    .line 43
    iget v2, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0:I

    .line 44
    .line 45
    invoke-virtual {p0, v0, v1, v2, v12}, Lcom/ninja/engine/oo0ooo0o;->OooO0OO(Ljava/lang/String;IILjava/util/List;)V

    .line 46
    .line 47
    .line 48
    new-instance v13, Lcom/ninja/engine/oo0ooo0;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 51
    .line 52
    iget-object v2, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0OO:Lcom/ninja/engine/oOoo;

    .line 53
    .line 54
    iget-object v3, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0Oo:Ljava/util/Map;

    .line 55
    .line 56
    iget-boolean v4, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0oO:Z

    .line 57
    .line 58
    iget-boolean v5, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0O:Z

    .line 59
    .line 60
    iget-boolean v6, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOOO:Z

    .line 61
    .line 62
    iget-boolean v7, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOO0:Z

    .line 63
    .line 64
    iget-boolean v8, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOO:Z

    .line 65
    .line 66
    iget-boolean v9, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOOo:Z

    .line 67
    .line 68
    iget-boolean v10, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0o:Z

    .line 69
    .line 70
    iget-object v11, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0O0:Lcom/ninja/engine/ooOOO0OO;

    .line 71
    .line 72
    move-object v0, v13

    .line 73
    invoke-direct/range {v0 .. v12}, Lcom/ninja/engine/oo0ooo0;-><init>(Lcom/ninja/engine/oOoOOOO;Lcom/ninja/engine/oOoo;Ljava/util/Map;ZZZZZZZLcom/ninja/engine/ooOOO0OO;Ljava/util/List;)V

    .line 74
    .line 75
    .line 76
    return-object v13
.end method

.method public OooO0o()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOoOOOO;->OooO0o0()Lcom/ninja/engine/oOoOOOO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 8
    .line 9
    return-object p0
.end method

.method public OooO0o0()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOO0:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public OooO0oO()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0O:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public varargs OooO0oo([I)Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOoOOOO;->OooOo0([I)Lcom/ninja/engine/oOoOOOO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 8
    .line 9
    return-object p0
.end method

.method public OooOO0()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOOO:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public OooOO0O(Ljava/lang/reflect/Type;Ljava/lang/Object;)Lcom/ninja/engine/oo0ooo0o;
    .locals 3

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oooOo;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v1, p2, Lcom/ninja/engine/oooOOOoO;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    instance-of v1, p2, Lcom/ninja/engine/ooOoOOOo;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    instance-of v1, p2, Lcom/ninja/engine/PB;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 21
    :goto_1
    invoke-static {v1}, Lcom/ninja/engine/OooO00o;->OooO00o(Z)V

    .line 22
    .line 23
    .line 24
    instance-of v1, p2, Lcom/ninja/engine/ooOoOOOo;

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0Oo:Ljava/util/Map;

    .line 29
    .line 30
    move-object v2, p2

    .line 31
    check-cast v2, Lcom/ninja/engine/ooOoOOOo;

    .line 32
    .line 33
    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :cond_2
    if-nez v0, :cond_3

    .line 37
    .line 38
    instance-of v0, p2, Lcom/ninja/engine/oooOOOoO;

    .line 39
    .line 40
    if-eqz v0, :cond_4

    .line 41
    .line 42
    :cond_3
    invoke-static {p1}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o0:Ljava/util/List;

    .line 47
    .line 48
    invoke-static {v0, p2}, Lcom/ninja/engine/IB;->OooOO0o(Lcom/ninja/engine/cC;Ljava/lang/Object;)Lcom/ninja/engine/QB;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    :cond_4
    instance-of v0, p2, Lcom/ninja/engine/PB;

    .line 56
    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o0:Ljava/util/List;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p2, Lcom/ninja/engine/PB;

    .line 66
    .line 67
    invoke-static {p1, p2}, Lcom/ninja/engine/SB;->OooO00o(Lcom/ninja/engine/cC;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    :cond_5
    return-object p0
.end method

.method public OooOO0o(Lcom/ninja/engine/QB;)Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o0:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public OooOOO()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0oO:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public OooOOO0(Ljava/lang/Class;Ljava/lang/Object;)Lcom/ninja/engine/oo0ooo0o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/oo0ooo0o;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oooOo;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v1, p2, Lcom/ninja/engine/oooOOOoO;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    instance-of v1, p2, Lcom/ninja/engine/PB;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 17
    :goto_1
    invoke-static {v1}, Lcom/ninja/engine/OooO00o;->OooO00o(Z)V

    .line 18
    .line 19
    .line 20
    instance-of v1, p2, Lcom/ninja/engine/oooOOOoO;

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o:Ljava/util/List;

    .line 27
    .line 28
    invoke-static {p1, p2}, Lcom/ninja/engine/IB;->OooOOO0(Ljava/lang/Class;Ljava/lang/Object;)Lcom/ninja/engine/QB;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_3
    instance-of v0, p2, Lcom/ninja/engine/PB;

    .line 36
    .line 37
    if-eqz v0, :cond_4

    .line 38
    .line 39
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0o0:Ljava/util/List;

    .line 40
    .line 41
    check-cast p2, Lcom/ninja/engine/PB;

    .line 42
    .line 43
    invoke-static {p1, p2}, Lcom/ninja/engine/SB;->OooO0o0(Ljava/lang/Class;Lcom/ninja/engine/PB;)Lcom/ninja/engine/QB;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    :cond_4
    return-object p0
.end method

.method public OooOOOO()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0o:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public OooOOOo(I)Lcom/ninja/engine/oo0ooo0o;
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO:I

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0oo:Ljava/lang/String;

    .line 5
    .line 6
    return-object p0
.end method

.method public OooOOo(Ljava/lang/String;)Lcom/ninja/engine/oo0ooo0o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0oo:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOOo0(II)Lcom/ninja/engine/oo0ooo0o;
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO:I

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/oo0ooo0o;->OooOO0:I

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0oo:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public varargs OooOOoo([Lcom/ninja/engine/oOoOOOOo;)Lcom/ninja/engine/oo0ooo0o;
    .locals 5

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    .line 5
    aget-object v2, p1, v1

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-virtual {v3, v2, v4, v4}, Lcom/ninja/engine/oOoOOOO;->OooOo00(Lcom/ninja/engine/oOoOOOOo;ZZ)Lcom/ninja/engine/oOoOOOO;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iput-object v2, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 15
    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-object p0
.end method

.method public OooOo()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOO:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public OooOo0(Lcom/ninja/engine/oOoo;)Lcom/ninja/engine/oo0ooo0o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0OO:Lcom/ninja/engine/oOoo;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOo00(Lcom/ninja/engine/oOoo0ooo;)Lcom/ninja/engine/oo0ooo0o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0OO:Lcom/ninja/engine/oOoo;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOo0O()Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooOOOo:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public OooOo0o(Lcom/ninja/engine/ooOOO0OO;)Lcom/ninja/engine/oo0ooo0o;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO0O0:Lcom/ninja/engine/ooOOO0OO;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooOoO0(D)Lcom/ninja/engine/oo0ooo0o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oOoOOOO;->OooOo0O(D)Lcom/ninja/engine/oOoOOOO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput-object p1, p0, Lcom/ninja/engine/oo0ooo0o;->OooO00o:Lcom/ninja/engine/oOoOOOO;

    .line 8
    .line 9
    return-object p0
.end method
