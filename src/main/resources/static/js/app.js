let contador = 0;

function agregarProducto(){

    contador++;

    document.getElementById("contador")
        .textContent = contador;

    alert("Producto agregado");
}

const filtro = document.getElementById("filtroCategoria");

if(filtro){

    filtro.addEventListener("change", function(){

        const categoria = this.value;

        const productos =
            document.querySelectorAll(".producto");

        productos.forEach(producto => {

            if(categoria === "todos" ||
                producto.dataset.categoria === categoria){

                producto.style.display = "block";

            }else{

                producto.style.display = "none";
            }
        });
    });
}