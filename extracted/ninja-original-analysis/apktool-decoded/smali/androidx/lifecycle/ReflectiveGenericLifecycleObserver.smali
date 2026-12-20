.class Landroidx/lifecycle/ReflectiveGenericLifecycleObserver;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/OooOO0O;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field public final OooOOoo:Ljava/lang/Object;

.field public final OooOo00:Landroidx/lifecycle/OooO0O0$OooO00o;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/ReflectiveGenericLifecycleObserver;->OooOOoo:Ljava/lang/Object;

    sget-object v0, Landroidx/lifecycle/OooO0O0;->OooO0OO:Landroidx/lifecycle/OooO0O0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/lifecycle/OooO0O0;->OooO0OO(Ljava/lang/Class;)Landroidx/lifecycle/OooO0O0$OooO00o;

    move-result-object p1

    iput-object p1, p0, Landroidx/lifecycle/ReflectiveGenericLifecycleObserver;->OooOo00:Landroidx/lifecycle/OooO0O0$OooO00o;

    return-void
.end method


# virtual methods
.method public OooO0Oo(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/OooO0oo$OooO00o;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/ReflectiveGenericLifecycleObserver;->OooOo00:Landroidx/lifecycle/OooO0O0$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/lifecycle/ReflectiveGenericLifecycleObserver;->OooOOoo:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, v1}, Landroidx/lifecycle/OooO0O0$OooO00o;->OooO00o(Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
