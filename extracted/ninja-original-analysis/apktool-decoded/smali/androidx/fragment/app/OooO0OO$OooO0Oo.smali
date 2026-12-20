.class public Landroidx/fragment/app/OooO0OO$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0o00oo0$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/OooO0OO;->OooOo0o(Ljava/util/List;Ljava/util/List;ZLjava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Landroid/animation/Animator;

.field public final synthetic OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0;

.field public final synthetic OooO0OO:Landroidx/fragment/app/OooO0OO;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Landroid/animation/Animator;Landroidx/fragment/app/OooOO0O$OooO0o0;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0Oo;->OooO0OO:Landroidx/fragment/app/OooO0OO;

    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooO0Oo;->OooO00o:Landroid/animation/Animator;

    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooO0Oo;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0Oo;->OooO00o:Landroid/animation/Animator;

    invoke-virtual {v0}, Landroid/animation/Animator;->end()V

    const/4 v0, 0x2

    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Animator from operation "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0Oo;->OooO0O0:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " has been canceled."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method
