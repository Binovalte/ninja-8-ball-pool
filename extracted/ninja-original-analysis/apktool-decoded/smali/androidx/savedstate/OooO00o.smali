.class public final Landroidx/savedstate/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "RestrictedApi"
    }
.end annotation

.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nSavedStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateRegistry.kt\nandroidx/savedstate/SavedStateRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/savedstate/OooO00o$OooO00o;,
        Landroidx/savedstate/OooO00o$OooO0O0;,
        Landroidx/savedstate/OooO00o$OooO0OO;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSavedStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateRegistry.kt\nandroidx/savedstate/SavedStateRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"
.end annotation


# static fields
.field public static final OooO0oO:Landroidx/savedstate/OooO00o$OooO0O0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0oo:Ljava/lang/String; = "androidx.lifecycle.BundlableSavedStateRegistry.key"
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field public final OooO00o:Lcom/ninja/engine/bo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/bo<",
            "Ljava/lang/String;",
            "Landroidx/savedstate/OooO00o$OooO0OO;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0O0:Z

.field public OooO0OO:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0Oo:Z

.field public OooO0o:Z

.field public OooO0o0:Landroidx/savedstate/Recreator$OooO0O0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/savedstate/OooO00o$OooO0O0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/savedstate/OooO00o$OooO0O0;-><init>(Lcom/ninja/engine/oOO000oo;)V

    sput-object v0, Landroidx/savedstate/OooO00o;->OooO0oO:Landroidx/savedstate/OooO00o$OooO0O0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ninja/engine/bo;

    invoke-direct {v0}, Lcom/ninja/engine/bo;-><init>()V

    iput-object v0, p0, Landroidx/savedstate/OooO00o;->OooO00o:Lcom/ninja/engine/bo;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0o:Z

    return-void
.end method

.method public static synthetic OooO00o(Landroidx/savedstate/OooO00o;Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/savedstate/OooO00o;->OooO0o(Landroidx/savedstate/OooO00o;Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V

    return-void
.end method

.method public static final OooO0o(Landroidx/savedstate/OooO00o;Lcom/ninja/engine/O0O000O;Landroidx/lifecycle/OooO0oo$OooO00o;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 0>"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "event"

    .line 12
    .line 13
    invoke-static {p2, p1}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_START:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 17
    .line 18
    if-ne p2, p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    :goto_0
    iput-boolean p1, p0, Landroidx/savedstate/OooO00o;->OooO0o:Z

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    sget-object p1, Landroidx/lifecycle/OooO0oo$OooO00o;->ON_STOP:Landroidx/lifecycle/OooO0oo$OooO00o;

    .line 25
    .line 26
    if-ne p2, p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    :goto_1
    return-void
.end method


# virtual methods
.method public final OooO(Landroid/os/Bundle;)V
    .locals 4
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "outBundle"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iget-object v1, p0, Landroidx/savedstate/OooO00o;->OooO0OO:Landroid/os/Bundle;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    :cond_0
    iget-object v1, p0, Landroidx/savedstate/OooO00o;->OooO00o:Lcom/ninja/engine/bo;

    invoke-virtual {v1}, Lcom/ninja/engine/bo;->OooO0Oo()Lcom/ninja/engine/bo$OooO0Oo;

    move-result-object v1

    const-string v2, "this.components.iteratorWithAdditions()"

    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/savedstate/OooO00o$OooO0OO;

    invoke-interface {v2}, Landroidx/savedstate/OooO00o$OooO0OO;->OooO00o()Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    const-string v1, "androidx.lifecycle.BundlableSavedStateRegistry.key"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_2
    return-void
.end method

.method public final OooO0O0(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "key"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0Oo:Z

    if-eqz v0, :cond_4

    iget-object v0, p0, Landroidx/savedstate/OooO00o;->OooO0OO:Landroid/os/Bundle;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    iget-object v2, p0, Landroidx/savedstate/OooO00o;->OooO0OO:Landroid/os/Bundle;

    if-eqz v2, :cond_1

    invoke-virtual {v2, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    :cond_1
    iget-object p1, p0, Landroidx/savedstate/OooO00o;->OooO0OO:Landroid/os/Bundle;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/os/BaseBundle;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iput-object v1, p0, Landroidx/savedstate/OooO00o;->OooO0OO:Landroid/os/Bundle;

    :goto_1
    return-object v0

    :cond_3
    return-object v1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "You can consumeRestoredStateForKey only after super.onCreate of corresponding component"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooO0OO(Ljava/lang/String;)Landroidx/savedstate/OooO00o$OooO0OO;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    const-string v0, "key"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Landroidx/savedstate/OooO00o;->OooO00o:Lcom/ninja/engine/bo;

    invoke-virtual {v0}, Lcom/ninja/engine/bo;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    const-string v2, "components"

    invoke-static {v1, v2}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/savedstate/OooO00o$OooO0OO;

    invoke-static {v2, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    return-object v1
.end method

.method public final OooO0Oo()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0o:Z

    return v0
.end method

.method public final OooO0o0()Z
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0Oo:Z

    return v0
.end method

.method public final OooO0oO(Landroidx/lifecycle/OooO0oo;)V
    .locals 2
    .param p1    # Landroidx/lifecycle/OooO0oo;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "lifecycle"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0O0:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_0

    new-instance v0, Lcom/ninja/engine/ho;

    invoke-direct {v0, p0}, Lcom/ninja/engine/ho;-><init>(Landroidx/savedstate/OooO00o;)V

    invoke-virtual {p1, v0}, Landroidx/lifecycle/OooO0oo;->OooO00o(Lcom/ninja/engine/o0o0000O;)V

    iput-boolean v1, p0, Landroidx/savedstate/OooO00o;->OooO0O0:Z

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "SavedStateRegistry was already attached."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooO0oo(Landroid/os/Bundle;)V
    .locals 2
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0O0:Z

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0Oo:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    const-string v0, "androidx.lifecycle.BundlableSavedStateRegistry.key"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Landroidx/savedstate/OooO00o;->OooO0OO:Landroid/os/Bundle;

    iput-boolean v1, p0, Landroidx/savedstate/OooO00o;->OooO0Oo:Z

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "SavedStateRegistry was already restored."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "You must call performAttach() before calling performRestore(Bundle)."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooOO0(Ljava/lang/String;Landroidx/savedstate/OooO00o$OooO0OO;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Landroidx/savedstate/OooO00o$OooO0OO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "key"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "provider"

    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Landroidx/savedstate/OooO00o;->OooO00o:Lcom/ninja/engine/bo;

    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/bo;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/savedstate/OooO00o$OooO0OO;

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "SavedStateProvider with the given key is already registered"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooOO0O(Ljava/lang/Class;)V
    .locals 4
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/savedstate/OooO00o$OooO00o;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "clazz"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Landroidx/savedstate/OooO00o;->OooO0o:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/savedstate/OooO00o;->OooO0o0:Landroidx/savedstate/Recreator$OooO0O0;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/savedstate/Recreator$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/savedstate/Recreator$OooO0O0;-><init>(Landroidx/savedstate/OooO00o;)V

    :cond_0
    iput-object v0, p0, Landroidx/savedstate/OooO00o;->OooO0o0:Landroidx/savedstate/Recreator$OooO0O0;

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, p0, Landroidx/savedstate/OooO00o;->OooO0o0:Landroidx/savedstate/Recreator$OooO0O0;

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "clazz.name"

    invoke-static {p1, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Landroidx/savedstate/Recreator$OooO0O0;->OooO0O0(Ljava/lang/String;)V

    :cond_1
    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Class "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " must have default constructor in order to be automatically recreated"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Can not perform this action after onSaveInstanceState"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final OooOO0o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Landroidx/savedstate/OooO00o;->OooO0o:Z

    return-void
.end method

.method public final OooOOO0(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "key"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Landroidx/savedstate/OooO00o;->OooO00o:Lcom/ninja/engine/bo;

    invoke-virtual {v0, p1}, Lcom/ninja/engine/bo;->OooO0oo(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
