inherit ruby-gem
GEM_NAME = "puma"
SRC_URI[sha256sum] = "fdb7fee034abbe96ea169caf9940b6d9b412e3909656ea7efb84d855a290419a"
DEPENDS += "openssl"
RDEPENDS:${PN} += "openssl ruby-gem-nio4r"
