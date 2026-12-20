.class public Lcom/ninja/engine/oOO0o0OO$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOO0o0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOO0o0OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOO0o0OO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOO0o0OO$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOO0o0OO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1
    .param p1    # Landroid/content/DialogInterface;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/oOO0o0OO$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOO0o0OO;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/oOO0o0OO;->oOO00O(Lcom/ninja/engine/oOO0o0OO;)Landroid/app/Dialog;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/oOO0o0OO$OooO0OO;->OooOOoo:Lcom/ninja/engine/oOO0o0OO;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/oOO0o0OO;->oOO00O(Lcom/ninja/engine/oOO0o0OO;)Landroid/app/Dialog;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Lcom/ninja/engine/oOO0o0OO;->onDismiss(Landroid/content/DialogInterface;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
