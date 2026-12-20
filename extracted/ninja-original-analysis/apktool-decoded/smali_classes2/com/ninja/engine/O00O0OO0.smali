.class public final Lcom/ninja/engine/O00O0OO0;
.super Lcom/ninja/engine/ooooOoOO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/ooooOoOO<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooOo0:Lcom/ninja/engine/oOo00OOO;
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
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/oO0o0O0;",
            "-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/ooooOoOO;-><init>(Lcom/ninja/engine/oO0OoO;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p2, p0, p0}, Lcom/ninja/engine/ooooOo;->OooO0OO(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/O00O0OO0;->OooOo0:Lcom/ninja/engine/oOo00OOO;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public o000O0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O00O0OO0;->OooOo0:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/ninja/engine/o0o00oOO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oOo00OOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
