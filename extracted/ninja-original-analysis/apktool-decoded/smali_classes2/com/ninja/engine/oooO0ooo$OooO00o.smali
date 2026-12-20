.class public final Lcom/ninja/engine/oooO0ooo$OooO00o;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2"
    f = "Interruptible.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oooO0ooo;->OooO0O0(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Zw;",
        "Lcom/ninja/engine/oo0OO0oo<",
        "Lcom/ninja/engine/oO0o0O0;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-TT;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO0:Lcom/ninja/engine/oo0OO00o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00o<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00o<",
            "+TT;>;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/oooO0ooo$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oooO0ooo$OooO00o;->OooOoO0:Lcom/ninja/engine/oo0OO00o;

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
    new-instance v0, Lcom/ninja/engine/oooO0ooo$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/oooO0ooo$OooO00o;->OooOoO0:Lcom/ninja/engine/oo0OO00o;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lcom/ninja/engine/oooO0ooo$OooO00o;-><init>(Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oOo00OOO;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/ninja/engine/oooO0ooo$OooO00o;->OooOo:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0o0O0;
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
            "Lcom/ninja/engine/oO0o0O0;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oooO0ooo$OooO00o;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oooO0ooo$OooO00o;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/oooO0ooo$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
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
    iget v0, p0, Lcom/ninja/engine/oooO0ooo$OooO00o;->OooOo0o:I

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/oooO0ooo$OooO00o;->OooOo:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lcom/ninja/engine/oO0o0O0;

    .line 14
    .line 15
    invoke-interface {p1}, Lcom/ninja/engine/oO0o0O0;->o000oOoO()Lcom/ninja/engine/oO0OoO;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/ninja/engine/oooO0ooo$OooO00o;->OooOoO0:Lcom/ninja/engine/oo0OO00o;

    .line 20
    .line 21
    invoke-static {p1, v0}, Lcom/ninja/engine/oooO0ooo;->OooO00o(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO00o;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method public bridge synthetic Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/oO0o0O0;

    .line 2
    .line 3
    check-cast p2, Lcom/ninja/engine/oOo00OOO;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oooO0ooo$OooO00o;->Oooo(Lcom/ninja/engine/oO0o0O0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
