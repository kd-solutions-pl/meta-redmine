inherit ruby-gem
GEM_NAME = "actionview"
SRC_URI[sha256sum] = "d25b4d9cf8d0c0195ffcfe8b2cf3fcbe6fea54fd7c17f1a9cb8182881463f12b"
RDEPENDS:${PN} += "ruby-gem-activesupport ruby-gem-builder ruby-gem-erubi ruby-gem-rails-dom-testing ruby-gem-rails-html-sanitizer"
