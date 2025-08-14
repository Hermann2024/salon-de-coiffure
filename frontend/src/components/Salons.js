import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { FaMapMarkerAlt, FaPhone, FaEnvelope, FaStar, FaUser } from 'react-icons/fa';
import './Salons.css';

const Salons = () => {
  const [salons, setSalons] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchSalons();
  }, []);

  const fetchSalons = async () => {
    try {
      const response = await axios.get('/api/salons');
      setSalons(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Erreur lors de la récupération des salons:', error);
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="loading">Chargement des salons...</div>;
  }

  return (
    <div className="salons">
      <h2>Nos Salons</h2>
      <div className="salons-container">
        {salons.map(salon => (
          <div key={salon.id} className="salon-card">
            <div className="salon-header">
              <h3>{salon.nom}</h3>
              <div className="salon-rating">
                <FaStar className="star-icon" />
                <span>4.5/5</span>
              </div>
            </div>
            
            <div className="salon-info">
              <div className="info-item">
                <FaMapMarkerAlt className="info-icon" />
                <span>{salon.adresse}, {salon.codePostal} {salon.ville}</span>
              </div>
              <div className="info-item">
                <FaPhone className="info-icon" />
                <span>{salon.telephone}</span>
              </div>
              <div className="info-item">
                <FaEnvelope className="info-icon" />
                <span>{salon.email}</span>
              </div>
            </div>
            
            <div className="salon-services">
              <h4>Services disponibles :</h4>
              <ul>
                <li>Coupe homme</li>
                <li>Coupe femme</li>
                <li>Coloration</li>
                <li>Mèches</li>
                <li>Lissage</li>
                <li>Permanente</li>
                <li>Shampoing</li>
                <li>Soin capillaire</li>
              </ul>
            </div>
            
            <div className="salon-hours">
              <h4>Horaires d'ouverture :</h4>
              <div className="hours-grid">
                <div className="day">
                  <span className="day-name">Lundi - Vendredi</span>
                  <span className="day-hours">9h00 - 19h00</span>
                </div>
                <div className="day">
                  <span className="day-name">Samedi</span>
                  <span className="day-hours">9h00 - 18h00</span>
                </div>
                <div className="day">
                  <span className="day-name">Dimanche</span>
                  <span className="day-hours">Fermé</span>
                </div>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Salons;
