.class public final synthetic Lcom/app/framework/app/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/webkit/ValueCallback;


# instance fields
.field public final synthetic OooO00o:Lcom/app/framework/app/GoogleSignInWebViewActivity$2;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/app/GoogleSignInWebViewActivity$2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/app/framework/app/OooO00o;->OooO00o:Lcom/app/framework/app/GoogleSignInWebViewActivity$2;

    return-void
.end method


# virtual methods
.method public final onReceiveValue(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/app/framework/app/OooO00o;->OooO00o:Lcom/app/framework/app/GoogleSignInWebViewActivity$2;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, p1}, Lcom/app/framework/app/GoogleSignInWebViewActivity$2;->OooO00o(Lcom/app/framework/app/GoogleSignInWebViewActivity$2;Ljava/lang/String;)V

    return-void
.end method
