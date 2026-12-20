.class public final synthetic Lcom/ninja/engine/F9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/O9;

.field public final synthetic OooOo00:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/O9;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/F9;->OooOOoo:Lcom/ninja/engine/O9;

    iput-object p2, p0, Lcom/ninja/engine/F9;->OooOo00:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/F9;->OooOOoo:Lcom/ninja/engine/O9;

    iget-object v1, p0, Lcom/ninja/engine/F9;->OooOo00:Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/O9;->o00O0(Lcom/ninja/engine/O9;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method
