.class public final synthetic Lcom/ninja/engine/OOO0O00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/volley/Response$Listener;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOOO0000;

.field public final synthetic OooOo:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic OooOo0:Ljava/lang/String;

.field public final synthetic OooOo00:Ljava/lang/String;

.field public final synthetic OooOo0O:Landroid/widget/TextView;

.field public final synthetic OooOo0o:Landroid/widget/TextView;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOOO0000;Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/OOO0O00;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iput-object p2, p0, Lcom/ninja/engine/OOO0O00;->OooOo00:Ljava/lang/String;

    iput-object p3, p0, Lcom/ninja/engine/OOO0O00;->OooOo0:Ljava/lang/String;

    iput-object p4, p0, Lcom/ninja/engine/OOO0O00;->OooOo0O:Landroid/widget/TextView;

    iput-object p5, p0, Lcom/ninja/engine/OOO0O00;->OooOo0o:Landroid/widget/TextView;

    iput-object p6, p0, Lcom/ninja/engine/OOO0O00;->OooOo:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method


# virtual methods
.method public final onResponse(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OOO0O00;->OooOOoo:Lcom/ninja/engine/oOOO0000;

    iget-object v1, p0, Lcom/ninja/engine/OOO0O00;->OooOo00:Ljava/lang/String;

    iget-object v2, p0, Lcom/ninja/engine/OOO0O00;->OooOo0:Ljava/lang/String;

    iget-object v3, p0, Lcom/ninja/engine/OOO0O00;->OooOo0O:Landroid/widget/TextView;

    iget-object v4, p0, Lcom/ninja/engine/OOO0O00;->OooOo0o:Landroid/widget/TextView;

    iget-object v5, p0, Lcom/ninja/engine/OOO0O00;->OooOo:Landroidx/recyclerview/widget/RecyclerView;

    move-object v6, p1

    check-cast v6, Ljava/lang/String;

    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/oOOO0000;->o00O0OO0(Lcom/ninja/engine/oOOO0000;Ljava/lang/String;Ljava/lang/String;Landroid/widget/TextView;Landroid/widget/TextView;Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)V

    return-void
.end method
