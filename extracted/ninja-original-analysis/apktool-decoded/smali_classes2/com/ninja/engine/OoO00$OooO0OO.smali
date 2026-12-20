.class public abstract Lcom/ninja/engine/OoO00$OooO0OO;
.super Lcom/ninja/engine/o0O00OoO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/ui;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OoO00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "OooO0OO"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0O00OoO<",
        "Lcom/ninja/engine/OoO00;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public OooO0OO:Lcom/ninja/engine/OoO00;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OoO00;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O00OoO;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/OoO00$OooO0OO;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/OoO00;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/OoO00$OooO0OO;->OooOO0(Lcom/ninja/engine/OoO00;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/OoO00;Ljava/lang/Object;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/OoO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p2, 0x0

    .line 6
    :goto_0
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0OO;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/OoO00$OooO0OO;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 12
    .line 13
    :goto_1
    if-eqz v0, :cond_2

    .line 14
    .line 15
    sget-object v1, Lcom/ninja/engine/OoO00;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 16
    .line 17
    invoke-static {v1, p1, p0, v0}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_2

    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lcom/ninja/engine/OoO00$OooO0OO;->OooO0O0:Lcom/ninja/engine/OoO00;

    .line 26
    .line 27
    iget-object p2, p0, Lcom/ninja/engine/OoO00$OooO0OO;->OooO0OO:Lcom/ninja/engine/OoO00;

    .line 28
    .line 29
    invoke-static {p2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1, p2}, Lcom/ninja/engine/OoO00;->o0ooOO0(Lcom/ninja/engine/OoO00;Lcom/ninja/engine/OoO00;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method
