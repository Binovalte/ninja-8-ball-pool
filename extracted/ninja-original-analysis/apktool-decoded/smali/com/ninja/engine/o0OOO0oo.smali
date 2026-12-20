.class public Lcom/ninja/engine/o0OOO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Em;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Em<",
        "Landroid/graphics/drawable/BitmapDrawable;",
        ">;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o0OOOo0;

.field public final OooO0O0:Lcom/ninja/engine/Em;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Em<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/Em;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OOOo0;",
            "Lcom/ninja/engine/Em<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0OOO0oo;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/o0OOO0oo;->OooO0O0:Lcom/ninja/engine/Em;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/Bc;)Lcom/ninja/engine/oOOooooO;
    .locals 1
    .param p1    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0oo;->OooO0O0:Lcom/ninja/engine/Em;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/Em;->OooO00o(Lcom/ninja/engine/Bc;)Lcom/ninja/engine/oOOooooO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic OooO0O0(Ljava/lang/Object;Ljava/io/File;Lcom/ninja/engine/Bc;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    check-cast p1, Lcom/ninja/engine/vm;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0OOO0oo;->OooO0OO(Lcom/ninja/engine/vm;Ljava/io/File;Lcom/ninja/engine/Bc;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0OO(Lcom/ninja/engine/vm;Ljava/io/File;Lcom/ninja/engine/Bc;)Z
    .locals 3
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;",
            "Ljava/io/File;",
            "Lcom/ninja/engine/Bc;",
            ")Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0oo;->OooO0O0:Lcom/ninja/engine/Em;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/o0OOOoO0;

    .line 4
    .line 5
    invoke-interface {p1}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v2, p0, Lcom/ninja/engine/o0OOO0oo;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    .line 16
    .line 17
    invoke-direct {v1, p1, v2}, Lcom/ninja/engine/o0OOOoO0;-><init>(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v1, p2, p3}, Lcom/ninja/engine/oOo0000;->OooO0O0(Ljava/lang/Object;Ljava/io/File;Lcom/ninja/engine/Bc;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method
