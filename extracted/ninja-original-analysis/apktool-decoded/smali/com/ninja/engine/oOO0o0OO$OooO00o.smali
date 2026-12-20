.class public Lcom/ninja/engine/oOO0o0OO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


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
    iput-object p1, p0, Lcom/ninja/engine/oOO0o0OO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOO0o0OO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOO0o0OO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOO0o0OO;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oOO0o0OO;->o00O00OO(Lcom/ninja/engine/oOO0o0OO;)Landroid/content/DialogInterface$OnDismissListener;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/ninja/engine/oOO0o0OO$OooO00o;->OooOOoo:Lcom/ninja/engine/oOO0o0OO;

    .line 8
    .line 9
    invoke-static {v1}, Lcom/ninja/engine/oOO0o0OO;->oOO00O(Lcom/ninja/engine/oOO0o0OO;)Landroid/app/Dialog;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
