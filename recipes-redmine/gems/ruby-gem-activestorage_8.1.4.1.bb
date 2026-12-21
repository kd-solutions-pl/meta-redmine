inherit ruby-gem
GEM_NAME = "activestorage"
SRC_URI[sha256sum] = "0f4e2f114f3584723a80a2c089aacc6170e765a0b2c385c9782e26ed78f05c66"
RDEPENDS:${PN} += "ruby-gem-actionpack ruby-gem-activejob ruby-gem-activerecord ruby-gem-activesupport ruby-gem-marcel"
