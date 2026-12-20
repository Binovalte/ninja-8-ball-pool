.class public final Lcom/ninja/engine/OoooOo0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/OoooOo0$OooO00o;,
        Lcom/ninja/engine/OoooOo0$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO:I = 0x8000

.field public static final OooO00o:I = 0x80
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0O0:I = 0x100
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0OO:I = 0x200
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0Oo:I = 0x400
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0o:I = 0x1000
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0o0:I = 0x800
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0oO:I = 0x2000
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final OooO0oo:I = 0x4000

.field public static final OooOO0:I = 0x10000

.field public static final OooOO0O:I = 0x20000

.field public static final OooOO0o:I = 0x40000

.field public static final OooOOO:I = 0x100000

.field public static final OooOOO0:I = 0x80000

.field public static final OooOOOO:I = 0x200000

.field public static final OooOOOo:I = 0x400000

.field public static final OooOOo:I = 0x1000000

.field public static final OooOOo0:I = 0x800000

.field public static final OooOOoo:I = 0x4000000

.field public static final OooOo:I = 0x8

.field public static final OooOo0:I = 0x1

.field public static final OooOo00:I = 0x0

.field public static final OooOo0O:I = 0x2

.field public static final OooOo0o:I = 0x4

.field public static final OooOoO:I = 0x20

.field public static final OooOoO0:I = 0x10

.field public static final OooOoOO:I = 0x40

.field public static final OooOoo:I = 0x100

.field public static final OooOoo0:I = 0x80

.field public static final OooOooO:I = 0x200

.field public static final OooOooo:I = 0x400

.field public static final Oooo000:I = 0x800

.field public static final Oooo00O:I = 0x1000

.field public static final Oooo00o:I = -0x1


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO(Landroid/view/accessibility/AccessibilityEvent;Z)V
    .locals 2
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/OoooOo0$OooO00o;->OooO0O0(Landroid/view/accessibility/AccessibilityEvent;Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public static OooO00o(Landroid/view/accessibility/AccessibilityEvent;Lcom/ninja/engine/o0000o0O;)V
    .locals 0
    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.appendRecord(record)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/o0000o0O;->OooO0oO()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/view/accessibility/AccessibilityRecord;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityEvent;->appendRecord(Landroid/view/accessibility/AccessibilityRecord;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static OooO0O0(Landroid/view/accessibility/AccessibilityEvent;)Lcom/ninja/engine/o0000o0O;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0000o0O;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0000o0O;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static OooO0OO(Landroid/view/accessibility/AccessibilityEvent;)I
    .locals 0
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.getAction()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooO0Oo(Landroid/view/accessibility/AccessibilityEvent;)I
    .locals 0
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.getContentChangeTypes()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getContentChangeTypes()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooO0o(Landroid/view/accessibility/AccessibilityEvent;I)Lcom/ninja/engine/o0000o0O;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/o0000o0O;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityEvent;->getRecord(I)Landroid/view/accessibility/AccessibilityRecord;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0000o0O;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static OooO0o0(Landroid/view/accessibility/AccessibilityEvent;)I
    .locals 0
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.getMovementGranularity()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getMovementGranularity()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooO0oO(Landroid/view/accessibility/AccessibilityEvent;)I
    .locals 0
    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.getRecordCount()"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getRecordCount()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooO0oo(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 2
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/OoooOo0$OooO00o;->OooO00o(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public static OooOO0(Landroid/view/accessibility/AccessibilityEvent;I)V
    .locals 0
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.setAction(action)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityEvent;->setAction(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooOO0O(Landroid/view/accessibility/AccessibilityEvent;I)V
    .locals 0
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.setContentChangeTypes(changeTypes)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooOO0o(Landroid/view/accessibility/AccessibilityEvent;I)V
    .locals 0
    .param p0    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation runtime Lcom/ninja/engine/Jl;
        expression = "event.setMovementGranularity(granularity)"
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityEvent;->setMovementGranularity(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
