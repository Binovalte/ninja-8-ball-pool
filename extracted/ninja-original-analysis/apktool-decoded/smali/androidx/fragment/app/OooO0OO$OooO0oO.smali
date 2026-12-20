.class public Landroidx/fragment/app/OooO0OO$OooO0oO;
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
.field public final synthetic OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0;

.field public final synthetic OooOo0:Z

.field public final synthetic OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

.field public final synthetic OooOo0O:Lcom/ninja/engine/o00ooo0o;

.field public final synthetic OooOo0o:Landroidx/fragment/app/OooO0OO;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/OooO0OO;Landroidx/fragment/app/OooOO0O$OooO0o0;Landroidx/fragment/app/OooOO0O$OooO0o0;ZLcom/ninja/engine/o00ooo0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOo0o:Landroidx/fragment/app/OooO0OO;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    .line 6
    .line 7
    iput-boolean p4, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOo0:Z

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOo0O:Lcom/ninja/engine/o00ooo0o;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOOoo:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v0}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v0

    iget-object v1, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOo00:Landroidx/fragment/app/OooOO0O$OooO0o0;

    invoke-virtual {v1}, Landroidx/fragment/app/OooOO0O$OooO0o0;->OooO0o()Landroidx/fragment/app/Fragment;

    move-result-object v1

    iget-boolean v2, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOo0:Z

    iget-object v3, p0, Landroidx/fragment/app/OooO0OO$OooO0oO;->OooOo0O:Lcom/ninja/engine/o00ooo0o;

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v3, v4}, Lcom/ninja/engine/oo0O0o00;->OooO00o(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;ZLcom/ninja/engine/o00ooo0o;Z)V

    return-void
.end method
