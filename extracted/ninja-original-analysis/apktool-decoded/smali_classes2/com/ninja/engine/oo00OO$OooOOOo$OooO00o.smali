.class public final Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOO00;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1"
    f = "Zip.kt"
    i = {}
    l = {
        0x14d
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO$OooOOOo;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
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
        "-TR;>;[",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransformUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,332:1\n221#2,8:333\n*E\n"
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO:Lcom/ninja/engine/ooo00000;

.field public synthetic OooOoO0:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/ooo00000;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOoO:Lcom/ninja/engine/ooo00000;

    .line 2
    .line 3
    const/4 p2, 0x3

    .line 4
    invoke-direct {p0, p2, p1}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOo0o(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 2
    .line 3
    check-cast p2, [Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, Lcom/ninja/engine/oOo00OOO;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->Oooo(Lcom/ninja/engine/oo000oo0;[Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final Oooo(Lcom/ninja/engine/oo000oo0;[Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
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
            "-TR;>;[",
            "Ljava/lang/Object;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOoO:Lcom/ninja/engine/ooo00000;

    .line 4
    .line 5
    invoke-direct {v0, p3, v1}, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;-><init>(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/ooo00000;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOo:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p2, v0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11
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
    iget v1, p0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOo0o:I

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
    iget-object p1, p0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOo:Ljava/lang/Object;

    .line 28
    .line 29
    move-object v4, p1

    .line 30
    check-cast v4, Lcom/ninja/engine/oo000oo0;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOoO0:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, [Ljava/lang/Object;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOoO:Lcom/ninja/engine/ooo00000;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    aget-object v5, p1, v1

    .line 40
    .line 41
    aget-object v6, p1, v2

    .line 42
    .line 43
    const/4 v1, 0x2

    .line 44
    aget-object v7, p1, v1

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    aget-object v8, p1, v1

    .line 48
    .line 49
    const/4 v1, 0x4

    .line 50
    aget-object v9, p1, v1

    .line 51
    .line 52
    iput v2, p0, Lcom/ninja/engine/oo00OO$OooOOOo$OooO00o;->OooOo0o:I

    .line 53
    .line 54
    const/4 p1, 0x6

    .line 55
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 56
    .line 57
    .line 58
    move-object v10, p0

    .line 59
    invoke-interface/range {v3 .. v10}, Lcom/ninja/engine/ooo00000;->Ooooooo(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const/4 v1, 0x7

    .line 64
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 65
    .line 66
    .line 67
    if-ne p1, v0, :cond_2

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_2
    :goto_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 71
    .line 72
    return-object p1
.end method
