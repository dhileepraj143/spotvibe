// script.js - Safe & Stable Version

document.addEventListener('DOMContentLoaded', function() {

    let selectedMood = null;
    let selectedSort = "distance";

    // Mood Selection
    const moodCards = document.querySelectorAll('.mood-card');
    moodCards.forEach(card => {
        card.addEventListener('click', function() {
            moodCards.forEach(c => c.classList.remove('selected'));
            this.classList.add('selected');
            selectedMood = this.getAttribute('data-mood');
        });
    });

    // Sort Selection
    const sortButtons = document.querySelectorAll('.sort-btn');
    sortButtons.forEach(btn => {
        btn.addEventListener('click', function() {
            sortButtons.forEach(b => b.classList.remove('active'));
            this.classList.add('active');
            selectedSort = this.getAttribute('data-sort');
        });
    });

    // Find Button
    const findBtn = document.getElementById('findBtn');
    const loadingDiv = document.getElementById('loading');
    const resultsDiv = document.getElementById('results');

    findBtn.addEventListener('click', function() {

        if (!selectedMood) {
            alert("Please select a mood first!");
            return;
        }

        resultsDiv.innerHTML = '';
        loadingDiv.classList.remove('hidden');

        if (navigator.geolocation) {
            navigator.geolocation.getCurrentPosition(
                function(position) {
                    const lat = position.coords.latitude;
                    const lon = position.coords.longitude;

                    fetch(`http://localhost:8080/api/places/recommend?lat=${lat}&lon=${lon}&mood=${selectedMood}&maxDistanceKm=20&sortBy=${selectedSort}`)
                        .then(response => {
                            if (!response.ok) throw new Error("Backend error");
                            return response.json();
                        })
                        .then(data => {
                            loadingDiv.classList.add('hidden');
                            displayResults(data);
                        })
                        .catch(err => {
                            loadingDiv.classList.add('hidden');
                            resultsDiv.innerHTML = `<p style="color:red; text-align:center;">Cannot connect to backend.<br>Is the backend running?</p>`;
                            console.error(err);
                        });
                },
                function() {
                    loadingDiv.classList.add('hidden');
                    alert("Please allow location access.");
                }
            );
        } else {
            loadingDiv.classList.add('hidden');
            alert("Geolocation not supported.");
        }
    });

    function displayResults(places) {
        if (!places || places.length === 0) {
            resultsDiv.innerHTML = `<p style="color:white; text-align:center;">No places found for this mood nearby.</p>`;
            return;
        }

        let html = '';
        places.forEach(place => {
            const searchQuery = encodeURIComponent(place.name + " " + (place.address || ""));
            const googleMapsUrl = `https://www.google.com/maps/search/?api=1&query=${searchQuery}`;

            html += `
                <div class="place-card" onclick="window.open('${googleMapsUrl}', '_blank')">
                    <h3>${place.name}</h3>
                    <p class="distance">📍 ${place.distanceKm} km away</p>
                    <p class="rating">⭐ ${place.rating}</p>
                    <p><strong>${place.category}</strong> • ${place.openHours}</p>
                    <p class="special">${place.specialFeature}</p>
                    <small>${place.address}</small>
                    <div class="open-map">📍 Open in Google Maps →</div>
                </div>
            `;
        });
        resultsDiv.innerHTML = html;
    }
});