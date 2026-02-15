// Importações da Navegação
import { NavigationContainer } from "@react-navigation/native";
import { createNativeStackNavigator } from "@react-navigation/native-stack";

// Importações das suas Telas
import Home from "./src/screens/Home";
import Login from "./src/screens/Login";

// Inicialização da Pilha de Navegação (Stack)
const Stack = createNativeStackNavigator();

export default function App() {
  return (
    <NavigationContainer>
      {/* headerShown: false remove aquela barra branca de título do topo 
         para manter o visual Dark limpo em todas as telas.
      */}
      <Stack.Navigator
        initialRouteName="Login"
        screenOptions={{ headerShown: false }}
      >
        {/* Definição das Telas */}
        <Stack.Screen name="Login" component={Login} />
        <Stack.Screen name="Home" component={Home} />
      </Stack.Navigator>
    </NavigationContainer>
  );
}
