.class public Lcom/ninja/engine/Vl;
.super Lcom/ninja/engine/o0OOooO0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/o0OOooO0<",
        "Lcom/ninja/engine/Vl;",
        ">;"
    }
.end annotation


# static fields
.field public static o00Oo0:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public static o00Ooo:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public static o00o0O:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public static o00oO0O:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public static o00oO0o:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public static o00ooo:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public static o0ooOO0:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public static oo000o:Lcom/ninja/engine/Vl;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0OOooO0;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static o000()Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Vl;->o00o0O:Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->Oooo0O0()Lcom/ninja/engine/o0OOooO0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/Vl;->o00o0O:Lcom/ninja/engine/Vl;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/ninja/engine/Vl;->o00o0O:Lcom/ninja/engine/Vl;

    .line 25
    .line 26
    return-object v0
.end method

.method public static o0000Oo(Lcom/ninja/engine/EA;)Lcom/ninja/engine/Vl;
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
            "Lcom/ninja/engine/Vl;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->o0000O0O(Lcom/ninja/engine/EA;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o0000OoO()Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Vl;->oo000o:Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOo0()Lcom/ninja/engine/o0OOooO0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/Vl;->oo000o:Lcom/ninja/engine/Vl;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/ninja/engine/Vl;->oo000o:Lcom/ninja/engine/Vl;

    .line 25
    .line 26
    return-object v0
.end method

.method public static o0000o(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->OooOoO(Lcom/ninja/engine/oOO0oo0o;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o0000o0()Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Vl;->o00ooo:Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOoo()Lcom/ninja/engine/o0OOooO0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/Vl;->o00ooo:Lcom/ninja/engine/Vl;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/ninja/engine/Vl;->o00ooo:Lcom/ninja/engine/Vl;

    .line 25
    .line 26
    return-object v0
.end method

.method public static o0000o0O()Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Vl;->o00oO0o:Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOo00()Lcom/ninja/engine/o0OOooO0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/Vl;->o00oO0o:Lcom/ninja/engine/Vl;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/ninja/engine/Vl;->o00oO0o:Lcom/ninja/engine/Vl;

    .line 25
    .line 26
    return-object v0
.end method

.method public static o0000o0o(Ljava/lang/Class;)Lcom/ninja/engine/Vl;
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
            "Lcom/ninja/engine/Vl;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->OooOo0o(Ljava/lang/Class;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o0000oO0(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->OooOoo(Lcom/ninja/engine/oOOOO0Oo;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o0000oOO(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->OooOooO(Landroid/graphics/Bitmap$CompressFormat;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o0000oOo(I)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->OooOooo(I)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o0000oo0(I)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->Oooo000(I)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o0000ooO(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->Oooo00O(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O0(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->o00000(Landroid/graphics/drawable/Drawable;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O00(II)Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/o0OOooO0;->o000000O(II)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O000(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->Oooo0OO(Lcom/ninja/engine/oO0ooooo;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O00O(I)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->o000000o(I)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O0O(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/Vl;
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
            "Lcom/ninja/engine/Vl;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/o0OOooO0;->o00000oO(Lcom/ninja/engine/uc;Ljava/lang/Object;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O0O0(F)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->o0000(F)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O0Oo(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->o00000O0(Lcom/ninja/engine/Gh;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000O0o()Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Vl;->o0ooOO0:Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOoOO()Lcom/ninja/engine/o0OOooO0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/Vl;->o0ooOO0:Lcom/ninja/engine/Vl;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/ninja/engine/Vl;->o0ooOO0:Lcom/ninja/engine/Vl;

    .line 25
    .line 26
    return-object v0
.end method

.method public static o000O0o0(Z)Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    sget-object p0, Lcom/ninja/engine/Vl;->o00Oo0:Lcom/ninja/engine/Vl;

    .line 4
    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    new-instance p0, Lcom/ninja/engine/Vl;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OOooO0;->o0000O00(Z)Lcom/ninja/engine/o0OOooO0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 24
    .line 25
    sput-object p0, Lcom/ninja/engine/Vl;->o00Oo0:Lcom/ninja/engine/Vl;

    .line 26
    .line 27
    :cond_0
    sget-object p0, Lcom/ninja/engine/Vl;->o00Oo0:Lcom/ninja/engine/Vl;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    sget-object p0, Lcom/ninja/engine/Vl;->o00Ooo:Lcom/ninja/engine/Vl;

    .line 31
    .line 32
    if-nez p0, :cond_2

    .line 33
    .line 34
    new-instance p0, Lcom/ninja/engine/Vl;

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-virtual {p0, v0}, Lcom/ninja/engine/o0OOooO0;->o0000O00(Z)Lcom/ninja/engine/o0OOooO0;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 51
    .line 52
    sput-object p0, Lcom/ninja/engine/Vl;->o00Ooo:Lcom/ninja/engine/Vl;

    .line 53
    .line 54
    :cond_2
    sget-object p0, Lcom/ninja/engine/Vl;->o00Ooo:Lcom/ninja/engine/Vl;

    .line 55
    .line 56
    return-object p0
.end method

.method public static o000O0oO(I)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->o0000oO(I)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000OO0O(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/ninja/engine/o0OOooO0;->o00000oo(Lcom/ninja/engine/ooooOoO;)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000Oo0(I)Lcom/ninja/engine/Vl;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    invoke-static {p0, p0}, Lcom/ninja/engine/Vl;->o000O00(II)Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static o000OoO(J)Lcom/ninja/engine/Vl;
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
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0, p1}, Lcom/ninja/engine/o0OOooO0;->Oooo0o0(J)Lcom/ninja/engine/o0OOooO0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/ninja/engine/Vl;

    .line 11
    .line 12
    return-object p0
.end method

.method public static o000Ooo()Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o0oOooo0;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/Vl;->o00oO0O:Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOoo0()Lcom/ninja/engine/o0OOooO0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOooO0;->OooOOOO()Lcom/ninja/engine/o0OOooO0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/ninja/engine/Vl;

    .line 21
    .line 22
    sput-object v0, Lcom/ninja/engine/Vl;->o00oO0O:Lcom/ninja/engine/Vl;

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/ninja/engine/Vl;->o00oO0O:Lcom/ninja/engine/Vl;

    .line 25
    .line 26
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/ninja/engine/o0OOooO0;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/ninja/engine/o0OOooO0;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
