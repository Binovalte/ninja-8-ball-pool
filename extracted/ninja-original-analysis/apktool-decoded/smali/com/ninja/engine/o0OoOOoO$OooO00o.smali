.class public Lcom/ninja/engine/o0OoOOoO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/H6;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0OoOOoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/H6<",
        "[B",
        "Ljava/nio/ByteBuffer;",
        ">;"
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
.method public OooO0Oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooO0o0(Lcom/ninja/engine/B7;)Lcom/ninja/engine/G6;
    .locals 1
    .param p1    # Lcom/ninja/engine/B7;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/B7;",
            ")",
            "Lcom/ninja/engine/G6<",
            "[B",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/ninja/engine/o0OoOOoO;

    .line 2
    .line 3
    new-instance v0, Lcom/ninja/engine/o0OoOOoO$OooO00o$OooO00o;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OoOOoO$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/o0OoOOoO$OooO00o;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p1, v0}, Lcom/ninja/engine/o0OoOOoO;-><init>(Lcom/ninja/engine/o0OoOOoO$OooO0O0;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method
