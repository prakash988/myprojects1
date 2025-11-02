import React from 'react';
import { View, Text, TouchableOpacity, StyleSheet } from 'react-native';
import { Ionicons } from '@expo/vector-icons';
import { Colors } from '../../constants/Colors';

interface FilterChipProps {
  label: string;
  isSelected?: boolean;
  onPress?: () => void;
  onRemove?: () => void;
  showRemove?: boolean;
}

const FilterChip: React.FC<FilterChipProps> = ({
  label,
  isSelected = false,
  onPress,
  onRemove,
  showRemove = false,
}) => {
  return (
    <TouchableOpacity
      style={[
        styles.chip,
        isSelected ? styles.selectedChip : styles.unselectedChip,
      ]}
      onPress={onPress}
      activeOpacity={0.7}
    >
      <Text
        style={[
          styles.chipText,
          isSelected ? styles.selectedChipText : styles.unselectedChipText,
        ]}
      >
        {label}
      </Text>
      {showRemove && onRemove && (
        <TouchableOpacity
          style={styles.removeButton}
          onPress={onRemove}
          hitSlop={{ top: 10, bottom: 10, left: 10, right: 5 }}
        >
          <Ionicons
            name="close"
            size={14}
            color={isSelected ? Colors.textWhite : Colors.textSecondary}
          />
        </TouchableOpacity>
      )}
    </TouchableOpacity>
  );
};

const styles = StyleSheet.create({
  chip: {
    flexDirection: 'row',
    alignItems: 'center',
    paddingHorizontal: 12,
    paddingVertical: 8,
    borderRadius: 20,
    marginRight: 8,
    marginBottom: 8,
    borderWidth: 1,
  },
  selectedChip: {
    backgroundColor: Colors.primary,
    borderColor: Colors.primary,
  },
  unselectedChip: {
    backgroundColor: Colors.background,
    borderColor: Colors.borderLight,
  },
  chipText: {
    fontSize: 14,
    fontWeight: '500',
  },
  selectedChipText: {
    color: Colors.textWhite,
  },
  unselectedChipText: {
    color: Colors.textSecondary,
  },
  removeButton: {
    marginLeft: 6,
  },
});

export default FilterChip;