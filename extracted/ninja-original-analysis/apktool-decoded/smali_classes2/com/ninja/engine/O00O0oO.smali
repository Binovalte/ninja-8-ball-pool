.class public final Lcom/ninja/engine/O00O0oO;
.super Lcom/ninja/engine/o0oOoo00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/o0oOoo00<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final OooOo0O:Lcom/ninja/engine/oOo00OOO;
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
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0Oo0OOO;Lcom/ninja/engine/oo0OO0oo;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0Oo0OOO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oo0OO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0OoO;",
            "Lcom/ninja/engine/o0Oo0OOO<",
            "TE;>;",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-",
            "Lcom/ninja/engine/Ph<",
            "-TE;>;-",
            "Lcom/ninja/engine/oOo00OOO<",
            "-",
            "Lcom/ninja/engine/hE;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/ninja/engine/o0oOoo00;-><init>(Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/o0Oo0OOO;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p3, p0, p0}, Lcom/ninja/engine/ooooOo;->OooO0OO(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/ninja/engine/O00O0oO;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public Oooo0o0()Lcom/ninja/engine/Vk;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/Vk<",
            "TE;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0oOoo00;->o000Oo0o()Lcom/ninja/engine/o0Oo0OOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/ninja/engine/o0Oo0OOO;->Oooo0o0()Lcom/ninja/engine/Vk;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/ninja/engine/oooOOO0O;->start()Z

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public o000O0o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O00O0oO;->OooOo0O:Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/ninja/engine/o0o00oOO;->OooO0OO(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oOo00OOO;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
