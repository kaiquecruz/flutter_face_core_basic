Pod::Spec.new do |s|
  s.name             = 'flutter_face_core_basic'
  s.version          = '8.4.761'
  s.summary          = 'A new flutter plugin project.'
  s.description      = 'A new flutter plugin project.'
  s.homepage         = 'http://example.com'
  s.author           = { 'Your Company' => 'email@example.com' }
  s.source           = { :path => '.' }
  s.platform = :ios, '15.0'
  s.dependency 'FaceCoreBasic', '8.2.2127'
end
