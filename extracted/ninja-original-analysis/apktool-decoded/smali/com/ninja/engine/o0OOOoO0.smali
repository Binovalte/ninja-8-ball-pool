.class public Lcom/ninja/engine/o0OOOoO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/vm;
.implements Lcom/ninja/engine/ooOo0o;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/vm<",
        "Landroid/graphics/Bitmap;",
        ">;",
        "Lcom/ninja/engine/ooOo0o;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Landroid/graphics/Bitmap;

.field public final OooOo00:Lcom/ninja/engine/o0OOOo0;


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)V
    .locals 1
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0OOOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Bitmap must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroid/graphics/Bitmap;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/o0OOOoO0;->OooOOoo:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    const-string p1, "BitmapPool must not be null"

    .line 15
    .line 16
    invoke-static {p2, p1}, Lcom/ninja/engine/hh;->OooO0o(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/ninja/engine/o0OOOo0;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/ninja/engine/o0OOOoO0;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    .line 23
    .line 24
    return-void
.end method

.method public static OooO0o0(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/o0OOOoO0;
    .locals 1
    .param p0    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o0OOOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Lcom/ninja/engine/o0OOOoO0;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/o0OOOoO0;-><init>(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOoO0;->OooOo00:Lcom/ninja/engine/o0OOOo0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/o0OOOoO0;->OooOOoo:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/ninja/engine/o0OOOo0;->OooO0Oo(Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOoO0;->OooOOoo:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/dF;->OooO(Landroid/graphics/Bitmap;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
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
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Landroid/graphics/Bitmap;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOoO0;->OooOOoo:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOOoO0;->OooO0Oo()Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public initialize()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOoO0;->OooOOoo:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
