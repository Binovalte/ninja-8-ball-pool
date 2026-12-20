.class public final Lcom/ninja/engine/M;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final OooO00o(ILcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;)Lcom/ninja/engine/K;
    .locals 1
    .param p1    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OOOo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(I",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TK;-TV;",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TK;+TV;>;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Ljava/lang/Boolean;",
            "-TK;-TV;-TV;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Lcom/ninja/engine/K<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    const-string v0, "sizeOf"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "create"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onEntryRemoved"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/ninja/engine/M$OooO0Oo;

    .line 17
    .line 18
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/ninja/engine/M$OooO0Oo;-><init>(ILcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static synthetic OooO0O0(ILcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;ILjava/lang/Object;)Lcom/ninja/engine/K;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/ninja/engine/M$OooO00o;->OooOo00:Lcom/ninja/engine/M$OooO00o;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x4

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    sget-object p2, Lcom/ninja/engine/M$OooO0O0;->OooOo00:Lcom/ninja/engine/M$OooO0O0;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x8

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    sget-object p3, Lcom/ninja/engine/M$OooO0OO;->OooOo00:Lcom/ninja/engine/M$OooO0OO;

    .line 18
    .line 19
    :cond_2
    const-string p4, "sizeOf"

    .line 20
    .line 21
    invoke-static {p1, p4}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p4, "create"

    .line 25
    .line 26
    invoke-static {p2, p4}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string p4, "onEntryRemoved"

    .line 30
    .line 31
    invoke-static {p3, p4}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance p4, Lcom/ninja/engine/M$OooO0Oo;

    .line 35
    .line 36
    invoke-direct {p4, p0, p1, p2, p3}, Lcom/ninja/engine/M$OooO0Oo;-><init>(ILcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;)V

    .line 37
    .line 38
    .line 39
    return-object p4
.end method
