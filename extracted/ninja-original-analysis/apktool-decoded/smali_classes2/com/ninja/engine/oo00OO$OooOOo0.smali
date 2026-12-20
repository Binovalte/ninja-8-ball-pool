.class public final Lcom/ninja/engine/oo00OO$OooOOo0;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$6"
    f = "Zip.kt"
    i = {}
    l = {
        0xfb
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO;->OooOOO0([Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/oo000oo0<",
        "-TR;>;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6\n*L\n1#1,332:1\n*E\n"
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO:Lcom/ninja/engine/oo0OOO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOO00<",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;[TT;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooOoO0:[Lcom/ninja/engine/oo000oO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/ninja/engine/oo000oO<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/oo000oO<",
            "+TT;>;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;-[TT;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00OO$OooOOo0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO0:[Lcom/ninja/engine/oo000oO;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO:Lcom/ninja/engine/oo0OOO00;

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
    new-instance v0, Lcom/ninja/engine/oo00OO$OooOOo0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO0:[Lcom/ninja/engine/oo000oO;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO:Lcom/ninja/engine/oo0OOO00;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lcom/ninja/engine/oo00OO$OooOOo0;-><init>([Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOo:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final Oooo(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/oo000oo0;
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
            "Lcom/ninja/engine/oo000oo0<",
            "-TR;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo00OO$OooOOo0;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo00OO$OooOOo0;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOo0o:I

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
    iget-object p1, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOo:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO0:[Lcom/ninja/engine/oo000oO;

    .line 32
    .line 33
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 34
    .line 35
    .line 36
    new-instance v3, Lcom/ninja/engine/oo00OO$OooOOo0$OooO00o;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO0:[Lcom/ninja/engine/oo000oO;

    .line 39
    .line 40
    invoke-direct {v3, v4}, Lcom/ninja/engine/oo00OO$OooOOo0$OooO00o;-><init>([Lcom/ninja/engine/oo000oO;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 44
    .line 45
    .line 46
    new-instance v4, Lcom/ninja/engine/oo00OO$OooOOo0$OooO0O0;

    .line 47
    .line 48
    iget-object v5, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO:Lcom/ninja/engine/oo0OOO00;

    .line 49
    .line 50
    const/4 v6, 0x0

    .line 51
    invoke-direct {v4, v5, v6}, Lcom/ninja/engine/oo00OO$OooOOo0$OooO0O0;-><init>(Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 52
    .line 53
    .line 54
    iput v2, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOo0o:I

    .line 55
    .line 56
    invoke-static {p1, v1, v3, v4, p0}, Lcom/ninja/engine/oO000oO0;->OooO00o(Lcom/ninja/engine/oo000oo0;[Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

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
.end method

.method public final OoooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOo:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO0:[Lcom/ninja/engine/oo000oO;

    .line 6
    .line 7
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/ninja/engine/oo00OO$OooOOo0$OooO00o;

    .line 11
    .line 12
    iget-object v2, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO0:[Lcom/ninja/engine/oo000oO;

    .line 13
    .line 14
    invoke-direct {v1, v2}, Lcom/ninja/engine/oo00OO$OooOOo0$OooO00o;-><init>([Lcom/ninja/engine/oo000oO;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/ninja/engine/ooooo0;->OooOo0o()V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lcom/ninja/engine/oo00OO$OooOOo0$OooO0O0;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/ninja/engine/oo00OO$OooOOo0;->OooOoO:Lcom/ninja/engine/oo0OOO00;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-direct {v2, v3, v4}, Lcom/ninja/engine/oo00OO$OooOOo0$OooO0O0;-><init>(Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)V

    .line 26
    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    invoke-static {v3}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1, v0, v1, v2, p0}, Lcom/ninja/engine/oO000oO0;->OooO00o(Lcom/ninja/engine/oo000oo0;[Lcom/ninja/engine/oo000oO;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OOO00;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 37
    .line 38
    .line 39
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 40
    .line 41
    return-object p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo00OO$OooOOo0;->Oooo(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
