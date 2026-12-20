.class public final synthetic Lcom/ninja/engine/kG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnUnhandledKeyEventListener;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/jG$OooOo0;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/jG$OooOo0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/kG;->OooO00o:Lcom/ninja/engine/jG$OooOo0;

    return-void
.end method


# virtual methods
.method public final onUnhandledKeyEvent(Landroid/view/View;Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/kG;->OooO00o:Lcom/ninja/engine/jG$OooOo0;

    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/jG$OooOo0;->onUnhandledKeyEvent(Landroid/view/View;Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
