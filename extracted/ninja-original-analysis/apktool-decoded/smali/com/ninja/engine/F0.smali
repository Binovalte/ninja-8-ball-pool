.class public final Lcom/ninja/engine/F0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/QB;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/F0$OooO00o;
    }
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oO00oOOo;

.field public final OooOo00:Z


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO00oOOo;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/F0;->OooOOoo:Lcom/ninja/engine/oO00oOOo;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/ninja/engine/F0;->OooOo00:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/oo0ooo0;Ljava/lang/reflect/Type;)Lcom/ninja/engine/PB;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lcom/ninja/engine/PB<",
            "*>;"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 2
    .line 3
    if-eq p2, v0, :cond_1

    .line 4
    .line 5
    const-class v0, Ljava/lang/Boolean;

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p2}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo0ooo0;->OooOOOo(Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    sget-object p1, Lcom/ninja/engine/SB;->OooO0o:Lcom/ninja/engine/PB;

    .line 20
    .line 21
    :goto_1
    return-object p1
.end method

.method public OooO0OO(Lcom/ninja/engine/oo0ooo0;Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oo0ooo0;",
            "Lcom/ninja/engine/cC<",
            "TT;>;)",
            "Lcom/ninja/engine/PB<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/cC;->OooO0oo()Ljava/lang/reflect/Type;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p2}, Lcom/ninja/engine/cC;->OooO0o()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-class v2, Ljava/util/Map;

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_0
    invoke-static {v0}, Lcom/ninja/engine/OooO0O0;->OooOO0O(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lcom/ninja/engine/OooO0O0;->OooOO0(Ljava/lang/reflect/Type;Ljava/lang/Class;)[Ljava/lang/reflect/Type;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    aget-object v2, v0, v1

    .line 29
    .line 30
    invoke-virtual {p0, p1, v2}, Lcom/ninja/engine/F0;->OooO00o(Lcom/ninja/engine/oo0ooo0;Ljava/lang/reflect/Type;)Lcom/ninja/engine/PB;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    const/4 v2, 0x1

    .line 35
    aget-object v3, v0, v2

    .line 36
    .line 37
    invoke-static {v3}, Lcom/ninja/engine/cC;->OooO0OO(Ljava/lang/reflect/Type;)Lcom/ninja/engine/cC;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {p1, v3}, Lcom/ninja/engine/oo0ooo0;->OooOOOo(Lcom/ninja/engine/cC;)Lcom/ninja/engine/PB;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    iget-object v3, p0, Lcom/ninja/engine/F0;->OooOOoo:Lcom/ninja/engine/oO00oOOo;

    .line 46
    .line 47
    invoke-virtual {v3, p2}, Lcom/ninja/engine/oO00oOOo;->OooO00o(Lcom/ninja/engine/cC;)Lcom/ninja/engine/jb;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    new-instance p2, Lcom/ninja/engine/F0$OooO00o;

    .line 52
    .line 53
    aget-object v6, v0, v1

    .line 54
    .line 55
    aget-object v8, v0, v2

    .line 56
    .line 57
    move-object v3, p2

    .line 58
    move-object v4, p0

    .line 59
    move-object v5, p1

    .line 60
    invoke-direct/range {v3 .. v10}, Lcom/ninja/engine/F0$OooO00o;-><init>(Lcom/ninja/engine/F0;Lcom/ninja/engine/oo0ooo0;Ljava/lang/reflect/Type;Lcom/ninja/engine/PB;Ljava/lang/reflect/Type;Lcom/ninja/engine/PB;Lcom/ninja/engine/jb;)V

    .line 61
    .line 62
    .line 63
    return-object p2
.end method
