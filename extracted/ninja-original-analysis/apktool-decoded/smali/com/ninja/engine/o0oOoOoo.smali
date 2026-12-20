.class public Lcom/ninja/engine/o0oOoOoo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/vm;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/vm<",
        "[B>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:[B


# direct methods
.method public constructor <init>([B)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, [B

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/o0oOoOoo;->OooOOoo:[B

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOoOoo;->OooOOoo:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public OooO0OO()Ljava/lang/Class;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "[B>;"
        }
    .end annotation

    .line 1
    const-class v0, [B

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()[B
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0oOoOoo;->OooOOoo:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0oOoOoo;->OooO0Oo()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
