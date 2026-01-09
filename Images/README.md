# Images Directory

This directory contains sample item images used in the Internet Café Inventory Management System.

## 📁 Contents

The `Images/` directory stores product images that can be associated with inventory items. These images are displayed as thumbnails in the item viewing interface.

## 🖼️ Supported Image Formats

The application supports the following image formats:
- **JPEG** (`.jpg`, `.jpeg`)
- **PNG** (`.png`)

## 📝 Usage

### Adding Item Images

1. Place your image files in this directory
2. When adding an item, provide the full path to the image file
3. Example path: `/Users/Muaadh Nazly/Documents/Git/Courseworks/CM 1601 Programming/Images/download.jpeg`

### Image Requirements

- **Format:** JPEG or PNG
- **Recommended Size:** 200x200 pixels or larger (thumbnails are automatically generated)
- **File Naming:** Use descriptive names (e.g., `speaker-samsung.jpg`)

## 🔍 Current Images

The directory currently contains sample images:
- `download.jpeg` through `download (10).jpeg`
- `images.jpeg`

These are example images that can be used for testing purposes.

## ⚠️ Important Notes

1. **Absolute Paths:** Currently, the application stores absolute file paths. Consider using relative paths for better portability.

2. **Image Storage:** For production applications, consider:
   - Storing images in a database (BLOB)
   - Using a cloud storage service
   - Implementing a relative path system

3. **File Management:** The application does not automatically copy images. Ensure images remain in their original locations.

## 🎨 Image Display

Images are displayed as thumbnails in:
- **View Items Screen:** Shows item thumbnails in the table
- **Item Details:** Full-size image display (if implemented)

## 🔄 Future Enhancements

Potential improvements:
- [ ] Image upload functionality
- [ ] Automatic thumbnail generation
- [ ] Image compression
- [ ] Support for additional formats (GIF, WebP)
- [ ] Relative path support
- [ ] Image validation on upload

---

**Note:** This directory is for demonstration purposes. In a production environment, consider implementing a more robust image management system.

