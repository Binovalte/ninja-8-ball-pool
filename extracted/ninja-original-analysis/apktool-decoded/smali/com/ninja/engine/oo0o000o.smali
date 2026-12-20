.class public final Lcom/ninja/engine/oo0o000o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0o00$OooO00o;


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o0OOOo0;

.field public final OooO0O0:Lcom/ninja/engine/o00oooOO;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/oo0o000o;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/o00oooOO;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oo0o000o;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    iput-object p2, p0, Lcom/ninja/engine/oo0o000o;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    return-void
.end method


# virtual methods
.method public OooO00o(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;
    .locals 1
    .param p3    # Landroid/graphics/Bitmap$Config;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o000o;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, Lcom/ninja/engine/o0OOOo0;->OooO0oO(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooO0O0(I)[I
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o000o;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-array p1, p1, [I

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    const-class v1, [I

    .line 9
    .line 10
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/o00oooOO;->OooO0o(ILjava/lang/Class;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, [I

    .line 15
    .line 16
    return-object p1
.end method

.method public OooO0OO(Landroid/graphics/Bitmap;)V
    .locals 1
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o000o;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/o0OOOo0;->OooO0Oo(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0Oo([B)V
    .locals 1
    .param p1    # [B
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o000o;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0, p1}, Lcom/ninja/engine/o00oooOO;->OooO0Oo(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0o([I)V
    .locals 1
    .param p1    # [I
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o000o;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-interface {v0, p1}, Lcom/ninja/engine/o00oooOO;->OooO0Oo(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0o0(I)[B
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o000o;->OooO0O0:Lcom/ninja/engine/o00oooOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-array p1, p1, [B

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    const-class v1, [B

    .line 9
    .line 10
    invoke-interface {v0, p1, v1}, Lcom/ninja/engine/o00oooOO;->OooO0o(ILjava/lang/Class;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, [B

    .line 15
    .line 16
    return-object p1
.end method
