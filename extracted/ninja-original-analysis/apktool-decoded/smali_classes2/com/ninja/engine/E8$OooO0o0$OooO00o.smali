.class public final Lcom/ninja/engine/E8$OooO0o0$OooO00o;
.super Lcom/ninja/engine/kc;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/E8$OooO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o0O00OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Lcom/ninja/engine/E8$OooO0o0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/E8$OooO0o0;Lcom/ninja/engine/o0O00OoO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/E8$OooO0o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/E8$OooO0o0$OooO00o;->OooO0O0:Lcom/ninja/engine/E8$OooO0o0;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/kc;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/E8$OooO0o0$OooO00o;->OooO00o:Lcom/ninja/engine/o0O00OoO;

    .line 7
    .line 8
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
    iget-object v0, p0, Lcom/ninja/engine/E8$OooO0o0$OooO00o;->OooO00o:Lcom/ninja/engine/o0O00OoO;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/E8$OooO0o0$OooO00o;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/o0O00OoO;->OooO0oo()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0Oo()Lcom/ninja/engine/oOOooOOO;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/ninja/engine/E8$OooO0o0$OooO00o;->OooO00o()Lcom/ninja/engine/o0O00OoO;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    check-cast p1, Lcom/ninja/engine/E8;

    .line 23
    .line 24
    sget-object v1, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 25
    .line 26
    invoke-static {v1, p1, p0, v0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    return-object p1

    .line 31
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    .line 32
    .line 33
    const-string v0, "null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl"

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1
.end method
