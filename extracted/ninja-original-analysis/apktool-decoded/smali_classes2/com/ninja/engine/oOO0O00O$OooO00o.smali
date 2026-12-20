.class public final Lcom/ninja/engine/oOO0O00O$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOO0O00O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,147:1\n314#2,11:148\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n*L\n30#1:148,11\n*E\n"
.end annotation


# direct methods
.method public static OooO00o(Lcom/ninja/engine/oOO0O00O;JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p0    # Lcom/ninja/engine/oOO0O00O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Deprecated without replacement as an internal method never intended for public use"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOO0O00O;",
            "J",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-gtz v2, :cond_0

    .line 6
    .line 7
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0o00o0;

    .line 11
    .line 12
    invoke-static {p3}, Lcom/ninja/engine/ooooOo;->OooO0o0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v0, v1, v2}, Lcom/ninja/engine/o0o00o0;-><init>(Lcom/ninja/engine/oOo00OOO;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OoooO()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p0, p1, p2, v0}, Lcom/ninja/engine/oOO0O00O;->o0000(JLcom/ninja/engine/o0o00o00;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/ninja/engine/o0o00o0;->OooOoO()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-ne p0, p1, :cond_1

    .line 35
    .line 36
    invoke-static {p3}, Lcom/ninja/engine/oOo000OO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-static {}, Lcom/ninja/engine/ooooOo;->OooOO0o()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p0, p1, :cond_2

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    sget-object p0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 47
    .line 48
    return-object p0
.end method

.method public static OooO0O0(Lcom/ninja/engine/oOO0O00O;JLjava/lang/Runnable;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oOOO0OO0;
    .locals 0
    .param p0    # Lcom/ninja/engine/oOO0O00O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oOO00OO;->OooO00o()Lcom/ninja/engine/oOO0O00O;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0, p1, p2, p3, p4}, Lcom/ninja/engine/oOO0O00O;->oo0o0Oo(JLjava/lang/Runnable;Lcom/ninja/engine/oO0OoO;)Lcom/ninja/engine/oOOO0OO0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
