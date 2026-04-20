import { UserList } from './components/UserList';
import { ItemList } from './components/ItemList';
import './App.css';

function App() {
  return (
    <main style={{ maxWidth: '800px', margin: '0 auto', padding: '2rem' }}>
      <h1>Ecommerce</h1>
      <p>Products</p>
      <hr />
      <UserList />
      <hr />
      <ItemList />
    </main>
  );
}

export default App;
