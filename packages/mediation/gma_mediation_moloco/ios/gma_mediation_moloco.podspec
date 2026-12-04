Pod::Spec.new do |s|
  s.name             = 'gma_mediation_moloco'
  s.version = '3.10.0'
  s.summary = 'Google Mobile Ads Mediation of Moloco.'
  s.description      = <<-DESC
  Mediation Adapter for Moloco to use with Google Mobile Ads.
                       DESC
            s.homepage = 'https://developers.google.com/admob/flutter/mediation/moloco'
  s.license          = { :file => '../LICENSE' }
  s.author = { 'Google LLC' => 'mediation-support@google.com' }
  s.source           = { :path => '.' }
  s.source_files = 'gma_mediation_moloco/Sources/gma_mediation_moloco/**/*'
  s.dependency 'Flutter'
  s.dependency 'GoogleMobileAdsMediationMoloco', '~> 4.12.0.0'
  s.platform = :ios, '13.0'
  s.static_framework = true

  s.pod_target_xcconfig = { 'DEFINES_MODULE' => 'YES', 'EXCLUDED_ARCHS[sdk=iphonesimulator*]' => 'i386' }
  s.swift_version = '6.0'

end
