.class public final synthetic Lcom/ninja/engine/om;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/sm;

.field public final synthetic OooOo0:Landroidx/cardview/widget/CardView;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Landroidx/cardview/widget/CardView;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/sm;Ljava/lang/String;Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/om;->OooOOoo:Lcom/ninja/engine/sm;

    iput-object p2, p0, Lcom/ninja/engine/om;->OooOo00:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/om;->OooOo0:Landroidx/cardview/widget/CardView;

    iput-object p4, p0, Lcom/ninja/engine/om;->OooOo0O:Landroidx/cardview/widget/CardView;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/om;->OooOOoo:Lcom/ninja/engine/sm;

    iget-object v1, p0, Lcom/ninja/engine/om;->OooOo00:Ljava/lang/String;

    iget-object v2, p0, Lcom/ninja/engine/om;->OooOo0:Landroidx/cardview/widget/CardView;

    iget-object v3, p0, Lcom/ninja/engine/om;->OooOo0O:Landroidx/cardview/widget/CardView;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/ninja/engine/sm;->o00O00oO(Lcom/ninja/engine/sm;Ljava/lang/String;Landroidx/cardview/widget/CardView;Landroidx/cardview/widget/CardView;Ljava/lang/String;)V

    return-void
.end method
