.class public final Lcom/ninja/engine/oo00O000$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00O000;->OooO0Oo(Lcom/ninja/engine/OOOOO0O;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oO<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n196#2:113\n197#2,2:115\n199#2:118\n1849#3:114\n1850#3:117\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n196#1:114\n196#1:117\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/OOOOO0O;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OOOOO0O;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00O000$OooO00o;->OooOOoo:Lcom/ninja/engine/OOOOO0O;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 7
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-",
            "Ljava/lang/Long;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOo0o:I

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
    iput v1, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOo0o:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/oo00O000$OooO00o;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOo0o:I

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
    iget-object p1, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Ljava/util/Iterator;

    .line 41
    .line 42
    iget-object v2, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v2, Lcom/ninja/engine/oo000oo0;

    .line 45
    .line 46
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    move-object p2, v2

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p2, p0, Lcom/ninja/engine/oo00O000$OooO00o;->OooOOoo:Lcom/ninja/engine/OOOOO0O;

    .line 63
    .line 64
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    move-object v6, p2

    .line 69
    move-object p2, p1

    .line 70
    move-object p1, v6

    .line 71
    :cond_3
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-eqz v2, :cond_4

    .line 76
    .line 77
    move-object v2, p1

    .line 78
    check-cast v2, Lcom/ninja/engine/oOOO0O00;

    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/ninja/engine/oOOO0O00;->OooO0O0()J

    .line 81
    .line 82
    .line 83
    move-result-wide v4

    .line 84
    invoke-static {v4, v5}, Lcom/ninja/engine/o0oOo000;->OooO0oO(J)Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    iput-object p2, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 89
    .line 90
    iput-object p1, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOoO:Ljava/lang/Object;

    .line 91
    .line 92
    iput v3, v0, Lcom/ninja/engine/oo00O000$OooO00o$OooO00o;->OooOo0o:I

    .line 93
    .line 94
    invoke-interface {p2, v2, v0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-ne v2, v1, :cond_3

    .line 99
    .line 100
    return-object v1

    .line 101
    :cond_4
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 102
    .line 103
    return-object p1
.end method
