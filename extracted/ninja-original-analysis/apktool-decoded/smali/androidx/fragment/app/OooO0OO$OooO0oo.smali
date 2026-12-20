.class public Landroidx/fragment/app/OooO0OO$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0OO;->OooOo(Ljava/util/List;Ljava/util/List;ZLandroidx/fragment/app/OooOO0O$OooO0o0;Landroidx/fragment/app/OooOO0O$OooO0o0;)Ljava/util/Map;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oo0O0o0O;

.field public final synthetic OooOo0:Landroid/graphics/Rect;

.field public final synthetic OooOo00:Landroid/view/View;

.field public final synthetic OooOo0O:Landroidx/fragment/app/OooO0OO;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Lcom/ninja/engine/oo0O0o0O;Landroid/view/View;Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0oo;->OooOo0O:Landroidx/fragment/app/OooO0OO;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooO0oo;->OooOOoo:Lcom/ninja/engine/oo0O0o0O;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooO0oo;->OooOo00:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/fragment/app/OooO0OO$OooO0oo;->OooOo0:Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0oo;->OooOOoo:Lcom/ninja/engine/oo0O0o0O;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0oo;->OooOo00:Landroid/view/View;

    iget-object v2, p0, Landroidx/fragment/app/OooO0OO$OooO0oo;->OooOo0:Landroid/graphics/Rect;

    invoke-virtual {v0, v1, v2}, Lcom/ninja/engine/oo0O0o0O;->OooO0oo(Landroid/view/View;Landroid/graphics/Rect;)V

    return-void
.end method
