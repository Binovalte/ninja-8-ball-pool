.class public final Lcom/ninja/engine/o0oo00O0;
.super Lcom/ninja/engine/oooOO00;
.source "SourceFile"


# instance fields
.field public final OooOo0o:Lcom/ninja/engine/o0o00o0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o0o00o0<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o00o0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0o00o0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0o00o0<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oooOO00;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0oo00O0;->OooOo0o:Lcom/ninja/engine/o0o00o0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0oo00O0;->o0000O(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method

.method public o0000O(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0oo00O0;->OooOo0o:Lcom/ninja/engine/o0o00o0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0;->o0000OO0()Lcom/ninja/engine/oooOOO0O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0o00o0;->OooOoO0(Lcom/ninja/engine/oooO;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Lcom/ninja/engine/o0o00o0;->Oooo00o(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
