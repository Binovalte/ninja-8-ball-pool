.class public final Lcom/ninja/engine/view/main/WelcomeActivity;
.super Lcom/ninja/engine/o00OOO00;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\u000b\u001a\u00020\u00062\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/ninja/engine/view/main/WelcomeActivity;",
        "Lcom/ninja/engine/o00OOO00;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "newBase",
        "Lcom/ninja/engine/hE;",
        "attachBaseContext",
        "(Landroid/content/Context;)V",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "app_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/ninja/engine/o00OOO00;-><init>()V

    return-void
.end method


# virtual methods
.method public attachBaseContext(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    const-string v0, "newBase"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/ninja/engine/oO000000;->OooO00o(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    invoke-super {p0, p1}, Lcom/ninja/engine/o00OOO00;->attachBaseContext(Landroid/content/Context;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    invoke-super {p0, p1}, Lcom/ninja/engine/oo0O0000;->onCreate(Landroid/os/Bundle;)V

    :try_start_0
    sget-object v0, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    if-nez v0, :cond_0

    invoke-static {p0}, Lcom/ninja/engine/MainActivity;->OooO00o(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    sget-object v0, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    if-nez v0, :cond_0

    const-string v0, "configuration-app"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    sput-object v0, Lcom/ninja/engine/MainActivity;->OooO0O0:Landroid/content/SharedPreferences;

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const-string v1, "#0D0D1A"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const-string v1, "#0A0A1A"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    sget v0, Lcom/ninja/engine/Yi$OooO0oO;->OooO0O0:I

    invoke-virtual {p0, v0}, Lcom/ninja/engine/o00OOO00;->setContentView(I)V

    if-nez p1, :cond_1

    invoke-virtual {p0}, Lcom/ninja/engine/oo0O0000;->Oooooo()Landroidx/fragment/app/FragmentManager;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/fragment/app/FragmentManager;->OooOo0()Landroidx/fragment/app/OooOO0;

    move-result-object p1

    sget v0, Lcom/ninja/engine/Yi$OooO0o;->OooOoo0:I

    new-instance v1, Lcom/ninja/engine/zu;

    invoke-direct {v1}, Lcom/ninja/engine/zu;-><init>()V

    invoke-virtual {p1, v0, v1}, Landroidx/fragment/app/OooOO0;->OooOoo(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/OooOO0;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/fragment/app/OooOO0;->OooOOo0()I

    :cond_1
    return-void
.end method
