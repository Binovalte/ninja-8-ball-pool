.class public final Lcom/ninja/engine/OO00O00;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/OO00O00$OooO0OO;,
        Lcom/ninja/engine/OO00O00$OooO0O0;,
        Lcom/ninja/engine/OO00O00$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Landroid/content/Context;)Lcom/ninja/engine/oO0000OO;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o00OO0OO;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/OO00O00;->OooO0OO(Landroid/content/Context;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/ninja/engine/OO00O00$OooO0OO;->OooO00o(Ljava/lang/Object;)Landroid/os/LocaleList;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lcom/ninja/engine/oO0000OO;->OooOOOO(Landroid/os/LocaleList;)Lcom/ninja/engine/oO0000OO;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-static {}, Lcom/ninja/engine/oO0000OO;->OooO0oO()Lcom/ninja/engine/oO0000OO;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-static {p0}, Lcom/ninja/engine/o00oOo0O;->OooO0O0(Landroid/content/Context;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Lcom/ninja/engine/oO0000OO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oO0000OO;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public static OooO0O0(Landroid/content/res/Configuration;)Lcom/ninja/engine/oO0000OO;
    .locals 2
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/OO00O00$OooO0O0;->OooO00o(Landroid/content/res/Configuration;)Lcom/ninja/engine/oO0000OO;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 13
    .line 14
    invoke-static {p0}, Lcom/ninja/engine/OO00O00$OooO00o;->OooO00o(Ljava/util/Locale;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lcom/ninja/engine/oO0000OO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oO0000OO;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static OooO0OO(Landroid/content/Context;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/am;
        value = 0x21
    .end annotation

    .line 1
    const-string v0, "locale"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static OooO0Oo(Landroid/content/Context;)Lcom/ninja/engine/oO0000OO;
    .locals 3
    .param p0    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/o00OO0OO;
    .end annotation

    .line 1
    invoke-static {}, Lcom/ninja/engine/oO0000OO;->OooO0oO()Lcom/ninja/engine/oO0000OO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x21

    .line 8
    .line 9
    if-lt v1, v2, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/OO00O00;->OooO0OO(Landroid/content/Context;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-static {p0}, Lcom/ninja/engine/OO00O00$OooO0OO;->OooO0O0(Ljava/lang/Object;)Landroid/os/LocaleList;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Lcom/ninja/engine/oO0000OO;->OooOOOO(Landroid/os/LocaleList;)Lcom/ninja/engine/oO0000OO;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-static {p0}, Lcom/ninja/engine/OO00O00;->OooO0O0(Landroid/content/res/Configuration;)Lcom/ninja/engine/oO0000OO;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :cond_1
    :goto_0
    return-object v0
.end method
