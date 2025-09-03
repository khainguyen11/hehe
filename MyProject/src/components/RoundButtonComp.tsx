import React from 'react';
import { Text, TouchableOpacity, View } from 'react-native';

export default function RoundButtonComp({
  label,
  border = false,
  onPress,
  handleLogin,
}: {
  label: string;
  border?: boolean;
  onPress?: Function;
  handleLogin?: Function;
}) {
  return (
    <TouchableOpacity
      onPress={() => {
        if (onPress != undefined) {
          onPress('SignUp');
        }
        if (handleLogin != undefined && label === 'login') {
          handleLogin();
        }
      }}
    >
      <View
        style={{
          backgroundColor: border ? 'white' : '#034ef7',
          width: 120,
          paddingHorizontal: 10,
          paddingVertical: 10,
          borderRadius: 20,
          marginLeft: 10,
          borderColor: 'black',
          borderWidth: border ? 1 : 0,
        }}
      >
        <Text
          style={{
            color: border ? 'black' : 'white',
            fontWeight: 'bold',
            textAlign: 'center',
          }}
        >
          {label}
        </Text>
      </View>
    </TouchableOpacity>
  );
}
