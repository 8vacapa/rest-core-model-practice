let empleados = []; //se crea arreglo de empleados
let url = 'http://localhost:8080/mcchickens-rest/api/empleado/';

function mostrar() {
    let contenedor = document.getElementById("cards"); //selecciona el contetendor
    contenedor.innerHTML = ""; //elimina lo q está adentro

    empleados.forEach(e => {

        let tarjeta = document.createElement("div");
        tarjeta.setAttribute("class", "card");

        let cad =
            '<div class="card-header">' +
            'Información del Empleado </div>' +

            '<div class="card-body">' +

            '<div class="field">' +
            '<span class="label"> ID</span>' +
            '<div class="value">' + e.idEmpleado + '</div></div>' +

            '<div class="field">' +
            '<span class="label"> Nombre</span>' +
            '<div class="value">' + e.nombre + '</div></div>' +

            '<div class="field">' +
            '<span class="label"> Teléfono</span>' +
            '<div class="value">' + e.telefono + '</div></div>' +
           
            '<div class="field">' +
            '<span class="label"> Domicilio </span>' +
            '<div class="value">' + e.sucursal.domicilio + '</div></div>' +
            
            '<div class="field">' +
            '<span class="label"> Plaza </span>' +
            '<div class="value">' + e.sucursal.plaza + '</div></div>' +
            
            '</div>';

        tarjeta.innerHTML = cad;
        
        tarjeta.addEventListener('click',(evento)=>{ //para traerse todo 
           document.getElementById("nombre").value=e.nombre;
           document.getElementById("apellido").value=e.apellido;
           document.getElementById("telefono").value=e.telefono;
           document.getElementById("domicilio").value=e.sucursal.domicilio;
           document.getElementById("sucursal").value=e.sucursal.idSucursal; //es diferente pq es select
        });
        contenedor.appendChild(tarjeta);
    });
    
}

function cargarEmpleados() {
    let urlFinal = url + 'getall';

    fetch(urlFinal)
        .then(respuesta => respuesta.json())
        .then(datos => {
            empleados = datos;
            console.log(empleados);
            mostrar(); // ← IMPORTANTE
        });
}

getSucursal();
cargarEmpleados();

function agregar() {
    let urlFinal = url + 'add';
}   
let sucursales =[];
function getSucursal(){
    let select = document.getElementById("sucursal");
    let url='http://localhost:8080/mcchickens-rest/api/sucursal/getall';
    fetch(url)
            .then(request=>request.json())
            .then(datos=>{
                sucursales=datos;
                sucursales.forEach((s)=>{
                    let elemento =document.createElement("option");
                    elemento.value=s.idSucursal; //nombre tal cual muestra postman
                    elemento.textContent=s.plaza;
                    select.appendChild(elemento);
                });
    });
}

