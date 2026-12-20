.class public Lcom/ninja/engine/mJ$OooOO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/mJ;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOO0o"
.end annotation


# static fields
.field public static final OooO0O0:Lcom/ninja/engine/mJ;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/mJ;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/mJ$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/mJ$OooO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/mJ$OooO0O0;->OooO00o()Lcom/ninja/engine/mJ;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/mJ;->OooO00o()Lcom/ninja/engine/mJ;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/mJ;->OooO0O0()Lcom/ninja/engine/mJ;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/mJ;->OooO0OO()Lcom/ninja/engine/mJ;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/ninja/engine/mJ$OooOO0o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/mJ;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/mJ$OooOO0o;->OooO00o:Lcom/ninja/engine/mJ;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooO00o()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0o;->OooO00o:Lcom/ninja/engine/mJ;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0o;->OooO00o:Lcom/ninja/engine/mJ;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/mJ;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/mJ$OooOO0o;->OooO00o:Lcom/ninja/engine/mJ;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0o()Lcom/ninja/engine/oOOO0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooO0o0(Lcom/ninja/engine/mJ;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooO0oO(I)Lcom/ninja/engine/ooOoOoOO;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object p1, Lcom/ninja/engine/ooOoOoOO;->OooO0o0:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    return-object p1
.end method

.method public OooO0oo(I)Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    and-int/lit8 p1, p1, 0x8

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/ooOoOoOO;->OooO0o0:Lcom/ninja/engine/ooOoOoOO;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "Unable to query the maximum insets for IME"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public OooOO0()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooOoOoOO;->OooO0o0:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOO0O()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooOO0o()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/ooOoOoOO;->OooO0o0:Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOO(IIII)Lcom/ninja/engine/mJ;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget-object p1, Lcom/ninja/engine/mJ$OooOO0o;->OooO0O0:Lcom/ninja/engine/mJ;

    .line 2
    .line 3
    return-object p1
.end method

.method public OooOOO0()Lcom/ninja/engine/ooOoOoOO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooOOOO()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooOOOo()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public OooOOo([Lcom/ninja/engine/ooOoOoOO;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOOo0(I)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public OooOOoo(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooOoOoOO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOo0(Lcom/ninja/engine/ooOoOoOO;)V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOo00(Lcom/ninja/engine/mJ;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/mJ;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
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
    instance-of v1, p1, Lcom/ninja/engine/mJ$OooOO0o;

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
    check-cast p1, Lcom/ninja/engine/mJ$OooOO0o;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOo()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOo()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-ne v1, v3, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOO()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOO()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-ne v1, v3, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-static {v1, v3}, Lcom/ninja/engine/vb;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v1, v3}, Lcom/ninja/engine/vb;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0o()Lcom/ninja/engine/oOOO0;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p1}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0o()Lcom/ninja/engine/oOOO0;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {v1, p1}, Lcom/ninja/engine/vb;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    const/4 v0, 0x0

    .line 77
    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOo()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOOOO()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0o()Lcom/ninja/engine/ooOoOoOO;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooOO0()Lcom/ninja/engine/ooOoOoOO;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {p0}, Lcom/ninja/engine/mJ$OooOO0o;->OooO0o()Lcom/ninja/engine/oOOO0;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    const/4 v5, 0x5

    .line 30
    new-array v5, v5, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    aput-object v0, v5, v6

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v1, v5, v0

    .line 37
    .line 38
    const/4 v0, 0x2

    .line 39
    aput-object v2, v5, v0

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    aput-object v3, v5, v0

    .line 43
    .line 44
    const/4 v0, 0x4

    .line 45
    aput-object v4, v5, v0

    .line 46
    .line 47
    invoke-static {v5}, Lcom/ninja/engine/vb;->OooO0O0([Ljava/lang/Object;)I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    return v0
.end method
