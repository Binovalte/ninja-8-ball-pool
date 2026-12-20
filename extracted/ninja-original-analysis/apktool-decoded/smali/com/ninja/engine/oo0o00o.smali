.class public Lcom/ninja/engine/oo0o00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Jm;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Jm<",
        "Lcom/ninja/engine/oo0o00O0;",
        "[B>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/vm;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 0
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "Lcom/ninja/engine/oo0o00O0;",
            ">;",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/vm<",
            "[B>;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o00O0;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/oo0o00O0;->OooO0o()Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lcom/ninja/engine/o0oOoOoo;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/ninja/engine/o0OoOo;->OooO0o0(Ljava/nio/ByteBuffer;)[B

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {p2, p1}, Lcom/ninja/engine/o0oOoOoo;-><init>([B)V

    .line 18
    .line 19
    .line 20
    return-object p2
.end method
