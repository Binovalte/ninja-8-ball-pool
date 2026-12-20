.class public final Lcom/ninja/engine/oo00O0o$OooO0o0;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOOo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3"
    f = "Errors.kt"
    i = {}
    l = {
        0x5f
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo00O0o;->OooO0o0(Lcom/ninja/engine/oo000oO;JLcom/ninja/engine/oo0OO0oo;)Lcom/ninja/engine/oo000oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OOOo<",
        "Lcom/ninja/engine/oo000oo0<",
        "-TT;>;",
        "Ljava/lang/Throwable;",
        "Ljava/lang/Long;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO:J

.field public synthetic OooOoO0:J

.field public final synthetic OooOoOO:Lcom/ninja/engine/oo0OO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "Ljava/lang/Throwable;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JLcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Ljava/lang/Throwable;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oo00O0o$OooO0o0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoO:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoOO:Lcom/ninja/engine/oo0OO0oo;

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1, p4}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final Oooo(Lcom/ninja/engine/oo000oo0;Ljava/lang/Throwable;JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lcom/ninja/engine/oo000oo0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p5    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo000oo0<",
            "-TT;>;",
            "Ljava/lang/Throwable;",
            "J",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/oo00O0o$OooO0o0;

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoO:J

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoOO:Lcom/ninja/engine/oo0OO0oo;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, v2, p5}, Lcom/ninja/engine/oo00O0o$OooO0o0;-><init>(JLcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oOo00OOO;)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p1, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOo:Ljava/lang/Object;

    .line 11
    .line 12
    iput-wide p3, p1, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoO0:J

    .line 13
    .line 14
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oo00O0o$OooO0o0;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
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
    iget v1, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOo0o:I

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
    iget-object p1, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOo:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Ljava/lang/Throwable;

    .line 30
    .line 31
    iget-wide v3, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoO0:J

    .line 32
    .line 33
    iget-wide v5, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoO:J

    .line 34
    .line 35
    cmp-long v1, v3, v5

    .line 36
    .line 37
    if-gez v1, :cond_3

    .line 38
    .line 39
    iget-object v1, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOoOO:Lcom/ninja/engine/oo0OO0oo;

    .line 40
    .line 41
    iput v2, p0, Lcom/ninja/engine/oo00O0o$OooO0o0;->OooOo0o:I

    .line 42
    .line 43
    invoke-interface {v1, p1, p0}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_2

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const/4 v2, 0x0

    .line 60
    :goto_1
    invoke-static {v2}, Lcom/ninja/engine/o0oOo000;->OooO00o(Z)Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1
.end method

.method public bridge synthetic Oooo0o0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, Lcom/ninja/engine/oo000oo0;

    .line 3
    .line 4
    move-object v2, p2

    .line 5
    check-cast v2, Ljava/lang/Throwable;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    move-object v5, p4

    .line 14
    check-cast v5, Lcom/ninja/engine/oOo00OOO;

    .line 15
    .line 16
    move-object v0, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/oo00O0o$OooO0o0;->Oooo(Lcom/ninja/engine/oo000oo0;Ljava/lang/Throwable;JLcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
