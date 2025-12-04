<template>
    <div class="container">

        <h1>Formulario de Servicios</h1>

        <form id="formulario-servicios" @submit.prevent="guardar">

            <div class="form-group">

                <label for="id">Id</label>
                <input type="text" id="id" name="id" v-model="id"/>
                <label for="nombre">Nombre</label>
                <input type="text" id="nombre" name="nombre" required v-model="nombre"/>
                <label for="valor">Valor</label>
                <input type="text" id="valor" name="valor" required v-model="valor"/>

            </div>

            <button type="submit">Guardar</button><br>
            <button type="button" @click="eliminar">Eliminar</button><br>
            <button type="button" @click="actualizar">Actualizar</button><br>
            <button type="button" @click="consultar">Consultar</button><br>

        </form>
    </div>
</template>

<script>
import axios from "axios";

    export default{

        data(){
            return{

                id:"",
                nombre:"",
                valor:"",
            };
        },

        methods: {
            guardar() {
                axios
                .post("http://localhost:8080/api/servicios", {
                    nombre: this.nombre,
                    precio: parseFloat(this.valor),
                })
                .then(() => {
                    alert("El servicio se registró con éxito");
                    this.id = "";
                    this.nombre = "";
                    this.valor = "";
                    this.$emit("actualizar-tabla");
                })
                .catch((error) => {
                    console.error("Error al registrar el servicio", error);
                    alert("El registro falló");
                });
            },

            consultar() {
                if (!this.id) {
                    alert("Debes ingresar el id para consultar");
                    return;
                }

                axios
                    .get("http://localhost:8080/api/servicios/" + this.id)
                    .then((response) => {
                    const s = response.data;
                    console.log("Servicio consultado:", s);   // para verificar en consola
                    this.nombre = s.nombre;                  // usa 'nombre'
                    this.valor = s.precio;                   // usa 'precio'
                    })
                    .catch((error) => {
                    console.error("Error al consultar el servicio", error);
                    alert("Error al consultar el servicio");
                    });
            },

            actualizar() {
                axios
                .put("http://localhost:8080/api/servicios/actualizar/" + this.id, {
                    nombre: this.nombre,
                    precio: parseFloat(this.valor),
                })
                .then(() => {
                    alert("Servicio actualizado con éxito");
                    this.id = "";
                    this.nombre = "";
                    this.valor = "";
                    this.$emit("actualizar-tabla");
                })
                .catch((error) => {
                    console.error("Fallo al actualizar el servicio", error);
                    alert("Fallo al actualizar el servicio");
                });
            },

            eliminar() {
                axios
                .delete("http://localhost:8080/api/servicios/" + this.id)
                .then(() => {
                    alert("Servicio eliminado con éxito");
                    this.id = "";
                    this.nombre = "";
                    this.valor = "";
                    this.$emit("actualizar-tabla");
                })
                .catch((error) => {
                    console.error("Fallo al eliminar el servicio", error);
                    alert("Fallo al eliminar el servicio");
                });
            },
        }
    }

</script>