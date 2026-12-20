.class public final Lcom/ninja/engine/oOO0OO;
.super Lcom/ninja/engine/oOOOoOo0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lcom/ninja/engine/o0OO0OoO;",
        ">",
        "Lcom/ninja/engine/oOOOoOo0;"
    }
.end annotation


# static fields
.field public static final Oooo:F = 50.0f

.field public static final Oooo0oo:I = 0x2710

.field public static final OoooO0:Lcom/ninja/engine/oo0OOOO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOOO<",
            "Lcom/ninja/engine/oOO0OO<",
            "*>;>;"
        }
    .end annotation
.end field

.field public static final OoooO00:F = 0.01f


# instance fields
.field public Oooo0O0:Lcom/ninja/engine/oOOOooO;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final Oooo0OO:Lcom/ninja/engine/Eu;

.field public final Oooo0o:Lcom/ninja/engine/oOOOooO$OooO00o;

.field public final Oooo0o0:Lcom/ninja/engine/Du;

.field public Oooo0oO:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0OO$OooO00o;

    .line 2
    .line 3
    const-string v1, "indicatorLevel"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOO0OO$OooO00o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/oOO0OO;->OoooO0:Lcom/ninja/engine/oo0OOOO;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;Lcom/ninja/engine/oOOOooO;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0OO0OoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/oOOOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/o0OO0OoO;",
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oOOOoOo0;-><init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/ninja/engine/oOO0OO;->Oooo0oO:Z

    .line 6
    .line 7
    invoke-virtual {p0, p3}, Lcom/ninja/engine/oOO0OO;->Oooo0(Lcom/ninja/engine/oOOOooO;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 11
    .line 12
    invoke-direct {p1}, Lcom/ninja/engine/oOOOooO$OooO00o;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o:Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 16
    .line 17
    new-instance p1, Lcom/ninja/engine/Eu;

    .line 18
    .line 19
    invoke-direct {p1}, Lcom/ninja/engine/Eu;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/ninja/engine/oOO0OO;->Oooo0OO:Lcom/ninja/engine/Eu;

    .line 23
    .line 24
    const/high16 p2, 0x3f800000    # 1.0f

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lcom/ninja/engine/Eu;->OooO0oO(F)Lcom/ninja/engine/Eu;

    .line 27
    .line 28
    .line 29
    const/high16 p3, 0x42480000    # 50.0f

    .line 30
    .line 31
    invoke-virtual {p1, p3}, Lcom/ninja/engine/Eu;->OooO(F)Lcom/ninja/engine/Eu;

    .line 32
    .line 33
    .line 34
    new-instance p3, Lcom/ninja/engine/Du;

    .line 35
    .line 36
    sget-object v0, Lcom/ninja/engine/oOO0OO;->OoooO0:Lcom/ninja/engine/oo0OOOO;

    .line 37
    .line 38
    invoke-direct {p3, p0, v0}, Lcom/ninja/engine/Du;-><init>(Ljava/lang/Object;Lcom/ninja/engine/oo0OOOO;)V

    .line 39
    .line 40
    .line 41
    iput-object p3, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o0:Lcom/ninja/engine/Du;

    .line 42
    .line 43
    invoke-virtual {p3, p1}, Lcom/ninja/engine/Du;->OooOooO(Lcom/ninja/engine/Eu;)Lcom/ninja/engine/Du;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lcom/ninja/engine/oOOOoOo0;->OooOOo0(F)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public static synthetic OooOoO(Lcom/ninja/engine/oOO0OO;F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOO0OO;->Oooo0O0(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooOoO0(Lcom/ninja/engine/oOO0OO;)F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->Oooo00O()F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooOoo(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;Lcom/ninja/engine/o0oo0O;)Lcom/ninja/engine/oOO0OO;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o0oo0OOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0oo0O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/o0oo0OOo;",
            "Lcom/ninja/engine/o0oo0O;",
            ")",
            "Lcom/ninja/engine/oOO0OO<",
            "Lcom/ninja/engine/o0oo0OOo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/oOO0OO;-><init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;Lcom/ninja/engine/oOOOooO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooOoo0(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;)Lcom/ninja/engine/oOO0OO;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/o0oo0OOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/o0oo0OOo;",
            ")",
            "Lcom/ninja/engine/oOO0OO<",
            "Lcom/ninja/engine/o0oo0OOo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0oo0O;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0oo0O;-><init>(Lcom/ninja/engine/o0oo0OOo;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/oOO0OO;->OooOoo(Landroid/content/Context;Lcom/ninja/engine/o0oo0OOo;Lcom/ninja/engine/o0oo0O;)Lcom/ninja/engine/oOO0OO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooOooO(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;)Lcom/ninja/engine/oOO0OO;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/O0o0ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/O0o0ooo;",
            ")",
            "Lcom/ninja/engine/oOO0OO<",
            "Lcom/ninja/engine/O0o0ooo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0O00OOo;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/o0O00OOo;-><init>(Lcom/ninja/engine/O0o0ooo;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/ninja/engine/oOO0OO;->OooOooo(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;Lcom/ninja/engine/o0O00OOo;)Lcom/ninja/engine/oOO0OO;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooOooo(Landroid/content/Context;Lcom/ninja/engine/O0o0ooo;Lcom/ninja/engine/o0O00OOo;)Lcom/ninja/engine/oOO0OO;
    .locals 1
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/O0o0ooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/o0O00OOo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/O0o0ooo;",
            "Lcom/ninja/engine/o0O00OOo;",
            ")",
            "Lcom/ninja/engine/oOO0OO<",
            "Lcom/ninja/engine/O0o0ooo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oOO0OO;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/ninja/engine/oOO0OO;-><init>(Landroid/content/Context;Lcom/ninja/engine/o0OO0OoO;Lcom/ninja/engine/oOOOooO;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public bridge synthetic OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->OooO0O0(Lcom/ninja/engine/o0O0ooO$OooO00o;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic OooO0OO()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooO0OO()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0O0ooO$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->OooO0Oo(Lcom/ninja/engine/o0O0ooO$OooO00o;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic OooOOO()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOOO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic OooOOO0()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic OooOOOO()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOOOO()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public OooOo(ZZZ)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/oOOOoOo0;->OooOo(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo0:Lcom/ninja/engine/o00O0oo;

    .line 6
    .line 7
    iget-object p3, p0, Lcom/ninja/engine/oOOOoOo0;->OooOOoo:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    invoke-virtual {p2, p3}, Lcom/ninja/engine/o00O0oo;->OooO00o(Landroid/content/ContentResolver;)F

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 p3, 0x0

    .line 18
    cmpl-float p3, p2, p3

    .line 19
    .line 20
    if-nez p3, :cond_0

    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    iput-boolean p2, p0, Lcom/ninja/engine/oOO0OO;->Oooo0oO:Z

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p3, 0x0

    .line 27
    iput-boolean p3, p0, Lcom/ninja/engine/oOO0OO;->Oooo0oO:Z

    .line 28
    .line 29
    iget-object p3, p0, Lcom/ninja/engine/oOO0OO;->Oooo0OO:Lcom/ninja/engine/Eu;

    .line 30
    .line 31
    const/high16 v0, 0x42480000    # 50.0f

    .line 32
    .line 33
    div-float/2addr v0, p2

    .line 34
    invoke-virtual {p3, v0}, Lcom/ninja/engine/Eu;->OooO(F)Lcom/ninja/engine/Eu;

    .line 35
    .line 36
    .line 37
    :goto_0
    return p1
.end method

.method public bridge synthetic OooOo0o(ZZZ)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/ninja/engine/oOOOoOo0;->OooOo0o(ZZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public OooOoOO(Lcom/ninja/engine/oOOo0OOO$OooOOo0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOOo0OOO$OooOOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o0:Lcom/ninja/engine/Du;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOo0OOO;->OooO0O0(Lcom/ninja/engine/oOOo0OOO$OooOOo0;)Lcom/ninja/engine/oOOo0OOO;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Oooo0(Lcom/ninja/engine/oOOOooO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOOooO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    return-void
.end method

.method public Oooo000()Lcom/ninja/engine/oOOOooO;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oOOOooO<",
            "TS;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Oooo00O()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o:Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 2
    .line 3
    iget v0, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 4
    .line 5
    return v0
.end method

.method public Oooo00o(Lcom/ninja/engine/oOOo0OOO$OooOOo0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOOo0OOO$OooOOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o0:Lcom/ninja/engine/Du;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOOo0OOO;->OooOO0o(Lcom/ninja/engine/oOOo0OOO$OooOOo0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Oooo0O0(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o:Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 2
    .line 3
    iput p1, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0O0:F

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Oooo0OO(F)V
    .locals 1

    .line 1
    const v0, 0x461c4000    # 10000.0f

    .line 2
    .line 3
    .line 4
    mul-float p1, p1, v0

    .line 5
    .line 6
    float-to-int p1, p1

    .line 7
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 9
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/graphics/Rect;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_3

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->isVisible()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    goto/16 :goto_4

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p0}, Lcom/ninja/engine/oOOOoOo0;->OooOO0O()F

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->OooOOOO()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->OooOOO()Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    move-object v1, p1

    .line 52
    invoke-virtual/range {v0 .. v5}, Lcom/ninja/engine/oOOOooO;->OooO0oO(Landroid/graphics/Canvas;Landroid/graphics/Rect;FZZ)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 56
    .line 57
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 63
    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o:Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 71
    .line 72
    iget-object v2, v1, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    .line 73
    .line 74
    const/4 v8, 0x0

    .line 75
    aget v2, v2, v8

    .line 76
    .line 77
    iput v2, v0, Lcom/ninja/engine/oOOOooO$OooO00o;->OooO0OO:I

    .line 78
    .line 79
    iget v0, v1, Lcom/ninja/engine/o0OO0OoO;->OooO0oO:I

    .line 80
    .line 81
    if-lez v0, :cond_2

    .line 82
    .line 83
    iget-object v1, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 84
    .line 85
    instance-of v1, v1, Lcom/ninja/engine/o0O00OOo;

    .line 86
    .line 87
    if-eqz v1, :cond_1

    .line 88
    .line 89
    :goto_0
    move v7, v0

    .line 90
    goto :goto_1

    .line 91
    :cond_1
    int-to-float v0, v0

    .line 92
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->Oooo00O()F

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    const/4 v2, 0x0

    .line 97
    const v3, 0x3c23d70a    # 0.01f

    .line 98
    .line 99
    .line 100
    invoke-static {v1, v2, v3}, Lcom/ninja/engine/B5;->OooO0Oo(FFF)F

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    mul-float v0, v0, v1

    .line 105
    .line 106
    div-float/2addr v0, v3

    .line 107
    float-to-int v0, v0

    .line 108
    goto :goto_0

    .line 109
    :goto_1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->Oooo00O()F

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    iget-object v1, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 118
    .line 119
    iget v5, v1, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->getAlpha()I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    :goto_2
    const/high16 v4, 0x3f800000    # 1.0f

    .line 126
    .line 127
    move-object v1, p1

    .line 128
    invoke-virtual/range {v0 .. v7}, Lcom/ninja/engine/oOOOooO;->OooO0Oo(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFIII)V

    .line 129
    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_2
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 133
    .line 134
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 135
    .line 136
    iget v5, v1, Lcom/ninja/engine/o0OO0OoO;->OooO0Oo:I

    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->getAlpha()I

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v3, 0x0

    .line 144
    goto :goto_2

    .line 145
    :goto_3
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 146
    .line 147
    iget-object v1, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 148
    .line 149
    iget-object v2, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o:Lcom/ninja/engine/oOOOooO$OooO00o;

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->getAlpha()I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    invoke-virtual {v0, p1, v1, v2, v3}, Lcom/ninja/engine/oOOOooO;->OooO0OO(Landroid/graphics/Canvas;Landroid/graphics/Paint;Lcom/ninja/engine/oOOOooO$OooO00o;I)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 159
    .line 160
    iget-object v1, p0, Lcom/ninja/engine/oOOOoOo0;->OooOooo:Landroid/graphics/Paint;

    .line 161
    .line 162
    iget-object v2, p0, Lcom/ninja/engine/oOOOoOo0;->OooOo00:Lcom/ninja/engine/o0OO0OoO;

    .line 163
    .line 164
    iget-object v2, v2, Lcom/ninja/engine/o0OO0OoO;->OooO0OO:[I

    .line 165
    .line 166
    aget v2, v2, v8

    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->getAlpha()I

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    invoke-virtual {v0, p1, v1, v2, v3}, Lcom/ninja/engine/oOOOooO;->OooO0O0(Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 176
    .line 177
    .line 178
    :cond_3
    :goto_4
    return-void
.end method

.method public bridge synthetic getAlpha()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->getAlpha()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o0()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0O0:Lcom/ninja/engine/oOOOooO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooO;->OooO0o()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge synthetic getOpacity()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->getOpacity()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public bridge synthetic isRunning()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->isRunning()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public jumpToCurrentState()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o0:Lcom/ninja/engine/Du;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/Du;->OooOooo()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLevel()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    int-to-float v0, v0

    .line 11
    const v1, 0x461c4000    # 10000.0f

    .line 12
    .line 13
    .line 14
    div-float/2addr v0, v1

    .line 15
    invoke-virtual {p0, v0}, Lcom/ninja/engine/oOO0OO;->Oooo0O0(F)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onLevelChange(I)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0oO:Z

    .line 2
    .line 3
    const v1, 0x461c4000    # 10000.0f

    .line 4
    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o0:Lcom/ninja/engine/Du;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/Du;->OooOooo()V

    .line 11
    .line 12
    .line 13
    int-to-float p1, p1

    .line 14
    div-float/2addr p1, v1

    .line 15
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOO0OO;->Oooo0O0(F)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o0:Lcom/ninja/engine/Du;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/ninja/engine/oOO0OO;->Oooo00O()F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    mul-float v2, v2, v1

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Lcom/ninja/engine/oOOo0OOO;->OooOo00(F)Lcom/ninja/engine/oOOo0OOO;

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/ninja/engine/oOO0OO;->Oooo0o0:Lcom/ninja/engine/Du;

    .line 31
    .line 32
    int-to-float p1, p1

    .line 33
    invoke-virtual {v0, p1}, Lcom/ninja/engine/Du;->OooOoO(F)V

    .line 34
    .line 35
    .line 36
    :goto_0
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method public bridge synthetic setAlpha(I)V
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->setAlpha(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0
    .param p1    # Landroid/graphics/ColorFilter;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/oOOOoOo0;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic setVisible(ZZ)Z
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/oOOOoOo0;->setVisible(ZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic start()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->start()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic stop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/oOOOoOo0;->stop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
