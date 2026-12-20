.class public final synthetic Lcom/ninja/engine/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/view/main/MainActivity;

.field public final synthetic OooOo00:I


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/view/main/MainActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/k0;->OooOOoo:Lcom/ninja/engine/view/main/MainActivity;

    iput p2, p0, Lcom/ninja/engine/k0;->OooOo00:I

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/k0;->OooOOoo:Lcom/ninja/engine/view/main/MainActivity;

    iget v1, p0, Lcom/ninja/engine/k0;->OooOo00:I

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/view/main/MainActivity;->o0000OOO(Lcom/ninja/engine/view/main/MainActivity;ILandroid/view/View;)V

    return-void
.end method
