inherit ruby-gem
GEM_NAME = "actiontext"
SRC_URI[sha256sum] = "fb59611dc16e2b6bbfcec66793acfae6cdd64b1e35ef3f9175424f31e62c38da"
RDEPENDS:${PN} += "ruby-gem-action-text-trix ruby-gem-actionpack ruby-gem-activerecord ruby-gem-activestorage ruby-gem-activesupport ruby-gem-globalid ruby-gem-nokogiri"
