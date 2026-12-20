.class Lcom/app/framework/app/GoogleSignInWebViewActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/app/framework/app/GoogleSignInWebViewActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;


# direct methods
.method public constructor <init>(Lcom/app/framework/app/GoogleSignInWebViewActivity;)V
    .locals 0

    iput-object p1, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$1;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onHash(Ljava/lang/String;)V
    .locals 1
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    if-eqz p1, :cond_0

    const-string v0, "id_token="

    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/app/framework/app/GoogleSignInWebViewActivity$1;->this$0:Lcom/app/framework/app/GoogleSignInWebViewActivity;

    invoke-static {v0, p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity;->OooO0OO(Lcom/app/framework/app/GoogleSignInWebViewActivity;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
