inherit ruby-gem
GEM_NAME = "actionmailer"
SRC_URI[sha256sum] = "a7b71dedf744e48dd6751e97350634edce9a2f7beeceac332dcccb91729ad066"
RDEPENDS:${PN} += "ruby-gem-actionpack ruby-gem-actionview ruby-gem-activejob ruby-gem-activesupport ruby-gem-mail ruby-gem-rails-dom-testing"
