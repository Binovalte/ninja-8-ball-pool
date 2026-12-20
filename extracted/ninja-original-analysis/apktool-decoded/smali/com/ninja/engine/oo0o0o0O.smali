.class public Lcom/ninja/engine/oo0o0o0O;
.super Lcom/ninja/engine/Ml;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/ninja/engine/Ml<",
        "TTranscodeType;>;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/Sl;Ljava/lang/Class;Landroid/content/Context;)V
    .locals 0
    .param p1    # Lcom/bumptech/glide/OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Sl;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/OooO00o;",
            "Lcom/ninja/engine/Sl;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ninja/engine/Ml;-><init>(Lcom/bumptech/glide/OooO00o;Lcom/ninja/engine/Sl;Ljava/lang/Class;Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Lcom/ninja/engine/Ml;)V
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Ml;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "Lcom/ninja/engine/Ml<",
            "*>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/Ml;-><init>(Ljava/lang/Class;Lcom/ninja/engine/Ml;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic OooO(Landroid/graphics/Bitmap;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o0O0ooO(Landroid/graphics/Bitmap;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0OO(Ljava/net/URL;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/net/URL;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00OO(Ljava/net/URL;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0Oo(Landroid/net/Uri;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O000(Landroid/net/Uri;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o(Ljava/io/File;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O000o(Ljava/io/File;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0o0([B)Ljava/lang/Object;
    .locals 0
    .param p1    # [B
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00Oo([B)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooO0oO(Landroid/graphics/drawable/Drawable;)Ljava/lang/Object;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00oOoo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOO0(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OOooO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000o00o(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00O(Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOOO()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->oooo00o()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOOOo(Ljava/lang/Integer;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation build Lcom/ninja/engine/Gk;
        .end annotation

        .annotation build Lcom/ninja/engine/Ka;
        .end annotation

        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00(Ljava/lang/Integer;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOOo0()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0O0()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOOoo()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0O()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOo()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0o()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOo0(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->oOO00O(Ljava/lang/String;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOo00()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0OO()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOo0O()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0Oo()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000o0o0(Ljava/lang/Class;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oOO0oo0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000o0oO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoOO()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0oo()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOoo(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOOO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000oo00(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOoo0()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000oOoo()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOooO(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap$CompressFormat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000oo0(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic OooOooo(I)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0x64L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000oo0O(I)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000ooo0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo000(I)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000oo0o(I)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo00O(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000oo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo00o(I)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000ooOO(I)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0O0()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000ooo()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic Oooo0OO(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0ooooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000oooO(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic Oooo0o0(J)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0O;->o000oooo(J)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0Oo()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o00()Lcom/ninja/engine/oo0o0o0O;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    const-class v1, Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {v0, v1, p0}, Lcom/ninja/engine/oo0o0o0O;-><init>(Ljava/lang/Class;Lcom/ninja/engine/Ml;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/ninja/engine/Ml;->o0O0O00:Lcom/ninja/engine/Vl;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oo0o0o0O;->o000o00o(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/oo0o0o0O;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public bridge synthetic o000(Ljava/lang/Object;)Lcom/ninja/engine/Ml;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000ooO(Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000(F)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->oo0oOO0(F)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o00000(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0OO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000000(I)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0O0o(I)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000000O(II)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0O;->o00O0OO0(II)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000000o(I)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->oo0o0O0(I)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o00000O0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/Gh;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0OOO(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o00000oO(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/uc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0O;->o00O0OOo(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o00000oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0Oo0(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000O(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0O;->o00O0o(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000O00(Z)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0Oo(Z)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000O0O(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0o0o(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000OO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # [Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0oO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000OOO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # [Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0oOO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000OOo(Z)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0oo0(Z)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000Oo(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Lcom/ninja/engine/Rl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000o00O(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000Oo0(Z)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0oo(Z)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OOooO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000o00o(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000oO(I)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0o0O(I)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000oO0()Lcom/ninja/engine/Ml;
    .locals 1
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o000o0Oo()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0000oo(Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Landroid/content/res/Resources$Theme;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0OoO(Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0000ooO(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Lcom/ninja/engine/Ml;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o000ooO0(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000O(Ljava/io/File;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O000o(Ljava/io/File;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000O000()Lcom/ninja/engine/Ml;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o00()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o000O0O0(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Lcom/ninja/engine/Rl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0000(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000O0o0(Landroid/graphics/Bitmap;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o0O0ooO(Landroid/graphics/Bitmap;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000O0oO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00oOoo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000O0oo(Landroid/net/Uri;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O000(Landroid/net/Uri;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000OO00(Ljava/lang/Integer;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation build Lcom/ninja/engine/Gk;
        .end annotation

        .annotation build Lcom/ninja/engine/Ka;
        .end annotation

        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00(Ljava/lang/Integer;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000OO0o(Ljava/lang/String;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->oOO00O(Ljava/lang/String;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000OOO(Ljava/net/URL;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Ljava/net/URL;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00OO(Ljava/net/URL;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000OOo(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0O;->o00O0O0O(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000OOo0([B)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # [B
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00Oo([B)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000Ooo0(F)Lcom/ninja/engine/Ml;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0Ooo(F)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000OooO(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Lcom/ninja/engine/Ml;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0o00(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000Oooo(Ljava/util/List;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00oOOo(Ljava/util/List;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000o00(Lcom/ninja/engine/sB;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Lcom/ninja/engine/sB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0oOo(Lcom/ninja/engine/sB;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o000o000([Lcom/ninja/engine/Ml;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # [Lcom/ninja/engine/Ml;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0o0([Lcom/ninja/engine/Ml;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o000o00O(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/Rl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Rl<",
            "TTranscodeType;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o0000Oo(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o00o(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/o0OOooO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0OOooO0<",
            "*>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o0000OoO(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0O()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOoo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000o0O0()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOo0()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000o0OO()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOo00()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000o0Oo()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/Ml;->o0000oO0()Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000o0o()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000o0o0(Ljava/lang/Class;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0oO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/oOO0oo0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOO0oo0o;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOoO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0oo()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOoOO()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000oOoo()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOoo0()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000oo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo00O(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oo0(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap$CompressFormat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap$CompressFormat;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOooO(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oo00(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOOO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oOOOO0Oo;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOoo(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oo0O(I)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
            to = 0x64L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOooo(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oo0o(I)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo000(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000ooO(Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000(Ljava/lang/Object;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000ooO0(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/Ml;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Ml<",
            "TTranscodeType;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o0000ooO(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000ooOO(I)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo00o(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000ooo()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->Oooo0O0()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000ooo0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oooO(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0ooooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oO0ooooo;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo0OO(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oooo(J)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->Oooo0o0(J)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0OOO0o()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o00O00(Ljava/lang/Integer;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation build Lcom/ninja/engine/Gk;
        .end annotation

        .annotation build Lcom/ninja/engine/Ka;
        .end annotation

        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000OO00(Ljava/lang/Integer;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O000(Landroid/net/Uri;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000O0oo(Landroid/net/Uri;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0000(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/Rl;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Rl<",
            "TTranscodeType;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000O0O0(Lcom/ninja/engine/Rl;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O000o(Ljava/io/File;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000O(Ljava/io/File;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00O(Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o0OoO0o(Ljava/lang/Object;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00OO(Ljava/net/URL;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/net/URL;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000OOO(Ljava/net/URL;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00Oo([B)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # [B
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000OOo0([B)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00o(Z)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0ooOO0(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00o0()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o00oO0O()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o00O00oO()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0ooOOo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o00O0O0(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0O0O00(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0O00()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0Oo0oo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public o00O0O0O(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TY;>;",
            "Lcom/ninja/engine/EA<",
            "TY;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o000OOo(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0O0o(I)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o000000(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o00000(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OO0(II)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o000000O(II)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OOO(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/Gh;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Gh;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o00000O0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OOo(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/uc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/uc<",
            "TY;>;TY;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o00000oO(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0Oo(Z)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000O00(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0Oo0(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o00000oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OoO(Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/content/res/Resources$Theme;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources$Theme;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000oo(Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0Ooo(F)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000Ooo0(F)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0o(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TY;>;",
            "Lcom/ninja/engine/EA<",
            "TY;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o0000O(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public final varargs o00O0o0([Lcom/ninja/engine/Ml;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # [Lcom/ninja/engine/Ml;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/Ml<",
            "TTranscodeType;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000o000([Lcom/ninja/engine/Ml;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0o00(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/Ml;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Ml<",
            "TTranscodeType;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000OooO(Lcom/ninja/engine/Ml;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0o0O(I)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000oO(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0o0o(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000O0O(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public varargs o00O0oO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # [Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000OO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public varargs o00O0oOO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # [Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/ninja/engine/EA<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000OOO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0oOo(Lcom/ninja/engine/sB;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Lcom/ninja/engine/sB;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/sB<",
            "*-TTranscodeType;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000o00(Lcom/ninja/engine/sB;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0oo(Z)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000Oo0(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0oo0(Z)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000OOo(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic o00oO0O()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o00O00o0()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o00oOOo(Ljava/util/List;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ninja/engine/Ml<",
            "TTranscodeType;>;>;)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000Oooo(Ljava/util/List;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00oOoo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/drawable/Drawable;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000O0oO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic o0O0O00(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .param p1    # Lcom/ninja/engine/EA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O0O0(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0O0ooO(Landroid/graphics/Bitmap;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Landroid/graphics/Bitmap;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000O0o0(Landroid/graphics/Bitmap;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic o0OOO0o()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o00O0()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0Oo0oo()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o00O0O00()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0OoO0o(Ljava/lang/Object;)Lcom/ninja/engine/Ml;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00O(Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0ooOO0(Z)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0O;->o00O00o(Z)Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o0ooOOo()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->o00O00oO()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic o0ooOoO()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0O;->oo00o()Lcom/ninja/engine/oo0o0o0O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public oOO00O(Ljava/lang/String;)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/Ml;->o000OO0o(Ljava/lang/String;)Lcom/ninja/engine/Ml;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public oo00o()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0ooOoO()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method

.method public oo0o0O0(I)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o000000o(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public oo0oOO0(F)Lcom/ninja/engine/oo0o0o0O;
    .locals 0
    .param p1    # F
        .annotation build Lcom/ninja/engine/oo000OO;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000(F)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object p1
.end method

.method public oooo00o()Lcom/ninja/engine/oo0o0o0O;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0o0o0O<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0O;

    .line 6
    .line 7
    return-object v0
.end method
