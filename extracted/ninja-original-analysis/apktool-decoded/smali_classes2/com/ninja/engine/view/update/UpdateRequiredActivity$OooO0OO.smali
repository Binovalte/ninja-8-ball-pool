.class public final Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Ob;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000ooO(Landroid/widget/Button;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

.field public final synthetic OooO0O0:Ljava/io/File;

.field public final synthetic OooO0OO:Landroid/widget/Button;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;Landroid/widget/Button;)V
    .locals 0

    iput-object p1, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO00o:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    iput-object p2, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0O0:Ljava/io/File;

    iput-object p3, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0OO:Landroid/widget/Button;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic OooO0OO(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0o0(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;Landroid/widget/Button;)V

    return-void
.end method

.method public static synthetic OooO0Oo(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0o(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Landroid/widget/Button;)V

    return-void
.end method

.method public static final OooO0o(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Landroid/widget/Button;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$downloadBtn"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000o0(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Z)V

    invoke-static {p0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000OOO(Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V

    sget p0, Lcom/ninja/engine/Yi$OooOO0;->OooOoo0:I

    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(I)V

    const/4 p0, 0x1

    invoke-virtual {p1, p0}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p1, p0}, Landroid/view/View;->setEnabled(Z)V

    return-void
.end method

.method public static final OooO0o0(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;Landroid/widget/Button;)V
    .locals 6

    .line 1
    const-string v0, "this$0"

    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$file"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$downloadBtn"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    invoke-static {p0, p1}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000OoO(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;)V

    invoke-static {p0, v0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000o0(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Z)V

    invoke-static {p0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000OOO(Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-static {v2}, Lcom/ninja/engine/ooO0o0;->OooO00o(Landroid/content/pm/PackageManager;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-static {p0, v1}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000Oo(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Z)V

    new-instance p1, Landroid/content/Intent;

    const-string v2, "android.settings.MANAGE_UNKNOWN_APP_SOURCES"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "package:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-direct {p1, v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    invoke-static {p0, p1}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000OOo(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-virtual {p2, v1}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setEnabled(Z)V

    invoke-static {p0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000Oo0(Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V

    goto :goto_1

    :catch_0
    :try_start_1
    invoke-static {p0, v0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000o0(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Z)V

    invoke-static {p0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000OOO(Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V

    sget p1, Lcom/ninja/engine/Yi$OooOO0;->o0000OoO:I

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p1

    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :goto_1
    return-void

    :goto_2
    invoke-virtual {p2, v1}, Landroid/view/View;->setClickable(Z)V

    invoke-virtual {p2, v1}, Landroid/view/View;->setEnabled(Z)V

    invoke-static {p0}, Lcom/ninja/engine/view/update/UpdateRequiredActivity;->o0000Oo0(Lcom/ninja/engine/view/update/UpdateRequiredActivity;)V

    throw p1
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/oOoO0ooO;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/oOoO0ooO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO00o:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0OO:Landroid/widget/Button;

    .line 4
    .line 5
    new-instance v1, Lcom/ninja/engine/FE;

    .line 6
    .line 7
    invoke-direct {v1, p1, v0}, Lcom/ninja/engine/FE;-><init>(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Landroid/widget/Button;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public OooO0O0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO00o:Lcom/ninja/engine/view/update/UpdateRequiredActivity;

    iget-object v1, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0O0:Ljava/io/File;

    iget-object v2, p0, Lcom/ninja/engine/view/update/UpdateRequiredActivity$OooO0OO;->OooO0OO:Landroid/widget/Button;

    new-instance v3, Lcom/ninja/engine/GE;

    invoke-direct {v3, v0, v1, v2}, Lcom/ninja/engine/GE;-><init>(Lcom/ninja/engine/view/update/UpdateRequiredActivity;Ljava/io/File;Landroid/widget/Button;)V

    invoke-virtual {v0, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
