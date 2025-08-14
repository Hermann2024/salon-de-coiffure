import React, { useState, useEffect } from 'react';
import axios from 'axios';
import DatePicker from 'react-datepicker';
import { FaCalendarAlt, FaUser, FaCut, FaMapMarkerAlt } from 'react-icons/fa';
import 'react-datepicker/dist/react-datepicker.css';
import './RendezVous.css';

const RendezVous = () => {
  const [salons, setSalons] = useState([]);
  const [coiffeurs, setCoiffeurs] = useState([]);
  const [selectedSalon, setSelectedSalon] = useState('');
  const [selectedCoiffeur, setSelectedCoiffeur] = useState('');
  const [selectedDate, setSelectedDate] = useState(null);
  const [selectedTime, setSelectedTime] = useState('');
  const [service, setService] = useState('');
  const [commentaire, setCommentaire] = useState('');
  const [clientInfo, setClientInfo] = useState({
    nom: '',
    prenom: '',
    email: '',
    telephone: '',
    adresse: ''
  });

  const services = [
    'Coupe homme',
    'Coupe femme',
    'Coloration',
    'Mèches',
    'Lissage',
    'Permanente',
    'Shampoing',
    'Soin capillaire'
  ];

  const timeSlots = [
    '09:00', '09:30', '10:00', '10:30', '11:00', '11:30',
    '14:00', '14:30', '15:00', '15:30', '16:00', '16:30', '17:00', '17:30'
  ];

  useEffect(() => {
    fetchSalons();
  }, []);

  useEffect(() => {
    if (selectedSalon) {
      fetchCoiffeurs(selectedSalon);
    }
  }, [selectedSalon]);

  const fetchSalons = async () => {
    try {
      const response = await axios.get('/api/salons');
      setSalons(response.data);
    } catch (error) {
      console.error('Erreur lors de la récupération des salons:', error);
    }
  };

  const fetchCoiffeurs = async (salonId) => {
    try {
      const response = await axios.get(`/api/coiffeurs?salonId=${salonId}`);
      setCoiffeurs(response.data);
    } catch (error) {
      console.error('Erreur lors de la récupération des coiffeurs:', error);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    if (!selectedSalon || !selectedCoiffeur || !selectedDate || !selectedTime || !service) {
      alert('Veuillez remplir tous les champs obligatoires');
      return;
    }

    try {
      const dateTime = new Date(selectedDate);
      const [hours, minutes] = selectedTime.split(':');
      dateTime.setHours(parseInt(hours), parseInt(minutes), 0);

      const rendezVousData = {
        dateHeure: dateTime.toISOString(),
        service: service,
        statut: 'CONFIRME',
        commentaire: commentaire
      };

      const response = await axios.post('/api/rendez-vous', rendezVousData, {
        params: {
          clientId: 1,
          coiffeurId: selectedCoiffeur,
          salonId: selectedSalon
        }
      });

      alert('Rendez-vous créé avec succès !');
      resetForm();
    } catch (error) {
      console.error('Erreur lors de la création du rendez-vous:', error);
      alert('Erreur lors de la création du rendez-vous');
    }
  };

  const resetForm = () => {
    setSelectedSalon('');
    setSelectedCoiffeur('');
    setSelectedDate(null);
    setSelectedTime('');
    setService('');
    setCommentaire('');
    setClientInfo({
      nom: '',
      prenom: '',
      email: '',
      telephone: '',
      adresse: ''
    });
  };

  return (
    <div className="rendez-vous">
      <h2><FaCalendarAlt /> Prendre un rendez-vous</h2>
      
      <form onSubmit={handleSubmit} className="rendez-vous-form">
        <div className="form-section">
          <h3><FaMapMarkerAlt /> Sélection du salon</h3>
          <select
            value={selectedSalon}
            onChange={(e) => setSelectedSalon(e.target.value)}
            required
          >
            <option value="">Choisir un salon</option>
            {salons.map(salon => (
              <option key={salon.id} value={salon.id}>
                {salon.nom} - {salon.ville}
              </option>
            ))}
          </select>
        </div>

        <div className="form-section">
          <h3><FaUser /> Sélection du coiffeur</h3>
          <select
            value={selectedCoiffeur}
            onChange={(e) => setSelectedCoiffeur(e.target.value)}
            required
            disabled={!selectedSalon}
          >
            <option value="">Choisir un coiffeur</option>
            {coiffeurs.map(coiffeur => (
              <option key={coiffeur.id} value={coiffeur.id}>
                {coiffeur.prenom} {coiffeur.nom} - {coiffeur.specialite}
              </option>
            ))}
          </select>
        </div>

        <div className="form-section">
          <h3><FaCalendarAlt /> Date et heure</h3>
          <div className="date-time-selection">
            <DatePicker
              selected={selectedDate}
              onChange={date => setSelectedDate(date)}
              minDate={new Date()}
              dateFormat="dd/MM/yyyy"
              placeholderText="Sélectionner une date"
              required
            />
            <select
              value={selectedTime}
              onChange={(e) => setSelectedTime(e.target.value)}
              required
            >
              <option value="">Choisir une heure</option>
              {timeSlots.map(time => (
                <option key={time} value={time}>{time}</option>
              ))}
            </select>
          </div>
        </div>

        <div className="form-section">
          <h3><FaCut /> Service</h3>
          <select
            value={service}
            onChange={(e) => setService(e.target.value)}
            required
          >
            <option value="">Choisir un service</option>
            {services.map(service => (
              <option key={service} value={service}>{service}</option>
            ))}
          </select>
        </div>

        <div className="form-section">
          <h3>Commentaire (optionnel)</h3>
          <textarea
            value={commentaire}
            onChange={(e) => setCommentaire(e.target.value)}
            placeholder="Ajoutez un commentaire ou une demande spéciale..."
            rows="3"
          />
        </div>

        <button type="submit" className="submit-button">
          Confirmer le rendez-vous
        </button>
      </form>
    </div>
  );
};

export default RendezVous;
