import { Camera, CameraType, FlashMode } from 'expo-camera';
import * as ImagePicker from 'expo-image-picker';
import * as FileSystem from 'expo-file-system';
import { Alert, Platform } from 'react-native';
import AsyncStorage from '@react-native-async-storage/async-storage';

export interface CameraOptions {
  quality?: number;
  allowsEditing?: boolean;
  aspect?: [number, number];
  flashMode?: FlashMode;
}

export interface ImageResult {
  uri: string;
  width: number;
  height: number;
  type?: string;
  fileName?: string;
  fileSize?: number;
}

export class CameraService {
  /**
   * Request camera permissions
   */
  static async requestCameraPermissions(): Promise<boolean> {
    try {
      const { status } = await Camera.requestCameraPermissionsAsync();
      
      if (status !== 'granted') {
        Alert.alert(
          'Camera Permission Required',
          'LEO7G Mobile needs camera access to take photos of products and documents.',
          [{ text: 'OK' }]
        );
        return false;
      }

      return true;
    } catch (error) {
      console.error('Error requesting camera permissions:', error);
      return false;
    }
  }

  /**
   * Request media library permissions
   */
  static async requestMediaLibraryPermissions(): Promise<boolean> {
    try {
      const { status } = await ImagePicker.requestMediaLibraryPermissionsAsync();
      
      if (status !== 'granted') {
        Alert.alert(
          'Photo Library Permission Required',
          'LEO7G Mobile needs access to your photo library to select images.',
          [{ text: 'OK' }]
        );
        return false;
      }

      return true;
    } catch (error) {
      console.error('Error requesting media library permissions:', error);
      return false;
    }
  }

  /**
   * Take a photo using the camera
   */
  static async takePhoto(options: CameraOptions = {}): Promise<ImageResult | null> {
    try {
      const hasPermission = await this.requestCameraPermissions();
      if (!hasPermission) return null;

      const result = await ImagePicker.launchCameraAsync({
        mediaTypes: ImagePicker.MediaTypeOptions.Images,
        allowsEditing: options.allowsEditing ?? true,
        aspect: options.aspect ?? [4, 3],
        quality: options.quality ?? 0.8,
      });

      if (result.canceled || !result.assets[0]) {
        return null;
      }

      const asset = result.assets[0];
      const fileInfo = await FileSystem.getInfoAsync(asset.uri);

      return {
        uri: asset.uri,
        width: asset.width,
        height: asset.height,
        type: asset.type,
        fileName: asset.fileName || undefined,
        fileSize: fileInfo.exists ? fileInfo.size : undefined,
      };
    } catch (error) {
      console.error('Error taking photo:', error);
      Alert.alert('Error', 'Failed to take photo. Please try again.');
      return null;
    }
  }

  /**
   * Pick an image from the gallery
   */
  static async pickImage(options: CameraOptions = {}): Promise<ImageResult | null> {
    try {
      const hasPermission = await this.requestMediaLibraryPermissions();
      if (!hasPermission) return null;

      const result = await ImagePicker.launchImageLibraryAsync({
        mediaTypes: ImagePicker.MediaTypeOptions.Images,
        allowsEditing: options.allowsEditing ?? true,
        aspect: options.aspect ?? [4, 3],
        quality: options.quality ?? 0.8,
      });

      if (result.canceled || !result.assets[0]) {
        return null;
      }

      const asset = result.assets[0];
      const fileInfo = await FileSystem.getInfoAsync(asset.uri);

      return {
        uri: asset.uri,
        width: asset.width,
        height: asset.height,
        type: asset.type,
        fileName: asset.fileName || undefined,
        fileSize: fileInfo.exists ? fileInfo.size : undefined,
      };
    } catch (error) {
      console.error('Error picking image:', error);
      Alert.alert('Error', 'Failed to select image. Please try again.');
      return null;
    }
  }

  /**
   * Show image picker options (Camera or Gallery)
   */
  static async showImagePicker(options: CameraOptions = {}): Promise<ImageResult | null> {
    return new Promise((resolve) => {
      Alert.alert(
        'Select Image',
        'Choose how you want to add an image',
        [
          {
            text: 'Camera',
            onPress: async () => {
              const result = await this.takePhoto(options);
              resolve(result);
            },
          },
          {
            text: 'Gallery',
            onPress: async () => {
              const result = await this.pickImage(options);
              resolve(result);
            },
          },
          {
            text: 'Cancel',
            style: 'cancel',
            onPress: () => resolve(null),
          },
        ]
      );
    });
  }

  /**
   * Save image to local storage for offline access
   */
  static async saveImageLocally(imageUri: string, fileName: string): Promise<string | null> {
    try {
      const documentDirectory = FileSystem.documentDirectory;
      if (!documentDirectory) return null;

      const localUri = `${documentDirectory}images/${fileName}`;
      
      // Create images directory if it doesn't exist
      const imagesDir = `${documentDirectory}images/`;
      const dirInfo = await FileSystem.getInfoAsync(imagesDir);
      if (!dirInfo.exists) {
        await FileSystem.makeDirectoryAsync(imagesDir, { intermediates: true });
      }

      // Copy image to local storage
      await FileSystem.copyAsync({
        from: imageUri,
        to: localUri,
      });

      return localUri;
    } catch (error) {
      console.error('Error saving image locally:', error);
      return null;
    }
  }

  /**
   * Get locally saved images
   */
  static async getLocalImages(): Promise<string[]> {
    try {
      const documentDirectory = FileSystem.documentDirectory;
      if (!documentDirectory) return [];

      const imagesDir = `${documentDirectory}images/`;
      const dirInfo = await FileSystem.getInfoAsync(imagesDir);
      
      if (!dirInfo.exists) return [];

      const files = await FileSystem.readDirectoryAsync(imagesDir);
      return files.map(file => `${imagesDir}${file}`);
    } catch (error) {
      console.error('Error getting local images:', error);
      return [];
    }
  }

  /**
   * Delete local image
   */
  static async deleteLocalImage(imageUri: string): Promise<boolean> {
    try {
      await FileSystem.deleteAsync(imageUri);
      return true;
    } catch (error) {
      console.error('Error deleting local image:', error);
      return false;
    }
  }

  /**
   * Compress image for upload
   */
  static async compressImage(imageUri: string, quality: number = 0.7): Promise<string | null> {
    try {
      const manipulatedImage = await ImagePicker.launchImageLibraryAsync({
        mediaTypes: ImagePicker.MediaTypeOptions.Images,
        allowsEditing: false,
        quality: quality,
      });

      if (manipulatedImage.canceled || !manipulatedImage.assets[0]) {
        return null;
      }

      return manipulatedImage.assets[0].uri;
    } catch (error) {
      console.error('Error compressing image:', error);
      return null;
    }
  }

  /**
   * Upload image to server
   */
  static async uploadImage(imageUri: string, uploadUrl: string): Promise<any> {
    try {
      const formData = new FormData();
      formData.append('image', {
        uri: imageUri,
        type: 'image/jpeg',
        name: 'photo.jpg',
      } as any);

      const response = await fetch(uploadUrl, {
        method: 'POST',
        body: formData,
        headers: {
          'Content-Type': 'multipart/form-data',
        },
      });

      return await response.json();
    } catch (error) {
      console.error('Error uploading image:', error);
      throw error;
    }
  }

  /**
   * Scan product barcode/QR code (placeholder for future implementation)
   */
  static async scanProductCode(): Promise<string | null> {
    // This would integrate with a barcode scanning library like expo-barcode-scanner
    // For now, returning null as placeholder
    console.log('Product scanning feature - to be implemented with expo-barcode-scanner');
    return null;
  }

  /**
   * Take product photos for listing
   */
  static async takeProductPhotos(): Promise<ImageResult[]> {
    const photos: ImageResult[] = [];
    
    Alert.alert(
      'Product Photos',
      'Take multiple photos of your product from different angles',
      [
        {
          text: 'Start',
          onPress: async () => {
            let continuePhotos = true;
            let photoCount = 0;
            
            while (continuePhotos && photoCount < 5) {
              const photo = await this.takePhoto({
                quality: 0.8,
                allowsEditing: true,
                aspect: [1, 1],
              });
              
              if (photo) {
                photos.push(photo);
                photoCount++;
                
                if (photoCount < 5) {
                  await new Promise((resolve) => {
                    Alert.alert(
                      `Photo ${photoCount}/5 taken`,
                      'Take another photo?',
                      [
                        { text: 'Done', onPress: () => { continuePhotos = false; resolve(void 0); } },
                        { text: 'Take Another', onPress: () => resolve(void 0) },
                      ]
                    );
                  });
                }
              } else {
                continuePhotos = false;
              }
            }
          },
        },
        { text: 'Cancel' },
      ]
    );

    return photos;
  }

  /**
   * Save camera settings
   */
  static async saveCameraSettings(settings: any): Promise<void> {
    try {
      await AsyncStorage.setItem('@camera_settings', JSON.stringify(settings));
    } catch (error) {
      console.error('Error saving camera settings:', error);
    }
  }

  /**
   * Load camera settings
   */
  static async loadCameraSettings(): Promise<any> {
    try {
      const settings = await AsyncStorage.getItem('@camera_settings');
      return settings ? JSON.parse(settings) : {};
    } catch (error) {
      console.error('Error loading camera settings:', error);
      return {};
    }
  }
}

export default CameraService;