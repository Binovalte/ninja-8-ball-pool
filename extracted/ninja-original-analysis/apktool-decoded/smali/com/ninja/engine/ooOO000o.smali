.class public final synthetic Lcom/ninja/engine/ooOO000o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/ooO0oo0o$OooO0Oo;

.field public final synthetic OooOo0:Ljava/io/File;

.field public final synthetic OooOo00:Landroid/view/View;

.field public final synthetic OooOo0O:Landroid/widget/Button;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/ooO0oo0o$OooO0Oo;Landroid/view/View;Ljava/io/File;Landroid/widget/Button;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooOO000o;->OooOOoo:Lcom/ninja/engine/ooO0oo0o$OooO0Oo;

    iput-object p2, p0, Lcom/ninja/engine/ooOO000o;->OooOo00:Landroid/view/View;

    iput-object p3, p0, Lcom/ninja/engine/ooOO000o;->OooOo0:Ljava/io/File;

    iput-object p4, p0, Lcom/ninja/engine/ooOO000o;->OooOo0O:Landroid/widget/Button;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOO000o;->OooOOoo:Lcom/ninja/engine/ooO0oo0o$OooO0Oo;

    iget-object v1, p0, Lcom/ninja/engine/ooOO000o;->OooOo00:Landroid/view/View;

    iget-object v2, p0, Lcom/ninja/engine/ooOO000o;->OooOo0:Ljava/io/File;

    iget-object v3, p0, Lcom/ninja/engine/ooOO000o;->OooOo0O:Landroid/widget/Button;

    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/ooO0oo0o$OooO0Oo;->OooO0Oo(Lcom/ninja/engine/ooO0oo0o$OooO0Oo;Landroid/view/View;Ljava/io/File;Landroid/widget/Button;)V

    return-void
.end method
