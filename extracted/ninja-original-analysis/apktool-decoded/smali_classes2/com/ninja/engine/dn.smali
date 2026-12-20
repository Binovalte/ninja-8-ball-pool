.class public final Lcom/ninja/engine/dn;
.super Lcom/ninja/engine/oooOOO0;
.source "SourceFile"


# instance fields
.field public final OooOo0o:Lcom/ninja/engine/oOo00OOO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00OOO<",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oooOOO0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/dn;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/dn;->o0000O(Ljava/lang/Throwable;)V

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
    iget-object p1, p0, Lcom/ninja/engine/dn;->OooOo0o:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    sget-object v0, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 4
    .line 5
    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1, v0}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
