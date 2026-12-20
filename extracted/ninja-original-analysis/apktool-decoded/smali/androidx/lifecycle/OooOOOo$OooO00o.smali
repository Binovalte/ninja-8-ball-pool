.class public final Landroidx/lifecycle/OooOOOo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1d
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/OooOOOo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# static fields
.field public static final OooO00o:Landroidx/lifecycle/OooOOOo$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/lifecycle/OooOOOo$OooO00o;

    invoke-direct {v0}, Landroidx/lifecycle/OooOOOo$OooO00o;-><init>()V

    sput-object v0, Landroidx/lifecycle/OooOOOo$OooO00o;->OooO00o:Landroidx/lifecycle/OooOOOo$OooO00o;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final OooO00o(Landroid/app/Activity;Landroid/app/Application$ActivityLifecycleCallbacks;)V
    .locals 1
    .param p0    # Landroid/app/Activity;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p1    # Landroid/app/Application$ActivityLifecycleCallbacks;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oOOO0o0;
    .end annotation

    .annotation runtime Lcom/ninja/engine/oooo000O;
    .end annotation

    .line 1
    const-string v0, "activity"

    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void
.end method
