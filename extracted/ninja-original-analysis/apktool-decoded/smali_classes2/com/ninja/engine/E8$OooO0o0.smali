.class public final Lcom/ninja/engine/E8$OooO0o0;
.super Lcom/ninja/engine/o0O00OO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/E8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o0"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/E8$OooO0o0$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/E8;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0OO:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/E8;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/E8;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O00OO;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/E8$OooO0o0;->OooO0O0:Lcom/ninja/engine/E8;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/E8$OooO0o0;->OooO0OO:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/o0O00OoO;Ljava/lang/Object;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o0O00OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0Oo()Lcom/ninja/engine/oOOooOOO;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/E8$OooO0o0;->OooO0OO:Ljava/lang/Object;

    .line 9
    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0OO()Lcom/ninja/engine/oOOooOOO;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    new-instance v0, Lcom/ninja/engine/oOOooOOO;

    .line 18
    .line 19
    invoke-direct {v0, p2}, Lcom/ninja/engine/oOOooOOO;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    move-object p2, v0

    .line 23
    :goto_0
    iget-object v0, p0, Lcom/ninja/engine/E8$OooO0o0;->OooO0O0:Lcom/ninja/engine/E8;

    .line 24
    .line 25
    sget-object v1, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 26
    .line 27
    invoke-static {v1, v0, p1, p2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public OooO0OO(Lcom/ninja/engine/o0O00OoO;)Ljava/lang/Object;
    .locals 3
    .param p1    # Lcom/ninja/engine/o0O00OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0O00OoO<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/E8$OooO0o0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/E8$OooO0o0$OooO00o;-><init>(Lcom/ninja/engine/E8$OooO0o0;Lcom/ninja/engine/o0O00OoO;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/E8$OooO0o0;->OooO0O0:Lcom/ninja/engine/E8;

    .line 7
    .line 8
    sget-object v1, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 9
    .line 10
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0Oo()Lcom/ninja/engine/oOOooOOO;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v1, p1, v2, v0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0o()Lcom/ninja/engine/dx;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/E8$OooO0o0;->OooO0O0:Lcom/ninja/engine/E8;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lcom/ninja/engine/E8$OooO0o0$OooO00o;->OooO0OO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method
