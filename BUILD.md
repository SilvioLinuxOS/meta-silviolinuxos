---

# BUILD.md

```markdown
# Guia de Compilação do SilvioLinux

## Clonando o Repositório
git clone -b scarthgap git://git.yoctoproject.org/poky/
cd poky
source oe-init-build-env
git clone -b aurora https://codeberg.org/SilvioRamalhoNeto/meta-silviolinux.git
bitbake-layers add-layer ../meta-silviolinux
nano ../build/conf/local.conf

# Adicione Esse Código

DISTRO = "silviolinux"

MACHINE = "genericx86"

PACKAGE_CLASSES = "package_ipk"

EXTRA_IMAGE_FEATURES += "package-management"

IMAGE_FSTYPES += "wic iso"

INHERIT += "rm_work"

BB_NUMBER_THREADS = "4"
PARALLEL_MAKE = "-j4"

bitbake silviolinux-image-xfce

# Minimal

bitbake silviolinux-image-xfce-minimal

# Imagens Geradas Para 32-Bits
build/tmp/deploy/images/genericx86/
build/tmp/deploy/images/qemux86/

# Imagens Geradas Para 64-Bits
build/tmp/deploy/images/genericx86-64/
build/tmp/deploy/images/qemux86-64/
