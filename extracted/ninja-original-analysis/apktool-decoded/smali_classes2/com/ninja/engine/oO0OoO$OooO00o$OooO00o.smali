.class public final Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;
.super Lcom/ninja/engine/O000OO0O;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oO0OoO$OooO00o;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oO0OoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/O000OO0O;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/oO0OoO;",
        "Lcom/ninja/engine/oO0OoO$OooO0O0;",
        "Lcom/ninja/engine/oO0OoO;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo00:Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;->OooOo00:Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lcom/ninja/engine/O000OO0O;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final OooO0OO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO;
    .locals 3
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oO0OoO$OooO0O0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "acc"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "element"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Lcom/ninja/engine/oO0OoO$OooO0O0;->getKey()Lcom/ninja/engine/oO0OoO$OooO0OO;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p1, v0}, Lcom/ninja/engine/oO0OoO;->OooO00o(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    sget-object v0, Lcom/ninja/engine/oOOooOo;->OooOOoo:Lcom/ninja/engine/oOOooOo;

    .line 20
    .line 21
    if-ne p1, v0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    sget-object v1, Lcom/ninja/engine/oO0O0ooo;->OooO:Lcom/ninja/engine/oO0O0ooo$OooO0O0;

    .line 25
    .line 26
    invoke-interface {p1, v1}, Lcom/ninja/engine/oO0OoO;->OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/ninja/engine/oO0O0ooo;

    .line 31
    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    new-instance v0, Lcom/ninja/engine/oO000oO;

    .line 35
    .line 36
    invoke-direct {v0, p1, p2}, Lcom/ninja/engine/oO000oO;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    move-object p2, v0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-interface {p1, v1}, Lcom/ninja/engine/oO0OoO;->OooO00o(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    new-instance p1, Lcom/ninja/engine/oO000oO;

    .line 48
    .line 49
    invoke-direct {p1, p2, v2}, Lcom/ninja/engine/oO000oO;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)V

    .line 50
    .line 51
    .line 52
    move-object p2, p1

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    new-instance v0, Lcom/ninja/engine/oO000oO;

    .line 55
    .line 56
    new-instance v1, Lcom/ninja/engine/oO000oO;

    .line 57
    .line 58
    invoke-direct {v1, p1, p2}, Lcom/ninja/engine/oO000oO;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/oO000oO;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :goto_1
    return-object p2
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oO0OoO$OooO00o$OooO00o;->OooO0OO(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oO0OoO$OooO0O0;)Lcom/ninja/engine/oO0OoO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
