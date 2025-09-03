import { StatusBar, StyleSheet, Text, View } from 'react-native';
import SplashScreen from './src/screens/Splash';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { NavigationContainer } from '@react-navigation/native';
import SignInScreen from './src/screens/signin';
import SignUpScreen from './src/screens/signup';

const Stack = createNativeStackNavigator();

function App() {
  return (
    <>
      <StatusBar hidden={true} />
      <NavigationContainer>
        <Stack.Navigator>
          <Stack.Screen
            name={'Splash'}
            component={SplashScreen}
            options={{ headerShown: false }}
          />
          <Stack.Screen
            name={'SignIn'}
            component={SignInScreen}
            options={{ headerShown: false }}
          />
          <Stack.Screen
            name={'SignUp'}
            component={SignUpScreen}
            options={{ headerShown: false }}
          />
        </Stack.Navigator>
      </NavigationContainer>
    </>
  );
}
const style = StyleSheet.create({});

export default App;
