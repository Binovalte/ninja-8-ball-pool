.class public final synthetic Lcom/ninja/engine/Hb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/window/OnBackInvokedCallback;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oo0OO00o;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oo0OO00o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Hb;->OooO00o:Lcom/ninja/engine/oo0OO00o;

    return-void
.end method


# virtual methods
.method public final onBackInvoked()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Hb;->OooO00o:Lcom/ninja/engine/oo0OO00o;

    invoke-static {v0}, Landroidx/activity/OnBackPressedDispatcher$OooO0o;->OooO00o(Lcom/ninja/engine/oo0OO00o;)V

    return-void
.end method
