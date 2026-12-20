.class public abstract Lcom/ninja/engine/o000o00O;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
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
.method public abstract OooO00o()Lcom/ninja/engine/o000OooO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/o000OooO<",
            "TI;*>;"
        }
    .end annotation
.end method

.method public OooO0O0(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/ninja/engine/o000o00O;->OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/o000Oo0o;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public abstract OooO0OO(Ljava/lang/Object;Lcom/ninja/engine/o000Oo0o;)V
    .param p1    # Ljava/lang/Object;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o000Oo0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;",
            "Lcom/ninja/engine/o000Oo0o;",
            ")V"
        }
    .end annotation
.end method

.method public abstract OooO0Oo()V
    .annotation build Lcom/ninja/engine/t0;
    .end annotation
.end method
