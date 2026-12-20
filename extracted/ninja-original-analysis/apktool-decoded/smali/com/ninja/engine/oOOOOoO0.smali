.class public final Lcom/ninja/engine/oOOOOoO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Jm;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/Jm<",
        "Landroid/graphics/drawable/Drawable;",
        "[B>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/o0OOOo0;

.field public final OooO0O0:Lcom/ninja/engine/Jm;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Jm<",
            "Landroid/graphics/Bitmap;",
            "[B>;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/Jm;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Jm<",
            "Lcom/ninja/engine/oo0o00O0;",
            "[B>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/Jm;Lcom/ninja/engine/Jm;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OOOo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Jm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/Jm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OOOo0;",
            "Lcom/ninja/engine/Jm<",
            "Landroid/graphics/Bitmap;",
            "[B>;",
            "Lcom/ninja/engine/Jm<",
            "Lcom/ninja/engine/oo0o00O0;",
            "[B>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/oOOOOoO0;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/oOOOOoO0;->OooO0O0:Lcom/ninja/engine/Jm;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/oOOOOoO0;->OooO0OO:Lcom/ninja/engine/Jm;

    .line 9
    .line 10
    return-void
.end method

.method public static OooO0O0(Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;
    .locals 0
    .param p0    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/Drawable;",
            ">;)",
            "Lcom/ninja/engine/vm<",
            "Lcom/ninja/engine/oo0o00O0;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p0
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/vm;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;
    .locals 2
    .param p1    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Bc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/Drawable;",
            ">;",
            "Lcom/ninja/engine/Bc;",
            ")",
            "Lcom/ninja/engine/vm<",
            "[B>;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    instance-of v1, v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/oOOOOoO0;->OooO0O0:Lcom/ninja/engine/Jm;

    .line 12
    .line 13
    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/ninja/engine/oOOOOoO0;->OooO00o:Lcom/ninja/engine/o0OOOo0;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lcom/ninja/engine/o0OOOoO0;->OooO0o0(Landroid/graphics/Bitmap;Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/o0OOOoO0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {p1, v0, p2}, Lcom/ninja/engine/Jm;->OooO00o(Lcom/ninja/engine/vm;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    instance-of v0, v0, Lcom/ninja/engine/oo0o00O0;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/ninja/engine/oOOOOoO0;->OooO0OO:Lcom/ninja/engine/Jm;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/ninja/engine/oOOOOoO0;->OooO0O0(Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/Jm;->OooO00o(Lcom/ninja/engine/vm;Lcom/ninja/engine/Bc;)Lcom/ninja/engine/vm;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_1
    const/4 p1, 0x0

    .line 46
    return-object p1
.end method
