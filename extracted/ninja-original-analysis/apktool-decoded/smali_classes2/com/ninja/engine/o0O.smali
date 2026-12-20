.class public final synthetic Lcom/ninja/engine/o0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/o0OO000;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/o0OO000;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o0O;->OooOOoo:Lcom/ninja/engine/o0OO000;

    return-void
.end method


# virtual methods
.method public final onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0O;->OooOOoo:Lcom/ninja/engine/o0OO000;

    invoke-static {v0, p1, p2, p3}, Lcom/ninja/engine/o0OO000;->o00oOOo(Lcom/ninja/engine/o0OO000;Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
