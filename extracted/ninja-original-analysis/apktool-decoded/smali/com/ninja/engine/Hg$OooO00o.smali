.class public Lcom/ninja/engine/Hg$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Hg;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:I

.field public OooO0OO:Landroid/graphics/Bitmap$Config;

.field public OooO0Oo:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p1}, Lcom/ninja/engine/Hg$OooO00o;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0Oo:I

    if-lez p1, :cond_1

    if-lez p2, :cond_0

    iput p1, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO00o:I

    iput p2, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0O0:I

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Height must be > 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Width must be > 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/Hg;
    .locals 5

    .line 1
    new-instance v0, Lcom/ninja/engine/Hg;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO00o:I

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0O0:I

    .line 6
    .line 7
    iget-object v3, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0OO:Landroid/graphics/Bitmap$Config;

    .line 8
    .line 9
    iget v4, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0Oo:I

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/Hg;-><init>(IILandroid/graphics/Bitmap$Config;I)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public OooO0O0()Landroid/graphics/Bitmap$Config;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0OO:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0OO(Landroid/graphics/Bitmap$Config;)Lcom/ninja/engine/Hg$OooO00o;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap$Config;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0OO:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/Hg$OooO00o;
    .locals 1

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    iput p1, p0, Lcom/ninja/engine/Hg$OooO00o;->OooO0Oo:I

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Weight must be > 0"

    .line 9
    .line 10
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p1
.end method
