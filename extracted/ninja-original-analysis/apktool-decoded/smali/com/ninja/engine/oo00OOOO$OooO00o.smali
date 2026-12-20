.class public final Lcom/ninja/engine/oo00OOOO$OooO00o;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1"
    f = "FlowLiveData.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x6e,
        0x72
    }
    m = "invokeSuspend"
    n = {
        "$this$callbackFlow",
        "observer"
    }
    s = {
        "L$0",
        "L$1"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OOOO;->OooO00o(Landroidx/lifecycle/LiveData;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/Ph<",
        "-TT;>;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public OooOo:I

.field public OooOo0o:Ljava/lang/Object;

.field public final synthetic OooOoO:Landroidx/lifecycle/LiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/LiveData<",
            "TT;>;"
        }
    .end annotation
.end field

.field public synthetic OooOoO0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00OOOO$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO:Landroidx/lifecycle/LiveData;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic Oooo(Lcom/ninja/engine/Ph;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo00OOOO$OooO00o;->OoooOoo(Lcom/ninja/engine/Ph;Ljava/lang/Object;)V

    return-void
.end method

.method public static final OoooOoo(Lcom/ninja/engine/Ph;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lcom/ninja/engine/Wp;->Oooo0oo(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 2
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
    new-instance v0, Lcom/ninja/engine/oo00OOOO$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO:Landroidx/lifecycle/LiveData;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lcom/ninja/engine/oo00OOOO$OooO00o;-><init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/oOo00OOO;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8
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
    iget v1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOo:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v3, :cond_1

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Lcom/ninja/engine/xb;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Lcom/ninja/engine/Ph;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lcom/ninja/engine/Ph;

    .line 46
    .line 47
    new-instance v1, Lcom/ninja/engine/oo00OOO;

    .line 48
    .line 49
    invoke-direct {v1, p1}, Lcom/ninja/engine/oo00OOO;-><init>(Lcom/ninja/engine/Ph;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/ninja/engine/oOOO00Oo;->OooO0o0()Lcom/ninja/engine/n0;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    invoke-virtual {v5}, Lcom/ninja/engine/n0;->o0000o0O()Lcom/ninja/engine/n0;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    new-instance v6, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO00o;

    .line 61
    .line 62
    iget-object v7, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO:Landroidx/lifecycle/LiveData;

    .line 63
    .line 64
    invoke-direct {v6, v7, v1, v4}, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO00o;-><init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;Lcom/ninja/engine/oOo00OOO;)V

    .line 65
    .line 66
    .line 67
    iput-object p1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 68
    .line 69
    iput-object v1, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 70
    .line 71
    iput v3, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOo:I

    .line 72
    .line 73
    invoke-static {v5, v6, p0}, Lcom/ninja/engine/o0OoO0Oo;->OooO0oo(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-ne v3, v0, :cond_3

    .line 78
    .line 79
    return-object v0

    .line 80
    :cond_3
    move-object v3, p1

    .line 81
    :goto_0
    new-instance p1, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;

    .line 82
    .line 83
    iget-object v5, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO:Landroidx/lifecycle/LiveData;

    .line 84
    .line 85
    invoke-direct {p1, v5, v1}, Lcom/ninja/engine/oo00OOOO$OooO00o$OooO0O0;-><init>(Landroidx/lifecycle/LiveData;Lcom/ninja/engine/xb;)V

    .line 86
    .line 87
    .line 88
    iput-object v4, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 89
    .line 90
    iput-object v4, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 91
    .line 92
    iput v2, p0, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOo:I

    .line 93
    .line 94
    invoke-static {v3, p1, p0}, Lcom/ninja/engine/Nh;->OooO00o(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-ne p1, v0, :cond_4

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_4
    :goto_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 102
    .line 103
    return-object p1
.end method

.method public final OoooOoO(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/Ph;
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
            "Lcom/ninja/engine/Ph<",
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OOOO$OooO00o;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo00OOOO$OooO00o;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo00OOOO$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/Ph;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OOOO$OooO00o;->OoooOoO(Lcom/ninja/engine/Ph;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
