.class public final Lcom/ninja/engine/o00OoOoO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/inspector/InspectionCompanion;


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation build Lcom/ninja/engine/am;
    value = 0x1d
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/view/inspector/InspectionCompanion<",
        "Lcom/ninja/engine/o00Oo000;",
        ">;"
    }
.end annotation


# instance fields
.field public OooO:I

.field public OooO00o:Z

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO00o:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/o00Oo000;Landroid/view/inspector/PropertyReader;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/o00Oo000;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/inspector/PropertyReader;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO00o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0O0:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/o00Oo000;->getAutoSizeMaxTextSize()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 12
    .line 13
    .line 14
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0OO:I

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/ninja/engine/o00Oo000;->getAutoSizeMinTextSize()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 21
    .line 22
    .line 23
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0Oo:I

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/ninja/engine/o00Oo000;->getAutoSizeStepGranularity()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo0;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0o0:I

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/ninja/engine/o00Oo000;->getAutoSizeTextType()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOOo;->OooO00o(Landroid/view/inspector/PropertyReader;II)V

    .line 39
    .line 40
    .line 41
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0o:I

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getBackgroundTintList()Landroid/content/res/ColorStateList;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0oO:I

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getBackgroundTintMode()Landroid/graphics/PorterDuff$Mode;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0oo:I

    .line 60
    .line 61
    invoke-static {p1}, Lcom/ninja/engine/o00OOOoO;->OooO00o(Lcom/ninja/engine/o00Oo000;)Landroid/content/res/ColorStateList;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {p2, v0, v1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO:I

    .line 69
    .line 70
    invoke-static {p1}, Lcom/ninja/engine/o00OOoo;->OooO00o(Lcom/ninja/engine/o00Oo000;)Landroid/graphics/PorterDuff$Mode;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-static {p2, v0, p1}, Lcom/ninja/engine/o00OOO0;->OooO00o(Landroid/view/inspector/PropertyReader;ILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_0
    invoke-static {}, Lcom/ninja/engine/o00OOOO0;->OooO00o()Landroid/view/inspector/InspectionCompanion$UninitializedPropertyMapException;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    throw p1
.end method

.method public mapProperties(Landroid/view/inspector/PropertyMapper;)V
    .locals 3
    .param p1    # Landroid/view/inspector/PropertyMapper;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const-string v0, "autoSizeMaxTextSize"

    .line 2
    .line 3
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->OoooO:I

    .line 4
    .line 5
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0O0:I

    .line 10
    .line 11
    const-string v0, "autoSizeMinTextSize"

    .line 12
    .line 13
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->OoooOO0:I

    .line 14
    .line 15
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0OO:I

    .line 20
    .line 21
    const-string v0, "autoSizeStepGranularity"

    .line 22
    .line 23
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->OoooOOO:I

    .line 24
    .line 25
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOooO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0Oo:I

    .line 30
    .line 31
    sget v0, Lcom/ninja/engine/yj$OooO0O0;->OoooOOo:I

    .line 32
    .line 33
    new-instance v1, Lcom/ninja/engine/o00OoOoO$OooO00o;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/ninja/engine/o00OoOoO$OooO00o;-><init>(Lcom/ninja/engine/o00OoOoO;)V

    .line 36
    .line 37
    .line 38
    const-string v2, "autoSizeTextType"

    .line 39
    .line 40
    invoke-static {p1, v2, v0, v1}, Lcom/ninja/engine/o00OOooo;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;ILjava/util/function/IntFunction;)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iput v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0o0:I

    .line 45
    .line 46
    const-string v0, "backgroundTint"

    .line 47
    .line 48
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->Ooooo00:I

    .line 49
    .line 50
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    iput v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0o:I

    .line 55
    .line 56
    const-string v0, "backgroundTintMode"

    .line 57
    .line 58
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->Ooooo0o:I

    .line 59
    .line 60
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0oO:I

    .line 65
    .line 66
    const-string v0, "drawableTint"

    .line 67
    .line 68
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0000oo0:I

    .line 69
    .line 70
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iput v0, p0, Lcom/ninja/engine/o00OoOoO;->OooO0oo:I

    .line 75
    .line 76
    const-string v0, "drawableTintMode"

    .line 77
    .line 78
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o0000ooO:I

    .line 79
    .line 80
    invoke-static {p1, v0, v1}, Lcom/ninja/engine/o00OOO;->OooO00o(Landroid/view/inspector/PropertyMapper;Ljava/lang/String;I)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    iput p1, p0, Lcom/ninja/engine/o00OoOoO;->OooO:I

    .line 85
    .line 86
    const/4 p1, 0x1

    .line 87
    iput-boolean p1, p0, Lcom/ninja/engine/o00OoOoO;->OooO00o:Z

    .line 88
    .line 89
    return-void
.end method

.method public bridge synthetic readProperties(Ljava/lang/Object;Landroid/view/inspector/PropertyReader;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/view/inspector/PropertyReader;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/ninja/engine/o00Oo000;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o00OoOoO;->OooO00o(Lcom/ninja/engine/o00Oo000;Landroid/view/inspector/PropertyReader;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
