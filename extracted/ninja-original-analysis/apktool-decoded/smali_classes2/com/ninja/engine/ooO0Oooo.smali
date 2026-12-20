.class public final Lcom/ninja/engine/ooO0Oooo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    value = 0x1c
.end annotation


# static fields
.field public static final OooO:J

.field public static final OooO00o:Lsun/misc/Unsafe;

.field public static final OooO0O0:J

.field public static final OooO0OO:J

.field public static final OooO0Oo:J

.field public static final OooO0o:J

.field public static final OooO0o0:J

.field public static final OooO0oO:J

.field public static final OooO0oo:J

.field public static final OooOO0:J

.field public static final OooOO0O:J

.field public static final OooOO0o:J

.field public static final OooOOO:Ljava/util/Set;

.field public static final OooOOO0:J


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .line 1
    const-class v0, Lcom/ninja/engine/ooO0OOO;

    .line 2
    .line 3
    const-class v1, Lcom/ninja/engine/ooO0O0o0;

    .line 4
    .line 5
    const-class v2, Lcom/ninja/engine/ooO0OO0;

    .line 6
    .line 7
    new-instance v3, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    sput-object v3, Lcom/ninja/engine/ooO0Oooo;->OooOOO:Ljava/util/Set;

    .line 13
    .line 14
    :try_start_0
    const-class v3, Lsun/misc/Unsafe;

    .line 15
    .line 16
    const-string v4, "getUnsafe"

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3, v5, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lsun/misc/Unsafe;

    .line 28
    .line 29
    sput-object v3, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 30
    .line 31
    const-string v4, "artMethod"

    .line 32
    .line 33
    invoke-virtual {v0, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v3, v4}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 38
    .line 39
    .line 40
    move-result-wide v6

    .line 41
    sput-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO0O0:J

    .line 42
    .line 43
    const-string v4, "declaringClass"

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v3, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 50
    .line 51
    .line 52
    move-result-wide v6

    .line 53
    sput-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO0OO:J

    .line 54
    .line 55
    const-class v0, Lcom/ninja/engine/ooOo000O;

    .line 56
    .line 57
    const-string v4, "artFieldOrMethod"

    .line 58
    .line 59
    invoke-virtual {v0, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v3, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 64
    .line 65
    .line 66
    move-result-wide v6

    .line 67
    sput-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO0Oo:J

    .line 68
    .line 69
    const-class v0, Lcom/ninja/engine/ooO0OO00;

    .line 70
    .line 71
    const-string v4, "info"

    .line 72
    .line 73
    invoke-virtual {v0, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v3, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 78
    .line 79
    .line 80
    move-result-wide v8

    .line 81
    sput-wide v8, Lcom/ninja/engine/ooO0Oooo;->OooO0o0:J

    .line 82
    .line 83
    const-string v0, "methods"

    .line 84
    .line 85
    invoke-virtual {v1, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v3, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 90
    .line 91
    .line 92
    move-result-wide v8

    .line 93
    sput-wide v8, Lcom/ninja/engine/ooO0Oooo;->OooO0o:J

    .line 94
    .line 95
    const-string v0, "iFields"

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v3, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 102
    .line 103
    .line 104
    move-result-wide v10

    .line 105
    sput-wide v10, Lcom/ninja/engine/ooO0Oooo;->OooO0oO:J

    .line 106
    .line 107
    const-string v0, "sFields"

    .line 108
    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v3, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 114
    .line 115
    .line 116
    move-result-wide v0

    .line 117
    sput-wide v0, Lcom/ninja/engine/ooO0Oooo;->OooO0oo:J

    .line 118
    .line 119
    const-class v0, Lcom/ninja/engine/ooO0O0o;

    .line 120
    .line 121
    const-string v1, "member"

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v3, v0}, Lsun/misc/Unsafe;->objectFieldOffset(Ljava/lang/reflect/Field;)J

    .line 128
    .line 129
    .line 130
    move-result-wide v0

    .line 131
    sput-wide v0, Lcom/ninja/engine/ooO0Oooo;->OooO:J

    .line 132
    .line 133
    const-string v0, "a"

    .line 134
    .line 135
    invoke-virtual {v2, v0, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const-string v1, "b"

    .line 140
    .line 141
    invoke-virtual {v2, v1, v5}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    const/4 v4, 0x1

    .line 146
    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 150
    .line 151
    .line 152
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    invoke-static {v5, v0}, Lcom/ninja/engine/ooO0OooO;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 161
    .line 162
    .line 163
    move-result-object v5

    .line 164
    invoke-static {v5, v1}, Lcom/ninja/engine/ooO0OooO;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    invoke-virtual {v3, v0, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 169
    .line 170
    .line 171
    move-result-wide v12

    .line 172
    invoke-virtual {v3, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 173
    .line 174
    .line 175
    move-result-wide v0

    .line 176
    invoke-virtual {v3, v2, v8, v9}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 177
    .line 178
    .line 179
    move-result-wide v8

    .line 180
    sub-long/2addr v0, v12

    .line 181
    sput-wide v0, Lcom/ninja/engine/ooO0Oooo;->OooOO0:J

    .line 182
    .line 183
    sub-long/2addr v12, v8

    .line 184
    sub-long/2addr v12, v0

    .line 185
    sput-wide v12, Lcom/ninja/engine/ooO0Oooo;->OooOO0O:J

    .line 186
    .line 187
    const-string v0, "i"

    .line 188
    .line 189
    invoke-virtual {v2, v0}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    const-string v1, "j"

    .line 194
    .line 195
    invoke-virtual {v2, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v0, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v1, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 203
    .line 204
    .line 205
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    invoke-static {v4, v0}, Lcom/ninja/engine/ooO0Oo0o;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 214
    .line 215
    .line 216
    move-result-object v4

    .line 217
    invoke-static {v4, v1}, Lcom/ninja/engine/ooO0Oo0o;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-virtual {v3, v0, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 222
    .line 223
    .line 224
    move-result-wide v4

    .line 225
    invoke-virtual {v3, v1, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 226
    .line 227
    .line 228
    move-result-wide v0

    .line 229
    invoke-virtual {v3, v2, v10, v11}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 230
    .line 231
    .line 232
    move-result-wide v2

    .line 233
    sub-long/2addr v0, v4

    .line 234
    sput-wide v0, Lcom/ninja/engine/ooO0Oooo;->OooOO0o:J

    .line 235
    .line 236
    sub-long/2addr v4, v2

    .line 237
    sput-wide v4, Lcom/ninja/engine/ooO0Oooo;->OooOOO0:J
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 238
    .line 239
    return-void

    .line 240
    :catch_0
    move-exception v0

    .line 241
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 242
    .line 243
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 244
    .line 245
    .line 246
    throw v1
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static varargs OooO(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    if-eqz v4, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v1, "this object is not an instance of the given class"

    .line 19
    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw v0

    .line 24
    :cond_1
    :goto_0
    new-array v4, v3, [Ljava/lang/Class;

    .line 25
    .line 26
    const-class v5, [Ljava/lang/Object;

    .line 27
    .line 28
    aput-object v5, v4, v2

    .line 29
    .line 30
    const-class v5, Lcom/ninja/engine/ooO0O;

    .line 31
    .line 32
    const-string v6, "invoke"

    .line 33
    .line 34
    invoke-virtual {v5, v6, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v4, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 39
    .line 40
    .line 41
    sget-object v5, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 42
    .line 43
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO0o:J

    .line 44
    .line 45
    move-object/from16 v8, p0

    .line 46
    .line 47
    invoke-virtual {v5, v8, v6, v7}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 48
    .line 49
    .line 50
    move-result-wide v13

    .line 51
    const-wide/16 v6, 0x0

    .line 52
    .line 53
    const-string v15, "Cannot find matching method"

    .line 54
    .line 55
    cmp-long v8, v13, v6

    .line 56
    .line 57
    if-eqz v8, :cond_4

    .line 58
    .line 59
    invoke-virtual {v5, v13, v14}, Lsun/misc/Unsafe;->getInt(J)I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    :goto_1
    if-ge v2, v5, :cond_3

    .line 64
    .line 65
    int-to-long v6, v2

    .line 66
    sget-wide v8, Lcom/ninja/engine/ooO0Oooo;->OooOO0:J

    .line 67
    .line 68
    mul-long v6, v6, v8

    .line 69
    .line 70
    add-long/2addr v6, v13

    .line 71
    sget-wide v8, Lcom/ninja/engine/ooO0Oooo;->OooOO0O:J

    .line 72
    .line 73
    add-long v11, v6, v8

    .line 74
    .line 75
    sget-object v7, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 76
    .line 77
    sget-wide v9, Lcom/ninja/engine/ooO0Oooo;->OooO0O0:J

    .line 78
    .line 79
    move-object v8, v4

    .line 80
    invoke-virtual/range {v7 .. v12}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    move-object/from16 v7, p2

    .line 88
    .line 89
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_2

    .line 94
    .line 95
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-static {v6, v1}, Lcom/ninja/engine/ooO0Oooo;->OooO00o([Ljava/lang/Class;[Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-eqz v6, :cond_2

    .line 104
    .line 105
    invoke-virtual {v4, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0

    .line 110
    :cond_2
    add-int/2addr v2, v3

    .line 111
    goto :goto_1

    .line 112
    :cond_3
    new-instance v0, Ljava/lang/NoSuchMethodException;

    .line 113
    .line 114
    invoke-direct {v0, v15}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v0

    .line 118
    :cond_4
    new-instance v0, Ljava/lang/NoSuchMethodException;

    .line 119
    .line 120
    invoke-direct {v0, v15}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw v0
.end method

.method public static OooO00o([Ljava/lang/Class;[Ljava/lang/Object;)Z
    .locals 4
    .annotation build Lcom/ninja/engine/PH;
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    array-length v1, p1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v2

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    array-length v1, p0

    .line 9
    if-ge v0, v1, :cond_a

    .line 10
    .line 11
    aget-object v1, p0, v0

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Class;->isPrimitive()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_8

    .line 18
    .line 19
    aget-object v1, p0, v0

    .line 20
    .line 21
    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 22
    .line 23
    if-ne v1, v3, :cond_1

    .line 24
    .line 25
    aget-object v3, p1, v0

    .line 26
    .line 27
    instance-of v3, v3, Ljava/lang/Integer;

    .line 28
    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    return v2

    .line 32
    :cond_1
    sget-object v3, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 33
    .line 34
    if-ne v1, v3, :cond_2

    .line 35
    .line 36
    aget-object v3, p1, v0

    .line 37
    .line 38
    instance-of v3, v3, Ljava/lang/Byte;

    .line 39
    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    return v2

    .line 43
    :cond_2
    sget-object v3, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    .line 44
    .line 45
    if-ne v1, v3, :cond_3

    .line 46
    .line 47
    aget-object v3, p1, v0

    .line 48
    .line 49
    instance-of v3, v3, Ljava/lang/Character;

    .line 50
    .line 51
    if-nez v3, :cond_3

    .line 52
    .line 53
    return v2

    .line 54
    :cond_3
    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 55
    .line 56
    if-ne v1, v3, :cond_4

    .line 57
    .line 58
    aget-object v3, p1, v0

    .line 59
    .line 60
    instance-of v3, v3, Ljava/lang/Boolean;

    .line 61
    .line 62
    if-nez v3, :cond_4

    .line 63
    .line 64
    return v2

    .line 65
    :cond_4
    sget-object v3, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 66
    .line 67
    if-ne v1, v3, :cond_5

    .line 68
    .line 69
    aget-object v3, p1, v0

    .line 70
    .line 71
    instance-of v3, v3, Ljava/lang/Double;

    .line 72
    .line 73
    if-nez v3, :cond_5

    .line 74
    .line 75
    return v2

    .line 76
    :cond_5
    sget-object v3, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 77
    .line 78
    if-ne v1, v3, :cond_6

    .line 79
    .line 80
    aget-object v3, p1, v0

    .line 81
    .line 82
    instance-of v3, v3, Ljava/lang/Float;

    .line 83
    .line 84
    if-nez v3, :cond_6

    .line 85
    .line 86
    return v2

    .line 87
    :cond_6
    sget-object v3, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 88
    .line 89
    if-ne v1, v3, :cond_7

    .line 90
    .line 91
    aget-object v3, p1, v0

    .line 92
    .line 93
    instance-of v3, v3, Ljava/lang/Long;

    .line 94
    .line 95
    if-nez v3, :cond_7

    .line 96
    .line 97
    return v2

    .line 98
    :cond_7
    sget-object v3, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    .line 99
    .line 100
    if-ne v1, v3, :cond_9

    .line 101
    .line 102
    aget-object v1, p1, v0

    .line 103
    .line 104
    instance-of v1, v1, Ljava/lang/Short;

    .line 105
    .line 106
    if-nez v1, :cond_9

    .line 107
    .line 108
    return v2

    .line 109
    :cond_8
    aget-object v1, p1, v0

    .line 110
    .line 111
    if-eqz v1, :cond_9

    .line 112
    .line 113
    aget-object v3, p0, v0

    .line 114
    .line 115
    invoke-virtual {v3, v1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_9

    .line 120
    .line 121
    return v2

    .line 122
    :cond_9
    add-int/lit8 v0, v0, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_a
    const/4 p0, 0x1

    .line 126
    return p0
.end method

.method public static varargs OooO0O0([Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/ooO0Oooo;->OooOOO:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {v0, p0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 8
    .line 9
    .line 10
    move-object p0, v0

    .line 11
    check-cast p0, Ljava/util/HashSet;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/util/HashSet;->size()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    new-array p0, p0, [Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {v0, p0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/ninja/engine/ooO0Oooo;->OooOO0O([Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static OooO0OO()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/ooO0Oooo;->OooOOO:Ljava/util/Set;

    .line 2
    .line 3
    check-cast v0, Ljava/util/HashSet;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/ninja/engine/ooO0Oooo;->OooOO0O([Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public static varargs OooO0Oo(Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
    .locals 5
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # [Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ooO0Oooo;->OooO0o(Ljava/lang/Class;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/ninja/engine/ooO0OoO;->OooO00o(Ljava/lang/Object;)Ljava/lang/reflect/Executable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v1, v0, Ljava/lang/reflect/Constructor;

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {v0}, Lcom/ninja/engine/ooO0Ooo0;->OooO00o(Ljava/lang/reflect/Executable;)[Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    array-length v2, v1

    .line 33
    array-length v3, p1

    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x0

    .line 38
    :goto_1
    array-length v3, p1

    .line 39
    if-ge v2, v3, :cond_3

    .line 40
    .line 41
    aget-object v3, p1, v2

    .line 42
    .line 43
    aget-object v4, v1, v2

    .line 44
    .line 45
    if-eq v3, v4, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    check-cast v0, Ljava/lang/reflect/Constructor;

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_4
    new-instance p0, Ljava/lang/NoSuchMethodException;

    .line 55
    .line 56
    const-string p1, "Cannot find matching constructor"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
.end method

.method public static OooO0o(Ljava/lang/Class;)Ljava/util/List;
    .locals 14
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :try_start_0
    const-class v2, Lcom/ninja/engine/ooO0OO0;

    .line 21
    .line 22
    const-string v3, "a"

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-static {v3, v2}, Lcom/ninja/engine/ooO0OooO;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;

    .line 37
    .line 38
    .line 39
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    sget-object v3, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 41
    .line 42
    sget-wide v5, Lcom/ninja/engine/ooO0Oooo;->OooO0o:J

    .line 43
    .line 44
    invoke-virtual {v3, p0, v5, v6}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 45
    .line 46
    .line 47
    move-result-wide v11

    .line 48
    const-wide/16 v5, 0x0

    .line 49
    .line 50
    cmp-long p0, v11, v5

    .line 51
    .line 52
    if-nez p0, :cond_1

    .line 53
    .line 54
    return-object v1

    .line 55
    :cond_1
    invoke-virtual {v3, v11, v12}, Lsun/misc/Unsafe;->getInt(J)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    const/4 v3, 0x0

    .line 60
    :goto_0
    if-ge v3, p0, :cond_2

    .line 61
    .line 62
    int-to-long v5, v3

    .line 63
    sget-wide v7, Lcom/ninja/engine/ooO0Oooo;->OooOO0:J

    .line 64
    .line 65
    mul-long v5, v5, v7

    .line 66
    .line 67
    add-long/2addr v5, v11

    .line 68
    sget-wide v7, Lcom/ninja/engine/ooO0Oooo;->OooOO0O:J

    .line 69
    .line 70
    add-long v9, v5, v7

    .line 71
    .line 72
    sget-object v13, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 73
    .line 74
    sget-wide v7, Lcom/ninja/engine/ooO0Oooo;->OooO0Oo:J

    .line 75
    .line 76
    move-object v5, v13

    .line 77
    move-object v6, v2

    .line 78
    invoke-virtual/range {v5 .. v10}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 79
    .line 80
    .line 81
    sget-wide v5, Lcom/ninja/engine/ooO0Oooo;->OooO0o0:J

    .line 82
    .line 83
    invoke-virtual {v13, v2, v5, v6, v4}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :try_start_1
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-static {v5, v2}, Lcom/ninja/engine/ooO0Oo;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MethodHandle;)Ljava/lang/invoke/MethodHandleInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    .line 93
    :catchall_0
    sget-object v5, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 94
    .line 95
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO0o0:J

    .line 96
    .line 97
    invoke-virtual {v5, v2, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-static {v6}, Lcom/ninja/engine/ooO0OoO0;->OooO00o(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandleInfo;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    sget-wide v7, Lcom/ninja/engine/ooO0Oooo;->OooO:J

    .line 106
    .line 107
    invoke-virtual {v5, v6, v7, v8}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    invoke-static {v5}, Lcom/ninja/engine/ooO0OoO;->OooO00o(Ljava/lang/Object;)Ljava/lang/reflect/Executable;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    add-int/2addr v3, v0

    .line 119
    goto :goto_0

    .line 120
    :catch_0
    :cond_2
    :goto_1
    return-object v1
.end method

.method public static varargs OooO0o0(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .locals 5
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/ooO0Oooo;->OooO0o(Ljava/lang/Class;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_5

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lcom/ninja/engine/ooO0OoO;->OooO00o(Ljava/lang/Object;)Ljava/lang/reflect/Executable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lcom/ninja/engine/ooO0OoOo;->OooO00o(Ljava/lang/reflect/Executable;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    instance-of v1, v0, Ljava/lang/reflect/Method;

    .line 35
    .line 36
    if-nez v1, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-static {v0}, Lcom/ninja/engine/ooO0Ooo0;->OooO00o(Ljava/lang/reflect/Executable;)[Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    array-length v2, v1

    .line 44
    array-length v3, p2

    .line 45
    if-eq v2, v3, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 v2, 0x0

    .line 49
    :goto_1
    array-length v3, p2

    .line 50
    if-ge v2, v3, :cond_4

    .line 51
    .line 52
    aget-object v3, p2, v2

    .line 53
    .line 54
    aget-object v4, v1, v2

    .line 55
    .line 56
    if-eq v3, v4, :cond_3

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    check-cast v0, Ljava/lang/reflect/Method;

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_5
    new-instance p0, Ljava/lang/NoSuchMethodException;

    .line 66
    .line 67
    const-string p1, "Cannot find matching method"

    .line 68
    .line 69
    invoke-direct {p0, p1}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0
.end method

.method public static OooO0oO(Ljava/lang/Class;)Ljava/util/List;
    .locals 13
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :try_start_0
    const-class v2, Lcom/ninja/engine/ooO0OO0;

    .line 21
    .line 22
    const-string v3, "i"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3, v2}, Lcom/ninja/engine/ooO0Oo0o;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 36
    .line 37
    .line 38
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    sget-object v3, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 40
    .line 41
    sget-wide v4, Lcom/ninja/engine/ooO0Oooo;->OooO0oO:J

    .line 42
    .line 43
    invoke-virtual {v3, p0, v4, v5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v10

    .line 47
    const-wide/16 v4, 0x0

    .line 48
    .line 49
    cmp-long p0, v10, v4

    .line 50
    .line 51
    if-nez p0, :cond_1

    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_1
    invoke-virtual {v3, v10, v11}, Lsun/misc/Unsafe;->getInt(J)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const/4 v3, 0x0

    .line 59
    :goto_0
    if-ge v3, p0, :cond_2

    .line 60
    .line 61
    int-to-long v4, v3

    .line 62
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooOO0o:J

    .line 63
    .line 64
    mul-long v4, v4, v6

    .line 65
    .line 66
    add-long/2addr v4, v10

    .line 67
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooOOO0:J

    .line 68
    .line 69
    add-long v8, v4, v6

    .line 70
    .line 71
    sget-object v12, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 72
    .line 73
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO0Oo:J

    .line 74
    .line 75
    move-object v4, v12

    .line 76
    move-object v5, v2

    .line 77
    invoke-virtual/range {v4 .. v9}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 78
    .line 79
    .line 80
    sget-wide v4, Lcom/ninja/engine/ooO0Oooo;->OooO0o0:J

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    invoke-virtual {v12, v2, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :try_start_1
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-static {v4, v2}, Lcom/ninja/engine/ooO0Oo;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MethodHandle;)Ljava/lang/invoke/MethodHandleInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    .line 93
    :catchall_0
    sget-object v4, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 94
    .line 95
    sget-wide v5, Lcom/ninja/engine/ooO0Oooo;->OooO0o0:J

    .line 96
    .line 97
    invoke-virtual {v4, v2, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-static {v5}, Lcom/ninja/engine/ooO0OoO0;->OooO00o(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandleInfo;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO:J

    .line 106
    .line 107
    invoke-virtual {v4, v5, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Ljava/lang/reflect/Field;

    .line 112
    .line 113
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    add-int/2addr v3, v0

    .line 117
    goto :goto_0

    .line 118
    :catch_0
    :cond_2
    :goto_1
    return-object v1
.end method

.method public static OooO0oo(Ljava/lang/Class;)Ljava/util/List;
    .locals 13
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :try_start_0
    const-class v2, Lcom/ninja/engine/ooO0OO0;

    .line 21
    .line 22
    const-string v3, "s"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3, v2}, Lcom/ninja/engine/ooO0Oo0o;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/reflect/Field;)Ljava/lang/invoke/MethodHandle;

    .line 36
    .line 37
    .line 38
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    sget-object v3, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 40
    .line 41
    sget-wide v4, Lcom/ninja/engine/ooO0Oooo;->OooO0oo:J

    .line 42
    .line 43
    invoke-virtual {v3, p0, v4, v5}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v10

    .line 47
    const-wide/16 v4, 0x0

    .line 48
    .line 49
    cmp-long p0, v10, v4

    .line 50
    .line 51
    if-nez p0, :cond_1

    .line 52
    .line 53
    return-object v1

    .line 54
    :cond_1
    invoke-virtual {v3, v10, v11}, Lsun/misc/Unsafe;->getInt(J)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const/4 v3, 0x0

    .line 59
    :goto_0
    if-ge v3, p0, :cond_2

    .line 60
    .line 61
    int-to-long v4, v3

    .line 62
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooOO0o:J

    .line 63
    .line 64
    mul-long v4, v4, v6

    .line 65
    .line 66
    add-long/2addr v4, v10

    .line 67
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooOOO0:J

    .line 68
    .line 69
    add-long v8, v4, v6

    .line 70
    .line 71
    sget-object v12, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 72
    .line 73
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO0Oo:J

    .line 74
    .line 75
    move-object v4, v12

    .line 76
    move-object v5, v2

    .line 77
    invoke-virtual/range {v4 .. v9}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 78
    .line 79
    .line 80
    sget-wide v4, Lcom/ninja/engine/ooO0Oooo;->OooO0o0:J

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    invoke-virtual {v12, v2, v4, v5, v6}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :try_start_1
    invoke-static {}, Lcom/ninja/engine/ooO0Oo0O;->OooO00o()Ljava/lang/invoke/MethodHandles$Lookup;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-static {v4, v2}, Lcom/ninja/engine/ooO0Oo;->OooO00o(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MethodHandle;)Ljava/lang/invoke/MethodHandleInfo;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    .line 93
    :catchall_0
    sget-object v4, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 94
    .line 95
    sget-wide v5, Lcom/ninja/engine/ooO0Oooo;->OooO0o0:J

    .line 96
    .line 97
    invoke-virtual {v4, v2, v5, v6}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-static {v5}, Lcom/ninja/engine/ooO0OoO0;->OooO00o(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandleInfo;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    sget-wide v6, Lcom/ninja/engine/ooO0Oooo;->OooO:J

    .line 106
    .line 107
    invoke-virtual {v4, v5, v6, v7}, Lsun/misc/Unsafe;->getObject(Ljava/lang/Object;J)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Ljava/lang/reflect/Field;

    .line 112
    .line 113
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    add-int/2addr v3, v0

    .line 117
    goto :goto_0

    .line 118
    :catch_0
    :cond_2
    :goto_1
    return-object v1
.end method

.method public static varargs OooOO0(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21
    .param p0    # Ljava/lang/Class;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-class v2, [Ljava/lang/Object;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    new-array v4, v3, [Ljava/lang/Class;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    aput-object v2, v4, v5

    .line 12
    .line 13
    const-string v6, "invoke"

    .line 14
    .line 15
    const-class v7, Lcom/ninja/engine/ooO0O;

    .line 16
    .line 17
    invoke-virtual {v7, v6, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    new-array v6, v3, [Ljava/lang/Class;

    .line 22
    .line 23
    aput-object v2, v6, v5

    .line 24
    .line 25
    invoke-virtual {v7, v6}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 30
    .line 31
    .line 32
    sget-object v6, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 33
    .line 34
    sget-wide v7, Lcom/ninja/engine/ooO0Oooo;->OooO0o:J

    .line 35
    .line 36
    invoke-virtual {v6, v0, v7, v8}, Lsun/misc/Unsafe;->getLong(Ljava/lang/Object;J)J

    .line 37
    .line 38
    .line 39
    move-result-wide v14

    .line 40
    const-wide/16 v7, 0x0

    .line 41
    .line 42
    const-string v12, "Cannot find matching constructor"

    .line 43
    .line 44
    cmp-long v9, v14, v7

    .line 45
    .line 46
    if-eqz v9, :cond_2

    .line 47
    .line 48
    invoke-virtual {v6, v14, v15}, Lsun/misc/Unsafe;->getInt(J)I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    :goto_0
    if-ge v5, v6, :cond_1

    .line 53
    .line 54
    int-to-long v7, v5

    .line 55
    sget-wide v9, Lcom/ninja/engine/ooO0Oooo;->OooOO0:J

    .line 56
    .line 57
    mul-long v7, v7, v9

    .line 58
    .line 59
    add-long/2addr v7, v14

    .line 60
    sget-wide v9, Lcom/ninja/engine/ooO0Oooo;->OooOO0O:J

    .line 61
    .line 62
    add-long v16, v7, v9

    .line 63
    .line 64
    sget-object v7, Lcom/ninja/engine/ooO0Oooo;->OooO00o:Lsun/misc/Unsafe;

    .line 65
    .line 66
    sget-wide v18, Lcom/ninja/engine/ooO0Oooo;->OooO0O0:J

    .line 67
    .line 68
    move-object v8, v7

    .line 69
    move-object v9, v4

    .line 70
    move-wide/from16 v10, v18

    .line 71
    .line 72
    move-object/from16 v20, v12

    .line 73
    .line 74
    move-wide/from16 v12, v16

    .line 75
    .line 76
    invoke-virtual/range {v8 .. v13}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v8

    .line 83
    const-string v9, "<init>"

    .line 84
    .line 85
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    if-eqz v8, :cond_0

    .line 90
    .line 91
    move-object v8, v7

    .line 92
    move-object v9, v2

    .line 93
    move-wide/from16 v10, v18

    .line 94
    .line 95
    move-wide/from16 v12, v16

    .line 96
    .line 97
    invoke-virtual/range {v8 .. v13}, Lsun/misc/Unsafe;->putLong(Ljava/lang/Object;JJ)V

    .line 98
    .line 99
    .line 100
    sget-wide v8, Lcom/ninja/engine/ooO0Oooo;->OooO0OO:J

    .line 101
    .line 102
    invoke-virtual {v7, v2, v8, v9, v0}, Lsun/misc/Unsafe;->putObject(Ljava/lang/Object;JLjava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-static {v7, v1}, Lcom/ninja/engine/ooO0Oooo;->OooO00o([Ljava/lang/Class;[Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    if-eqz v7, :cond_0

    .line 114
    .line 115
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    return-object v0

    .line 120
    :cond_0
    add-int/2addr v5, v3

    .line 121
    move-object/from16 v12, v20

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    move-object/from16 v20, v12

    .line 125
    .line 126
    new-instance v0, Ljava/lang/NoSuchMethodException;

    .line 127
    .line 128
    move-object/from16 v1, v20

    .line 129
    .line 130
    invoke-direct {v0, v1}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v0

    .line 134
    :cond_2
    move-object v1, v12

    .line 135
    new-instance v0, Ljava/lang/NoSuchMethodException;

    .line 136
    .line 137
    invoke-direct {v0, v1}, Ljava/lang/NoSuchMethodException;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw v0
.end method

.method public static varargs OooOO0O([Ljava/lang/String;)Z
    .locals 6
    .param p0    # [Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    :try_start_0
    const-class v2, Ldalvik/system/VMRuntime;

    .line 4
    .line 5
    const-string v3, "getRuntime"

    .line 6
    .line 7
    new-array v4, v1, [Ljava/lang/Object;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    invoke-static {v2, v5, v3, v4}, Lcom/ninja/engine/ooO0Oooo;->OooO(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-class v3, Ldalvik/system/VMRuntime;

    .line 15
    .line 16
    const-string v4, "setHiddenApiExemptions"

    .line 17
    .line 18
    new-array v5, v0, [Ljava/lang/Object;

    .line 19
    .line 20
    aput-object p0, v5, v1

    .line 21
    .line 22
    invoke-static {v3, v2, v4, v5}, Lcom/ninja/engine/ooO0Oooo;->OooO(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    return v1
.end method
