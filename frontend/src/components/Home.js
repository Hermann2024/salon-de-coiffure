import React from 'react';
import { Link } from 'react-router-dom';
import { FaCut, FaCalendarAlt, FaStar, FaMapMarkerAlt, FaPhone, FaEnvelope } from 'react-icons/fa';
import './Home.css';

const Home = () => {
  return (
    <div className="home">
      <section className="hero">
        <div className="hero-content">
          <h1>Bienvenue dans nos Salons de Coiffure</h1>
          <p>Découvrez nos deux salons et prenez rendez-vous avec nos coiffeurs experts</p>
          <Link to="/rendez-vous" className="cta-button">
            Prendre un rendez-vous
          </Link>
        </div>
      </section>

      <section className="features">
        <div className="feature">
          <FaCut className="feature-icon" />
          <h3>Coiffeurs Experts</h3>
          <p>Nos coiffeurs qualifiés vous garantissent un résultat parfait</p>
        </div>
        <div className="feature">
          <FaCalendarAlt className="feature-icon" />
          <h3>Réservation en ligne</h3>
          <p>Prenez rendez-vous facilement avec votre coiffeur préféré</p>
        </div>
        <div className="feature">
          <FaStar className="feature-icon" />
          <h3>Avis clients</h3>
          <p>Découvrez les retours de nos clients satisfaits</p>
        </div>
      </section>

      <section className="salons-preview">
        <h2>Nos Salons</h2>
        <div className="salons-grid">
          <div className="salon-card">
            <h3>Salon Élégance</h3>
            <p><FaMapMarkerAlt /> 123 Rue de la Paix, 75001 Paris</p>
            <p><FaPhone /> 01 23 45 67 89</p>
            <p><FaEnvelope /> contact@salon-elegance.fr</p>
            <Link to="/salons" className="salon-link">En savoir plus</Link>
          </div>
          <div className="salon-card">
            <h3>Salon Moderne</h3>
            <p><FaMapMarkerAlt /> 456 Avenue des Champs, 75008 Paris</p>
            <p><FaPhone /> 01 98 76 54 32</p>
            <p><FaEnvelope /> contact@salon-moderne.fr</p>
            <Link to="/salons" className="salon-link">En savoir plus</Link>
          </div>
        </div>
      </section>

      <section className="cta-section">
        <h2>Prêt pour une nouvelle coiffure ?</h2>
        <p>Nos coiffeurs vous attendent pour vous sublimer</p>
        <div className="cta-buttons">
          <Link to="/rendez-vous" className="cta-button primary">
            Prendre rendez-vous
          </Link>
          <Link to="/salons" className="cta-button secondary">
            Découvrir nos salons
          </Link>
        </div>
      </section>
    </div>
  );
};

export default Home;
