SUMMARY = "bitbake-layers recipe"
DESCRIPTION = "Recipe created by bitbake-layers"
LICENSE = "CLOSED"

SRC_URI=" \ 
        file://main.cpp \
        file://CMakeLists.txt \
        "

S = "${WORKDIR}"

inherit cmake