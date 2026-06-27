#include <stdio.h>

#ifdef JNA_SAMPLE_C89_BOOL
typedef unsigned char bool;
#define true 1
#define false 0
#else
#include <stdbool.h>
#endif


#ifdef __cplusplus
extern "C" {
#endif

struct S {
    int a;
    bool b;
};

void f(struct S s) {
    printf("f() called with struct S: a=%d, b=%s\n", s.a, s.b ? "true" : "false");
    fflush(stdout);
}

struct T {
    bool b1;
    bool b2;
};

void g(struct T t) {
    printf("g() called with struct T: b1=%s, b2=%s\n", t.b1 ? "true" : "false", t.b2 ? "true" : "false");
    fflush(stdout);
}

#ifdef __cplusplus
}
#endif
