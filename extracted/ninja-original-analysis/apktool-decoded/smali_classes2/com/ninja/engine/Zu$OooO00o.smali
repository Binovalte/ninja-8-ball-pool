.class public final Lcom/ninja/engine/Zu$OooO00o;
.super Lcom/ninja/engine/Zw;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO0oo;


# annotations
.annotation runtime Lcom/ninja/engine/oO0oooO0;
    c = "kotlinx.coroutines.flow.StartedLazily$command$1"
    f = "SharingStarted.kt"
    i = {}
    l = {
        0x9b
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/Zu;->OooO00o(Lcom/ninja/engine/fv;)Lcom/ninja/engine/oo000oO;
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
        "-",
        "Lcom/ninja/engine/qr;",
        ">;",
        "Lcom/ninja/engine/oOo00OOO<",
        "-",
        "Lcom/ninja/engine/hE;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public synthetic OooOo:Ljava/lang/Object;

.field public OooOo0o:I

.field public final synthetic OooOoO0:Lcom/ninja/engine/fv;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/fv<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/fv;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/fv<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/Zu$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Zu$OooO00o;->OooOoO0:Lcom/ninja/engine/fv;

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
    new-instance v0, Lcom/ninja/engine/Zu$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Zu$OooO00o;->OooOoO0:Lcom/ninja/engine/fv;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, Lcom/ninja/engine/Zu$OooO00o;-><init>(Lcom/ninja/engine/fv;Lcom/ninja/engine/oOo00OOO;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/ninja/engine/Zu$OooO00o;->OooOo:Ljava/lang/Object;

    .line 9
    .line 10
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
            "-",
            "Lcom/ninja/engine/qr;",
            ">;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Zu$OooO00o;->OooOooo(Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/Zu$OooO00o;

    .line 6
    .line 7
    sget-object p2, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Zu$OooO00o;->Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5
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
    iget v1, p0, Lcom/ninja/engine/Zu$OooO00o;->OooOo0o:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-eq v1, v2, :cond_0

    .line 11
    .line 12
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_0
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/ninja/engine/Zu$OooO00o;->OooOo:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/ninja/engine/oo000oo0;

    .line 30
    .line 31
    new-instance v1, Lcom/ninja/engine/gl$OooO00o;

    .line 32
    .line 33
    invoke-direct {v1}, Lcom/ninja/engine/gl$OooO00o;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/ninja/engine/Zu$OooO00o;->OooOoO0:Lcom/ninja/engine/fv;

    .line 37
    .line 38
    new-instance v4, Lcom/ninja/engine/Zu$OooO00o$OooO00o;

    .line 39
    .line 40
    invoke-direct {v4, v1, p1}, Lcom/ninja/engine/Zu$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/gl$OooO00o;Lcom/ninja/engine/oo000oo0;)V

    .line 41
    .line 42
    .line 43
    iput v2, p0, Lcom/ninja/engine/Zu$OooO00o;->OooOo0o:I

    .line 44
    .line 45
    invoke-interface {v3, v4, p0}, Lcom/ninja/engine/kr;->OooO00o(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    :goto_0
    new-instance p1, Lcom/ninja/engine/O000000O;

    .line 53
    .line 54
    invoke-direct {p1}, Lcom/ninja/engine/O000000O;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p1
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
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/Zu$OooO00o;->Oooo(Lcom/ninja/engine/oo000oo0;Lcom/ninja/engine/oOo00OOO;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
