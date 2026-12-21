inherit ruby-gem
GEM_NAME = "actionpack"
SRC_URI[sha256sum] = "8c6f2e7cbd2653ef0539bde1ff20eb3e2e264e366affe56f0ba7f06d3670cb4b"
RDEPENDS:${PN} += "ruby-gem-actionview ruby-gem-activesupport ruby-gem-nokogiri ruby-gem-rack ruby-gem-rack-session ruby-gem-rack-test ruby-gem-rails-dom-testing ruby-gem-rails-html-sanitizer ruby-gem-useragent"
