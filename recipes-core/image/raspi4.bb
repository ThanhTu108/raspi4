require recipes-core/images/core-image-minimal.bb

DESCRIPTION = "Custom Raspberry Pi image"

IMAGE_FEATURES += "ssh-server-dropbear"

IMAGE_INSTALL:append = " \
    nano \
    htop \
    v4l-utils \
    hello \
"

ENABLE_UART = "1"