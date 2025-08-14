import React from 'react';
import { Link } from 'react-router-dom';
import { FaHome, FaCut, FaCalendarAlt, FaStar } from 'react-icons/fa';
import './Navbar.css';

const Navbar = () => {
  return (
    <nav className="navbar">
      <div className="navbar-brand">
        <Link to="/" className="navbar-logo">
          <FaCut className="logo-icon" />
          Salon de Coiffure
        </Link>
      </div>
      <ul className="navbar-nav">
        <li className="nav-item">
          <Link to="/" className="nav-link">
            <FaHome /> Accueil
          </Link>
        </li>
        <li className="nav-item">
          <Link to="/salons" className="nav-link">
            <FaCut /> Nos Salons
          </Link>
        </li>
        <li className="nav-item">
          <Link to="/rendez-vous" className="nav-link">
            <FaCalendarAlt /> Rendez-vous
          </Link>
        </li>
        <li className="nav-item">
          <Link to="/avis" className="nav-link">
            <FaStar /> Avis
          </Link>
        </li>
      </ul>
    </nav>
  );
};

export default Navbar;
