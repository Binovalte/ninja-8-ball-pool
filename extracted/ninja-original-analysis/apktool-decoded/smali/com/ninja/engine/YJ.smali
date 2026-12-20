.class public final synthetic Lcom/ninja/engine/YJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/WindowInsetsController$OnControllableInsetsChangedListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/QJ$OooO0Oo;

.field public final synthetic OooO0O0:Lcom/ninja/engine/QJ$OooO0oo;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/QJ$OooO0Oo;Lcom/ninja/engine/QJ$OooO0oo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/YJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0Oo;

    iput-object p2, p0, Lcom/ninja/engine/YJ;->OooO0O0:Lcom/ninja/engine/QJ$OooO0oo;

    return-void
.end method


# virtual methods
.method public final onControllableInsetsChanged(Landroid/view/WindowInsetsController;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/YJ;->OooO00o:Lcom/ninja/engine/QJ$OooO0Oo;

    iget-object v1, p0, Lcom/ninja/engine/YJ;->OooO0O0:Lcom/ninja/engine/QJ$OooO0oo;

    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/QJ$OooO0Oo;->OooOO0o(Lcom/ninja/engine/QJ$OooO0Oo;Lcom/ninja/engine/QJ$OooO0oo;Landroid/view/WindowInsetsController;I)V

    return-void
.end method
