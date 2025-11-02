import React, { useState } from 'react';
import {
  View,
  TextInput,
  TouchableOpacity,
  StyleSheet,
  ViewStyle,
} from 'react-native';
import { Ionicons } from '@expo/vector-icons';
import { Colors, CommonStyles } from '../../constants/Colors';

interface SearchBarProps {
  placeholder?: string;
  onSearch?: (query: string) => void;
  onFocus?: () => void;
  value?: string;
  onChangeText?: (text: string) => void;
  style?: ViewStyle;
  showFilter?: boolean;
  onFilterPress?: () => void;
}

const SearchBar: React.FC<SearchBarProps> = ({
  placeholder = 'Search LEO7G products...',
  onSearch,
  onFocus,
  value,
  onChangeText,
  style,
  showFilter = false,
  onFilterPress,
}) => {
  const [searchText, setSearchText] = useState(value || '');

  const handleSearch = () => {
    onSearch?.(searchText);
  };

  const handleTextChange = (text: string) => {
    setSearchText(text);
    onChangeText?.(text);
  };

  return (
    <View style={[styles.container, style]}>
      <View style={styles.searchContainer}>
        <TouchableOpacity style={styles.searchIcon} onPress={handleSearch}>
          <Ionicons name="search" size={20} color={Colors.textSecondary} />
        </TouchableOpacity>
        
        <TextInput
          style={styles.searchInput}
          placeholder={placeholder}
          placeholderTextColor={Colors.textLight}
          value={searchText}
          onChangeText={handleTextChange}
          onFocus={onFocus}
          onSubmitEditing={handleSearch}
          returnKeyType="search"
        />
        
        {searchText.length > 0 && (
          <TouchableOpacity
            style={styles.clearIcon}
            onPress={() => {
              setSearchText('');
              onChangeText?.('');
            }}
          >
            <Ionicons name="close-circle" size={20} color={Colors.textLight} />
          </TouchableOpacity>
        )}
      </View>
      
      {showFilter && (
        <TouchableOpacity style={styles.filterButton} onPress={onFilterPress}>
          <Ionicons name="options" size={20} color={Colors.textSecondary} />
        </TouchableOpacity>
      )}
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingHorizontal: 16,
    paddingVertical: 8,
  },
  searchContainer: {
    flex: 1,
    flexDirection: 'row',
    alignItems: 'center',
    backgroundColor: Colors.background,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: Colors.borderLight,
    paddingHorizontal: 12,
    height: 44,
    ...CommonStyles.cardShadow,
  },
  searchIcon: {
    marginRight: 8,
  },
  searchInput: {
    flex: 1,
    fontSize: 16,
    color: Colors.textPrimary,
    paddingVertical: 0,
  },
  clearIcon: {
    marginLeft: 8,
  },
  filterButton: {
    marginLeft: 12,
    padding: 10,
    backgroundColor: Colors.background,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: Colors.borderLight,
    ...CommonStyles.cardShadow,
  },
});

export default SearchBar;