.class public final Lcom/ninja/engine/oo00OO0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO0;->OooO0O0(Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oo0<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,141:1\n107#2,5:142\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo0OO0oo;

.field public final synthetic OooOo00:Lcom/ninja/engine/gl$OooO0oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/gl$OooO0oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OO0$OooO0O0;->OooOo00:Lcom/ninja/engine/gl$OooO0oo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 4
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOo:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOo:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/oo00OO0$OooO0O0;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOo0o:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOo:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Lcom/ninja/engine/oo00OO0$OooO0O0;

    .line 43
    .line 44
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p1

    .line 56
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p2, p0, Lcom/ninja/engine/oo00OO0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oo0OO0oo;

    .line 60
    .line 61
    iput-object p0, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 62
    .line 63
    iput-object p1, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 64
    .line 65
    iput v3, v0, Lcom/ninja/engine/oo00OO0$OooO0O0$OooO00o;->OooOo:I

    .line 66
    .line 67
    const/4 v2, 0x6

    .line 68
    invoke-static {v2}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    const/4 v0, 0x7

    .line 76
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 77
    .line 78
    .line 79
    if-ne p2, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    move-object v0, p0

    .line 83
    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    if-nez p2, :cond_4

    .line 90
    .line 91
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_4
    iget-object p2, v0, Lcom/ninja/engine/oo00OO0$OooO0O0;->OooOo00:Lcom/ninja/engine/gl$OooO0oo;

    .line 95
    .line 96
    iput-object p1, p2, Lcom/ninja/engine/gl$OooO0oo;->OooOOoo:Ljava/lang/Object;

    .line 97
    .line 98
    new-instance p1, Lcom/ninja/engine/OooOOOo;

    .line 99
    .line 100
    invoke-direct {p1, v0}, Lcom/ninja/engine/OooOOOo;-><init>(Lcom/ninja/engine/oo000oo0;)V

    .line 101
    .line 102
    .line 103
    throw p1
.end method
