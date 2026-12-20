.class public final Lcom/ninja/engine/ooOOo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ClassVerificationFailure"
    }
.end annotation


# direct methods
.method public static final OooO00o(Landroid/graphics/ImageDecoder$Source;Lcom/ninja/engine/oo0OOO00;)Landroid/graphics/Bitmap;
    .locals 1
    .param p0    # Landroid/graphics/ImageDecoder$Source;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1c
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/ImageDecoder$Source;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Landroid/graphics/ImageDecoder;",
            "-",
            "Landroid/graphics/ImageDecoder$ImageInfo;",
            "-",
            "Landroid/graphics/ImageDecoder$Source;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/graphics/Bitmap;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOOo$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/ooOOo$OooO00o;-><init>(Lcom/ninja/engine/oo0OOO00;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/ooOOo0o;->OooO00o(Ljava/lang/Object;)Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p0, p1}, Lcom/ninja/engine/ooOOo0oo;->OooO00o(Landroid/graphics/ImageDecoder$Source;Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static final OooO0O0(Landroid/graphics/ImageDecoder$Source;Lcom/ninja/engine/oo0OOO00;)Landroid/graphics/drawable/Drawable;
    .locals 1
    .param p0    # Landroid/graphics/ImageDecoder$Source;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Lcom/ninja/engine/oo0OOO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x1c
    .end annotation

    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/ImageDecoder$Source;",
            "Lcom/ninja/engine/oo0OOO00<",
            "-",
            "Landroid/graphics/ImageDecoder;",
            "-",
            "Landroid/graphics/ImageDecoder$ImageInfo;",
            "-",
            "Landroid/graphics/ImageDecoder$Source;",
            "Lcom/ninja/engine/hE;",
            ">;)",
            "Landroid/graphics/drawable/Drawable;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooOOo$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/ninja/engine/ooOOo$OooO0O0;-><init>(Lcom/ninja/engine/oo0OOO00;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/ninja/engine/ooOOo0o;->OooO00o(Ljava/lang/Object;)Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p0, p1}, Lcom/ninja/engine/ooOOo0oO;->OooO00o(Landroid/graphics/ImageDecoder$Source;Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;)Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
