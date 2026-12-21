inherit ruby-gem
GEM_NAME = "activejob"
SRC_URI[sha256sum] = "82c4c9311ea1016d5f7f134a0c5f9b6527cad5a6237f5f3f60aa17984ef36229"
RDEPENDS:${PN} += "ruby-gem-activesupport ruby-gem-globalid"
