.class public final Lcom/ninja/engine/oo00O0oO$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oO;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00O0oO;->OooO0oO(Lcom/ninja/engine/oo000oO;I)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oO<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,112:1\n53#2,3:113\n66#2,4:116\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo000oO;

.field public final synthetic OooOo00:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oO;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00O0oO$OooO0oo;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/oo00O0oO$OooO0oo;->OooOo00:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 6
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
            "-TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;->OooOo0o:I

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
    iput v1, v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;->OooOo0o:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;-><init>(Lcom/ninja/engine/oo00O0oO$OooO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;->OooOo0o:I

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
    iget-object p1, v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/ninja/engine/OooOOOo; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :catch_0
    move-exception p2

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
    new-instance p2, Lcom/ninja/engine/gl$OooO0o;

    .line 60
    .line 61
    invoke-direct {p2}, Lcom/ninja/engine/gl$OooO0o;-><init>()V

    .line 62
    .line 63
    .line 64
    :try_start_1
    iget-object v2, p0, Lcom/ninja/engine/oo00O0oO$OooO0oo;->OooOOoo:Lcom/ninja/engine/oo000oO;

    .line 65
    .line 66
    new-instance v4, Lcom/ninja/engine/oo00O0oO$OooO;

    .line 67
    .line 68
    iget v5, p0, Lcom/ninja/engine/oo00O0oO$OooO0oo;->OooOo00:I

    .line 69
    .line 70
    invoke-direct {v4, p2, v5, p1}, Lcom/ninja/engine/oo00O0oO$OooO;-><init>(Lcom/ninja/engine/gl$OooO0o;ILcom/ninja/engine/oo000oo0;)V

    .line 71
    .line 72
    .line 73
    iput-object p1, v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 74
    .line 75
    iput v3, v0, Lcom/ninja/engine/oo00O0oO$OooO0oo$OooO00o;->OooOo0o:I

    .line 76
    .line 77
    invoke-interface {v2, v4, v0}, Lcom/ninja/engine/oo000oO;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1
    :try_end_1
    .catch Lcom/ninja/engine/OooOOOo; {:try_start_1 .. :try_end_1} :catch_0

    .line 81
    if-ne p1, v1, :cond_3

    .line 82
    .line 83
    return-object v1

    .line 84
    :goto_1
    invoke-static {p2, p1}, Lcom/ninja/engine/oo00;->OooO0O0(Lcom/ninja/engine/OooOOOo;Lcom/ninja/engine/oo000oo0;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    :goto_2
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 88
    .line 89
    return-object p1
.end method
