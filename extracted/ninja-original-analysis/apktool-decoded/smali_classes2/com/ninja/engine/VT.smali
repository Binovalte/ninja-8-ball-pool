.class public Lcom/ninja/engine/VT;
.super Landroid/widget/TableLayout;
.source "SourceFile"


# annotations
.annotation build Lcom/yworks/util/annotation/Obfuscation;
    applyToMembers = false
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/VT$OooO0O0;,
        Lcom/ninja/engine/VT$OooO00o;,
        Lcom/ninja/engine/VT$OooO0OO;
    }
.end annotation


# instance fields
.field public OooOOoo:Lcom/ninja/engine/VT$OooO0OO;

.field public OooOo0:Lcom/ninja/engine/VT$OooO0O0;

.field public OooOo00:Lcom/ninja/engine/VT$OooO00o;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/TableLayout;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroid/widget/TableLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/VT$OooO0OO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VT$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VT;->OooOOoo:Lcom/ninja/engine/VT$OooO0OO;

    .line 2
    .line 3
    return-void
.end method

.method public setAdapter(Lcom/ninja/engine/VT$OooO0OO;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VT$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VT;->OooOOoo:Lcom/ninja/engine/VT$OooO0OO;

    .line 2
    .line 3
    invoke-static {p1, p0}, Lcom/ninja/engine/VT$OooO0OO;->OooO00o(Lcom/ninja/engine/VT$OooO0OO;Lcom/ninja/engine/VT;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setOnItemClickListener(Lcom/ninja/engine/VT$OooO00o;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VT$OooO00o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VT;->OooOo00:Lcom/ninja/engine/VT$OooO00o;

    .line 2
    .line 3
    return-void
.end method

.method public setOnItemLongClickListener(Lcom/ninja/engine/VT$OooO0O0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/VT$OooO0O0;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/yworks/util/annotation/Obfuscation;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/VT;->OooOo0:Lcom/ninja/engine/VT$OooO0O0;

    .line 2
    .line 3
    return-void
.end method
