.class public abstract Lcom/ninja/engine/oO0Ooo;
.super Lcom/ninja/engine/OooOo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO0O0ooo;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oO0Ooo$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOo00:Lcom/ninja/engine/oO0Ooo$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oO0Ooo$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO0Ooo$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/oO0Ooo;->OooOo00:Lcom/ninja/engine/oO0Ooo$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oO0O0ooo;->OooO:Lcom/ninja/engine/oO0O0ooo$OooO0O0;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/ninja/engine/OooOo;-><init>(Lcom/ninja/engine/oO0OoO$OooO0OO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "*>;)",
            "Lcom/ninja/engine/oO0OoO;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0O0ooo$OooO00o;->OooO0OO(Lcom/ninja/engine/oO0O0ooo;Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public OooO0O0(Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lcom/ninja/engine/oO0OoO$OooO0O0;",
            ">(",
            "Lcom/ninja/engine/oO0OoO$OooO0OO<",
            "TE;>;)TE;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oO0O0ooo$OooO00o;->OooO0O0(Lcom/ninja/engine/oO0O0ooo;Lcom/ninja/engine/oO0OoO$OooO0OO;)Lcom/ninja/engine/oO0OoO$OooO0O0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
.end method

.method public o0000Oo(Lcom/ninja/engine/oO0OoO;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public o0000Oo0(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooO0000;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oO0Ooo;->o0000OOo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Runnable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public o0000OoO(I)Lcom/ninja/engine/oO0Ooo;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oOoOo0O;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/ninja/engine/o0O00O00;->OooO00o(I)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/O0O00O0;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/O0O00O0;-><init>(Lcom/ninja/engine/oO0Ooo;I)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public final o0000o0(Lcom/ninja/engine/oO0Ooo;)Lcom/ninja/engine/oO0Ooo;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0Ooo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOo00:Lcom/ninja/engine/oOO0OO0;
        message = "Operator \'+\' on two CoroutineDispatcher objects is meaningless. CoroutineDispatcher is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The dispatcher to the right of `+` just replaces the dispatcher to the left."
    .end annotation

    .line 1
    return-object p1
.end method

.method public final o00Oo0(Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
    .locals 1
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)",
            "Lcom/ninja/engine/oOo00OOO<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oOO;-><init>(Lcom/ninja/engine/oO0Ooo;Lcom/ninja/engine/oOo00OOO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final o00oO0o(Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "*>;)V"
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/ninja/engine/oOO;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/oOO;->OooOo0o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO00o(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x40

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Lcom/ninja/engine/oO0oooo0;->OooO0O0(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method
