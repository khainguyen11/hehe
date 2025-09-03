import {
  View,
  Text,
  Image,
  StatusBar,
  StyleSheet,
  TextInput,
} from 'react-native';
import React, { useState } from 'react';
import RoundButtonComp from '../../components/RoundButtonComp';
import FullRoundButtonComp from '../../components/FullRoundButtonComp';
import { NavigationProp } from '@react-navigation/native';
import InputFieldComp from '../../components/InputFieldComp';
import accountService from '../../services/account/accountService';

export default function SignInScreen({
  navigation,
}: {
  navigation: NavigationProp<any>;
}) {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [passwordVisible, setPasswordVisible] = useState(false);
  const togglePasswordVisibility = () => {
    setPasswordVisible(!passwordVisible);
  };
  const doLogin = async () => {
    const a = await accountService.login({ email, password });
    console.log(a);
  };
  return (
    <View style={{ flex: 1 }}>
      <View style={{ flex: 0.5 }}>
        <Image
          style={{
            width: '100%',
            height: '100%',
          }}
          resizeMode={'cover'}
          source={require('../../assets/De_Laly_Kim.jpg')}
        />
      </View>
      <View style={{ flex: 0.5, backgroundColor: '' }}>
        <Text
          style={{
            textAlign: 'center',
            fontSize: 30,
            color: 'black',
            fontWeight: 'bold',
          }}
        >
          Hello
        </Text>
        <Text style={{ textAlign: 'center' }}>
          Welcome to our Ecommerce App
        </Text>
        <View>
          <InputFieldComp placeholder="email" keyboardType="email-address" />
          <InputFieldComp placeholder="password" secureTextEntry={true} />
        </View>
        <View
          style={{
            flexDirection: 'row',
            marginTop: 20,
            justifyContent: 'center',
          }}
        >
          <RoundButtonComp
            label={'login'}
            handleLogin={() => {
              doLogin();
            }}
          />
          <RoundButtonComp
            label={'Sign Up'}
            border={true}
            onPress={() => {
              navigation.navigate('SignUp');
            }}
          />
        </View>
        <View
          style={{
            flexDirection: 'row',
            marginTop: 80,
            justifyContent: 'center',
          }}
        >
          <FullRoundButtonComp
            image={require('../../assets/De_Laly_Kim.jpg')}
            bg={'#e54545'}
          />
          <FullRoundButtonComp
            image={require('../../assets/De_Laly_Kim.jpg')}
            bg={'#e54545'}
          />
          <FullRoundButtonComp
            image={require('../../assets/De_Laly_Kim.jpg')}
            bg={'#e54545'}
          />
        </View>
      </View>
    </View>
  );
}
