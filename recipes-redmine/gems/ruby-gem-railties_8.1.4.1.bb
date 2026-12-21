inherit ruby-gem
GEM_NAME = "railties"
SRC_URI[sha256sum] = "ff2ef4b5a62cbc89811f88be11c776e2ed71b14dd012eae6a494d37994aa9782"
RDEPENDS:${PN} += "bash ruby-gem-actionpack ruby-gem-activesupport ruby-gem-rackup ruby-gem-thor ruby-gem-tsort ruby-gem-zeitwerk"
