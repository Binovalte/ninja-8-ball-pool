.class public Lcom/ninja/engine/KT;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/yworks/util/annotation/Obfuscation;
    applyToMembers = false
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/JT;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/KT;->OooO00o:Ljava/util/ArrayList;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO00o(ILjava/lang/String;Ljava/lang/String;II)V
    .locals 8
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KT;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    new-instance v7, Lcom/ninja/engine/JT;

    .line 4
    .line 5
    move-object v1, v7

    .line 6
    move v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move-object v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    invoke-direct/range {v1 .. v6}, Lcom/ninja/engine/JT;-><init>(ILjava/lang/String;Ljava/lang/String;II)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public OooO0O0(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    invoke-static {p4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result v4

    .line 5
    invoke-static {p5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v5

    .line 9
    move-object v0, p0

    .line 10
    move v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v3, p3

    .line 13
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/KT;->OooO00o(ILjava/lang/String;Ljava/lang/String;II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0OO()I
    .locals 1
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KT;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/JT;
    .locals 1
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KT;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/JT;

    .line 8
    .line 9
    return-object p1
.end method

.method public OooO0o()Ljava/util/ArrayList;
    .locals 1
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/ninja/engine/JT;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KT;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0()[Lcom/ninja/engine/JT;
    .locals 1
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KT;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/ninja/engine/JT;

    .line 8
    .line 9
    return-object v0
.end method

.method public OooO0oO(Ljava/lang/String;)V
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/KT;->OooO00o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    const-string v0, ";"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    :goto_0
    array-length v1, p1

    .line 15
    if-ge v7, v1, :cond_1

    .line 16
    .line 17
    aget-object v1, p1, v7

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x2

    .line 24
    if-le v1, v2, :cond_0

    .line 25
    .line 26
    aget-object v1, p1, v7

    .line 27
    .line 28
    const-string v3, ":"

    .line 29
    .line 30
    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    array-length v3, v1

    .line 35
    const/4 v4, 0x4

    .line 36
    if-ne v3, v4, :cond_0

    .line 37
    .line 38
    aget-object v3, v1, v0

    .line 39
    .line 40
    const/4 v4, 0x1

    .line 41
    aget-object v4, v1, v4

    .line 42
    .line 43
    aget-object v5, v1, v2

    .line 44
    .line 45
    const/4 v2, 0x3

    .line 46
    aget-object v6, v1, v2

    .line 47
    .line 48
    move-object v1, p0

    .line 49
    move v2, v7

    .line 50
    invoke-virtual/range {v1 .. v6}, Lcom/ninja/engine/KT;->OooO0O0(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    return-void
.end method
