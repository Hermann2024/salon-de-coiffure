import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import Home from './components/Home';
import Salons from './components/Salons';
import RendezVous from './components/RendezVous';
import Avis from './components/Avis';
import './App.css';

function App() {
  return (
    <Router>
      <div className="App">
        <Navbar />
        <main className="container">
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/salons" element={<Salons />} />
            <Route path="/rendez-vous" element={<RendezVous />} />
            <Route path="/avis" element={<Avis />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
