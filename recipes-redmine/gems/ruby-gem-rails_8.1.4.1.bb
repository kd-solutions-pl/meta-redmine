inherit ruby-gem
GEM_NAME = "rails"
SRC_URI[sha256sum] = "365c3a0ad2713bd6e60628e5e826622d4ca8dee60b5a7e560e9b20844e9650bc"
RDEPENDS:${PN} += "ruby-gem-actioncable ruby-gem-actionmailbox ruby-gem-actionmailer ruby-gem-actionpack ruby-gem-actiontext ruby-gem-actionview ruby-gem-activejob ruby-gem-activemodel ruby-gem-activerecord ruby-gem-activestorage ruby-gem-activesupport ruby-gem-railties"
