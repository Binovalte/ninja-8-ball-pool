.class public final synthetic Lcom/ninja/engine/fH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/gH;

.field public final synthetic OooOo00:[Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/gH;[Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/fH;->OooOOoo:Lcom/ninja/engine/gH;

    iput-object p2, p0, Lcom/ninja/engine/fH;->OooOo00:[Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/fH;->OooOOoo:Lcom/ninja/engine/gH;

    iget-object v1, p0, Lcom/ninja/engine/fH;->OooOo00:[Landroid/view/View;

    invoke-static {v0, v1}, Lcom/ninja/engine/gH;->OooO00o(Lcom/ninja/engine/gH;[Landroid/view/View;)V

    return-void
.end method
