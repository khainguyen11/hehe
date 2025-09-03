import { NavigationProp } from '@react-navigation/native';
import { View, Text, ImageBackground } from 'react-native';

export default function SplashScreen({
  navigation,
}: {
  navigation: NavigationProp<any>;
}) {
  console.log('check', navigation);

  setTimeout(() => {
    navigation.navigate('SignIn');
  }, 2000);
  return (
    <ImageBackground
      source={require('../../assets/De_Laly_Kim.jpg')}
      resizeMode={'cover'}
      style={{ flex: 1, padding: 15 }}
    >
      <Text
        style={{
          fontSize: 25,
          color: 'white',
          fontWeight: 'bold',
        }}
      >
        Ecommerce App
      </Text>
    </ImageBackground>
  );
}
