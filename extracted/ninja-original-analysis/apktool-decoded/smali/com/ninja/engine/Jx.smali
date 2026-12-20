.class public Lcom/ninja/engine/Jx;
.super Lcom/ninja/engine/o0O000O;
.source "SourceFile"


# static fields
.field public static final OooO00o:Lcom/ninja/engine/DF;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Jx;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Jx;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/Jx;->OooO00o:Lcom/ninja/engine/DF;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O000O;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0O000O;->OooO0o(Ljava/lang/Object;)Ljava/util/Collection;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, Lcom/ninja/engine/lK;->OooO0oO()Lcom/ninja/engine/lK;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Lcom/ninja/engine/EF;->OooO00o:Lcom/ninja/engine/EF;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lcom/ninja/engine/EF;->OooO00o(Ljava/lang/Object;)Lcom/ninja/engine/DF;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1, v0, p2}, Lcom/ninja/engine/DF;->OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public OooO0o0(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/o0O000O;->OooO0Oo(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/ninja/engine/o0O000O;->OooO0O0(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "table-array"

    .line 2
    .line 3
    return-object v0
.end method
