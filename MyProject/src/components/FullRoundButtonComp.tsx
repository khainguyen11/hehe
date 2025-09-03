import React from 'react';
import { Image, ImageSourcePropType, Text, View } from 'react-native';

export default function FullRoundButtonComp({
  image,
  bg,
}: {
  image: ImageSourcePropType;
  bg: string;
}) {
  return (
    <View
      style={{
        backgroundColor: bg,
        width: 50,
        height: 50,
        justifyContent: 'center',
        alignItems: 'center',
        borderRadius: 25,
        marginLeft: 10,
      }}
    >
      <Image source={image} style={{ width: 20, height: 20 }} />
    </View>
  );
}
