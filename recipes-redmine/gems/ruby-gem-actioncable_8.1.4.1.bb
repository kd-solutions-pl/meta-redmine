inherit ruby-gem
GEM_NAME = "actioncable"
SRC_URI[sha256sum] = "007670f7297973e94809e9f32a56624a7aa60b6e9d6696cd078064ce86d1c7fc"
RDEPENDS:${PN} += "ruby-gem-actionpack ruby-gem-activesupport ruby-gem-nio4r ruby-gem-websocket-driver ruby-gem-zeitwerk"
