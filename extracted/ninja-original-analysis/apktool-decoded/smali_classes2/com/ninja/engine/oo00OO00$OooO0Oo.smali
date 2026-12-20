.class public final Lcom/ninja/engine/oo00OO00$OooO0Oo;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOO00;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2"
    f = "Migration.kt"
    i = {}
    l = {
        0x132
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO00;->OooOo0(Lcom/ninja/engine/oo000oO;Ljava/lang/Object;Lcom/ninja/engine/oo0OO00;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OOO00<",
        "Lcom/ninja/engine/oo000oo0<",
        "-TT;>;",
        "Ljava/lang/Throwable;",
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

.field public final synthetic OooOoO:Lcom/ninja/engine/oo0OO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "Ljava/lang/Throwable;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public synthetic OooOoO0:Ljava/lang/Object;

.field public final synthetic OooOoOO:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-",
            "Ljava/lang/Throwable;",
            "Ljava/lang/Boolean;",
            ">;TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00OO00$OooO0Oo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoO:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoOO:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOo0o(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Throwable;

    .line 4
    .line 5
    check-cast p3, Lcom/ninja/engine/oOo00OOO;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oo00OO00$OooO0Oo;->Oooo(Lcom/ninja/engine/oo000oo0;Ljava/lang/Throwable;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final Oooo(Lcom/ninja/engine/oo000oo0;Ljava/lang/Throwable;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00OO00$OooO0Oo;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoO:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoOO:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p3}, Lcom/ninja/engine/oo00OO00$OooO0Oo;-><init>(Lcom/ninja/engine/oo0OO00;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOo:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p2, v0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoO0:Ljava/lang/Object;

    .line 13
    .line 14
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo00OO00$OooO0Oo;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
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
    iget v1, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOo0o:I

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
    iget-object p1, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOo:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoO0:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Ljava/lang/Throwable;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoO:Lcom/ninja/engine/oo0OO00;

    .line 36
    .line 37
    invoke-interface {v3, v1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_3

    .line 48
    .line 49
    iget-object v1, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOoOO:Ljava/lang/Object;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    iput-object v3, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOo:Ljava/lang/Object;

    .line 53
    .line 54
    iput v2, p0, Lcom/ninja/engine/oo00OO00$OooO0Oo;->OooOo0o:I

    .line 55
    .line 56
    invoke-interface {p1, v1, p0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-ne p1, v0, :cond_2

    .line 61
    .line 62
    return-object v0

    .line 63
    :cond_2
    :goto_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_3
    throw v1
.end method
