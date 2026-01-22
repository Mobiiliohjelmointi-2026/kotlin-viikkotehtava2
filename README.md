Compose-tilanhallinta
Jetpack Composessa UI piirtyy tilan perusteella: kun tila muuttuu, composable-funktiot ajetaan uudelleen ja näkymä päivittyy automaattisesti.
​
Tila määritellään esimerkiksi mutableStateOf-kutsulla, joko composablen sisällä remember-lohkon kanssa tai ViewModelissa, kuten tässä projektissa var tasks by mutableStateOf(listOf<Task>()). Kun tasks saa uuden listan, Compose päivittää LazyColumn-listan ilman erillisiä “setState”-kutsuja.

Miksi ViewModel, ei pelkkä remember
remember sopii lyhytikäiseen, tiettyyn composableen sidottuun tilaan, mutta tehtävälista on sovellustasoinen tieto.
​
ViewModel on parempi, koska se:

säilyttää tilan konfiguraatiomuutoksissa toisin kuin pelkkä remember,

keskittää logiikan (addTask, toggleDone, removeTask, filterByDone, sortByDueDate, showAll) erilleen UI:sta, mikä tukee MVVM-arkkitehtuuria ja helpottaa testausta.
