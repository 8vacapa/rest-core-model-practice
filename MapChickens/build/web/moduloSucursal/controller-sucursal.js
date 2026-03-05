/*controller-sucursal*/
var map = L.map('map', {
    center: [21.126073, -101.686764], // centro en leon
    zoom: 13, //mietras mas zoom menos se ve
    zoomControl: false
});


var osm = L.tileLayer(
        'https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png',
        {attribution: '&copy OpenStreetMap contributors'}
);

var satelite = L.tileLayer(
        'https://server.arcgisonline.com/ArcGIS/rest/services/World_Imagery/MapServer/tile/{z}/{y}/{x}',
        {attribution: 'Esri'}
);

var carto = L.tileLayer(
        'https://{s}.basemaps.cartocdn.com/rastertiles/voyager/{z}/{x}/{y}.png',
        {attribution: '&copy CartoDB'}
).addTo(map);

// Control de capas
L.control.layers({
    "OSM": osm,
    "Satelite": satelite,
    "Carto": carto
}).addTo(map);

var iconChicken = L.icon({
    iconUrl: 'img/chicken.png',
    iconSize: [38, 38],
    iconAnchor: [19, 38]
});

//Paso 5. consumir api
let url = 'http://localhost:8080/mcchickens-rest/api/sucursal/getall';
let zonasChicken = [];//arreglo donde se  guardan registros
//async
export async function cargarSucursales() {
    const resultados = await fetch(url)
            .then(r => r.json());
    zonasChicken = resultados;
    console.log(zonasChicken);
    mostrarCoordenadas();
}

function mostrarCoordenadas() { //recorrer arreglo de sucursales
    zonasChicken.forEach(sucursal => {
        let marcador;
        marcador =
                L.marker(
                        [sucursal.latitud, sucursal.longitud],
                        {icon: iconChicken}
                ).addTo(map); //Recuperamos latitud y longitud y se coloca en el marcador del mapa
        marcador._data = {//esta propiedad permite parametrizar con js
            idSucursal: sucursal.idSucursal,
            plaza: sucursal.plaza,
            domicilio: sucursal.domicilio,
            latitud: sucursal.latitud,
            longitud: sucursal.longitud
        };
        marcador.on('click', (e) => {
            let datos = marcador._data; //creamos variable para ahorrarnos tod esee texto
            document.getElementById('idSucursal').value = datos.idSucursal;
            document.getElementById('plaza').value = datos.plaza;
            document.getElementById('domicilio').value = datos.domicilio;
            document.getElementById('latitud').value = datos.latitud;
            document.getElementById('longitud').value = datos.longitud;
        });
    });
}

