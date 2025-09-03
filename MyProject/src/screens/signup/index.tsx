import { View, Text, StatusBar } from 'react-native';
import React from 'react';
import InputFieldComp from '../../components/InputFieldComp';

export default function SignUpScreen() {
  console.log('sign Up');

  return (
    <View style={{ flex: 1, backgroundColor: 'white', padding: 15 }}>
      <Text
        style={{
          fontSize: 30,
          color: 'black',
          fontWeight: 'bold',
        }}
      >
        Sign Up
      </Text>
      <Text>Signup here</Text>
      <View style={{ flex: 1, justifyContent: 'center' }}>
        <InputFieldComp placeholder="email" keyboardType="email-address" />
        <InputFieldComp placeholder="username" />
        <InputFieldComp placeholder="password" secureTextEntry={true} />
      </View>
    </View>
  );
}
