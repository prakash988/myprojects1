// Colors inspired by Flutterzon/Amazon design
export const Colors = {
  // Primary colors
  primary: '#FF9900', // Amazon orange
  primaryDark: '#E67E00',
  secondary: '#146EB4', // Amazon blue
  secondaryDark: '#1057A1',
  
  // Background colors
  background: '#FFFFFF',
  backgroundSecondary: '#F6F6F6',
  backgroundGray: '#EAEDED',
  
  // Text colors
  textPrimary: '#0F1111',
  textSecondary: '#565959',
  textLight: '#8B9499',
  textWhite: '#FFFFFF',
  
  // Accent colors
  success: '#067D3B',
  warning: '#FF9900',
  error: '#D13313',
  info: '#0066C0',
  
  // Gradient colors (inspired by Flutterzon)
  gradientColors: {
    golden: ['#F7CA00', '#F7C600', '#F7CA00'],
    blue: ['#146EB4', '#1B7BC4', '#2681D4'],
    gray: ['#E6E6E6', '#F0F0F0', '#FFFFFF'],
  },
  
  // Border colors
  border: '#D5D9D9',
  borderLight: '#E3E6E6',
  
  // Shadow colors
  shadow: '#000000',
  
  // Special colors
  rating: '#FFA41C',
  discount: '#B12704',
  wishlist: '#FF4757',
};

export const Gradients = {
  appBarGradient: Colors.gradientColors.blue,
  goldenGradient: Colors.gradientColors.golden,
  grayGradient: Colors.gradientColors.gray,
};

// Common styles
export const CommonStyles = {
  shadow: {
    shadowColor: Colors.shadow,
    shadowOffset: {
      width: 0,
      height: 2,
    },
    shadowOpacity: 0.25,
    shadowRadius: 3.84,
    elevation: 5,
  },
  cardShadow: {
    shadowColor: Colors.shadow,
    shadowOffset: {
      width: 0,
      height: 1,
    },
    shadowOpacity: 0.22,
    shadowRadius: 2.22,
    elevation: 3,
  }
};