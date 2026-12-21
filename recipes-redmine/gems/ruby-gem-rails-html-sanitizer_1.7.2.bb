inherit ruby-gem
GEM_NAME = "rails-html-sanitizer"
SRC_URI[sha256sum] = "a21ef45b7a6639fc8e2282473c547514cb86ae271616162a946bf89148fa2424"
RDEPENDS:${PN} += "ruby-gem-loofah ruby-gem-nokogiri"
