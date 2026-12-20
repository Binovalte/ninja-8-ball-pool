.class public final Lcom/ninja/engine/Ip$OooO0OO;
.super Lcom/ninja/engine/kc;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Ip;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/OoO00$OooO0Oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OoO00$OooO0Oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/kc;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Ip$OooO0OO;->OooO00o:Lcom/ninja/engine/OoO00$OooO0Oo;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/o0O00OoO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO0OO;->OooO00o:Lcom/ninja/engine/OoO00$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    check-cast p1, Lcom/ninja/engine/Ip;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO0OO;->OooO00o:Lcom/ninja/engine/OoO00$OooO0Oo;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0Oo()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/Ip$OooO0OO;->OooO00o:Lcom/ninja/engine/OoO00$OooO0Oo;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o0O00OoO;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/Ip$OooO0OO;->OooO00o:Lcom/ninja/engine/OoO00$OooO0Oo;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/ninja/engine/OoO00$OooO0Oo;->OooO0OO:Lcom/ninja/engine/OoO00$OooO00o;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {}, Lcom/ninja/engine/Op;->OooO0o()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    sget-object v2, Lcom/ninja/engine/Ip;->OooOo0o:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 33
    .line 34
    invoke-static {v2, p1, p0, v1}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    .line 39
    .line 40
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectBuilderImpl<*>"

    .line 41
    .line 42
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method
