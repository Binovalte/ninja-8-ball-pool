.class public Lcom/ninja/engine/o00OoOO0$OooOOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x18
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooOOO0"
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

.method public static OooO00o(Landroid/content/res/Configuration;Landroid/content/res/Configuration;Landroid/content/res/Configuration;)V
    .locals 1
    .param p0    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Configuration;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OoOO;->OooO00o(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/o00OoOO;->OooO00o(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p0, v0}, Lcom/ninja/engine/o00OoOOO;->OooO00o(Landroid/os/LocaleList;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    invoke-static {p2, v0}, Lcom/ninja/engine/o00OoOOo;->OooO00o(Landroid/content/res/Configuration;Landroid/os/LocaleList;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p1, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 19
    .line 20
    iput-object p0, p2, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static OooO0O0(Landroid/content/res/Configuration;)Lcom/ninja/engine/oO0000OO;
    .locals 0
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/o00OoOO;->OooO00o(Landroid/content/res/Configuration;)Landroid/os/LocaleList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o00OoOoo;->OooO00o(Landroid/os/LocaleList;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/ninja/engine/oO0000OO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oO0000OO;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static OooO0OO(Lcom/ninja/engine/oO0000OO;)V
    .locals 0
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0000OO;->OooOOO0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/ninja/engine/o00OoOo0;->OooO00o(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, Lcom/ninja/engine/o00OoOo;->OooO00o(Landroid/os/LocaleList;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static OooO0Oo(Landroid/content/res/Configuration;Lcom/ninja/engine/oO0000OO;)V
    .locals 0
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/oO0000OO;->OooOOO0()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/o00OoOo0;->OooO00o(Ljava/lang/String;)Landroid/os/LocaleList;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p0, p1}, Lcom/ninja/engine/o00OoOOo;->OooO00o(Landroid/content/res/Configuration;Landroid/os/LocaleList;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
