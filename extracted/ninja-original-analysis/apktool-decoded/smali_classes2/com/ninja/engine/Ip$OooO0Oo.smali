.class public final Lcom/ninja/engine/Ip$OooO0Oo;
.super Lcom/ninja/engine/oooOO00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Ip;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0Oo"
.end annotation


# instance fields
.field public final synthetic OooOo0o:Lcom/ninja/engine/Ip;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Ip<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Ip;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Ip$OooO0Oo;->OooOo0o:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/oooOO00;-><init>()V

    .line 4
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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/Ip$OooO0Oo;->o0000O(Ljava/lang/Throwable;)V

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
    iget-object p1, p0, Lcom/ninja/engine/Ip$OooO0Oo;->OooOo0o:Lcom/ninja/engine/Ip;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/Ip;->OooOooo()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/Ip$OooO0Oo;->OooOo0o:Lcom/ninja/engine/Ip;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0;->o0000OO0()Lcom/ninja/engine/oooOOO0O;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/ninja/engine/oooOOO0O;->OoooO0O()Ljava/util/concurrent/CancellationException;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Ip;->OooooO0(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
