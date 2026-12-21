inherit ruby-gem
GEM_NAME = "activerecord"
SRC_URI[sha256sum] = "bd65599ca0b5d210937f835d42c7aff69d271741c75aab022730be6cbce67e87"
RDEPENDS:${PN} += "ruby-gem-activemodel ruby-gem-activesupport ruby-gem-timeout"
