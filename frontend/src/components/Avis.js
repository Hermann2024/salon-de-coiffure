import React, { useState, useEffect } from 'react';
import axios from 'axios';
import { FaStar, FaUser, FaCalendarAlt, FaComment } from 'react-icons/fa';
import './Avis.css';

const Avis = () => {
  const [avis, setAvis] = useState([]);
  const [salons, setSalons] = useState([]);
  const [coiffeurs, setCoiffeurs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [newAvis, setNewAvis] = useState({
    note: 5,
    commentaire: '',
    salonId: '',
    coiffeurId: ''
  });

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const [avisRes, salonsRes] = await Promise.all([
        axios.get('/api/avis'),
        axios.get('/api/salons')
      ]);
      
      setAvis(avisRes.data);
      setSalons(salonsRes.data);
      setLoading(false);
    } catch (error) {
      console.error('Erreur lors de la récupération des données:', error);
      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    if (!newAvis.commentaire || !newAvis.salonId || !newAvis.coiffeurId) {
      alert('Veuillez remplir tous les champs obligatoires');
      return;
    }

    try {
      await axios.post('/api/avis', newAvis, {
        params: {
          clientId: 1,
          coiffeurId: newAvis.coiffeurId,
          salonId: newAvis.salonId
        }
      });

      alert('Avis ajouté avec succès !');
      setNewAvis({
        note: 5,
        commentaire: '',
        salonId: '',
        coiffeurId: ''
      });
      setShowForm(false);
      fetchData();
    } catch (error) {
      console.error('Erreur lors de l\'ajout de l\'avis:', error);
      alert('Erreur lors de l\'ajout de l\'avis');
    }
  };

  const renderStars = (note) => {
    return [...Array(5)].map((_, index) => (
      <FaStar
        key={index}
        className={`star ${index < note ? 'filled' : 'empty'}`}
      />
    ));
  };

  if (loading) {
    return <div className="loading">Chargement des avis...</div>;
  }

  return (
    <div className="avis">
      <div className="avis-header">
        <h2><FaComment /> Avis Clients</h2>
        <button 
          className="add-avis-button"
          onClick={() => setShowForm(!showForm)}
        >
          {showForm ? 'Fermer' : 'Ajouter un avis'}
        </button>
      </div>

      {showForm && (
        <div className="avis-form-container">
          <form onSubmit={handleSubmit} className="avis-form">
            <h3>Ajouter un avis</h3>
            
            <div className="form-group">
              <label>Note :</label>
              <div className="rating-input">
                {[1, 2, 3, 4, 5].map(star => (
                  <FaStar
                    key={star}
                    className={`star ${star <= newAvis.note ? 'filled' : 'empty'}`}
                    onClick={() => setNewAvis({...newAvis, note: star})}
                  />
                ))}
                <span className="rating-text">{newAvis.note}/5</span>
              </div>
            </div>

            <div className="form-group">
              <label>Salon :</label>
              <select
                value={newAvis.salonId}
                onChange={(e) => setNewAvis({...newAvis, salonId: e.target.value})}
                required
              >
                <option value="">Choisir un salon</option>
                {salons.map(salon => (
                  <option key={salon.id} value={salon.id}>
                    {salon.nom}
                  </option>
                ))}
              </select>
            </div>

            <div className="form-group">
              <label>Commentaire :</label>
              <textarea
                value={newAvis.commentaire}
                onChange={(e) => setNewAvis({...newAvis, commentaire: e.target.value})}
                placeholder="Partagez votre expérience..."
                rows="4"
                required
              />
            </div>

            <button type="submit" className="submit-button">
              Publier l'avis
            </button>
          </form>
        </div>
      )}

      <div className="avis-list">
        {avis.length === 0 ? (
          <div className="no-avis">
            <p>Aucun avis pour le moment. Soyez le premier à partager votre expérience !</p>
          </div>
        ) : (
          avis.map(avisItem => (
            <div key={avisItem.id} className="avis-card">
              <div className="avis-header">
                <div className="avis-rating">
                  {renderStars(avisItem.note)}
                  <span className="rating-number">{avisItem.note}/5</span>
                </div>
                <div className="avis-date">
                  <FaCalendarAlt />
                  {new Date(avisItem.dateCreation).toLocaleDateString('fr-FR')}
                </div>
              </div>
              
              <div className="avis-content">
                <p className="avis-commentaire">{avisItem.commentaire}</p>
              </div>
              
              {avisItem.salon && (
                <div className="avis-salon">
                  <strong>Salon :</strong> {avisItem.salon.nom}
                </div>
              )}
              
              {avisItem.coiffeur && (
                <div className="avis-coiffeur">
                  <strong>Coiffeur :</strong> {avisItem.coiffeur.prenom} {avisItem.coiffeur.nom}
                </div>
              )}
            </div>
          ))
        )}
      </div>
    </div>
  );
};

export default Avis;
