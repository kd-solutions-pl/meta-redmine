inherit ruby-gem
GEM_NAME = "loofah"
SRC_URI[sha256sum] = "545f14eef0cc2a7de80df560530d593232b7c07e515c5c4e37532d9cb5b0185c"
RDEPENDS:${PN} += "ruby-gem-crass ruby-gem-nokogiri"
