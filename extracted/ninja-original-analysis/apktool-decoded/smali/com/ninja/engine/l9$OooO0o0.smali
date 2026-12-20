.class public Lcom/ninja/engine/l9$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/l9;->onConfigurationChanged(Landroid/content/res/Configuration;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:I

.field public final synthetic OooOo00:Lcom/ninja/engine/l9;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/l9;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/l9$OooO0o0;->OooOo00:Lcom/ninja/engine/l9;

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/l9$OooO0o0;->OooOOoo:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/l9$OooO0o0;->OooOo00:Lcom/ninja/engine/l9;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/l9$OooO0o0;->OooOOoo:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/l9;->OooOOO0(IZ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
