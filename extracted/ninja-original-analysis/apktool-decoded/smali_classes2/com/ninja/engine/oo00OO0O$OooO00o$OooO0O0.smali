.class public final Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2"
    f = "Share.kt"
    i = {}
    l = {
        0xe3
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO0O$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/qr;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO:Lcom/ninja/engine/B8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/B8<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOoO0:Lcom/ninja/engine/oo000oO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOoOO:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/B8;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/B8<",
            "TT;>;TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO:Lcom/ninja/engine/B8;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoOO:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)",
            "Lcom/ninja/engine/oOo00OOO<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO:Lcom/ninja/engine/B8;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoOO:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;-><init>(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/B8;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOo:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final Oooo(Lcom/ninja/engine/qr;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/qr;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/qr;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOo0o:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOo:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/ninja/engine/qr;

    .line 30
    .line 31
    sget-object v1, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0$OooO00o;->OooO00o:[I

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    aget p1, v1, p1

    .line 38
    .line 39
    if-eq p1, v2, :cond_4

    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    if-eq p1, v0, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoOO:Ljava/lang/Object;

    .line 46
    .line 47
    sget-object v0, Lcom/ninja/engine/mr;->OooO00o:Lcom/ninja/engine/dx;

    .line 48
    .line 49
    if-ne p1, v0, :cond_3

    .line 50
    .line 51
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO:Lcom/ninja/engine/B8;

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/ninja/engine/B8;->OooO0oo()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    iget-object v0, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO:Lcom/ninja/engine/B8;

    .line 58
    .line 59
    invoke-interface {v0, p1}, Lcom/ninja/engine/B8;->OooOO0o(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_4
    iget-object p1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO0:Lcom/ninja/engine/oo000oO;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOoO:Lcom/ninja/engine/B8;

    .line 66
    .line 67
    iput v2, p0, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->OooOo0o:I

    .line 68
    .line 69
    invoke-interface {p1, v1, p0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-ne p1, v0, :cond_5

    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_5
    :goto_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 77
    .line 78
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/qr;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OO0O$OooO00o$OooO0O0;->Oooo(Lcom/ninja/engine/qr;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
