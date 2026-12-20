.class public final synthetic Lcom/ninja/engine/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/p1;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/p1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/s1;->OooO00o:Lcom/ninja/engine/p1;

    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/s1;->OooO00o:Lcom/ninja/engine/p1;

    invoke-interface {v0}, Lcom/ninja/engine/p1;->OooO0OO()V

    return-void
.end method
