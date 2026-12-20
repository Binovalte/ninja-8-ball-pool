.class public final Lcom/ninja/engine/oo0o0o0;
.super Lcom/ninja/engine/Vl;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field public static o0OO00O:Lcom/ninja/engine/oo0o0o0;

.field public static o0OOO0o:Lcom/ninja/engine/oo0o0o0;

.field public static o0Oo0oo:Lcom/ninja/engine/oo0o0o0;

.field public static o0ooOOo:Lcom/ninja/engine/oo0o0o0;

.field public static o0ooOoO:Lcom/ninja/engine/oo0o0o0;

.field public static oo0o0Oo:Lcom/ninja/engine/oo0o0o0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static o000OO00(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/EA;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o00O0OOO(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000OO0o()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0OOO0o:Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o0OoO0o()Lcom/ninja/engine/oo0o0o0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000O()Lcom/ninja/engine/oo0o0o0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/ninja/engine/oo0o0o0;->o0OOO0o:Lcom/ninja/engine/oo0o0o0;

    .line 19
    .line 20
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0OOO0o:Lcom/ninja/engine/oo0o0o0;

    .line 21
    .line 22
    return-object v0
.end method

.method public static o000OOo0()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0ooOoO:Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000OOO()Lcom/ninja/engine/oo0o0o0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000O()Lcom/ninja/engine/oo0o0o0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/ninja/engine/oo0o0o0;->o0ooOoO:Lcom/ninja/engine/oo0o0o0;

    .line 19
    .line 20
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0ooOoO:Lcom/ninja/engine/oo0o0o0;

    .line 21
    .line 22
    return-object v0
.end method

.method public static o000Oo(Ljava/lang/Class;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Ljava/lang/Class;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o000Oo0o(Ljava/lang/Class;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000Oo00()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0Oo0oo:Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000OOoO()Lcom/ninja/engine/oo0o0o0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000O()Lcom/ninja/engine/oo0o0o0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/ninja/engine/oo0o0o0;->o0Oo0oo:Lcom/ninja/engine/oo0o0o0;

    .line 19
    .line 20
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0Oo0oo:Lcom/ninja/engine/oo0o0o0;

    .line 21
    .line 22
    return-object v0
.end method

.method public static o000Ooo0(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/oOO0oo0o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o000OoOo(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000o00(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/oOOOO0Oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o000o000(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000o00o(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Landroid/graphics/Bitmap$CompressFormat;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o000o00O(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000o0O0(I)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # I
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
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->oooo00o(I)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000o0Oo(I)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o000o0O(I)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000o0o0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o000o0OO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000oOoo()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0ooOOo:Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000o0oo()Lcom/ninja/engine/oo0o0o0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000O()Lcom/ninja/engine/oo0o0o0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/ninja/engine/oo0o0o0;->o0ooOOo:Lcom/ninja/engine/oo0o0o0;

    .line 19
    .line 20
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0ooOOo:Lcom/ninja/engine/oo0o0o0;

    .line 21
    .line 22
    return-object v0
.end method

.method public static o000oo0(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/oO0ooooo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o000oo00(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000oo0o(J)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # J
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000oo0O(J)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o000ooO()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0OO00O:Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000Oooo()Lcom/ninja/engine/oo0o0o0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000O()Lcom/ninja/engine/oo0o0o0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/ninja/engine/oo0o0o0;->o0OO00O:Lcom/ninja/engine/oo0o0o0;

    .line 19
    .line 20
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->o0OO00O:Lcom/ninja/engine/oo0o0o0;

    .line 21
    .line 22
    return-object v0
.end method

.method public static o000ooO0()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->oo0o0Oo:Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000OooO()Lcom/ninja/engine/oo0o0o0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/oo0o0o0;->o000O()Lcom/ninja/engine/oo0o0o0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/ninja/engine/oo0o0o0;->oo0o0Oo:Lcom/ninja/engine/oo0o0o0;

    .line 19
    .line 20
    :cond_0
    sget-object v0, Lcom/ninja/engine/oo0o0o0;->oo0o0Oo:Lcom/ninja/engine/oo0o0o0;

    .line 21
    .line 22
    return-object v0
.end method

.method public static o000ooo0(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/uc;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/ninja/engine/uc<",
            "TT;>;TT;)",
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O00oO(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O0(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->oo00o(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O00(II)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O000(II)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O000o(I)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o00oOoo(I)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O00OO(I)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # I
        .annotation build Lcom/ninja/engine/oOOOo00;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o00O00O(I)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O00Oo(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Landroid/graphics/drawable/Drawable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->oOO00O(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O00o(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # Lcom/ninja/engine/Gh;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o00O00o0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O0O0(F)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # F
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
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o00O0O00(F)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O0O0o(Z)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->o00O0O0O(Z)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static o00O0OO(I)Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .param p0    # I
        .annotation build Lcom/ninja/engine/ooOoOooO;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oo0o0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/oo0o0o0;->oo0o0O0(I)Lcom/ninja/engine/oo0o0o0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000O0oo(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000O()Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOOo0()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o0OoO0o()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000OOO()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000OoOO()Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic OooOo00()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000OOoO()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000Oo0O()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000Oo0o(Ljava/lang/Class;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000OoOo(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000OooO()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000o000(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000Oooo()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000o00O(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->oooo00o(I)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000o0oO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000o0O(I)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000o0OO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000o0o(I)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000o0oo()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000oo00(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0;->o000oo0O(J)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000Oo0O()Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o00()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0Oo0oo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0O00(F)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->oOO00O(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00oOoo(I)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0;->o00O000(II)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O00O(I)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O00o0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0;->o00O00oO(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->oo00o(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0;->o00O0OOo(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0O0O(Z)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0OOO(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;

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

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0Oo0([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;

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

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->oo0oOO0([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0Oo(Z)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0OoO(Z)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->oo0o0O0(I)Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0OO0(Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o000O()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000O0oo(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOO0(Lcom/ninja/engine/o0OOooO0;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000OOO()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOoo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/oo0o0o0;->o0O0ooO(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o000OOoO()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOo00()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000Oo0O()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOo0O()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000Oo0o(Ljava/lang/Class;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000OoOO()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000OoOo(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOoO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000OooO()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOoOO()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000Oooo()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOoo0()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000o000(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOoo(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o00O(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOooO(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0O(I)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo000(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0OO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo00O(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0o(I)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo00o(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0oO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000o0oo()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->Oooo0O0()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000oo()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o00oO0O()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000oo00(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo0OO(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000oo0O(J)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->Oooo0o0(J)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000ooOO(Z)Lcom/ninja/engine/oo0o0o0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0ooOO0(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o000ooo()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0ooOOo()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000oooO()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0ooOoO()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o000oooo()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->o0OOO0o()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public o00O000(II)Lcom/ninja/engine/oo0o0o0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o000000O(II)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0000(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0O0O00(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00O(I)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o000000o(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00o0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o00000O0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O00oO(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o00000oO(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0O00(F)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000(F)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0O0O(Z)Lcom/ninja/engine/oo0o0o0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000O00(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OO0(Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000oo(Landroid/content/res/Resources$Theme;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OOO(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000O0O(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OOo(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o0000O(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0Oo(Z)Lcom/ninja/engine/oo0o0o0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000OOo(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public final varargs o00O0Oo0([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000OO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public o00O0OoO(Z)Lcom/ninja/engine/oo0o0o0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000Oo0(Z)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic o00oO0O()Lcom/ninja/engine/o0OOooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000oo()Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o00oOoo(I)Lcom/ninja/engine/oo0o0o0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o000000(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o00O0000(Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0O0ooO(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/o0OOooO0;->o000OOo(Ljava/lang/Class;Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000oooo()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o00()Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public o0OoO0o()Lcom/ninja/engine/oo0o0o0;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOo0()Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object v0
.end method

.method public bridge synthetic o0ooOO0(Z)Lcom/ninja/engine/o0OOooO0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oo0o0o0;->o000ooOO(Z)Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000ooo()Lcom/ninja/engine/oo0o0o0;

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
    invoke-virtual {p0}, Lcom/ninja/engine/oo0o0o0;->o000oooO()Lcom/ninja/engine/oo0o0o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public oOO00O(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o00000(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public oo00o(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o00000oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public oo0o0O0(I)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000oO(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public final varargs oo0oOO0([Lcom/ninja/engine/EA;)Lcom/ninja/engine/oo0o0o0;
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
            "Lcom/ninja/engine/oo0o0o0;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation runtime Ljava/lang/SafeVarargs;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->o0000OOO([Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method

.method public oooo00o(I)Lcom/ninja/engine/oo0o0o0;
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
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->OooOooo(I)Lcom/ninja/engine/o0OOooO0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/ninja/engine/oo0o0o0;

    .line 6
    .line 7
    return-object p1
.end method
