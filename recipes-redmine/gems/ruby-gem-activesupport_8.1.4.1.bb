inherit ruby-gem
GEM_NAME = "activesupport"
SRC_URI[sha256sum] = "16ac4f341ca65c85a1fcdb8ac73f68891aae9e3c4a6f9c3a27daed8b00017ed7"
RDEPENDS:${PN} += "ruby-gem-base64 ruby-gem-bigdecimal ruby-gem-concurrent-ruby ruby-gem-connection-pool ruby-gem-drb ruby-gem-i18n ruby-gem-json ruby-gem-logger ruby-gem-securerandom ruby-gem-tzinfo ruby-gem-uri"
