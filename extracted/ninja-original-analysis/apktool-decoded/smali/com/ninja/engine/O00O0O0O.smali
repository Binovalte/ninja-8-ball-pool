.class public final Lcom/ninja/engine/O00O0O0O;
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
        "Landroid/graphics/drawable/BitmapDrawable;",
        ">;",
        "Lcom/ninja/engine/ooOo0o;"
    }
.end annotation


# instance fields
.field public final OooOOoo:Landroid/content/res/Resources;

.field public final OooOo00:Lcom/ninja/engine/vm;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;Lcom/ninja/engine/vm;)V
    .locals 0
    .param p1    # Landroid/content/res/Resources;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/content/res/Resources;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/O00O0O0O;->OooOOoo:Landroid/content/res/Resources;

    .line 11
    .line 12
    invoke-static {p2}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/ninja/engine/vm;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/ninja/engine/O00O0O0O;->OooOo00:Lcom/ninja/engine/vm;

    .line 19
    .line 20
    return-void
.end method

.method public static OooO0o(Landroid/content/res/Resources;Lcom/ninja/engine/o0OOOo0;Landroid/graphics/Bitmap;)Lcom/ninja/engine/O00O0O0O;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p2, p1}, Lcom/ninja/engine/o0OOOoO0;->OooO0o0(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/o0OOOoO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p0, p1}, Lcom/ninja/engine/O00O0O0O;->OooO0oO(Landroid/content/res/Resources;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/ninja/engine/O00O0O0O;

    .line 10
    .line 11
    return-object p0
.end method

.method public static OooO0o0(Landroid/content/Context;Landroid/graphics/Bitmap;)Lcom/ninja/engine/O00O0O0O;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, Lcom/bumptech/glide/OooO00o;->OooO0o0(Landroid/content/Context;)Lcom/bumptech/glide/OooO00o;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Lcom/bumptech/glide/OooO00o;->OooO0oo()Lcom/ninja/engine/o0OOOo0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p1, p0}, Lcom/ninja/engine/o0OOOoO0;->OooO0o0(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/o0OOOoO0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {v0, p0}, Lcom/ninja/engine/O00O0O0O;->OooO0oO(Landroid/content/res/Resources;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lcom/ninja/engine/O00O0O0O;

    .line 22
    .line 23
    return-object p0
.end method

.method public static OooO0oO(Landroid/content/res/Resources;Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;
    .locals 1
    .param p0    # Landroid/content/res/Resources;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Lcom/ninja/engine/O00O0O0O;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/O00O0O0O;-><init>(Landroid/content/res/Resources;Lcom/ninja/engine/vm;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O00O0O0O;->OooOo00:Lcom/ninja/engine/vm;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/vm;->OooO00o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O00O0O0O;->OooOo00:Lcom/ninja/engine/vm;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/vm;->OooO0O0()I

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
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()Landroid/graphics/drawable/BitmapDrawable;
    .locals 3
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/O00O0O0O;->OooOOoo:Landroid/content/res/Resources;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/O00O0O0O;->OooOo00:Lcom/ninja/engine/vm;

    .line 6
    .line 7
    invoke-interface {v2}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Landroid/graphics/Bitmap;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/O00O0O0O;->OooO0Oo()Landroid/graphics/drawable/BitmapDrawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public initialize()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O00O0O0O;->OooOo00:Lcom/ninja/engine/vm;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/ninja/engine/ooOo0o;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/ninja/engine/ooOo0o;

    .line 8
    .line 9
    invoke-interface {v0}, Lcom/ninja/engine/ooOo0o;->initialize()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
