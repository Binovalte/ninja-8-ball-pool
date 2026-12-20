.class public final synthetic Lcom/ninja/engine/OOOO00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;

.field public final synthetic OooOo0:Landroid/widget/ImageView;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Landroid/widget/ImageView;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOO0000;Ljava/lang/String;Landroid/widget/ImageView;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/OOOO00;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iput-object p2, p0, Lcom/ninja/engine/OOOO00;->OooOo00:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/OOOO00;->OooOo0:Landroid/widget/ImageView;

    iput-object p4, p0, Lcom/ninja/engine/OOOO00;->OooOo0O:Landroid/widget/ImageView;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OOOO00;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iget-object v1, p0, Lcom/ninja/engine/OOOO00;->OooOo00:Ljava/lang/String;

    iget-object v2, p0, Lcom/ninja/engine/OOOO00;->OooOo0:Landroid/widget/ImageView;

    iget-object v3, p0, Lcom/ninja/engine/OOOO00;->OooOo0O:Landroid/widget/ImageView;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/ninja/engine/oOOO0000;->o00O00o(Lcom/ninja/engine/oOOO0000;Ljava/lang/String;Landroid/widget/ImageView;Landroid/widget/ImageView;Ljava/lang/String;)V

    return-void
.end method
