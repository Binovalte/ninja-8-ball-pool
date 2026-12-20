.class public Lcom/ninja/engine/oO0o0oO0$OooO0O0;
.super Landroid/database/DataSetObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0o0oO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oO0o0oO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0o0oO0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO0o0oO0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO0o0oO0;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o0oO0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO0o0oO0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/ninja/engine/oO0o0oO0;->OooOOoo:Z

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onInvalidated()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o0oO0$OooO0O0;->OooO00o:Lcom/ninja/engine/oO0o0oO0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, v0, Lcom/ninja/engine/oO0o0oO0;->OooOOoo:Z

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetInvalidated()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
