.class public Lcom/ninja/engine/o0OOOO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/EA;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/EA<",
        "Landroid/graphics/drawable/BitmapDrawable;",
        ">;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final OooO0OO:Lcom/ninja/engine/EA;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/EA;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/oOOOo0O;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p1, v1}, Lcom/ninja/engine/oOOOo0O;-><init>(Lcom/ninja/engine/EA;Z)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/ninja/engine/EA;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/ninja/engine/o0OOOO0o;->OooO0OO:Lcom/ninja/engine/EA;

    .line 17
    .line 18
    return-void
.end method

.method public static OooO0OO(Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/Drawable;",
            ">;)",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Wrapped transformation unexpectedly returned a non BitmapDrawable resource: "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-interface {p0}, Lcom/ninja/engine/vm;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public static OooO0Oo(Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;)",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/Drawable;",
            ">;"
        }
    .end annotation

    .line 1
    return-object p0
.end method


# virtual methods
.method public OooO00o(Landroid/content/Context;Lcom/ninja/engine/vm;II)Lcom/ninja/engine/vm;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/vm;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;II)",
            "Lcom/ninja/engine/vm<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/ninja/engine/o0OOOO0o;->OooO0Oo(Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/ninja/engine/o0OOOO0o;->OooO0OO:Lcom/ninja/engine/EA;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/ninja/engine/EA;->OooO00o(Landroid/content/Context;Lcom/ninja/engine/vm;II)Lcom/ninja/engine/vm;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/ninja/engine/o0OOOO0o;->OooO0OO(Lcom/ninja/engine/vm;)Lcom/ninja/engine/vm;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public OooO0O0(Ljava/security/MessageDigest;)V
    .locals 1
    .param p1    # Ljava/security/MessageDigest;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOO0o;->OooO0OO:Lcom/ninja/engine/EA;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/ooooOoO;->OooO0O0(Ljava/security/MessageDigest;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/o0OOOO0o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/o0OOOO0o;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/o0OOOO0o;->OooO0OO:Lcom/ninja/engine/EA;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/ninja/engine/o0OOOO0o;->OooO0OO:Lcom/ninja/engine/EA;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOOO0o;->OooO0OO:Lcom/ninja/engine/EA;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
