.class public final Lcom/google/android/material/datepicker/OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/OooO00o$OooO0O0;,
        Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/material/datepicker/OooO00o;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/T6;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo:I

.field public final OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo00:Lcom/ninja/engine/T6;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooOo0O:Lcom/ninja/engine/T6;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooOo0o:I

.field public final OooOoO0:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/material/datepicker/OooO00o$OooO00o;

    invoke-direct {v0}, Lcom/google/android/material/datepicker/OooO00o$OooO00o;-><init>()V

    sput-object v0, Lcom/google/android/material/datepicker/OooO00o;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/T6;Lcom/ninja/engine/T6;Lcom/google/android/material/datepicker/OooO00o$OooO0OO;Lcom/ninja/engine/T6;I)V
    .locals 1
    .param p1    # Lcom/ninja/engine/T6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/T6;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p4    # Lcom/ninja/engine/T6;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "start cannot be null"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v0, "end cannot be null"

    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    const-string v0, "validator cannot be null"

    invoke-static {p3, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    iput-object p2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    iput-object p4, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    iput p5, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0o:I

    iput-object p3, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    if-eqz p4, :cond_1

    invoke-virtual {p1, p4}, Lcom/ninja/engine/T6;->OooO0oo(Lcom/ninja/engine/T6;)I

    move-result p3

    if-gtz p3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "start Month cannot be after current Month"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    if-eqz p4, :cond_3

    invoke-virtual {p4, p2}, Lcom/ninja/engine/T6;->OooO0oo(Lcom/ninja/engine/T6;)I

    move-result p3

    if-gtz p3, :cond_2

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "current Month cannot be after end Month"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_1
    if-ltz p5, :cond_4

    invoke-static {}, Lcom/ninja/engine/WE;->OooOo()Ljava/util/Calendar;

    move-result-object p3

    const/4 p4, 0x7

    invoke-virtual {p3, p4}, Ljava/util/Calendar;->getMaximum(I)I

    move-result p3

    if-gt p5, p3, :cond_4

    invoke-virtual {p1, p2}, Lcom/ninja/engine/T6;->OooOoo(Lcom/ninja/engine/T6;)I

    move-result p3

    add-int/lit8 p3, p3, 0x1

    iput p3, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOoO0:I

    iget p2, p2, Lcom/ninja/engine/T6;->OooOo0:I

    iget p1, p1, Lcom/ninja/engine/T6;->OooOo0:I

    sub-int/2addr p2, p1

    add-int/lit8 p2, p2, 0x1

    iput p2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo:I

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "firstDayOfWeek is not valid"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/T6;Lcom/ninja/engine/T6;Lcom/google/android/material/datepicker/OooO00o$OooO0OO;Lcom/ninja/engine/T6;ILcom/google/android/material/datepicker/OooO00o$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct/range {p0 .. p5}, Lcom/google/android/material/datepicker/OooO00o;-><init>(Lcom/ninja/engine/T6;Lcom/ninja/engine/T6;Lcom/google/android/material/datepicker/OooO00o$OooO0OO;Lcom/ninja/engine/T6;I)V

    return-void
.end method

.method public static synthetic OooO(Lcom/google/android/material/datepicker/OooO00o;)Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    return-object p0
.end method

.method public static synthetic OooO00o(Lcom/google/android/material/datepicker/OooO00o;)Lcom/ninja/engine/T6;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0O0(Lcom/google/android/material/datepicker/OooO00o;)Lcom/ninja/engine/T6;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0oO(Lcom/google/android/material/datepicker/OooO00o;)Lcom/ninja/engine/T6;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic OooO0oo(Lcom/google/android/material/datepicker/OooO00o;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0o:I

    return p0
.end method


# virtual methods
.method public OooOO0O(Lcom/ninja/engine/T6;)Lcom/ninja/engine/T6;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/ninja/engine/T6;->OooO0oo(Lcom/ninja/engine/T6;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lcom/ninja/engine/T6;->OooO0oo(Lcom/ninja/engine/T6;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-lez v0, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    .line 21
    .line 22
    :cond_1
    return-object p1
.end method

.method public OooOO0o()Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    return-object v0
.end method

.method public OooOOO0()Lcom/ninja/engine/T6;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOOo()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    return-wide v0
.end method

.method public OooOo()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0o:I

    return v0
.end method

.method public OooOoO()Lcom/ninja/engine/T6;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOoO0()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOoO0:I

    return v0
.end method

.method public OooOoOO()Ljava/lang/Long;
    .locals 2
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :goto_0
    return-object v0
.end method

.method public OooOoo()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    iget-wide v0, v0, Lcom/ninja/engine/T6;->OooOo:J

    return-wide v0
.end method

.method public OooOoo0()Lcom/ninja/engine/T6;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooOooO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo:I

    return v0
.end method

.method public OooOooo(J)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ninja/engine/T6;->OooOo(I)J

    move-result-wide v2

    cmp-long v0, v2, p1

    if-gtz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    iget v2, v0, Lcom/ninja/engine/T6;->OooOo0o:I

    invoke-virtual {v0, v2}, Lcom/ninja/engine/T6;->OooOo(I)J

    move-result-wide v2

    cmp-long v0, p1, v2

    if-gtz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public Oooo000(Lcom/ninja/engine/T6;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/T6;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    .line 2
    .line 3
    return-void
.end method

.method public describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/google/android/material/datepicker/OooO00o;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/google/android/material/datepicker/OooO00o;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    iget-object v3, p1, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    invoke-virtual {v1, v3}, Lcom/ninja/engine/T6;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    iget-object v3, p1, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    invoke-virtual {v1, v3}, Lcom/ninja/engine/T6;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    iget-object v3, p1, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    invoke-static {v1, v3}, Lcom/ninja/engine/vb;->OooO00o(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget v1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0o:I

    iget v3, p1, Lcom/google/android/material/datepicker/OooO00o;->OooOo0o:I

    if-ne v1, v3, :cond_2

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    iget-object p1, p1, Lcom/google/android/material/datepicker/OooO00o;->OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 7

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    iget-object v2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    iget v3, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0o:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v4, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    const/4 v5, 0x5

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v0, v5, v6

    const/4 v0, 0x1

    aput-object v1, v5, v0

    const/4 v0, 0x2

    aput-object v2, v5, v0

    const/4 v0, 0x3

    aput-object v3, v5, v0

    const/4 v0, 0x4

    aput-object v4, v5, v0

    invoke-static {v5}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOOoo:Lcom/ninja/engine/T6;

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo00:Lcom/ninja/engine/T6;

    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0O:Lcom/ninja/engine/T6;

    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0:Lcom/google/android/material/datepicker/OooO00o$OooO0OO;

    invoke-virtual {p1, p2, v0}, Landroid/os/Parcel;->writeParcelable(Landroid/os/Parcelable;I)V

    iget p2, p0, Lcom/google/android/material/datepicker/OooO00o;->OooOo0o:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method
