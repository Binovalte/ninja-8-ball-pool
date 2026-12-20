.class public final Landroidx/activity/OnBackPressedDispatcher;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,430:1\n1747#2,3:431\n533#2,6:434\n533#2,6:440\n533#2,6:446\n533#2,6:452\n*S KotlinDebug\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n*L\n114#1:431,3\n233#1:434,6\n251#1:440,6\n271#1:446,6\n290#1:452,6\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/activity/OnBackPressedDispatcher$OooO0o;,
        Landroidx/activity/OnBackPressedDispatcher$OooO0oO;,
        Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;,
        Landroidx/activity/OnBackPressedDispatcher$OooO0oo;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOnBackPressedDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,430:1\n1747#2,3:431\n533#2,6:434\n533#2,6:440\n533#2,6:446\n533#2,6:452\n*S KotlinDebug\n*F\n+ 1 OnBackPressedDispatcher.kt\nandroidx/activity/OnBackPressedDispatcher\n*L\n114#1:431,3\n233#1:434,6\n251#1:440,6\n271#1:446,6\n290#1:452,6\n*E\n"
.end annotation


# instance fields
.field public final OooO00o:Ljava/lang/Runnable;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/oOo00oO0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oOo00oO0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/o00ooOO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/o00ooOO0<",
            "Lcom/ninja/engine/Gb;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:Lcom/ninja/engine/Gb;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0o:Landroid/window/OnBackInvokedDispatcher;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0o0:Landroid/window/OnBackInvokedCallback;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public OooO0oO:Z

.field public OooO0oo:Z


# direct methods
.method public constructor <init>()V
    .locals 2
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Landroidx/activity/OnBackPressedDispatcher;-><init>(Ljava/lang/Runnable;ILcom/ninja/engine/oOO000oo;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Runnable;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/oooOooOo;
    .end annotation

    .line 2
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/activity/OnBackPressedDispatcher;-><init>(Ljava/lang/Runnable;Lcom/ninja/engine/oOo00oO0;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Runnable;ILcom/ninja/engine/oOO000oo;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Landroidx/activity/OnBackPressedDispatcher;-><init>(Ljava/lang/Runnable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Runnable;Lcom/ninja/engine/oOo00oO0;)V
    .locals 3
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00oO0;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Runnable;",
            "Lcom/ninja/engine/oOo00oO0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO00o:Ljava/lang/Runnable;

    iput-object p2, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0O0:Lcom/ninja/engine/oOo00oO0;

    new-instance p1, Lcom/ninja/engine/o00ooOO0;

    invoke-direct {p1}, Lcom/ninja/engine/o00ooOO0;-><init>()V

    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x21

    if-lt p1, p2, :cond_1

    const/16 p2, 0x22

    if-lt p1, p2, :cond_0

    sget-object p1, Landroidx/activity/OnBackPressedDispatcher$OooO0oO;->OooO00o:Landroidx/activity/OnBackPressedDispatcher$OooO0oO;

    new-instance p2, Landroidx/activity/OnBackPressedDispatcher$OooO00o;

    invoke-direct {p2, p0}, Landroidx/activity/OnBackPressedDispatcher$OooO00o;-><init>(Landroidx/activity/OnBackPressedDispatcher;)V

    new-instance v0, Landroidx/activity/OnBackPressedDispatcher$OooO0O0;

    invoke-direct {v0, p0}, Landroidx/activity/OnBackPressedDispatcher$OooO0O0;-><init>(Landroidx/activity/OnBackPressedDispatcher;)V

    new-instance v1, Landroidx/activity/OnBackPressedDispatcher$OooO0OO;

    invoke-direct {v1, p0}, Landroidx/activity/OnBackPressedDispatcher$OooO0OO;-><init>(Landroidx/activity/OnBackPressedDispatcher;)V

    new-instance v2, Landroidx/activity/OnBackPressedDispatcher$OooO0Oo;

    invoke-direct {v2, p0}, Landroidx/activity/OnBackPressedDispatcher$OooO0Oo;-><init>(Landroidx/activity/OnBackPressedDispatcher;)V

    invoke-virtual {p1, p2, v0, v1, v2}, Landroidx/activity/OnBackPressedDispatcher$OooO0oO;->OooO00o(Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OO00o;Lcom/ninja/engine/oo0OO00o;)Landroid/window/OnBackInvokedCallback;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, Landroidx/activity/OnBackPressedDispatcher$OooO0o;->OooO00o:Landroidx/activity/OnBackPressedDispatcher$OooO0o;

    new-instance p2, Landroidx/activity/OnBackPressedDispatcher$OooO0o0;

    invoke-direct {p2, p0}, Landroidx/activity/OnBackPressedDispatcher$OooO0o0;-><init>(Landroidx/activity/OnBackPressedDispatcher;)V

    invoke-virtual {p1, p2}, Landroidx/activity/OnBackPressedDispatcher$OooO0o;->OooO0O0(Lcom/ninja/engine/oo0OO00o;)Landroid/window/OnBackInvokedCallback;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0o0:Landroid/window/OnBackInvokedCallback;

    :cond_1
    return-void
.end method

.method public static final synthetic OooO00o(Landroidx/activity/OnBackPressedDispatcher;)Lcom/ninja/engine/Gb;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0Oo:Lcom/ninja/engine/Gb;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0O0(Landroidx/activity/OnBackPressedDispatcher;)Lcom/ninja/engine/o00ooOO0;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0OO(Landroidx/activity/OnBackPressedDispatcher;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/activity/OnBackPressedDispatcher;->OooOOOO()V

    return-void
.end method

.method public static final synthetic OooO0Oo(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/o0O0oOO0;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/OnBackPressedDispatcher;->OooOOo0(Lcom/ninja/engine/o0O0oOO0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0o(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/Gb;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0Oo:Lcom/ninja/engine/Gb;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic OooO0o0(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/o0O0oOO0;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/activity/OnBackPressedDispatcher;->OooOOo(Lcom/ninja/engine/o0O0oOO0;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0oO(Landroidx/activity/OnBackPressedDispatcher;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/activity/OnBackPressedDispatcher;->OooOo0()V

    return-void
.end method


# virtual methods
.method public final OooO(Lcom/ninja/engine/Gb;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/Gb;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "onBackPressedCallback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroidx/activity/OnBackPressedDispatcher;->OooOO0(Lcom/ninja/engine/Gb;)Lcom/ninja/engine/o0o00Ooo;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooO0oo(Lcom/ninja/engine/O0O000O;Lcom/ninja/engine/Gb;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/O0O000O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/Gb;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onBackPressedCallback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Lcom/ninja/engine/O0O000O;->OooO00o()Landroidx/lifecycle/OooO0oo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroidx/lifecycle/OooO0oo;->OooO0O0()Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Landroidx/lifecycle/OooO0oo$OooO0O0;->OooOOoo:Landroidx/lifecycle/OooO0oo$OooO0O0;

    .line 20
    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance v0, Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;

    .line 25
    .line 26
    invoke-direct {v0, p0, p1, p2}, Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;-><init>(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/OooO0oo;Lcom/ninja/engine/Gb;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Lcom/ninja/engine/Gb;->OooO00o(Lcom/ninja/engine/o0o00Ooo;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/activity/OnBackPressedDispatcher;->OooOo0()V

    .line 33
    .line 34
    .line 35
    new-instance p1, Landroidx/activity/OnBackPressedDispatcher$OooO;

    .line 36
    .line 37
    invoke-direct {p1, p0}, Landroidx/activity/OnBackPressedDispatcher$OooO;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p1}, Lcom/ninja/engine/Gb;->OooOO0O(Lcom/ninja/engine/oo0OO00o;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final OooOO0(Lcom/ninja/engine/Gb;)Lcom/ninja/engine/o0o00Ooo;
    .locals 2
    .param p1    # Lcom/ninja/engine/Gb;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "onBackPressedCallback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o00ooOO0;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    new-instance v0, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Landroidx/activity/OnBackPressedDispatcher$OooO0oo;-><init>(Landroidx/activity/OnBackPressedDispatcher;Lcom/ninja/engine/Gb;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Gb;->OooO00o(Lcom/ninja/engine/o0o00Ooo;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/activity/OnBackPressedDispatcher;->OooOo0()V

    .line 20
    .line 21
    .line 22
    new-instance v1, Landroidx/activity/OnBackPressedDispatcher$OooOO0;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Landroidx/activity/OnBackPressedDispatcher$OooOO0;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1}, Lcom/ninja/engine/Gb;->OooOO0O(Lcom/ninja/engine/oo0OO00o;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final OooOO0O()V
    .locals 0
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/activity/OnBackPressedDispatcher;->OooOOOO()V

    return-void
.end method

.method public final OooOO0o(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "backEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroidx/activity/OnBackPressedDispatcher;->OooOOo0(Lcom/ninja/engine/o0O0oOO0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooOOO()Z
    .locals 1
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-boolean v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oo:Z

    return v0
.end method

.method public final OooOOO0(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0O0oOO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    const-string v0, "backEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroidx/activity/OnBackPressedDispatcher;->OooOOo(Lcom/ninja/engine/o0O0oOO0;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooOOOO()V
    .locals 4
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lcom/ninja/engine/Gb;

    invoke-virtual {v3}, Lcom/ninja/engine/Gb;->OooO0oO()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    check-cast v1, Lcom/ninja/engine/Gb;

    iput-object v2, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0Oo:Lcom/ninja/engine/Gb;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/ninja/engine/Gb;->OooO0OO()V

    :cond_2
    return-void
.end method

.method public final OooOOOo()V
    .locals 4
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lcom/ninja/engine/Gb;

    invoke-virtual {v3}, Lcom/ninja/engine/Gb;->OooO0oO()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    check-cast v1, Lcom/ninja/engine/Gb;

    iput-object v2, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0Oo:Lcom/ninja/engine/Gb;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/ninja/engine/Gb;->OooO0Oo()V

    return-void

    :cond_2
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO00o:Ljava/lang/Runnable;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :cond_3
    return-void
.end method

.method public final OooOOo(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 3
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-object v2, v1

    .line 22
    check-cast v2, Lcom/ninja/engine/Gb;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/ninja/engine/Gb;->OooO0oO()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v1, 0x0

    .line 32
    :goto_0
    check-cast v1, Lcom/ninja/engine/Gb;

    .line 33
    .line 34
    iput-object v1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0Oo:Lcom/ninja/engine/Gb;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Lcom/ninja/engine/Gb;->OooO0o(Lcom/ninja/engine/o0O0oOO0;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final OooOOo0(Lcom/ninja/engine/o0O0oOO0;)V
    .locals 3
    .annotation build Lcom/ninja/engine/t0;
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    move-object v2, v1

    .line 22
    check-cast v2, Lcom/ninja/engine/Gb;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/ninja/engine/Gb;->OooO0oO()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v1, 0x0

    .line 32
    :goto_0
    check-cast v1, Lcom/ninja/engine/Gb;

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1, p1}, Lcom/ninja/engine/Gb;->OooO0o0(Lcom/ninja/engine/o0O0oOO0;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public final OooOOoo(Landroid/window/OnBackInvokedDispatcher;)V
    .locals 1
    .param p1    # Landroid/window/OnBackInvokedDispatcher;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/am;
        value = 0x21
    .end annotation

    .line 1
    const-string v0, "invoker"

    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0o:Landroid/window/OnBackInvokedDispatcher;

    iget-boolean p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oo:Z

    invoke-virtual {p0, p1}, Landroidx/activity/OnBackPressedDispatcher;->OooOo00(Z)V

    return-void
.end method

.method public final OooOo0()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oo:Z

    iget-object v1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0OO:Lcom/ninja/engine/o00ooOO0;

    instance-of v2, v1, Ljava/util/Collection;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/Gb;

    invoke-virtual {v2}, Lcom/ninja/engine/Gb;->OooO0oO()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v3, 0x1

    :cond_2
    :goto_0
    iput-boolean v3, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oo:Z

    if-eq v3, v0, :cond_4

    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0O0:Lcom/ninja/engine/oOo00oO0;

    if-eqz v0, :cond_3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v3}, Landroidx/activity/OnBackPressedDispatcher;->OooOo00(Z)V

    :cond_4
    return-void
.end method

.method public final OooOo00(Z)V
    .locals 4
    .annotation build Lcom/ninja/engine/am;
        value = 0x21
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0o:Landroid/window/OnBackInvokedDispatcher;

    iget-object v1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0o0:Landroid/window/OnBackInvokedCallback;

    if-eqz v0, :cond_1

    if-eqz v1, :cond_1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    iget-boolean v3, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oO:Z

    if-nez v3, :cond_0

    sget-object p1, Landroidx/activity/OnBackPressedDispatcher$OooO0o;->OooO00o:Landroidx/activity/OnBackPressedDispatcher$OooO0o;

    invoke-virtual {p1, v0, v2, v1}, Landroidx/activity/OnBackPressedDispatcher$OooO0o;->OooO0Oo(Ljava/lang/Object;ILjava/lang/Object;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oO:Z

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    iget-boolean p1, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oO:Z

    if-eqz p1, :cond_1

    sget-object p1, Landroidx/activity/OnBackPressedDispatcher$OooO0o;->OooO00o:Landroidx/activity/OnBackPressedDispatcher$OooO0o;

    invoke-virtual {p1, v0, v1}, Landroidx/activity/OnBackPressedDispatcher$OooO0o;->OooO0o0(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-boolean v2, p0, Landroidx/activity/OnBackPressedDispatcher;->OooO0oO:Z

    :cond_1
    :goto_0
    return-void
.end method
