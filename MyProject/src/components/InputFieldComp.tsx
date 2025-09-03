import {
  View,
  Text,
  TextInput,
  KeyboardType,
  TouchableOpacity,
  StyleSheet,
} from 'react-native';
import React, { useState } from 'react';

export default function InputFieldComp({
  placeholder,
  keyboardType = 'default',
  secureTextEntry = false,
}: {
  placeholder: string;
  keyboardType?: KeyboardType;
  secureTextEntry?: boolean;
}) {
  const [isSecure, SetIsSecure] = useState(secureTextEntry);
  return (
    <View
      style={{
        borderBottomColor: '#EAECEE',
        borderBottomWidth: 1,
        marginBottom: 15,
        flexDirection: 'row',
        alignItems: 'center',
        justifyContent: 'space-between',
      }}
    >
      <TextInput
        placeholder={placeholder}
        keyboardType={keyboardType}
        secureTextEntry={isSecure}
      />

      {secureTextEntry && (
        <TouchableOpacity onPress={() => SetIsSecure(!isSecure)}>
          <Text style={{ marginLeft: 8, color: 'blue' }}>
            {isSecure ? 'show' : 'hidden'}
          </Text>
        </TouchableOpacity>
      )}
    </View>
  );
}

const styles = StyleSheet.create({});
