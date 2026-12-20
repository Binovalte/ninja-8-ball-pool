.class public Landroidx/fragment/app/OooO0OO$OooOO0;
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
.field public final synthetic OooOOoo:Landroidx/fragment/app/OooO0OO$OooOOO0;

.field public final synthetic OooOo0:Landroidx/fragment/app/OooO0OO;

.field public final synthetic OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Landroidx/fragment/app/OooO0OO$OooOOO0;Landroidx/fragment/app/OooOO0O$OooO0o0;)V
    .locals 0

    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooOO0;->OooOo0:Landroidx/fragment/app/OooO0OO;

    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooOO0;->OooOOoo:Landroidx/fragment/app/OooO0OO$OooOOO0;

    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooOO0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooOO0;->OooOOoo:Landroidx/fragment/app/OooO0OO$OooOOO0;

    invoke-virtual {v0}, Landroidx/fragment/app/OooO0OO$OooOO0o;->OooO00o()V

    const/4 v0, 0x2

    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->o0000O(I)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Transition for operation "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooOO0;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "has completed"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    return-void
.end method
