/*main.js*/

let controladorGeneral;
function cargarModuloEmpleado() {
    fetch('moduloEmpleado/view-empleado.html')
            .then(request => request.text())
            .then(linea => {
                document.getElementById("contenedorMain").innerHTML = linea;
                import('../moduloEmpleado/controller-empleado.js')
                        .then(js => {
                            controladorGeneral = js;
                        });
            });
}

function cargarModuloSucursal() {
    fetch('moduloSucursal/view-sucursal.html')
            .then(request => request.text())
            .then(linea => {
                document.getElementById("contenedorMain").innerHTML = linea;
                import('../moduloSucursal/controller-sucursal.js')
                        .then(js => {
                            controladorGeneral = js;
                        });
            });
}
