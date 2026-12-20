.class public Lcom/ninja/engine/O0OO0OO$OooO0oO;
.super Landroid/database/DataSetObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/O0OO0OO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0oO"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/O0OO0OO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/O0OO0OO;)V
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
    iput-object p1, p0, Lcom/ninja/engine/O0OO0OO$OooO0oO;->OooO00o:Lcom/ninja/engine/O0OO0OO;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0OO0OO$OooO0oO;->OooO00o:Lcom/ninja/engine/O0OO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/ninja/engine/O0OO0OO$OooO0oO;->OooO00o:Lcom/ninja/engine/O0OO0OO;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->OooO00o()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onInvalidated()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/O0OO0OO$OooO0oO;->OooO00o:Lcom/ninja/engine/O0OO0OO;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/O0OO0OO;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
