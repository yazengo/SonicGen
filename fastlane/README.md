# Fastlane Metadata for F-Droid

This directory contains metadata for F-Droid publication, following the standard Fastlane metadata structure.

## Directory Structure

```
fastlane/
└── metadata/
    └── android/
        ├── en-US/
        │   ├── title.txt                    # App name (max 50 chars)
        │   ├── short_description.txt        # Short description (max 80 chars)
        │   ├── full_description.txt         # Full description (max 4000 chars)
        │   ├── changelogs/
        │   │   └── 1.txt                    # Changelog for version 1
        │   └── images/
        │       └── phoneScreenshots/        # Phone screenshots (PNG/JPEG)
        └── zh-CN/
            ├── title.txt
            ├── short_description.txt
            ├── full_description.txt
            ├── changelogs/
            │   └── 1.txt
            └── images/
                └── phoneScreenshots/
```

## File Specifications

### Text Files
- `title.txt`: Maximum 50 characters
- `short_description.txt`: Maximum 80 characters
- `full_description.txt`: Maximum 4000 characters, supports basic HTML tags like `<b>`, `<i>`, `<u>`
- `changelogs/[version_code].txt`: Changelog for each version

### Images
- **Icon**: Place in `images/icon.png` (512x512 PNG)
- **Feature Graphic**: `images/featureGraphic.png` (1024x500 PNG, optional)
- **Phone Screenshots**: `images/phoneScreenshots/` (JPEG or PNG)
  - Recommended size: 1080x1920 or similar aspect ratio
  - Maximum 8 screenshots
  - Naming: 1.png, 2.png, 3.png, etc. (in display order)

## Supported Languages

Currently configured languages:
- `en-US`: English (United States)
- `zh-CN`: Simplified Chinese (China)

## F-Droid Requirements

1. All text must be plain text or basic HTML
2. No promotional language or excessive marketing
3. Focus on functionality and technical features
4. Include relevant warnings (e.g., volume warning for audio apps)
5. Screenshots should show actual app functionality

## How to Add Screenshots

1. Take screenshots on your device (preferably 1080x1920)
2. Name them sequentially: `1.png`, `2.png`, `3.png`, etc.
3. Place in the appropriate language directory under `images/phoneScreenshots/`

Example:
```bash
# For English screenshots
fastlane/metadata/android/en-US/images/phoneScreenshots/1.png
fastlane/metadata/android/en-US/images/phoneScreenshots/2.png

# For Chinese screenshots
fastlane/metadata/android/zh-CN/images/phoneScreenshots/1.png
fastlane/metadata/android/zh-CN/images/phoneScreenshots/2.png
```

## Updating for New Versions

When releasing a new version:

1. Update version in `app/build.gradle.kts`
2. Add new changelog file: `changelogs/[new_version_code].txt`
3. Update screenshots if UI has changed significantly

## Resources

- [F-Droid Metadata Documentation](https://f-droid.org/en/docs/All_About_Descriptions_Graphics_and_Screenshots/)
- [Fastlane Supply Documentation](https://docs.fastlane.tools/actions/supply/)

