.DEFAULT_GOAL := native

CC ?= cc
NATIVE_MODE ?= c99
BUILD_DIR ?= build/native
SRC := native/sample.c

UNAME_S := $(shell uname -s)

ifeq ($(UNAME_S),Darwin)
LIB_NAME := libsample.dylib
INSTALL_NAME := -install_name @rpath/$(LIB_NAME)
else
LIB_NAME := libsample.so
INSTALL_NAME :=
endif

BASE_CFLAGS := -Wall -Wextra -fPIC

ifeq ($(NATIVE_MODE),c99)
MODE_CFLAGS := -std=c99
else ifeq ($(NATIVE_MODE),c89)
MODE_CFLAGS := -std=c89 -DJNA_SAMPLE_C89_BOOL
else
$(error Unsupported NATIVE_MODE "$(NATIVE_MODE)"; use "c99" or "c89")
endif

.PHONY: native c99 c89 clean-native print-native-mode

native: $(BUILD_DIR)/$(LIB_NAME)

c99:
	$(MAKE) clean-native native NATIVE_MODE=c99

c89:
	$(MAKE) clean-native native NATIVE_MODE=c89

$(BUILD_DIR)/$(LIB_NAME): $(SRC) | $(BUILD_DIR)
	$(CC) $(BASE_CFLAGS) $(MODE_CFLAGS) -shared $(SRC) -o $@ $(INSTALL_NAME)

$(BUILD_DIR):
	mkdir -p $(BUILD_DIR)

clean-native:
	rm -f $(BUILD_DIR)/libsample.dylib $(BUILD_DIR)/libsample.so

print-native-mode:
	@echo "$(NATIVE_MODE)"
