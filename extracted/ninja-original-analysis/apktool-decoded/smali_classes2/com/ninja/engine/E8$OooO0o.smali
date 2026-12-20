.class public final Lcom/ninja/engine/E8$OooO0o;
.super Lcom/ninja/engine/o0O00OoO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/E8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0O00OoO<",
        "Lcom/ninja/engine/E8;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/E8$OooO0Oo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/E8$OooO0Oo;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/E8$OooO0Oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0O00OoO;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/E8$OooO0o;->OooO0O0:Lcom/ninja/engine/E8$OooO0Oo;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/E8;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/E8$OooO0o;->OooOO0O(Lcom/ninja/engine/E8;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic OooO0Oo(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/E8;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/E8$OooO0o;->OooOO0(Lcom/ninja/engine/E8;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/E8;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/E8;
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
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0Oo()Lcom/ninja/engine/oOOooOOO;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/E8$OooO0o;->OooO0O0:Lcom/ninja/engine/E8$OooO0Oo;

    .line 9
    .line 10
    :goto_0
    sget-object v0, Lcom/ninja/engine/E8;->OooOOoo:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 11
    .line 12
    invoke-static {v0, p1, p0, p2}, Lcom/ninja/engine/Oooo0o;->OooO00o(Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public OooOO0O(Lcom/ninja/engine/E8;)Ljava/lang/Object;
    .locals 0
    .param p1    # Lcom/ninja/engine/E8;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/E8$OooO0o;->OooO0O0:Lcom/ninja/engine/E8$OooO0Oo;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/OOo;->o0000OO0()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, Lcom/ninja/engine/F8;->OooO0oo()Lcom/ninja/engine/dx;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    return-object p1
.end method
