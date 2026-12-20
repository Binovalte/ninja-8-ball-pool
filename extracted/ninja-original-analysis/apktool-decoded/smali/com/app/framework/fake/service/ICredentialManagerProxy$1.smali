.class Lcom/app/framework/fake/service/ICredentialManagerProxy$1;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/fake/service/ICredentialManagerProxy;->registerTokenReceiver()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.ninja.engine.GSI_TOKEN"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v0, "id_token"

    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0O0()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    :try_start_0
    invoke-static {v0, p2}, Lcom/app/framework/app/GoogleSignInHelper;->deliverTokenViaCallback(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    const-string p2, "com.ninja.engine.GSI_CANCEL"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-static {}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0O0()Ljava/lang/Object;

    move-result-object p2

    if-eqz p2, :cond_1

    const-string v0, "USER_CANCELED"

    const-string v1, "Cancelled"

    invoke-static {p2, v0, v1}, Lcom/app/framework/app/GoogleSignInHelper;->deliverError(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    :catch_0
    :cond_1
    :goto_0
    const/4 p2, 0x0

    invoke-static {p2}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0OO(Ljava/lang/Object;)V

    :try_start_1
    invoke-virtual {p1, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    invoke-static {p2}, Lcom/app/framework/fake/service/ICredentialManagerProxy;->OooO0Oo(Landroid/content/BroadcastReceiver;)V

    return-void
.end method
