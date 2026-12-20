.class public final Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo000oo0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00OO0o$OooO0O0;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo000oo0;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n21#2:223\n35#2:224\n22#2:225\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo000oo0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo000oo0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oo000oo0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final OooO00o(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    invoke-static {v0}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oo000oo0;

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    const-string v2, "R"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooOoO0(ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    instance-of v1, p1, Ljava/lang/Object;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    invoke-static {p1}, Lcom/ninja/engine/ooOoO000;->OooO0o0(I)V

    .line 35
    .line 36
    .line 37
    :cond_0
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 38
    .line 39
    return-object p1
.end method

.method public final OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 5
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;

    .line 7
    .line 8
    iget v1, v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;->OooOo0o:I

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
    iput v1, v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;->OooOo0o:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0;Lcom/ninja/engine/oOo00OOO;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;->OooOo0O:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iget v2, v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;->OooOo0o:I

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
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1

    .line 50
    :cond_2
    invoke-static {p2}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0;->OooOOoo:Lcom/ninja/engine/oo000oo0;

    .line 54
    .line 55
    const/4 v2, 0x3

    .line 56
    const-string v4, "R"

    .line 57
    .line 58
    invoke-static {v2, v4}, Lcom/ninja/engine/ooooo0;->OooOoO0(ILjava/lang/String;)V

    .line 59
    .line 60
    .line 61
    instance-of v2, p1, Ljava/lang/Object;

    .line 62
    .line 63
    if-eqz v2, :cond_3

    .line 64
    .line 65
    iput v3, v0, Lcom/ninja/engine/oo00OO0o$OooO0O0$OooO0O0$OooO00o;->OooOo0o:I

    .line 66
    .line 67
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/oo000oo0;->OooO0Oo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 75
    .line 76
    return-object p1
.end method
