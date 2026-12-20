.class public Lcom/ninja/engine/oo0o00O0;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0o00oo$OooO0O0;
.implements Landroid/graphics/drawable/Animatable;
.implements Lcom/ninja/engine/o0O0ooO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0o00O0$OooO00o;
    }
.end annotation


# static fields
.field public static final OooOooO:I = -0x1

.field public static final OooOooo:I = 0x0

.field public static final Oooo000:I = 0x77


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

.field public OooOo:I

.field public OooOo0:Z

.field public OooOo00:Z

.field public OooOo0O:Z

.field public OooOo0o:Z

.field public OooOoO:Z

.field public OooOoO0:I

.field public OooOoOO:Landroid/graphics/Paint;

.field public OooOoo:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ninja/engine/o0O0ooO$OooO00o;",
            ">;"
        }
    .end annotation
.end field

.field public OooOoo0:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oo0o00;Lcom/ninja/engine/EA;IILandroid/graphics/Bitmap;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/oo0o00;",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;II",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/ninja/engine/oo0o00O0$OooO00o;

    new-instance v8, Lcom/ninja/engine/oo0o00oo;

    invoke-static {p1}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    move-result-object v2

    move-object v1, v8

    move-object v3, p2

    move v4, p4

    move v5, p5

    move-object v6, p3

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, Lcom/ninja/engine/oo0o00oo;-><init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/oo0o00;IILcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V

    invoke-direct {v0, v8}, Lcom/ninja/engine/oo0o00O0$OooO00o;-><init>(Lcom/ninja/engine/oo0o00oo;)V

    invoke-direct {p0, v0}, Lcom/ninja/engine/oo0o00O0;-><init>(Lcom/ninja/engine/oo0o00O0$OooO00o;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/oo0o00;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/EA;IILandroid/graphics/Bitmap;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/oo0o00;",
            "Lcom/ninja/engine/o0OOOo0;",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;II",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p4

    move v4, p5

    move v5, p6

    move-object v6, p7

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/oo0o00O0;-><init>(Landroid/content/Context;Lcom/ninja/engine/oo0o00;Lcom/ninja/engine/EA;IILandroid/graphics/Bitmap;)V

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oo0o00O0$OooO00o;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0o:Z

    const/4 v0, -0x1

    iput v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoO0:I

    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ninja/engine/oo0o00O0$OooO00o;

    iput-object p1, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oo0o00oo;Landroid/graphics/Paint;)V
    .locals 1
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 4
    new-instance v0, Lcom/ninja/engine/oo0o00O0$OooO00o;

    invoke-direct {v0, p1}, Lcom/ninja/engine/oo0o00O0$OooO00o;-><init>(Lcom/ninja/engine/oo0o00oo;)V

    invoke-direct {p0, v0}, Lcom/ninja/engine/oo0o00O0;-><init>(Lcom/ninja/engine/oo0o00O0$OooO00o;)V

    iput-object p2, p0, Lcom/ninja/engine/oo0o00O0;->OooOoOO:Landroid/graphics/Paint;

    return-void
.end method

.method private OooO0o0()Landroid/graphics/drawable/Drawable$Callback;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :goto_0
    instance-of v1, v0, Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object v0
.end method

.method private OooO0oO()Landroid/graphics/Rect;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo0:Landroid/graphics/Rect;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Rect;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo0:Landroid/graphics/Rect;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo0:Landroid/graphics/Rect;

    .line 13
    .line 14
    return-object v0
.end method

.method private OooOO0o()Landroid/graphics/Paint;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoOO:Landroid/graphics/Paint;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/graphics/Paint;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoOO:Landroid/graphics/Paint;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoOO:Landroid/graphics/Paint;

    .line 14
    .line 15
    return-object v0
.end method

.method private OooOOOO()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    :goto_0
    if-ge v1, v0, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/ninja/engine/o0O0ooO$OooO00o;

    .line 19
    .line 20
    invoke-virtual {v2, p0}, Lcom/ninja/engine/o0O0ooO$OooO00o;->OooO0O0(Landroid/graphics/drawable/Drawable;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void
.end method

.method private OooOOo0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo:I

    .line 3
    .line 4
    return-void
.end method

.method private OooOo0O()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0O:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    const-string v2, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request."

    .line 6
    .line 7
    invoke-static {v0, v2}, Lcom/ninja/engine/hh;->OooO0O0(ZLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO0o()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    :goto_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo00:Z

    .line 25
    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    iput-boolean v1, p0, Lcom/ninja/engine/oo0o00O0;->OooOo00:Z

    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o00oo;->OooOo0O(Lcom/ninja/engine/oo0o00oo$OooO0O0;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    :goto_1
    return-void
.end method

.method private OooOo0o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo00:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o00oo;->OooOo0o(Lcom/ninja/engine/oo0o00oo$OooO0O0;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO0o()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooO00o()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooO0o0()Landroid/graphics/drawable/Drawable$Callback;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o00O0;->stop()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o00O0;->OooOO0()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o00O0;->OooO()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    iget v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo:I

    .line 30
    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    iput v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo:I

    .line 34
    .line 35
    :cond_1
    iget v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoO0:I

    .line 36
    .line 37
    const/4 v1, -0x1

    .line 38
    if-eq v0, v1, :cond_2

    .line 39
    .line 40
    iget v1, p0, Lcom/ninja/engine/oo0o00O0;->OooOo:I

    .line 41
    .line 42
    if-lt v1, v0, :cond_2

    .line 43
    .line 44
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOOOO()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o00O0;->stop()V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public OooO0OO()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo:Ljava/util/List;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo:Ljava/util/List;

    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoo:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public OooO0o()Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO0O0()Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooO0oo()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO0o0()Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO0Oo()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOO0O()Lcom/ninja/engine/EA;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO0oo()Lcom/ninja/engine/EA;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public OooOOO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0O:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooOOO0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooOO0o()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public OooOOOo()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0O:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO00o()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public OooOOo(Lcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/oo0o00oo;->OooOOo0(Lcom/ninja/engine/EA;Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public OooOOoo(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/oo0o00O0;->OooOo00:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooOo0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo00:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    const-string v1, "You cannot restart a currently running animation."

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/hh;->OooO0O0(ZLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooOOo()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o00O0;->start()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public OooOo00(I)V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    if-gtz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string v0, "Loop count must be greater than 0, or equal to GlideDrawable.LOOP_FOREVER, or equal to GlideDrawable.LOOP_INTRINSIC"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1

    .line 17
    :cond_1
    :goto_0
    if-nez p1, :cond_3

    .line 18
    .line 19
    iget-object p1, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/ninja/engine/oo0o00oo;->OooOO0()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v0, p1

    .line 31
    :goto_1
    iput v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoO0:I

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_3
    iput p1, p0, Lcom/ninja/engine/oo0o00O0;->OooOoO0:I

    .line 35
    .line 36
    :goto_2
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 5
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0O:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoO:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o00O0;->getIntrinsicWidth()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o00O0;->getIntrinsicHeight()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooO0oO()Landroid/graphics/Rect;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const/16 v4, 0x77

    .line 27
    .line 28
    invoke-static {v4, v0, v1, v2, v3}, Landroid/view/Gravity;->apply(IIILandroid/graphics/Rect;Landroid/graphics/Rect;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOoO:Z

    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO0OO()Landroid/graphics/Bitmap;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooO0oO()Landroid/graphics/Rect;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOO0o()Landroid/graphics/Paint;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const/4 v3, 0x0

    .line 51
    invoke-virtual {p1, v0, v3, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooO()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOOoo:Lcom/ninja/engine/oo0o00O0$OooO00o;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/oo0o00O0$OooO00o;->OooO00o:Lcom/ninja/engine/oo0o00oo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o00oo;->OooOOO0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x2

    .line 2
    return v0
.end method

.method public isRunning()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo00:Z

    .line 2
    .line 3
    return v0
.end method

.method public onBoundsChange(Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/oo0o00O0;->OooOoO:Z

    .line 6
    .line 7
    return-void
.end method

.method public setAlpha(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOO0o()Landroid/graphics/Paint;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOO0o()Landroid/graphics/Paint;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setVisible(ZZ)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0O:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    const-string v1, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View\'s visibility."

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/hh;->OooO0O0(ZLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-boolean p1, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0o:Z

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOo0o()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOo0O()V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public start()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOOo0()V

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0o:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOo0O()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/ninja/engine/oo0o00O0;->OooOo0:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/ninja/engine/oo0o00O0;->OooOo0o()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
