.class Lcom/app/framework/app/GoogleSignInWebViewActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/webkit/ValueCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/app/GoogleSignInWebViewActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/webkit/ValueCallback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

.field final synthetic val$oauthUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/app/framework/app/GoogleSignInWebViewActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    iput-object p2, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->val$oauthUrl:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceiveValue(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO00o(Lcom/app/framework/app/GoogleSignInWebViewActivity;)I

    invoke-static {}, Landroid/webkit/WebStorage;->getInstance()Landroid/webkit/WebStorage;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebStorage;->deleteAllData()V

    iget-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO0O0(Lcom/app/framework/app/GoogleSignInWebViewActivity;)Landroid/webkit/WebView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->clearFormData()V

    iget-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO0O0(Lcom/app/framework/app/GoogleSignInWebViewActivity;)Landroid/webkit/WebView;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->clearCache(Z)V

    iget-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO0O0(Lcom/app/framework/app/GoogleSignInWebViewActivity;)Landroid/webkit/WebView;

    move-result-object p1

    invoke-virtual {p1}, Landroid/webkit/WebView;->clearHistory()V

    iget-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO0O0(Lcom/app/framework/app/GoogleSignInWebViewActivity;)Landroid/webkit/WebView;

    move-result-object p1

    iget-object v0, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->val$oauthUrl:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void
.end method

.method public bridge synthetic onReceiveValue(Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity$3;->onReceiveValue(Ljava/lang/Boolean;)V

    return-void
.end method
