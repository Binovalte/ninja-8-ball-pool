.class public final Lcom/bumptech/glide/OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static OooO00o(Lcom/bumptech/glide/OooO00o;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)Lcom/ninja/engine/ul;
    .locals 5
    .param p2    # Lcom/ninja/engine/o00oOOo0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/OooO00o;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo0o0OoO;",
            ">;",
            "Lcom/ninja/engine/o00oOOo0;",
            ")",
            "Lcom/ninja/engine/ul;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/OooO00o;->OooO0oo()Lcom/ninja/engine/o0OOOo0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/bumptech/glide/OooO00o;->OooO0oO()Lcom/ninja/engine/o00oooOO;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/bumptech/glide/OooO00o;->OooOO0O()Lcom/bumptech/glide/OooO0OO;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p0}, Lcom/bumptech/glide/OooO00o;->OooOO0O()Lcom/bumptech/glide/OooO0OO;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, Lcom/bumptech/glide/OooO0OO;->OooO0oO()Lcom/bumptech/glide/OooO0Oo;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v4, Lcom/ninja/engine/ul;

    .line 26
    .line 27
    invoke-direct {v4}, Lcom/ninja/engine/ul;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-static {v2, v4, v0, v1, v3}, Lcom/bumptech/glide/OooO0o0;->OooO0O0(Landroid/content/Context;Lcom/ninja/engine/ul;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;Lcom/bumptech/glide/OooO0Oo;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2, p0, v4, p1, p2}, Lcom/bumptech/glide/OooO0o0;->OooO0OO(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/ul;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)V

    .line 34
    .line 35
    .line 36
    return-object v4
.end method

.method public static OooO0O0(Landroid/content/Context;Lcom/ninja/engine/ul;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;Lcom/bumptech/glide/OooO0Oo;)V
    .locals 24

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    .line 1
    new-instance v4, Lcom/ninja/engine/oOO00Oo0;

    invoke-direct {v4}, Lcom/ninja/engine/oOO00Oo0;-><init>()V

    invoke-virtual {v1, v4}, Lcom/ninja/engine/ul;->OooOo00(Lcom/bumptech/glide/load/ImageHeaderParser;)Lcom/ninja/engine/ul;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1b

    if-lt v4, v5, :cond_0

    new-instance v5, Lcom/ninja/engine/oOoOOo;

    invoke-direct {v5}, Lcom/ninja/engine/oOoOOo;-><init>()V

    invoke-virtual {v1, v5}, Lcom/ninja/engine/ul;->OooOo00(Lcom/bumptech/glide/load/ImageHeaderParser;)Lcom/ninja/engine/ul;

    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ul;->OooO0oO()Ljava/util/List;

    move-result-object v6

    new-instance v7, Lcom/ninja/engine/o0OoOo0O;

    invoke-direct {v7, v0, v6, v2, v3}, Lcom/ninja/engine/o0OoOo0O;-><init>(Landroid/content/Context;Ljava/util/List;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V

    invoke-static/range {p2 .. p2}, Lcom/ninja/engine/dG;->OooOOO0(Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/Bm;

    move-result-object v8

    new-instance v9, Lcom/ninja/engine/oOOOO;

    invoke-virtual/range {p1 .. p1}, Lcom/ninja/engine/ul;->OooO0oO()Ljava/util/List;

    move-result-object v10

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v11

    invoke-direct {v9, v10, v11, v2, v3}, Lcom/ninja/engine/oOOOO;-><init>(Ljava/util/List;Landroid/util/DisplayMetrics;Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/o00oooOO;)V

    const/16 v10, 0x1c

    if-lt v4, v10, :cond_1

    const-class v11, Lcom/bumptech/glide/OooO0O0$OooO0OO;

    move-object/from16 v12, p4

    invoke-virtual {v12, v11}, Lcom/bumptech/glide/OooO0Oo;->OooO0O0(Ljava/lang/Class;)Z

    move-result v11

    if-eqz v11, :cond_1

    new-instance v11, Lcom/ninja/engine/ooOoO0oO;

    invoke-direct {v11}, Lcom/ninja/engine/ooOoO0oO;-><init>()V

    new-instance v12, Lcom/ninja/engine/o0OoOOOo;

    invoke-direct {v12}, Lcom/ninja/engine/o0OoOOOo;-><init>()V

    goto :goto_0

    :cond_1
    new-instance v12, Lcom/ninja/engine/o0OoOOO;

    invoke-direct {v12, v9}, Lcom/ninja/engine/o0OoOOO;-><init>(Lcom/ninja/engine/oOOOO;)V

    new-instance v11, Lcom/ninja/engine/Bv;

    invoke-direct {v11, v9, v3}, Lcom/ninja/engine/Bv;-><init>(Lcom/ninja/engine/oOOOO;Lcom/ninja/engine/o00oooOO;)V

    :goto_0
    const-string v13, "Animation"

    const-class v14, Ljava/nio/ByteBuffer;

    const-class v15, Landroid/graphics/drawable/Drawable;

    move-object/from16 v16, v7

    const-class v7, Ljava/io/InputStream;

    if-lt v4, v10, :cond_2

    invoke-static {v6, v3}, Lcom/ninja/engine/o00O0Ooo;->OooO0o(Ljava/util/List;Lcom/ninja/engine/o00oooOO;)Lcom/ninja/engine/Bm;

    move-result-object v10

    invoke-virtual {v1, v13, v7, v15, v10}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    invoke-static {v6, v3}, Lcom/ninja/engine/o00O0Ooo;->OooO00o(Ljava/util/List;Lcom/ninja/engine/o00oooOO;)Lcom/ninja/engine/Bm;

    move-result-object v10

    invoke-virtual {v1, v13, v14, v15, v10}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    :cond_2
    new-instance v10, Lcom/ninja/engine/Dm;

    invoke-direct {v10, v0}, Lcom/ninja/engine/Dm;-><init>(Landroid/content/Context;)V

    move/from16 v17, v4

    new-instance v4, Lcom/ninja/engine/o0OOOO;

    invoke-direct {v4, v3}, Lcom/ninja/engine/o0OOOO;-><init>(Lcom/ninja/engine/o00oooOO;)V

    new-instance v0, Lcom/ninja/engine/o0OOO0OO;

    invoke-direct {v0}, Lcom/ninja/engine/o0OOO0OO;-><init>()V

    move-object/from16 p4, v0

    new-instance v0, Lcom/ninja/engine/oo0o00o;

    invoke-direct {v0}, Lcom/ninja/engine/oo0o00o;-><init>()V

    move-object/from16 v18, v0

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    move-object/from16 v19, v0

    new-instance v0, Lcom/ninja/engine/o0OoOOo;

    invoke-direct {v0}, Lcom/ninja/engine/o0OoOOo;-><init>()V

    invoke-virtual {v1, v14, v0}, Lcom/ninja/engine/ul;->OooO00o(Ljava/lang/Class;Lcom/ninja/engine/oOo0000;)Lcom/ninja/engine/ul;

    move-result-object v0

    move-object/from16 v20, v10

    new-instance v10, Lcom/ninja/engine/Dv;

    invoke-direct {v10, v3}, Lcom/ninja/engine/Dv;-><init>(Lcom/ninja/engine/o00oooOO;)V

    invoke-virtual {v0, v7, v10}, Lcom/ninja/engine/ul;->OooO00o(Ljava/lang/Class;Lcom/ninja/engine/oOo0000;)Lcom/ninja/engine/ul;

    move-result-object v0

    const-string v10, "Bitmap"

    move-object/from16 v21, v15

    const-class v15, Landroid/graphics/Bitmap;

    invoke-virtual {v0, v10, v14, v15, v12}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v10, v7, v15, v11}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    invoke-static {}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder;->OooO00o()Z

    move-result v0

    move-object/from16 v22, v13

    const-class v13, Landroid/os/ParcelFileDescriptor;

    if-eqz v0, :cond_3

    new-instance v0, Lcom/ninja/engine/sd;

    invoke-direct {v0, v9}, Lcom/ninja/engine/sd;-><init>(Lcom/ninja/engine/oOOOO;)V

    invoke-virtual {v1, v10, v13, v15, v0}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    :cond_3
    invoke-static/range {p2 .. p2}, Lcom/ninja/engine/dG;->OooO0OO(Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/Bm;

    move-result-object v0

    const-class v9, Landroid/content/res/AssetFileDescriptor;

    invoke-virtual {v1, v10, v9, v15, v0}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    invoke-virtual {v1, v10, v13, v15, v8}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    move-object/from16 v23, v9

    invoke-static {}, Lcom/ninja/engine/kE$OooO00o;->OooO00o()Lcom/ninja/engine/kE$OooO00o;

    move-result-object v9

    invoke-virtual {v0, v15, v15, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/iE;

    invoke-direct {v9}, Lcom/ninja/engine/iE;-><init>()V

    invoke-virtual {v0, v10, v15, v15, v9}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v15, v4}, Lcom/ninja/engine/ul;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/Em;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/o0OOO0oO;

    invoke-direct {v9, v5, v12}, Lcom/ninja/engine/o0OOO0oO;-><init>(Landroid/content/res/Resources;Lcom/ninja/engine/Bm;)V

    const-string v12, "BitmapDrawable"

    const-class v1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0, v12, v14, v1, v9}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/o0OOO0oO;

    invoke-direct {v9, v5, v11}, Lcom/ninja/engine/o0OOO0oO;-><init>(Landroid/content/res/Resources;Lcom/ninja/engine/Bm;)V

    invoke-virtual {v0, v12, v7, v1, v9}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/o0OOO0oO;

    invoke-direct {v9, v5, v8}, Lcom/ninja/engine/o0OOO0oO;-><init>(Landroid/content/res/Resources;Lcom/ninja/engine/Bm;)V

    invoke-virtual {v0, v12, v13, v1, v9}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v8, Lcom/ninja/engine/o0OOO0oo;

    invoke-direct {v8, v2, v4}, Lcom/ninja/engine/o0OOO0oo;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/Em;)V

    invoke-virtual {v0, v1, v8}, Lcom/ninja/engine/ul;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/Em;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v4, Lcom/ninja/engine/Gv;

    move-object/from16 v8, v16

    invoke-direct {v4, v6, v8, v3}, Lcom/ninja/engine/Gv;-><init>(Ljava/util/List;Lcom/ninja/engine/Bm;Lcom/ninja/engine/o00oooOO;)V

    const-class v6, Lcom/ninja/engine/oo0o00O0;

    move-object/from16 v9, v22

    invoke-virtual {v0, v9, v7, v6, v4}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v9, v14, v6, v8}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v4, Lcom/ninja/engine/oo0o00O;

    invoke-direct {v4}, Lcom/ninja/engine/oo0o00O;-><init>()V

    invoke-virtual {v0, v6, v4}, Lcom/ninja/engine/ul;->OooO0O0(Ljava/lang/Class;Lcom/ninja/engine/Em;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-static {}, Lcom/ninja/engine/kE$OooO00o;->OooO00o()Lcom/ninja/engine/kE$OooO00o;

    move-result-object v4

    const-class v8, Lcom/ninja/engine/oo0o00;

    invoke-virtual {v0, v8, v8, v4}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v4, Lcom/ninja/engine/oo0o0;

    invoke-direct {v4, v2}, Lcom/ninja/engine/oo0o0;-><init>(Lcom/ninja/engine/o0OOOo0;)V

    invoke-virtual {v0, v10, v8, v15, v4}, Lcom/ninja/engine/ul;->OooO0o0(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    const-class v4, Landroid/net/Uri;

    move-object/from16 v9, v20

    move-object/from16 v8, v21

    invoke-virtual {v0, v4, v8, v9}, Lcom/ninja/engine/ul;->OooO0Oo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v10, Lcom/ninja/engine/wm;

    invoke-direct {v10, v9, v2}, Lcom/ninja/engine/wm;-><init>(Lcom/ninja/engine/Dm;Lcom/ninja/engine/o0OOOo0;)V

    invoke-virtual {v0, v4, v15, v10}, Lcom/ninja/engine/ul;->OooO0Oo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/o0OoOo0o$OooO00o;

    invoke-direct {v9}, Lcom/ninja/engine/o0OoOo0o$OooO00o;-><init>()V

    invoke-virtual {v0, v9}, Lcom/ninja/engine/ul;->OooOo0(Lcom/bumptech/glide/load/data/OooO00o$OooO00o;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/o0OoOo00$OooO0O0;

    invoke-direct {v9}, Lcom/ninja/engine/o0OoOo00$OooO0O0;-><init>()V

    const-class v10, Ljava/io/File;

    invoke-virtual {v0, v10, v14, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/oOooO0Oo$OooO0o0;

    invoke-direct {v9}, Lcom/ninja/engine/oOooO0Oo$OooO0o0;-><init>()V

    invoke-virtual {v0, v10, v7, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/oOooO00;

    invoke-direct {v9}, Lcom/ninja/engine/oOooO00;-><init>()V

    invoke-virtual {v0, v10, v10, v9}, Lcom/ninja/engine/ul;->OooO0Oo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/ninja/engine/oOooO0Oo$OooO0O0;

    invoke-direct {v9}, Lcom/ninja/engine/oOooO0Oo$OooO0O0;-><init>()V

    invoke-virtual {v0, v10, v13, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-static {}, Lcom/ninja/engine/kE$OooO00o;->OooO00o()Lcom/ninja/engine/kE$OooO00o;

    move-result-object v9

    invoke-virtual {v0, v10, v10, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v9, Lcom/bumptech/glide/load/data/OooO0OO$OooO00o;

    invoke-direct {v9, v3}, Lcom/bumptech/glide/load/data/OooO0OO$OooO00o;-><init>(Lcom/ninja/engine/o00oooOO;)V

    invoke-virtual {v0, v9}, Lcom/ninja/engine/ul;->OooOo0(Lcom/bumptech/glide/load/data/OooO00o$OooO00o;)Lcom/ninja/engine/ul;

    invoke-static {}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder;->OooO00o()Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder$OooO00o;

    invoke-direct {v0}, Lcom/bumptech/glide/load/data/ParcelFileDescriptorRewinder$OooO00o;-><init>()V

    move-object v3, v1

    move-object/from16 v1, p1

    invoke-virtual {v1, v0}, Lcom/ninja/engine/ul;->OooOo0(Lcom/bumptech/glide/load/data/OooO00o$OooO00o;)Lcom/ninja/engine/ul;

    goto :goto_1

    :cond_4
    move-object v3, v1

    move-object/from16 v1, p1

    :goto_1
    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/oOO0oOO0;->OooO0oO(Landroid/content/Context;)Lcom/ninja/engine/H6;

    move-result-object v0

    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/oOO0oOO0;->OooO0OO(Landroid/content/Context;)Lcom/ninja/engine/H6;

    move-result-object v9

    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/oOO0oOO0;->OooO0o0(Landroid/content/Context;)Lcom/ninja/engine/H6;

    move-result-object v11

    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    move-object/from16 v16, v6

    invoke-virtual {v1, v12, v7, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v6

    const-class v2, Ljava/lang/Integer;

    invoke-virtual {v6, v2, v7, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    move-object/from16 v6, v23

    invoke-virtual {v0, v12, v6, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v2, v6, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v12, v8, v11}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v2, v8, v11}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/Km;->OooO0o(Landroid/content/Context;)Lcom/ninja/engine/H6;

    move-result-object v9

    invoke-virtual {v0, v4, v7, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-static/range {p0 .. p0}, Lcom/ninja/engine/Km;->OooO0o0(Landroid/content/Context;)Lcom/ninja/engine/H6;

    move-result-object v9

    invoke-virtual {v0, v4, v6, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    new-instance v0, Lcom/ninja/engine/Gm$OooO0Oo;

    invoke-direct {v0, v5}, Lcom/ninja/engine/Gm$OooO0Oo;-><init>(Landroid/content/res/Resources;)V

    new-instance v9, Lcom/ninja/engine/Gm$OooO00o;

    invoke-direct {v9, v5}, Lcom/ninja/engine/Gm$OooO00o;-><init>(Landroid/content/res/Resources;)V

    new-instance v11, Lcom/ninja/engine/Gm$OooO0OO;

    invoke-direct {v11, v5}, Lcom/ninja/engine/Gm$OooO0OO;-><init>(Landroid/content/res/Resources;)V

    move-object/from16 v20, v3

    invoke-virtual {v1, v2, v4, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v3

    invoke-virtual {v3, v12, v4, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v2, v6, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v12, v6, v9}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v2, v7, v11}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v12, v7, v11}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    new-instance v0, Lcom/ninja/engine/oO0oOoO0$OooO0OO;

    invoke-direct {v0}, Lcom/ninja/engine/oO0oOoO0$OooO0OO;-><init>()V

    const-class v2, Ljava/lang/String;

    invoke-virtual {v1, v2, v7, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/oO0oOoO0$OooO0OO;

    invoke-direct {v3}, Lcom/ninja/engine/oO0oOoO0$OooO0OO;-><init>()V

    invoke-virtual {v0, v4, v7, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/cw$OooO0OO;

    invoke-direct {v3}, Lcom/ninja/engine/cw$OooO0OO;-><init>()V

    invoke-virtual {v0, v2, v7, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/cw$OooO0O0;

    invoke-direct {v3}, Lcom/ninja/engine/cw$OooO0O0;-><init>()V

    invoke-virtual {v0, v2, v13, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/cw$OooO00o;

    invoke-direct {v3}, Lcom/ninja/engine/cw$OooO00o;-><init>()V

    invoke-virtual {v0, v2, v6, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v2, Lcom/ninja/engine/o0O00O0$OooO0OO;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/ninja/engine/o0O00O0$OooO0OO;-><init>(Landroid/content/res/AssetManager;)V

    invoke-virtual {v0, v4, v7, v2}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v2, Lcom/ninja/engine/o0O00O0$OooO0O0;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/ninja/engine/o0O00O0$OooO0O0;-><init>(Landroid/content/res/AssetManager;)V

    invoke-virtual {v0, v4, v6, v2}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v2, Lcom/ninja/engine/O5$OooO00o;

    move-object/from16 v3, p0

    move-object/from16 v9, p4

    invoke-direct {v2, v3}, Lcom/ninja/engine/O5$OooO00o;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v4, v7, v2}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v2, Lcom/ninja/engine/R5$OooO00o;

    invoke-direct {v2, v3}, Lcom/ninja/engine/R5$OooO00o;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v4, v7, v2}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    const/16 v0, 0x1d

    move/from16 v2, v17

    if-lt v2, v0, :cond_5

    new-instance v0, Lcom/ninja/engine/Ki$OooO0OO;

    invoke-direct {v0, v3}, Lcom/ninja/engine/Ki$OooO0OO;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v4, v7, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    new-instance v0, Lcom/ninja/engine/Ki$OooO0O0;

    invoke-direct {v0, v3}, Lcom/ninja/engine/Ki$OooO0O0;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v4, v13, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    :cond_5
    new-instance v0, Lcom/ninja/engine/JE$OooO0Oo;

    move-object/from16 v11, v19

    invoke-direct {v0, v11}, Lcom/ninja/engine/JE$OooO0Oo;-><init>(Landroid/content/ContentResolver;)V

    invoke-virtual {v1, v4, v7, v0}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v12, Lcom/ninja/engine/JE$OooO0O0;

    invoke-direct {v12, v11}, Lcom/ninja/engine/JE$OooO0O0;-><init>(Landroid/content/ContentResolver;)V

    invoke-virtual {v0, v4, v13, v12}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v12, Lcom/ninja/engine/JE$OooO00o;

    invoke-direct {v12, v11}, Lcom/ninja/engine/JE$OooO00o;-><init>(Landroid/content/ContentResolver;)V

    invoke-virtual {v0, v4, v6, v12}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v6, Lcom/ninja/engine/NE$OooO00o;

    invoke-direct {v6}, Lcom/ninja/engine/NE$OooO00o;-><init>()V

    invoke-virtual {v0, v4, v7, v6}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v6, Lcom/ninja/engine/ME$OooO00o;

    invoke-direct {v6}, Lcom/ninja/engine/ME$OooO00o;-><init>()V

    const-class v11, Ljava/net/URL;

    invoke-virtual {v0, v11, v7, v6}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v6, Lcom/ninja/engine/N5$OooO00o;

    invoke-direct {v6, v3}, Lcom/ninja/engine/N5$OooO00o;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v4, v10, v6}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/ooOO00o$OooO00o;

    invoke-direct {v3}, Lcom/ninja/engine/ooOO00o$OooO00o;-><init>()V

    const-class v6, Lcom/ninja/engine/oo0o0oo0;

    invoke-virtual {v0, v6, v7, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/o0OoOOoO$OooO00o;

    invoke-direct {v3}, Lcom/ninja/engine/o0OoOOoO$OooO00o;-><init>()V

    const-class v6, [B

    invoke-virtual {v0, v6, v14, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/o0OoOOoO$OooO0Oo;

    invoke-direct {v3}, Lcom/ninja/engine/o0OoOOoO$OooO0Oo;-><init>()V

    invoke-virtual {v0, v6, v7, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-static {}, Lcom/ninja/engine/kE$OooO00o;->OooO00o()Lcom/ninja/engine/kE$OooO00o;

    move-result-object v3

    invoke-virtual {v0, v4, v4, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-static {}, Lcom/ninja/engine/kE$OooO00o;->OooO00o()Lcom/ninja/engine/kE$OooO00o;

    move-result-object v3

    invoke-virtual {v0, v8, v8, v3}, Lcom/ninja/engine/ul;->OooO0OO(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/H6;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/jE;

    invoke-direct {v3}, Lcom/ninja/engine/jE;-><init>()V

    invoke-virtual {v0, v8, v8, v3}, Lcom/ninja/engine/ul;->OooO0Oo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/o0OOOO0;

    invoke-direct {v3, v5}, Lcom/ninja/engine/o0OOOO0;-><init>(Landroid/content/res/Resources;)V

    move-object/from16 v4, v20

    invoke-virtual {v0, v15, v4, v3}, Lcom/ninja/engine/ul;->OooOo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Jm;)Lcom/ninja/engine/ul;

    move-result-object v0

    invoke-virtual {v0, v15, v6, v9}, Lcom/ninja/engine/ul;->OooOo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Jm;)Lcom/ninja/engine/ul;

    move-result-object v0

    new-instance v3, Lcom/ninja/engine/oOOOOoO0;

    move-object/from16 v7, p2

    move-object/from16 v10, v18

    invoke-direct {v3, v7, v9, v10}, Lcom/ninja/engine/oOOOOoO0;-><init>(Lcom/ninja/engine/o0OOOo0;Lcom/ninja/engine/Jm;Lcom/ninja/engine/Jm;)V

    invoke-virtual {v0, v8, v6, v3}, Lcom/ninja/engine/ul;->OooOo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Jm;)Lcom/ninja/engine/ul;

    move-result-object v0

    move-object/from16 v3, v16

    invoke-virtual {v0, v3, v6, v10}, Lcom/ninja/engine/ul;->OooOo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Jm;)Lcom/ninja/engine/ul;

    const/16 v0, 0x17

    if-lt v2, v0, :cond_6

    invoke-static/range {p2 .. p2}, Lcom/ninja/engine/dG;->OooO0Oo(Lcom/ninja/engine/o0OOOo0;)Lcom/ninja/engine/Bm;

    move-result-object v0

    invoke-virtual {v1, v14, v15, v0}, Lcom/ninja/engine/ul;->OooO0Oo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    new-instance v2, Lcom/ninja/engine/o0OOO0oO;

    invoke-direct {v2, v5, v0}, Lcom/ninja/engine/o0OOO0oO;-><init>(Landroid/content/res/Resources;Lcom/ninja/engine/Bm;)V

    invoke-virtual {v1, v14, v4, v2}, Lcom/ninja/engine/ul;->OooO0Oo(Ljava/lang/Class;Ljava/lang/Class;Lcom/ninja/engine/Bm;)Lcom/ninja/engine/ul;

    :cond_6
    return-void
.end method

.method public static OooO0OO(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/ul;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)V
    .locals 1
    .param p4    # Lcom/ninja/engine/o00oOOo0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/bumptech/glide/OooO00o;",
            "Lcom/ninja/engine/ul;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo0o0OoO;",
            ">;",
            "Lcom/ninja/engine/o00oOOo0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/ninja/engine/oo0o0OoO;

    .line 16
    .line 17
    :try_start_0
    invoke-interface {v0, p0, p1, p2}, Lcom/ninja/engine/oo0o0OoO;->OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/ul;)V
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p0

    .line 22
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    new-instance p2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string p3, "Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you\'re using Glide v4. You\'ll need to find and remove (or update) the offending dependency. The v3 module name is: "

    .line 30
    .line 31
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :cond_0
    if-eqz p4, :cond_1

    .line 54
    .line 55
    invoke-virtual {p4, p0, p1, p2}, Lcom/ninja/engine/O00oOoO0;->OooO0O0(Landroid/content/Context;Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/ul;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
.end method

.method public static OooO0Oo(Lcom/bumptech/glide/OooO00o;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)Lcom/ninja/engine/oo0o0oO$OooO0O0;
    .locals 1
    .param p2    # Lcom/ninja/engine/o00oOOo0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/OooO00o;",
            "Ljava/util/List<",
            "Lcom/ninja/engine/oo0o0OoO;",
            ">;",
            "Lcom/ninja/engine/o00oOOo0;",
            ")",
            "Lcom/ninja/engine/oo0o0oO$OooO0O0<",
            "Lcom/ninja/engine/ul;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/bumptech/glide/OooO0o0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/bumptech/glide/OooO0o0$OooO00o;-><init>(Lcom/bumptech/glide/OooO00o;Ljava/util/List;Lcom/ninja/engine/o00oOOo0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
