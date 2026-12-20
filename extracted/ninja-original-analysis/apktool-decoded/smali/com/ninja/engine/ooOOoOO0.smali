.class public abstract Lcom/ninja/engine/ooOOoOO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Nx;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Nx<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final OooOOoo:I

.field public OooOo0:Lcom/ninja/engine/Ll;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOo00:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/high16 v0, -0x80000000

    .line 1
    invoke-direct {p0, v0, v0}, Lcom/ninja/engine/ooOOoOO0;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1, p2}, Lcom/ninja/engine/dF;->OooOo(II)Z

    move-result v0

    if-eqz v0, :cond_0

    iput p1, p0, Lcom/ninja/engine/ooOOoOO0;->OooOOoo:I

    iput p2, p0, Lcom/ninja/engine/ooOOoOO0;->OooOo00:I

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " and height: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public OooO0O0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooO0oo(Lcom/ninja/engine/Dt;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Dt;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public OooOO0o(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public OooOOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final OooOOOO(Lcom/ninja/engine/Ll;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Ll;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/ooOOoOO0;->OooOo0:Lcom/ninja/engine/Ll;

    .line 2
    .line 3
    return-void
.end method

.method public final OooOOo(Lcom/ninja/engine/Dt;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Dt;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooOOoOO0;->OooOOoo:I

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/ooOOoOO0;->OooOo00:I

    .line 4
    .line 5
    invoke-interface {p1, v0, v1}, Lcom/ninja/engine/Dt;->OooO0o0(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOOo0(Landroid/graphics/drawable/Drawable;)V
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public final OooOOoo()Lcom/ninja/engine/Ll;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOOoOO0;->OooOo0:Lcom/ninja/engine/Ll;

    .line 2
    .line 3
    return-object v0
.end method
