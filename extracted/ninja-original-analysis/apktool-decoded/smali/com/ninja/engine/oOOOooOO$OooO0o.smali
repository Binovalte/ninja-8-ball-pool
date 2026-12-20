.class public Lcom/ninja/engine/oOOOooOO$OooO0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOOOooOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0o"
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOOooOO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOOooOO;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOOOooOO$OooO0o;->OooOOoo:Lcom/ninja/engine/oOOOooOO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOooOO$OooO0o;->OooOOoo:Lcom/ninja/engine/oOOOooOO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Lcom/ninja/engine/oOOOooOO;->OooOooo:Lcom/ninja/engine/oOOOooOO$OooO0o;

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0O0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOooOO$OooO0o;->OooOOoo:Lcom/ninja/engine/oOOOooOO;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOOooOO$OooO0o;->OooOOoo:Lcom/ninja/engine/oOOOooOO;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, v0, Lcom/ninja/engine/oOOOooOO;->OooOooo:Lcom/ninja/engine/oOOOooOO$OooO0o;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/oOOOooOO;->drawableStateChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
