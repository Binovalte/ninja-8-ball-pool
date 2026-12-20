.class public final enum Lcom/google/android/material/search/SearchView$OooO0Oo;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/search/SearchView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/material/search/SearchView$OooO0Oo;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum OooOOoo:Lcom/google/android/material/search/SearchView$OooO0Oo;

.field public static final enum OooOo0:Lcom/google/android/material/search/SearchView$OooO0Oo;

.field public static final enum OooOo00:Lcom/google/android/material/search/SearchView$OooO0Oo;

.field public static final enum OooOo0O:Lcom/google/android/material/search/SearchView$OooO0Oo;

.field public static final synthetic OooOo0o:[Lcom/google/android/material/search/SearchView$OooO0Oo;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lcom/google/android/material/search/SearchView$OooO0Oo;

    const-string v1, "HIDING"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/google/android/material/search/SearchView$OooO0Oo;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOOoo:Lcom/google/android/material/search/SearchView$OooO0Oo;

    new-instance v1, Lcom/google/android/material/search/SearchView$OooO0Oo;

    const-string v3, "HIDDEN"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lcom/google/android/material/search/SearchView$OooO0Oo;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOo00:Lcom/google/android/material/search/SearchView$OooO0Oo;

    new-instance v3, Lcom/google/android/material/search/SearchView$OooO0Oo;

    const-string v5, "SHOWING"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lcom/google/android/material/search/SearchView$OooO0Oo;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOo0:Lcom/google/android/material/search/SearchView$OooO0Oo;

    new-instance v5, Lcom/google/android/material/search/SearchView$OooO0Oo;

    const-string v7, "SHOWN"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lcom/google/android/material/search/SearchView$OooO0Oo;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOo0O:Lcom/google/android/material/search/SearchView$OooO0Oo;

    const/4 v7, 0x4

    new-array v7, v7, [Lcom/google/android/material/search/SearchView$OooO0Oo;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOo0o:[Lcom/google/android/material/search/SearchView$OooO0Oo;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/android/material/search/SearchView$OooO0Oo;
    .locals 1

    const-class v0, Lcom/google/android/material/search/SearchView$OooO0Oo;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/google/android/material/search/SearchView$OooO0Oo;

    return-object p0
.end method

.method public static values()[Lcom/google/android/material/search/SearchView$OooO0Oo;
    .locals 1

    sget-object v0, Lcom/google/android/material/search/SearchView$OooO0Oo;->OooOo0o:[Lcom/google/android/material/search/SearchView$OooO0Oo;

    invoke-virtual {v0}, [Lcom/google/android/material/search/SearchView$OooO0Oo;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/google/android/material/search/SearchView$OooO0Oo;

    return-object v0
.end method
