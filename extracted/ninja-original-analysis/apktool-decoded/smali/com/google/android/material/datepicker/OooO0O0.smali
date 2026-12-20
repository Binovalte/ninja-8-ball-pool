.class public final Lcom/google/android/material/datepicker/OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/material/datepicker/OooO00o$OooO0OO;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;
    }
.end annotation


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/google/android/material/datepicker/OooO0O0;",
            ">;"
        }
    .end annotation
.end field

.field public static final OooOo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

.field public static final OooOo0:I = 0x1

.field public static final OooOo0O:I = 0x2

.field public static final OooOo0o:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;


# instance fields
.field public final OooOOoo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public final OooOo00:Ljava/util/List;
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/android/material/datepicker/OooO00o$OooO0OO;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/material/datepicker/OooO0O0$OooO00o;

    invoke-direct {v0}, Lcom/google/android/material/datepicker/OooO0O0$OooO00o;-><init>()V

    sput-object v0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo0o:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    new-instance v0, Lcom/google/android/material/datepicker/OooO0O0$OooO0O0;

    invoke-direct {v0}, Lcom/google/android/material/datepicker/OooO0O0$OooO0O0;-><init>()V

    sput-object v0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    new-instance v0, Lcom/google/android/material/datepicker/OooO0O0$OooO0OO;

    invoke-direct {v0}, Lcom/google/android/material/datepicker/OooO0O0$OooO0OO;-><init>()V

    sput-object v0, Lcom/google/android/material/datepicker/OooO0O0;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;)V
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/datepicker/OooO00o$OooO0OO;",
            ">;",
            "Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo00:Ljava/util/List;

    iput-object p2, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOOoo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;Lcom/google/android/material/datepicker/OooO0O0$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/google/android/material/datepicker/OooO0O0;-><init>(Ljava/util/List;Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;)V

    return-void
.end method

.method public static synthetic OooO00o()Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    return-object v0
.end method

.method public static synthetic OooO0O0()Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo0o:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    return-object v0
.end method

.method public static OooO0oO(Ljava/util/List;)Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
    .locals 2
    .param p0    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/datepicker/OooO00o$OooO0OO;",
            ">;)",
            "Lcom/google/android/material/datepicker/OooO00o$OooO0OO;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/OooO0O0;

    sget-object v1, Lcom/google/android/material/datepicker/OooO0O0;->OooOo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    invoke-direct {v0, p0, v1}, Lcom/google/android/material/datepicker/OooO0O0;-><init>(Ljava/util/List;Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;)V

    return-object v0
.end method

.method public static OooO0oo(Ljava/util/List;)Lcom/google/android/material/datepicker/OooO00o$OooO0OO;
    .locals 2
    .param p0    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/datepicker/OooO00o$OooO0OO;",
            ">;)",
            "Lcom/google/android/material/datepicker/OooO00o$OooO0OO;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/android/material/datepicker/OooO0O0;

    sget-object v1, Lcom/google/android/material/datepicker/OooO0O0;->OooOo0o:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    invoke-direct {v0, p0, v1}, Lcom/google/android/material/datepicker/OooO0O0;-><init>(Ljava/util/List;Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;)V

    return-object v0
.end method


# virtual methods
.method public OooOOo0(J)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOOoo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo00:Ljava/util/List;

    invoke-interface {v0, v1, p1, p2}, Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;->OooO00o(Ljava/util/List;J)Z

    move-result p1

    return p1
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
    instance-of v1, p1, Lcom/google/android/material/datepicker/OooO0O0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/google/android/material/datepicker/OooO0O0;

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo00:Ljava/util/List;

    iget-object v3, p1, Lcom/google/android/material/datepicker/OooO0O0;->OooOo00:Ljava/util/List;

    invoke-interface {v1, v3}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOOoo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    invoke-interface {v1}, Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;->getId()I

    move-result v1

    iget-object p1, p1, Lcom/google/android/material/datepicker/OooO0O0;->OooOOoo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    invoke-interface {p1}, Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;->getId()I

    move-result p1

    if-ne v1, p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo00:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->hashCode()I

    move-result v0

    return v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0
    .param p1    # Landroid/os/Parcel;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOo00:Ljava/util/List;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    iget-object p2, p0, Lcom/google/android/material/datepicker/OooO0O0;->OooOOoo:Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;

    invoke-interface {p2}, Lcom/google/android/material/datepicker/OooO0O0$OooO0Oo;->getId()I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method
