.class public final Lcom/ninja/engine/o0oOOooO$OooO00o;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3"
    f = "Merge.kt"
    i = {}
    l = {
        0x1b
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0oOOooO;->OooOo00(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/oO0o0O0;",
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

.field public final synthetic OooOoO:Lcom/ninja/engine/oo000oo0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo000oo0<",
            "TR;>;"
        }
    .end annotation
.end field

.field public final synthetic OooOoO0:Lcom/ninja/engine/o0oOOooO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0oOOooO<",
            "TT;TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0oOOooO;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0oOOooO<",
            "TT;TR;>;",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/o0oOOooO$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOoO0:Lcom/ninja/engine/o0oOOooO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOoO:Lcom/ninja/engine/oo000oo0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 3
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
    new-instance v0, Lcom/ninja/engine/o0oOOooO$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOoO0:Lcom/ninja/engine/o0oOOooO;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOoO:Lcom/ninja/engine/oo000oo0;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lcom/ninja/engine/o0oOOooO$OooO00o;-><init>(Lcom/ninja/engine/o0oOOooO;Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOo:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0o0O0;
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
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/o0oOOooO$OooO00o;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/o0oOOooO$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7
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
    iget v1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOo0o:I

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
    iget-object p1, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOo:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/ninja/engine/oO0o0O0;

    .line 30
    .line 31
    new-instance v1, Lcom/ninja/engine/gl$OooO0oo;

    .line 32
    .line 33
    invoke-direct {v1}, Lcom/ninja/engine/gl$OooO0oo;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOoO0:Lcom/ninja/engine/o0oOOooO;

    .line 37
    .line 38
    iget-object v4, v3, Lcom/ninja/engine/o0oOOoo0;->OooOo0O:Lcom/ninja/engine/oo000oO;

    .line 39
    .line 40
    new-instance v5, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;

    .line 41
    .line 42
    iget-object v6, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOoO:Lcom/ninja/engine/oo000oo0;

    .line 43
    .line 44
    invoke-direct {v5, v1, p1, v3, v6}, Lcom/ninja/engine/o0oOOooO$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/gl$OooO0oo;Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/o0oOOooO;Lcom/ninja/engine/oo000oo0;)V

    .line 45
    .line 46
    .line 47
    iput v2, p0, Lcom/ninja/engine/o0oOOooO$OooO00o;->OooOo0o:I

    .line 48
    .line 49
    invoke-interface {v4, v5, p0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_2

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    :goto_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 57
    .line 58
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0o0O0;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0oOOooO$OooO00o;->Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
