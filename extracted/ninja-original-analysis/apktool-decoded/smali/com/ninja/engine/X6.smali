.class public Lcom/ninja/engine/X6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/X6;",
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

.field public OooOo:F

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:Z

.field public OooOo0o:F

.field public OooOoO:F

.field public OooOoO0:F

.field public OooOoOO:F

.field public OooOoo:F

.field public OooOoo0:F

.field public OooOooO:F

.field public OooOooo:F

.field public Oooo:F

.field public Oooo0:I

.field public Oooo000:F

.field public Oooo00O:F

.field public Oooo00o:Lcom/ninja/engine/oOOoO;

.field public Oooo0O0:F

.field public Oooo0OO:F

.field public Oooo0o:F

.field public Oooo0o0:F

.field public Oooo0oO:F

.field public Oooo0oo:F

.field public OoooO:[D

.field public OoooO0:Ljava/util/LinkedHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Lcom/ninja/engine/oO0oO00o;",
            ">;"
        }
    .end annotation
.end field

.field public OoooO00:I

.field public OoooO0O:I

.field public OoooOO0:[D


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
    sput-object v0, Lcom/ninja/engine/X6;->OoooOoO:[Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iput v0, p0, Lcom/ninja/engine/X6;->OooOOoo:F

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput v1, p0, Lcom/ninja/engine/X6;->OooOo00:I

    .line 10
    .line 11
    iput-boolean v1, p0, Lcom/ninja/engine/X6;->OooOo0O:Z

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iput v2, p0, Lcom/ninja/engine/X6;->OooOo0o:F

    .line 15
    .line 16
    iput v2, p0, Lcom/ninja/engine/X6;->OooOo:F

    .line 17
    .line 18
    iput v2, p0, Lcom/ninja/engine/X6;->OooOoO0:F

    .line 19
    .line 20
    iput v2, p0, Lcom/ninja/engine/X6;->OooOoO:F

    .line 21
    .line 22
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoOO:F

    .line 23
    .line 24
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoo0:F

    .line 25
    .line 26
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 27
    .line 28
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoo:F

    .line 29
    .line 30
    iput v0, p0, Lcom/ninja/engine/X6;->OooOooO:F

    .line 31
    .line 32
    iput v2, p0, Lcom/ninja/engine/X6;->OooOooo:F

    .line 33
    .line 34
    iput v2, p0, Lcom/ninja/engine/X6;->Oooo000:F

    .line 35
    .line 36
    iput v2, p0, Lcom/ninja/engine/X6;->Oooo00O:F

    .line 37
    .line 38
    iput v1, p0, Lcom/ninja/engine/X6;->Oooo0:I

    .line 39
    .line 40
    iput v0, p0, Lcom/ninja/engine/X6;->Oooo0oo:F

    .line 41
    .line 42
    iput v0, p0, Lcom/ninja/engine/X6;->Oooo:F

    .line 43
    .line 44
    const/4 v0, -0x1

    .line 45
    iput v0, p0, Lcom/ninja/engine/X6;->OoooO00:I

    .line 46
    .line 47
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/ninja/engine/X6;->OoooO0:Ljava/util/LinkedHashMap;

    .line 53
    .line 54
    iput v1, p0, Lcom/ninja/engine/X6;->OoooO0O:I

    .line 55
    .line 56
    const/16 v0, 0x12

    .line 57
    .line 58
    new-array v1, v0, [D

    .line 59
    .line 60
    iput-object v1, p0, Lcom/ninja/engine/X6;->OoooO:[D

    .line 61
    .line 62
    new-array v0, v0, [D

    .line 63
    .line 64
    iput-object v0, p0, Lcom/ninja/engine/X6;->OoooOO0:[D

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
            "Lcom/ninja/engine/Au;",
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

    if-eqz v1, :cond_1d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ninja/engine/Au;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v3

    const/4 v4, 0x1

    const/4 v5, -0x1

    sparse-switch v3, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    const-string v3, "pathRotate"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    goto/16 :goto_1

    :cond_1
    const/16 v5, 0xc

    goto/16 :goto_1

    :sswitch_1
    const-string v3, "alpha"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2

    goto/16 :goto_1

    :cond_2
    const/16 v5, 0xb

    goto/16 :goto_1

    :sswitch_2
    const-string v3, "scaleY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    goto/16 :goto_1

    :cond_3
    const/16 v5, 0xa

    goto/16 :goto_1

    :sswitch_3
    const-string v3, "scaleX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    goto/16 :goto_1

    :cond_4
    const/16 v5, 0x9

    goto/16 :goto_1

    :sswitch_4
    const-string v3, "pivotY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_5

    goto/16 :goto_1

    :cond_5
    const/16 v5, 0x8

    goto/16 :goto_1

    :sswitch_5
    const-string v3, "pivotX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    goto :goto_1

    :cond_6
    const/4 v5, 0x7

    goto :goto_1

    :sswitch_6
    const-string v3, "progress"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    goto :goto_1

    :cond_7
    const/4 v5, 0x6

    goto :goto_1

    :sswitch_7
    const-string v3, "translationZ"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_8

    goto :goto_1

    :cond_8
    const/4 v5, 0x5

    goto :goto_1

    :sswitch_8
    const-string v3, "translationY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_9

    goto :goto_1

    :cond_9
    const/4 v5, 0x4

    goto :goto_1

    :sswitch_9
    const-string v3, "translationX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    goto :goto_1

    :cond_a
    const/4 v5, 0x3

    goto :goto_1

    :sswitch_a
    const-string v3, "rotationZ"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_b

    goto :goto_1

    :cond_b
    const/4 v5, 0x2

    goto :goto_1

    :sswitch_b
    const-string v3, "rotationY"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_1

    :cond_c
    const/4 v5, 0x1

    goto :goto_1

    :sswitch_c
    const-string v3, "rotationX"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_d

    goto :goto_1

    :cond_d
    const/4 v5, 0x0

    :goto_1
    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    packed-switch v5, :pswitch_data_0

    const-string v3, "CUSTOM"

    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    const-string v5, "MotionPaths"

    if-eqz v3, :cond_f

    const-string v3, ","

    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    aget-object v3, v3, v4

    iget-object v4, p0, Lcom/ninja/engine/X6;->OoooO0:Ljava/util/LinkedHashMap;

    invoke-virtual {v4, v3}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, p0, Lcom/ninja/engine/X6;->OoooO0:Ljava/util/LinkedHashMap;

    invoke-virtual {v4, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ninja/engine/oO0oO00o;

    instance-of v4, v2, Lcom/ninja/engine/Au$OooO0OO;

    if-eqz v4, :cond_e

    check-cast v2, Lcom/ninja/engine/Au$OooO0OO;

    invoke-virtual {v2, p2, v3}, Lcom/ninja/engine/Au$OooO0OO;->OooOO0O(ILcom/ninja/engine/oO0oO00o;)V

    goto/16 :goto_0

    :cond_e
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " ViewSpline not a CustomSet frame = "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", value"

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Lcom/ninja/engine/oO0oO00o;->OooOOO()F

    move-result v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_2
    invoke-static {v5, v1}, Lcom/ninja/engine/iF;->OooO0o(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_f
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "UNKNOWN spline "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :pswitch_0
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo0oo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_10

    goto :goto_3

    :cond_10
    iget v6, p0, Lcom/ninja/engine/X6;->Oooo0oo:F

    :goto_3
    invoke-virtual {v2, p2, v6}, Lcom/ninja/engine/Au;->OooO0oO(IF)V

    goto/16 :goto_0

    :pswitch_1
    iget v1, p0, Lcom/ninja/engine/X6;->OooOOoo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_11

    goto :goto_4

    :cond_11
    iget v3, p0, Lcom/ninja/engine/X6;->OooOOoo:F

    :goto_4
    invoke-virtual {v2, p2, v3}, Lcom/ninja/engine/Au;->OooO0oO(IF)V

    goto/16 :goto_0

    :pswitch_2
    iget v1, p0, Lcom/ninja/engine/X6;->OooOoo0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_12

    goto :goto_4

    :cond_12
    iget v3, p0, Lcom/ninja/engine/X6;->OooOoo0:F

    goto :goto_4

    :pswitch_3
    iget v1, p0, Lcom/ninja/engine/X6;->OooOoOO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_13

    goto :goto_4

    :cond_13
    iget v3, p0, Lcom/ninja/engine/X6;->OooOoOO:F

    goto :goto_4

    :pswitch_4
    iget v1, p0, Lcom/ninja/engine/X6;->OooOooO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_3

    :cond_14
    iget v6, p0, Lcom/ninja/engine/X6;->OooOooO:F

    goto :goto_3

    :pswitch_5
    iget v1, p0, Lcom/ninja/engine/X6;->OooOoo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_15

    goto :goto_3

    :cond_15
    iget v6, p0, Lcom/ninja/engine/X6;->OooOoo:F

    goto :goto_3

    :pswitch_6
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_16

    goto :goto_3

    :cond_16
    iget v6, p0, Lcom/ninja/engine/X6;->Oooo:F

    goto :goto_3

    :pswitch_7
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo00O:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_17

    goto :goto_3

    :cond_17
    iget v6, p0, Lcom/ninja/engine/X6;->Oooo00O:F

    goto :goto_3

    :pswitch_8
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo000:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_18

    goto :goto_3

    :cond_18
    iget v6, p0, Lcom/ninja/engine/X6;->Oooo000:F

    goto :goto_3

    :pswitch_9
    iget v1, p0, Lcom/ninja/engine/X6;->OooOooo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_19

    goto :goto_3

    :cond_19
    iget v6, p0, Lcom/ninja/engine/X6;->OooOooo:F

    goto :goto_3

    :pswitch_a
    iget v1, p0, Lcom/ninja/engine/X6;->OooOo:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1a

    goto :goto_3

    :cond_1a
    iget v6, p0, Lcom/ninja/engine/X6;->OooOo:F

    goto/16 :goto_3

    :pswitch_b
    iget v1, p0, Lcom/ninja/engine/X6;->OooOoO:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1b

    goto/16 :goto_3

    :cond_1b
    iget v6, p0, Lcom/ninja/engine/X6;->OooOoO:F

    goto/16 :goto_3

    :pswitch_c
    iget v1, p0, Lcom/ninja/engine/X6;->OooOoO0:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1c

    goto/16 :goto_3

    :cond_1c
    iget v6, p0, Lcom/ninja/engine/X6;->OooOoO0:F

    goto/16 :goto_3

    :cond_1d
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_c
        -0x4a771f65 -> :sswitch_b
        -0x4a771f64 -> :sswitch_a
        -0x490b9c39 -> :sswitch_9
        -0x490b9c38 -> :sswitch_8
        -0x490b9c37 -> :sswitch_7
        -0x3bab3dd3 -> :sswitch_6
        -0x3ae243aa -> :sswitch_5
        -0x3ae243a9 -> :sswitch_4
        -0x3621dfb2 -> :sswitch_3
        -0x3621dfb1 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x2fdfbde0 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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

.method public OooO0Oo(Lcom/ninja/engine/w7;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOoo0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/ninja/engine/X6;->OooOo0:I

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOoo0()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooO0oO()F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    iput v0, p0, Lcom/ninja/engine/X6;->OooOOoo:F

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lcom/ninja/engine/X6;->OooOo0O:Z

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOo00()F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/ninja/engine/X6;->OooOo:F

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOOo()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoO0:F

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOOoo()F

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoO:F

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOo0()F

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoOO:F

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOo0O()F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoo0:F

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOOOO()F

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iput v0, p0, Lcom/ninja/engine/X6;->OooOoo:F

    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOOOo()F

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput v0, p0, Lcom/ninja/engine/X6;->OooOooO:F

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOo()F

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iput v0, p0, Lcom/ninja/engine/X6;->OooOooo:F

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOoO0()F

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iput v0, p0, Lcom/ninja/engine/X6;->Oooo000:F

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOoO()F

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    iput v0, p0, Lcom/ninja/engine/X6;->Oooo00O:F

    .line 84
    .line 85
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOO0()Ljava/util/Set;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_2

    .line 98
    .line 99
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {p1, v1}, Lcom/ninja/engine/w7;->OooO(Ljava/lang/String;)Lcom/ninja/engine/oO0oO00o;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-eqz v2, :cond_1

    .line 110
    .line 111
    invoke-virtual {v2}, Lcom/ninja/engine/oO0oO00o;->OooOOo0()Z

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    if-eqz v3, :cond_1

    .line 116
    .line 117
    iget-object v3, p0, Lcom/ninja/engine/X6;->OoooO0:Ljava/util/LinkedHashMap;

    .line 118
    .line 119
    invoke-virtual {v3, v1, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_2
    return-void
.end method

.method public final OooO0o(FF)Z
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

.method public OooO0o0(Lcom/ninja/engine/X6;)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/X6;->Oooo0O0:F

    .line 2
    .line 3
    iget p1, p1, Lcom/ninja/engine/X6;->Oooo0O0:F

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

.method public OooO0oo(Lcom/ninja/engine/X6;Ljava/util/HashSet;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/X6;",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/X6;->OooOOoo:F

    .line 2
    .line 3
    iget v1, p1, Lcom/ninja/engine/X6;->OooOOoo:F

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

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
    iget v0, p0, Lcom/ninja/engine/X6;->OooOo0o:F

    .line 17
    .line 18
    iget v2, p1, Lcom/ninja/engine/X6;->OooOo0o:F

    .line 19
    .line 20
    invoke-virtual {p0, v0, v2}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const-string v2, "translationZ"

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p2, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    :cond_1
    iget v0, p0, Lcom/ninja/engine/X6;->OooOo0:I

    .line 32
    .line 33
    iget v3, p1, Lcom/ninja/engine/X6;->OooOo0:I

    .line 34
    .line 35
    if-eq v0, v3, :cond_3

    .line 36
    .line 37
    iget v4, p0, Lcom/ninja/engine/X6;->OooOo00:I

    .line 38
    .line 39
    if-nez v4, :cond_3

    .line 40
    .line 41
    const/4 v4, 0x4

    .line 42
    if-eq v0, v4, :cond_2

    .line 43
    .line 44
    if-ne v3, v4, :cond_3

    .line 45
    .line 46
    :cond_2
    invoke-virtual {p2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    :cond_3
    iget v0, p0, Lcom/ninja/engine/X6;->OooOo:F

    .line 50
    .line 51
    iget v1, p1, Lcom/ninja/engine/X6;->OooOo:F

    .line 52
    .line 53
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    const-string v0, "rotationZ"

    .line 60
    .line 61
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    :cond_4
    iget v0, p0, Lcom/ninja/engine/X6;->Oooo0oo:F

    .line 65
    .line 66
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    iget v0, p1, Lcom/ninja/engine/X6;->Oooo0oo:F

    .line 73
    .line 74
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_6

    .line 79
    .line 80
    :cond_5
    const-string v0, "pathRotate"

    .line 81
    .line 82
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    :cond_6
    iget v0, p0, Lcom/ninja/engine/X6;->Oooo:F

    .line 86
    .line 87
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_7

    .line 92
    .line 93
    iget v0, p1, Lcom/ninja/engine/X6;->Oooo:F

    .line 94
    .line 95
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_8

    .line 100
    .line 101
    :cond_7
    const-string v0, "progress"

    .line 102
    .line 103
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    :cond_8
    iget v0, p0, Lcom/ninja/engine/X6;->OooOoO0:F

    .line 107
    .line 108
    iget v1, p1, Lcom/ninja/engine/X6;->OooOoO0:F

    .line 109
    .line 110
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_9

    .line 115
    .line 116
    const-string v0, "rotationX"

    .line 117
    .line 118
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    :cond_9
    iget v0, p0, Lcom/ninja/engine/X6;->OooOoO:F

    .line 122
    .line 123
    iget v1, p1, Lcom/ninja/engine/X6;->OooOoO:F

    .line 124
    .line 125
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_a

    .line 130
    .line 131
    const-string v0, "rotationY"

    .line 132
    .line 133
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    :cond_a
    iget v0, p0, Lcom/ninja/engine/X6;->OooOoo:F

    .line 137
    .line 138
    iget v1, p1, Lcom/ninja/engine/X6;->OooOoo:F

    .line 139
    .line 140
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-eqz v0, :cond_b

    .line 145
    .line 146
    const-string v0, "pivotX"

    .line 147
    .line 148
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    :cond_b
    iget v0, p0, Lcom/ninja/engine/X6;->OooOooO:F

    .line 152
    .line 153
    iget v1, p1, Lcom/ninja/engine/X6;->OooOooO:F

    .line 154
    .line 155
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_c

    .line 160
    .line 161
    const-string v0, "pivotY"

    .line 162
    .line 163
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    :cond_c
    iget v0, p0, Lcom/ninja/engine/X6;->OooOoOO:F

    .line 167
    .line 168
    iget v1, p1, Lcom/ninja/engine/X6;->OooOoOO:F

    .line 169
    .line 170
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-eqz v0, :cond_d

    .line 175
    .line 176
    const-string v0, "scaleX"

    .line 177
    .line 178
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    :cond_d
    iget v0, p0, Lcom/ninja/engine/X6;->OooOoo0:F

    .line 182
    .line 183
    iget v1, p1, Lcom/ninja/engine/X6;->OooOoo0:F

    .line 184
    .line 185
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_e

    .line 190
    .line 191
    const-string v0, "scaleY"

    .line 192
    .line 193
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    :cond_e
    iget v0, p0, Lcom/ninja/engine/X6;->OooOooo:F

    .line 197
    .line 198
    iget v1, p1, Lcom/ninja/engine/X6;->OooOooo:F

    .line 199
    .line 200
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_f

    .line 205
    .line 206
    const-string v0, "translationX"

    .line 207
    .line 208
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    :cond_f
    iget v0, p0, Lcom/ninja/engine/X6;->Oooo000:F

    .line 212
    .line 213
    iget v1, p1, Lcom/ninja/engine/X6;->Oooo000:F

    .line 214
    .line 215
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-eqz v0, :cond_10

    .line 220
    .line 221
    const-string v0, "translationY"

    .line 222
    .line 223
    invoke-virtual {p2, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    :cond_10
    iget v0, p0, Lcom/ninja/engine/X6;->Oooo00O:F

    .line 227
    .line 228
    iget v1, p1, Lcom/ninja/engine/X6;->Oooo00O:F

    .line 229
    .line 230
    invoke-virtual {p0, v0, v1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 231
    .line 232
    .line 233
    move-result v0

    .line 234
    if-eqz v0, :cond_11

    .line 235
    .line 236
    invoke-virtual {p2, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    :cond_11
    iget v0, p0, Lcom/ninja/engine/X6;->OooOo0o:F

    .line 240
    .line 241
    iget p1, p1, Lcom/ninja/engine/X6;->OooOo0o:F

    .line 242
    .line 243
    invoke-virtual {p0, v0, p1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-eqz p1, :cond_12

    .line 248
    .line 249
    const-string p1, "elevation"

    .line 250
    .line 251
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    :cond_12
    return-void
.end method

.method public OooOO0(Lcom/ninja/engine/X6;[Z[Ljava/lang/String;)V
    .locals 3

    .line 1
    const/4 p3, 0x0

    .line 2
    aget-boolean v0, p2, p3

    .line 3
    .line 4
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo0O0:F

    .line 5
    .line 6
    iget v2, p1, Lcom/ninja/engine/X6;->Oooo0O0:F

    .line 7
    .line 8
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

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
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo0OO:F

    .line 19
    .line 20
    iget v2, p1, Lcom/ninja/engine/X6;->Oooo0OO:F

    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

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
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo0o0:F

    .line 33
    .line 34
    iget v2, p1, Lcom/ninja/engine/X6;->Oooo0o0:F

    .line 35
    .line 36
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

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
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo0o:F

    .line 47
    .line 48
    iget v2, p1, Lcom/ninja/engine/X6;->Oooo0o:F

    .line 49
    .line 50
    invoke-virtual {p0, v1, v2}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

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
    iget v1, p0, Lcom/ninja/engine/X6;->Oooo0oO:F

    .line 61
    .line 62
    iget p1, p1, Lcom/ninja/engine/X6;->Oooo0oO:F

    .line 63
    .line 64
    invoke-virtual {p0, v1, p1}, Lcom/ninja/engine/X6;->OooO0o(FF)Z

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

.method public OooOO0O([D[I)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    iget v2, v0, Lcom/ninja/engine/X6;->Oooo0O0:F

    .line 6
    .line 7
    iget v3, v0, Lcom/ninja/engine/X6;->Oooo0OO:F

    .line 8
    .line 9
    iget v4, v0, Lcom/ninja/engine/X6;->Oooo0o0:F

    .line 10
    .line 11
    iget v5, v0, Lcom/ninja/engine/X6;->Oooo0o:F

    .line 12
    .line 13
    iget v6, v0, Lcom/ninja/engine/X6;->Oooo0oO:F

    .line 14
    .line 15
    iget v7, v0, Lcom/ninja/engine/X6;->OooOOoo:F

    .line 16
    .line 17
    iget v8, v0, Lcom/ninja/engine/X6;->OooOo0o:F

    .line 18
    .line 19
    iget v9, v0, Lcom/ninja/engine/X6;->OooOo:F

    .line 20
    .line 21
    iget v10, v0, Lcom/ninja/engine/X6;->OooOoO0:F

    .line 22
    .line 23
    iget v11, v0, Lcom/ninja/engine/X6;->OooOoO:F

    .line 24
    .line 25
    iget v12, v0, Lcom/ninja/engine/X6;->OooOoOO:F

    .line 26
    .line 27
    iget v13, v0, Lcom/ninja/engine/X6;->OooOoo0:F

    .line 28
    .line 29
    iget v14, v0, Lcom/ninja/engine/X6;->OooOoo:F

    .line 30
    .line 31
    iget v15, v0, Lcom/ninja/engine/X6;->OooOooO:F

    .line 32
    .line 33
    iget v1, v0, Lcom/ninja/engine/X6;->OooOooo:F

    .line 34
    .line 35
    move/from16 v16, v1

    .line 36
    .line 37
    iget v1, v0, Lcom/ninja/engine/X6;->Oooo000:F

    .line 38
    .line 39
    move/from16 v17, v1

    .line 40
    .line 41
    iget v1, v0, Lcom/ninja/engine/X6;->Oooo00O:F

    .line 42
    .line 43
    move/from16 v18, v1

    .line 44
    .line 45
    iget v1, v0, Lcom/ninja/engine/X6;->Oooo0oo:F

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

.method public OooOO0o(Ljava/lang/String;[DI)I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/X6;->OoooO0:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oO0oO00o;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oO0oO00o;->OooOOo()I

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
    invoke-virtual {p1}, Lcom/ninja/engine/oO0oO00o;->OooOOO()F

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
    invoke-virtual {p1}, Lcom/ninja/engine/oO0oO00o;->OooOOo()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    new-array v1, v0, [F

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Lcom/ninja/engine/oO0oO00o;->OooOOOO([F)V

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

.method public OooOOO(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/X6;->OoooO0:Ljava/util/LinkedHashMap;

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

.method public OooOOO0(Ljava/lang/String;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/X6;->OoooO0:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/ninja/engine/oO0oO00o;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/oO0oO00o;->OooOOo()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooOOOO(FFFF)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/X6;->Oooo0OO:F

    .line 2
    .line 3
    iput p2, p0, Lcom/ninja/engine/X6;->Oooo0o0:F

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/X6;->Oooo0o:F

    .line 6
    .line 7
    iput p4, p0, Lcom/ninja/engine/X6;->Oooo0oO:F

    .line 8
    .line 9
    return-void
.end method

.method public OooOOOo(Lcom/ninja/engine/w7;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOooo()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->Oooo000()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOooO()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    int-to-float v2, v2

    .line 16
    invoke-virtual {p1}, Lcom/ninja/engine/w7;->OooOO0O()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    int-to-float v3, v3

    .line 21
    invoke-virtual {p0, v0, v1, v2, v3}, Lcom/ninja/engine/X6;->OooOOOO(FFFF)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lcom/ninja/engine/X6;->OooO0Oo(Lcom/ninja/engine/w7;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/Xk;Lcom/ninja/engine/w7;IF)V
    .locals 3

    .line 1
    iget v0, p1, Lcom/ninja/engine/Xk;->OooO0O0:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget v1, p1, Lcom/ninja/engine/Xk;->OooO0Oo:I

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/Xk;->OooO0O0()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    int-to-float v2, v2

    .line 12
    invoke-virtual {p1}, Lcom/ninja/engine/Xk;->OooO00o()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    int-to-float p1, p1

    .line 17
    invoke-virtual {p0, v0, v1, v2, p1}, Lcom/ninja/engine/X6;->OooOOOO(FFFF)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p2}, Lcom/ninja/engine/X6;->OooO0Oo(Lcom/ninja/engine/w7;)V

    .line 21
    .line 22
    .line 23
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 24
    .line 25
    iput p1, p0, Lcom/ninja/engine/X6;->OooOoo:F

    .line 26
    .line 27
    iput p1, p0, Lcom/ninja/engine/X6;->OooOooO:F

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
    iput p4, p0, Lcom/ninja/engine/X6;->OooOo:F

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
    check-cast p1, Lcom/ninja/engine/X6;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/X6;->OooO0o0(Lcom/ninja/engine/X6;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
