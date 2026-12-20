.class public final Lcom/ninja/engine/Jw;
.super Lcom/ninja/engine/Oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Oo<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Oo;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oOo00OOO;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public oo0o0Oo(Ljava/lang/Throwable;)Z
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
