.class public Lcom/ninja/engine/W6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/W6;",
        ">;"
    }
.end annotation


# static fields
.field public static final OoooOOO:Z = false

.field public static final OoooOOo:I = 0x1

.field public static final OoooOo0:I = 0x2

.field public static OoooOoO:[Ljava/lang/String; = null

.field public static final o000oOoO:Ljava/lang/String; = "MotionPaths"


# instance fields
.field public OooOOoo:F

.field public OooOo:[D

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/widget/OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public OooOo0o:I

.field public OooOoO:F

.field public OooOoO0:[D

.field public OooOoOO:Z

.field public OooOoo:F

.field public OooOoo0:F

.field public OooOooO:F

.field public OooOooo:F

.field public Oooo:F

.field public Oooo0:F

.field public Oooo000:F

.field public Oooo00O:F

.field public Oooo00o:F

.field public Oooo0O0:F

.field public Oooo0OO:F

.field public Oooo0o:I

.field public Oooo0o0:Lcom/ninja/engine/oOOoO;

.field public Oooo0oO:F

.field public Oooo0oo:F

.field public OoooO:F

.field public OoooO0:F

.field public OoooO00:F

.field public OoooO0O:F

.field public OoooOO0:I


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v4, "height"

    .line 2
    .line 3
    const-string v5, "pathRotate"

    .line 4
    .line 5
    const-string v0, "position"

    .line 6
    .line 7
    const-string v1, "x"

    .line 8
    .line 9
    const-string v2, "y"

    .line 10
    .line 11
    const-string v3, "width"

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/ninja/engine/W6;->OoooOoO:[Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/ninja/engine/W6;->OooOOoo:F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput v1, p0, Lcom/ninja/engine/W6;->OooOo00:I

    .line 9
    .line 10
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 11
    .line 12
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v2, p0, Lcom/ninja/engine/W6;->OooOo0O:Ljava/util/LinkedHashMap;

    .line 16
    .line 17
    iput v1, p0, Lcom/ninja/engine/W6;->OooOo0o:I

    .line 18
    .line 19
    const/16 v2, 0x12

    .line 20
    .line 21
    new-array v3, v2, [D

    .line 22
    .line 23
    iput-object v3, p0, Lcom/ninja/engine/W6;->OooOo:[D

    .line 24
    .line 25
    new-array v2, v2, [D

    .line 26
    .line 27
    iput-object v2, p0, Lcom/ninja/engine/W6;->OooOoO0:[D

    .line 28
    .line 29
    const/high16 v2, 0x3f800000    # 1.0f

    .line 30
    .line 31
    iput v2, p0, Lcom/ninja/engine/W6;->OooOoO:F

    .line 32
    .line 33
    iput-boolean v1, p0, Lcom/ninja/engine/W6;->OooOoOO:Z

    .line 34
    .line 35
    iput v0, p0, Lcom/ninja/engine/W6;->OooOoo0:F

    .line 36
    .line 37
    iput v0, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 38
    .line 39
    iput v0, p0, Lcom/ninja/engine/W6;->OooOooO:F

    .line 40
    .line 41
    iput v2, p0, Lcom/ninja/engine/W6;->OooOooo:F

    .line 42
    .line 43
    iput v2, p0, Lcom/ninja/engine/W6;->Oooo000:F

    .line 44
    .line 45
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 46
    .line 47
    iput v2, p0, Lcom/ninja/engine/W6;->Oooo00O:F

    .line 48
    .line 49
    iput v2, p0, Lcom/ninja/engine/W6;->Oooo00o:F

    .line 50
    .line 51
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo0:F

    .line 52
    .line 53
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo0O0:F

    .line 54
    .line 55
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo0OO:F

    .line 56
    .line 57
    iput v1, p0, Lcom/ninja/engine/W6;->Oooo0o:I

    .line 58
    .line 59
    iput v2, p0, Lcom/ninja/engine/W6;->OoooO0O:F

    .line 60
    .line 61
    iput v2, p0, Lcom/ninja/engine/W6;->OoooO:F

    .line 62
    .line 63
    const/4 v0, -0x1

    .line 64
    iput v0, p0, Lcom/ninja/engine/W6;->OoooOO0:I

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public OooO0OO(Ljava/util/HashMap;I)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/YG;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_20

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/YG;

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v4, 0x1

    const/4 v5, -0x1

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v3, "alpha"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto/16 :goto_1

    :cond_2
    const/16 v5, 0xd

    goto/16 :goto_1

    :sswitch_1
    const-string v3, "transitionPathRotate"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto/16 :goto_1

    :cond_3
    const/16 v5, 0xc

    goto/16 :goto_1

    :sswitch_2
    const-string v3, "elevation"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    goto/16 :goto_1

    :cond_4
    const/16 v5, 0xb

    goto/16 :goto_1

    :sswitch_3
    const-string v3, "rotation"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto/16 :goto_1

    :cond_5
    const/16 v5, 0xa

    goto/16 :goto_1

    :sswitch_4
    const-string v3, "transformPivotY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    goto/16 :goto_1

    :cond_6
    const/16 v5, 0x9

    goto/16 :goto_1

    :sswitch_5
    const-string v3, "transformPivotX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto/16 :goto_1

    :cond_7
    const/16 v5, 0x8

    goto/16 :goto_1

    :sswitch_6
    const-string v3, "scaleY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_1

    :cond_8
    const/4 v5, 0x7

    goto :goto_1

    :sswitch_7
    const-string v3, "scaleX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_1

    :cond_9
    const/4 v5, 0x6

    goto :goto_1

    :sswitch_8
    const-string v3, "progress"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    goto :goto_1

    :cond_a
    const/4 v5, 0x5

    goto :goto_1

    :sswitch_9
    const-string v3, "translationZ"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_1

    :cond_b
    const/4 v5, 0x4

    goto :goto_1

    :sswitch_a
    const-string v3, "translationY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_1

    :cond_c
    const/4 v5, 0x3

    goto :goto_1

    :sswitch_b
    const-string v3, "translationX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    goto :goto_1

    :cond_d
    const/4 v5, 0x2

    goto :goto_1

    :sswitch_c
    const-string v3, "rotationY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_e

    goto :goto_1

    :cond_e
    const/4 v5, 0x1

    goto :goto_1

    :sswitch_d
    const-string v3, "rotationX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_f

    goto :goto_1

    :cond_f
    const/4 v5, 0x0

    :goto_1
    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v5, :pswitch_data_0

    const-string v3, "CUSTOM"

    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_11

    const-string v3, ","

    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    aget-object v3, v3, v4

    iget-object v4, p0, Lcom/ninja/engine/W6;->OooOo0O:Ljava/util/LinkedHashMap;

    invoke-virtual {v4, v3}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, p0, Lcom/ninja/engine/W6;->OooOo0O:Ljava/util/LinkedHashMap;

    invoke-virtual {v4, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/constraintlayout/widget/OooO0O0;

    instance-of v4, v2, Lcom/ninja/engine/YG$OooO0O0;

    if-eqz v4, :cond_10

    check-cast v2, Lcom/ninja/engine/YG$OooO0O0;

    invoke-virtual {v2, p2, v3}, Lcom/ninja/engine/YG$OooO0O0;->OooOOO(ILandroidx/constraintlayout/widget/OooO0O0;)V

    goto/16 :goto_0

    :cond_10
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " ViewSpline not a CustomSet frame = "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", value"

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Landroidx/constraintlayout/widget/OooO0O0;->OooOO0O()F

    move-result v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto/16 :goto_0

    :cond_11
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "UNKNOWN spline "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_0

    :pswitch_0
    iget v1, p0, Lcom/ninja/engine/W6;->OooOoO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_12

    goto :goto_2

    :cond_12
    iget v3, p0, Lcom/ninja/engine/W6;->OooOoO:F

    :goto_2
    invoke-virtual {v2, p2, v3}, Lcom/ninja/engine/Au;->OooO0oO(IF)V

    goto/16 :goto_0

    :pswitch_1
    iget v1, p0, Lcom/ninja/engine/W6;->OoooO0O:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_13

    goto :goto_3

    :cond_13
    iget v6, p0, Lcom/ninja/engine/W6;->OoooO0O:F

    :goto_3
    invoke-virtual {v2, p2, v6}, Lcom/ninja/engine/Au;->OooO0oO(IF)V

    goto/16 :goto_0

    :pswitch_2
    iget v1, p0, Lcom/ninja/engine/W6;->OooOoo0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_3

    :cond_14
    iget v6, p0, Lcom/ninja/engine/W6;->OooOoo0:F

    goto :goto_3

    :pswitch_3
    iget v1, p0, Lcom/ninja/engine/W6;->OooOoo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_15

    goto :goto_3

    :cond_15
    iget v6, p0, Lcom/ninja/engine/W6;->OooOoo:F

    goto :goto_3

    :pswitch_4
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo00o:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_16

    goto :goto_3

    :cond_16
    iget v6, p0, Lcom/ninja/engine/W6;->Oooo00o:F

    goto :goto_3

    :pswitch_5
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo00O:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_17

    goto :goto_3

    :cond_17
    iget v6, p0, Lcom/ninja/engine/W6;->Oooo00O:F

    goto :goto_3

    :pswitch_6
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo000:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_18

    goto :goto_2

    :cond_18
    iget v3, p0, Lcom/ninja/engine/W6;->Oooo000:F

    goto :goto_2

    :pswitch_7
    iget v1, p0, Lcom/ninja/engine/W6;->OooOooo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_19

    goto :goto_2

    :cond_19
    iget v3, p0, Lcom/ninja/engine/W6;->OooOooo:F

    goto :goto_2

    :pswitch_8
    iget v1, p0, Lcom/ninja/engine/W6;->OoooO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1a

    goto :goto_3

    :cond_1a
    iget v6, p0, Lcom/ninja/engine/W6;->OoooO:F

    goto :goto_3

    :pswitch_9
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo0OO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1b

    goto :goto_3

    :cond_1b
    iget v6, p0, Lcom/ninja/engine/W6;->Oooo0OO:F

    goto :goto_3

    :pswitch_a
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo0O0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1c

    goto :goto_3

    :cond_1c
    iget v6, p0, Lcom/ninja/engine/W6;->Oooo0O0:F

    goto :goto_3

    :pswitch_b
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1d

    goto :goto_3

    :cond_1d
    iget v6, p0, Lcom/ninja/engine/W6;->Oooo0:F

    goto :goto_3

    :pswitch_c
    iget v1, p0, Lcom/ninja/engine/W6;->OooOOoo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1e

    goto/16 :goto_3

    :cond_1e
    iget v6, p0, Lcom/ninja/engine/W6;->OooOOoo:F

    goto/16 :goto_3

    :pswitch_d
    iget v1, p0, Lcom/ninja/engine/W6;->OooOooO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1f

    goto/16 :goto_3

    :cond_1f
    iget v6, p0, Lcom/ninja/engine/W6;->OooOooO:F

    goto/16 :goto_3

    :cond_20
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_d
        -0x4a771f65 -> :sswitch_c
        -0x490b9c39 -> :sswitch_b
        -0x490b9c38 -> :sswitch_a
        -0x490b9c37 -> :sswitch_9
        -0x3bab3dd3 -> :sswitch_8
        -0x3621dfb2 -> :sswitch_7
        -0x3621dfb1 -> :sswitch_6
        -0x2d5a2d1e -> :sswitch_5
        -0x2d5a2d1d -> :sswitch_4
        -0x266f082 -> :sswitch_3
        -0x42d1a3 -> :sswitch_2
        0x2382115 -> :sswitch_1
        0x589b15e -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public OooO0Oo(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/ninja/engine/W6;->OooOo0:I

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    :goto_0
    iput v0, p0, Lcom/ninja/engine/W6;->OooOoO:F

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/ninja/engine/W6;->OooOoOO:Z

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getElevation()F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lcom/ninja/engine/W6;->OooOoo0:F

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getRotation()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getRotationX()F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iput v0, p0, Lcom/ninja/engine/W6;->OooOooO:F

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getRotationY()F

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iput v0, p0, Lcom/ninja/engine/W6;->OooOOoo:F

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/view/View;->getScaleX()F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iput v0, p0, Lcom/ninja/engine/W6;->OooOooo:F

    .line 53
    .line 54
    invoke-virtual {p1}, Landroid/view/View;->getScaleY()F

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo000:F

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/view/View;->getPivotX()F

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo00O:F

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/view/View;->getPivotY()F

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo00o:F

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/view/View;->getTranslationX()F

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo0:F

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo0O0:F

    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/view/View;->getTranslationZ()F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iput p1, p0, Lcom/ninja/engine/W6;->Oooo0OO:F

    .line 89
    .line 90
    return-void
.end method

.method public OooO0o(Lcom/ninja/engine/W6;)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/W6;->Oooo0oO:F

    .line 2
    .line 3
    iget p1, p1, Lcom/ninja/engine/W6;->Oooo0oO:F

    .line 4
    .line 5
    invoke-static {v0, p1}, Ljava/lang/Float;->compare(FF)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public OooO0o0(Landroidx/constraintlayout/widget/OooO0o$OooO00o;)V
    .locals 4

    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;

    .line 2
    .line 3
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0OO:I

    .line 4
    .line 5
    iput v1, p0, Lcom/ninja/engine/W6;->OooOo00:I

    .line 6
    .line 7
    iget v2, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0O0:I

    .line 8
    .line 9
    iput v2, p0, Lcom/ninja/engine/W6;->OooOo0:I

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget v0, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0Oo:F

    .line 18
    .line 19
    :goto_0
    iput v0, p0, Lcom/ninja/engine/W6;->OooOoO:F

    .line 20
    .line 21
    iget-object v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0o:Landroidx/constraintlayout/widget/OooO0o$OooO0o0;

    .line 22
    .line 23
    iget-boolean v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooOOO0:Z

    .line 24
    .line 25
    iput-boolean v1, p0, Lcom/ninja/engine/W6;->OooOoOO:Z

    .line 26
    .line 27
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooOOO:F

    .line 28
    .line 29
    iput v1, p0, Lcom/ninja/engine/W6;->OooOoo0:F

    .line 30
    .line 31
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooO0O0:F

    .line 32
    .line 33
    iput v1, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 34
    .line 35
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooO0OO:F

    .line 36
    .line 37
    iput v1, p0, Lcom/ninja/engine/W6;->OooOooO:F

    .line 38
    .line 39
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooO0Oo:F

    .line 40
    .line 41
    iput v1, p0, Lcom/ninja/engine/W6;->OooOOoo:F

    .line 42
    .line 43
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooO0o0:F

    .line 44
    .line 45
    iput v1, p0, Lcom/ninja/engine/W6;->OooOooo:F

    .line 46
    .line 47
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooO0o:F

    .line 48
    .line 49
    iput v1, p0, Lcom/ninja/engine/W6;->Oooo000:F

    .line 50
    .line 51
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooO0oO:F

    .line 52
    .line 53
    iput v1, p0, Lcom/ninja/engine/W6;->Oooo00O:F

    .line 54
    .line 55
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooO0oo:F

    .line 56
    .line 57
    iput v1, p0, Lcom/ninja/engine/W6;->Oooo00o:F

    .line 58
    .line 59
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooOO0:F

    .line 60
    .line 61
    iput v1, p0, Lcom/ninja/engine/W6;->Oooo0:F

    .line 62
    .line 63
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooOO0O:F

    .line 64
    .line 65
    iput v1, p0, Lcom/ninja/engine/W6;->Oooo0O0:F

    .line 66
    .line 67
    iget v0, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0o0;->OooOO0o:F

    .line 68
    .line 69
    iput v0, p0, Lcom/ninja/engine/W6;->Oooo0OO:F

    .line 70
    .line 71
    iget-object v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o$OooO0OO;

    .line 72
    .line 73
    iget-object v0, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0OO;->OooO0Oo:Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {v0}, Lcom/ninja/engine/oOOoO;->OooO0OO(Ljava/lang/String;)Lcom/ninja/engine/oOOoO;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Lcom/ninja/engine/W6;->Oooo0o0:Lcom/ninja/engine/oOOoO;

    .line 80
    .line 81
    iget-object v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0Oo:Landroidx/constraintlayout/widget/OooO0o$OooO0OO;

    .line 82
    .line 83
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0OO;->OooO:F

    .line 84
    .line 85
    iput v1, p0, Lcom/ninja/engine/W6;->OoooO0O:F

    .line 86
    .line 87
    iget v1, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0OO;->OooO0o:I

    .line 88
    .line 89
    iput v1, p0, Lcom/ninja/engine/W6;->Oooo0o:I

    .line 90
    .line 91
    iget v0, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0OO;->OooO0O0:I

    .line 92
    .line 93
    iput v0, p0, Lcom/ninja/engine/W6;->OoooOO0:I

    .line 94
    .line 95
    iget-object v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0OO:Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;

    .line 96
    .line 97
    iget v0, v0, Landroidx/constraintlayout/widget/OooO0o$OooO0Oo;->OooO0o0:F

    .line 98
    .line 99
    iput v0, p0, Lcom/ninja/engine/W6;->OoooO:F

    .line 100
    .line 101
    iget-object v0, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oO:Ljava/util/HashMap;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-eqz v1, :cond_2

    .line 116
    .line 117
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Ljava/lang/String;

    .line 122
    .line 123
    iget-object v2, p1, Landroidx/constraintlayout/widget/OooO0o$OooO00o;->OooO0oO:Ljava/util/HashMap;

    .line 124
    .line 125
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    check-cast v2, Landroidx/constraintlayout/widget/OooO0O0;

    .line 130
    .line 131
    invoke-virtual {v2}, Landroidx/constraintlayout/widget/OooO0O0;->OooOOO()Z

    .line 132
    .line 133
    .line 134
    move-result v3

    .line 135
    if-eqz v3, :cond_1

    .line 136
    .line 137
    iget-object v3, p0, Lcom/ninja/engine/W6;->OooOo0O:Ljava/util/LinkedHashMap;

    .line 138
    .line 139
    invoke-virtual {v3, v1, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    return-void
.end method

.method public final OooO0oo(FF)Z
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sub-float/2addr p1, p2

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const p2, 0x358637bd    # 1.0E-6f

    .line 22
    .line 23
    .line 24
    cmpl-float p1, p1, p2

    .line 25
    .line 26
    if-lez p1, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :cond_1
    return v1

    .line 30
    :cond_2
    :goto_0
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eq p1, p2, :cond_3

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    :cond_3
    return v1
.end method

.method public OooOO0(Lcom/ninja/engine/W6;Ljava/util/HashSet;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/W6;",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/W6;->OooOoO:F

    .line 2
    .line 3
    iget v1, p1, Lcom/ninja/engine/W6;->OooOoO:F

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "alpha"

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    iget v0, p0, Lcom/ninja/engine/W6;->OooOoo0:F

    .line 17
    .line 18
    iget v2, p1, Lcom/ninja/engine/W6;->OooOoo0:F

    .line 19
    .line 20
    invoke-virtual {p0, v0, v2}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const-string v0, "elevation"

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    iget v0, p0, Lcom/ninja/engine/W6;->OooOo0:I

    .line 32
    .line 33
    iget v2, p1, Lcom/ninja/engine/W6;->OooOo0:I

    .line 34
    .line 35
    if-eq v0, v2, :cond_3

    .line 36
    .line 37
    iget v3, p0, Lcom/ninja/engine/W6;->OooOo00:I

    .line 38
    .line 39
    if-nez v3, :cond_3

    .line 40
    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    :cond_2
    invoke-virtual {p2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_3
    iget v0, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 49
    .line 50
    iget v1, p1, Lcom/ninja/engine/W6;->OooOoo:F

    .line 51
    .line 52
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    const-string v0, "rotation"

    .line 59
    .line 60
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    :cond_4
    iget v0, p0, Lcom/ninja/engine/W6;->OoooO0O:F

    .line 64
    .line 65
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_5

    .line 70
    .line 71
    iget v0, p1, Lcom/ninja/engine/W6;->OoooO0O:F

    .line 72
    .line 73
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_6

    .line 78
    .line 79
    :cond_5
    const-string v0, "transitionPathRotate"

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    :cond_6
    iget v0, p0, Lcom/ninja/engine/W6;->OoooO:F

    .line 85
    .line 86
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_7

    .line 91
    .line 92
    iget v0, p1, Lcom/ninja/engine/W6;->OoooO:F

    .line 93
    .line 94
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_8

    .line 99
    .line 100
    :cond_7
    const-string v0, "progress"

    .line 101
    .line 102
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    :cond_8
    iget v0, p0, Lcom/ninja/engine/W6;->OooOooO:F

    .line 106
    .line 107
    iget v1, p1, Lcom/ninja/engine/W6;->OooOooO:F

    .line 108
    .line 109
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_9

    .line 114
    .line 115
    const-string v0, "rotationX"

    .line 116
    .line 117
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    :cond_9
    iget v0, p0, Lcom/ninja/engine/W6;->OooOOoo:F

    .line 121
    .line 122
    iget v1, p1, Lcom/ninja/engine/W6;->OooOOoo:F

    .line 123
    .line 124
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_a

    .line 129
    .line 130
    const-string v0, "rotationY"

    .line 131
    .line 132
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    :cond_a
    iget v0, p0, Lcom/ninja/engine/W6;->Oooo00O:F

    .line 136
    .line 137
    iget v1, p1, Lcom/ninja/engine/W6;->Oooo00O:F

    .line 138
    .line 139
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_b

    .line 144
    .line 145
    const-string v0, "transformPivotX"

    .line 146
    .line 147
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    :cond_b
    iget v0, p0, Lcom/ninja/engine/W6;->Oooo00o:F

    .line 151
    .line 152
    iget v1, p1, Lcom/ninja/engine/W6;->Oooo00o:F

    .line 153
    .line 154
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_c

    .line 159
    .line 160
    const-string v0, "transformPivotY"

    .line 161
    .line 162
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    :cond_c
    iget v0, p0, Lcom/ninja/engine/W6;->OooOooo:F

    .line 166
    .line 167
    iget v1, p1, Lcom/ninja/engine/W6;->OooOooo:F

    .line 168
    .line 169
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_d

    .line 174
    .line 175
    const-string v0, "scaleX"

    .line 176
    .line 177
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    :cond_d
    iget v0, p0, Lcom/ninja/engine/W6;->Oooo000:F

    .line 181
    .line 182
    iget v1, p1, Lcom/ninja/engine/W6;->Oooo000:F

    .line 183
    .line 184
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    if-eqz v0, :cond_e

    .line 189
    .line 190
    const-string v0, "scaleY"

    .line 191
    .line 192
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    :cond_e
    iget v0, p0, Lcom/ninja/engine/W6;->Oooo0:F

    .line 196
    .line 197
    iget v1, p1, Lcom/ninja/engine/W6;->Oooo0:F

    .line 198
    .line 199
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_f

    .line 204
    .line 205
    const-string v0, "translationX"

    .line 206
    .line 207
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    :cond_f
    iget v0, p0, Lcom/ninja/engine/W6;->Oooo0O0:F

    .line 211
    .line 212
    iget v1, p1, Lcom/ninja/engine/W6;->Oooo0O0:F

    .line 213
    .line 214
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_10

    .line 219
    .line 220
    const-string v0, "translationY"

    .line 221
    .line 222
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    :cond_10
    iget v0, p0, Lcom/ninja/engine/W6;->Oooo0OO:F

    .line 226
    .line 227
    iget p1, p1, Lcom/ninja/engine/W6;->Oooo0OO:F

    .line 228
    .line 229
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-eqz p1, :cond_11

    .line 234
    .line 235
    const-string p1, "translationZ"

    .line 236
    .line 237
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    :cond_11
    return-void
.end method

.method public OooOO0O(Lcom/ninja/engine/W6;[Z[Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 p3, 0x0

    .line 2
    aget-boolean v0, p2, p3

    .line 3
    .line 4
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo0oO:F

    .line 5
    .line 6
    iget v2, p1, Lcom/ninja/engine/W6;->Oooo0oO:F

    .line 7
    .line 8
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    or-int/2addr v0, v1

    .line 13
    aput-boolean v0, p2, p3

    .line 14
    .line 15
    const/4 p3, 0x1

    .line 16
    aget-boolean v0, p2, p3

    .line 17
    .line 18
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo0oo:F

    .line 19
    .line 20
    iget v2, p1, Lcom/ninja/engine/W6;->Oooo0oo:F

    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    or-int/2addr v0, v1

    .line 27
    aput-boolean v0, p2, p3

    .line 28
    .line 29
    const/4 p3, 0x2

    .line 30
    aget-boolean v0, p2, p3

    .line 31
    .line 32
    iget v1, p0, Lcom/ninja/engine/W6;->Oooo:F

    .line 33
    .line 34
    iget v2, p1, Lcom/ninja/engine/W6;->Oooo:F

    .line 35
    .line 36
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    or-int/2addr v0, v1

    .line 41
    aput-boolean v0, p2, p3

    .line 42
    .line 43
    const/4 p3, 0x3

    .line 44
    aget-boolean v0, p2, p3

    .line 45
    .line 46
    iget v1, p0, Lcom/ninja/engine/W6;->OoooO00:F

    .line 47
    .line 48
    iget v2, p1, Lcom/ninja/engine/W6;->OoooO00:F

    .line 49
    .line 50
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    or-int/2addr v0, v1

    .line 55
    aput-boolean v0, p2, p3

    .line 56
    .line 57
    const/4 p3, 0x4

    .line 58
    aget-boolean v0, p2, p3

    .line 59
    .line 60
    iget v1, p0, Lcom/ninja/engine/W6;->OoooO0:F

    .line 61
    .line 62
    iget p1, p1, Lcom/ninja/engine/W6;->OoooO0:F

    .line 63
    .line 64
    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/W6;->OooO0oo(FF)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    or-int/2addr p1, v0

    .line 69
    aput-boolean p1, p2, p3

    .line 70
    .line 71
    return-void
.end method

.method public OooOO0o([D[I)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget v2, v0, Lcom/ninja/engine/W6;->Oooo0oO:F

    .line 6
    .line 7
    iget v3, v0, Lcom/ninja/engine/W6;->Oooo0oo:F

    .line 8
    .line 9
    iget v4, v0, Lcom/ninja/engine/W6;->Oooo:F

    .line 10
    .line 11
    iget v5, v0, Lcom/ninja/engine/W6;->OoooO00:F

    .line 12
    .line 13
    iget v6, v0, Lcom/ninja/engine/W6;->OoooO0:F

    .line 14
    .line 15
    iget v7, v0, Lcom/ninja/engine/W6;->OooOoO:F

    .line 16
    .line 17
    iget v8, v0, Lcom/ninja/engine/W6;->OooOoo0:F

    .line 18
    .line 19
    iget v9, v0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 20
    .line 21
    iget v10, v0, Lcom/ninja/engine/W6;->OooOooO:F

    .line 22
    .line 23
    iget v11, v0, Lcom/ninja/engine/W6;->OooOOoo:F

    .line 24
    .line 25
    iget v12, v0, Lcom/ninja/engine/W6;->OooOooo:F

    .line 26
    .line 27
    iget v13, v0, Lcom/ninja/engine/W6;->Oooo000:F

    .line 28
    .line 29
    iget v14, v0, Lcom/ninja/engine/W6;->Oooo00O:F

    .line 30
    .line 31
    iget v15, v0, Lcom/ninja/engine/W6;->Oooo00o:F

    .line 32
    .line 33
    iget v1, v0, Lcom/ninja/engine/W6;->Oooo0:F

    .line 34
    .line 35
    move/from16 v16, v1

    .line 36
    .line 37
    iget v1, v0, Lcom/ninja/engine/W6;->Oooo0O0:F

    .line 38
    .line 39
    move/from16 v17, v1

    .line 40
    .line 41
    iget v1, v0, Lcom/ninja/engine/W6;->Oooo0OO:F

    .line 42
    .line 43
    move/from16 v18, v1

    .line 44
    .line 45
    iget v1, v0, Lcom/ninja/engine/W6;->OoooO0O:F

    .line 46
    .line 47
    const/16 v0, 0x12

    .line 48
    .line 49
    move/from16 v19, v1

    .line 50
    .line 51
    new-array v1, v0, [F

    .line 52
    .line 53
    const/16 v20, 0x0

    .line 54
    .line 55
    aput v2, v1, v20

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    aput v3, v1, v2

    .line 59
    .line 60
    const/4 v3, 0x2

    .line 61
    aput v4, v1, v3

    .line 62
    .line 63
    const/4 v3, 0x3

    .line 64
    aput v5, v1, v3

    .line 65
    .line 66
    const/4 v3, 0x4

    .line 67
    aput v6, v1, v3

    .line 68
    .line 69
    const/4 v3, 0x5

    .line 70
    aput v7, v1, v3

    .line 71
    .line 72
    const/4 v3, 0x6

    .line 73
    aput v8, v1, v3

    .line 74
    .line 75
    const/4 v3, 0x7

    .line 76
    aput v9, v1, v3

    .line 77
    .line 78
    const/16 v3, 0x8

    .line 79
    .line 80
    aput v10, v1, v3

    .line 81
    .line 82
    const/16 v3, 0x9

    .line 83
    .line 84
    aput v11, v1, v3

    .line 85
    .line 86
    const/16 v3, 0xa

    .line 87
    .line 88
    aput v12, v1, v3

    .line 89
    .line 90
    const/16 v3, 0xb

    .line 91
    .line 92
    aput v13, v1, v3

    .line 93
    .line 94
    const/16 v3, 0xc

    .line 95
    .line 96
    aput v14, v1, v3

    .line 97
    .line 98
    const/16 v3, 0xd

    .line 99
    .line 100
    aput v15, v1, v3

    .line 101
    .line 102
    const/16 v3, 0xe

    .line 103
    .line 104
    aput v16, v1, v3

    .line 105
    .line 106
    const/16 v3, 0xf

    .line 107
    .line 108
    aput v17, v1, v3

    .line 109
    .line 110
    const/16 v3, 0x10

    .line 111
    .line 112
    aput v18, v1, v3

    .line 113
    .line 114
    const/16 v3, 0x11

    .line 115
    .line 116
    aput v19, v1, v3

    .line 117
    .line 118
    move-object/from16 v4, p2

    .line 119
    .line 120
    const/4 v3, 0x0

    .line 121
    :goto_0
    array-length v5, v4

    .line 122
    if-ge v3, v5, :cond_1

    .line 123
    .line 124
    aget v5, v4, v3

    .line 125
    .line 126
    if-ge v5, v0, :cond_0

    .line 127
    .line 128
    add-int/lit8 v6, v20, 0x1

    .line 129
    .line 130
    aget v5, v1, v5

    .line 131
    .line 132
    float-to-double v7, v5

    .line 133
    aput-wide v7, p1, v20

    .line 134
    .line 135
    move/from16 v20, v6

    .line 136
    .line 137
    :cond_0
    add-int/2addr v3, v2

    .line 138
    goto :goto_0

    .line 139
    :cond_1
    return-void
.end method

.method public OooOOO(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/W6;->OooOo0O:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/widget/OooO0O0;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/OooO0O0;->OooOOOo()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooOOO0(Ljava/lang/String;[DI)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/W6;->OooOo0O:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/widget/OooO0O0;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/OooO0O0;->OooOOOo()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/OooO0O0;->OooOO0O()F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    float-to-double v2, p1

    .line 21
    aput-wide v2, p2, p3

    .line 22
    .line 23
    return v1

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/widget/OooO0O0;->OooOOOo()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    new-array v1, v0, [F

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/widget/OooO0O0;->OooOO0o([F)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    :goto_0
    if-ge p1, v0, :cond_1

    .line 35
    .line 36
    add-int/lit8 v2, p3, 0x1

    .line 37
    .line 38
    aget v3, v1, p1

    .line 39
    .line 40
    float-to-double v3, v3

    .line 41
    aput-wide v3, p2, p3

    .line 42
    .line 43
    add-int/lit8 p1, p1, 0x1

    .line 44
    .line 45
    move p3, v2

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return v0
.end method

.method public OooOOOO(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/W6;->OooOo0O:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOOOo(FFFF)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/W6;->Oooo0oo:F

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/W6;->Oooo:F

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/W6;->OoooO00:F

    .line 6
    .line 7
    iput p4, p0, Lcom/ninja/engine/W6;->OoooO0:F

    .line 8
    .line 9
    return-void
.end method

.method public OooOOo(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/OooO0o;II)V
    .locals 3

    .line 1
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    int-to-float v2, v2

    .line 12
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    int-to-float p1, p1

    .line 17
    invoke-virtual {p0, v0, v1, v2, p1}, Lcom/ninja/engine/W6;->OooOOOo(FFFF)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p4}, Landroidx/constraintlayout/widget/OooO0o;->o00ooo(I)Landroidx/constraintlayout/widget/OooO0o$OooO00o;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Lcom/ninja/engine/W6;->OooO0o0(Landroidx/constraintlayout/widget/OooO0o$OooO00o;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    const/high16 p2, 0x42b40000    # 90.0f

    .line 29
    .line 30
    if-eq p3, p1, :cond_1

    .line 31
    .line 32
    const/4 p1, 0x2

    .line 33
    if-eq p3, p1, :cond_0

    .line 34
    .line 35
    const/4 p1, 0x3

    .line 36
    if-eq p3, p1, :cond_1

    .line 37
    .line 38
    const/4 p1, 0x4

    .line 39
    if-eq p3, p1, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iget p1, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 43
    .line 44
    add-float/2addr p1, p2

    .line 45
    iput p1, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 46
    .line 47
    const/high16 p2, 0x43340000    # 180.0f

    .line 48
    .line 49
    cmpl-float p2, p1, p2

    .line 50
    .line 51
    if-lez p2, :cond_2

    .line 52
    .line 53
    const/high16 p2, 0x43b40000    # 360.0f

    .line 54
    .line 55
    :goto_0
    sub-float/2addr p1, p2

    .line 56
    iput p1, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    iget p1, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    :goto_1
    return-void
.end method

.method public OooOOo0(Landroid/graphics/Rect;Landroid/view/View;IF)V
    .locals 3

    .line 1
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    int-to-float v2, v2

    .line 12
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    int-to-float p1, p1

    .line 17
    invoke-virtual {p0, v0, v1, v2, p1}, Lcom/ninja/engine/W6;->OooOOOo(FFFF)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p2}, Lcom/ninja/engine/W6;->OooO0Oo(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 24
    .line 25
    iput p1, p0, Lcom/ninja/engine/W6;->Oooo00O:F

    .line 26
    .line 27
    iput p1, p0, Lcom/ninja/engine/W6;->Oooo00o:F

    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    const/high16 p2, 0x42b40000    # 90.0f

    .line 31
    .line 32
    if-eq p3, p1, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    if-eq p3, p1, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    add-float/2addr p4, p2

    .line 39
    :goto_0
    iput p4, p0, Lcom/ninja/engine/W6;->OooOoo:F

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    sub-float/2addr p4, p2

    .line 43
    goto :goto_0

    .line 44
    :goto_1
    return-void
.end method

.method public OooOOoo(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getY()F

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    int-to-float v2, v2

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    int-to-float v3, v3

    .line 19
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/ninja/engine/W6;->OooOOOo(FFFF)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/ninja/engine/W6;->OooO0Oo(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/ninja/engine/W6;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/W6;->OooO0o(Lcom/ninja/engine/W6;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
