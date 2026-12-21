inherit ruby-gem
GEM_NAME = "actionmailbox"
SRC_URI[sha256sum] = "18b43dd842bf3a3e31b8e38b7917c21e48c128fc8b263c893481cc66ee1a8f78"
RDEPENDS:${PN} += "ruby-gem-actionpack ruby-gem-activejob ruby-gem-activerecord ruby-gem-activestorage ruby-gem-activesupport ruby-gem-mail"
