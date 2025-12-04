<template>
  <div class="container">
    <h1>Formulario de Órdenes de Trabajo</h1>
    <form id="formulario-ots" @submit.prevent="guardar">
      <div class="form-group">
        <label for="id">Id</label>
        <input type="text" id="id" name="id" v-model="id" />
        <label for="nombre">Nombre</label>
        <input type="text" id="nombre" name="nombre" required v-model="nombre" />
        <label for="fecha">Fecha</label>
        <input type="datetime-local" id="fecha" name="fecha" required v-model="fecha" />
      </div>
      <button type="submit">Guardar</button><br />
      <button type="button" @click="eliminar">Eliminar</button><br />
      <button type="button" @click="actualizar">Actualizar</button><br />
      <button type="button" @click="consultar">Consultar</button><br />
    </form>
  </div>
</template>

<script>
import axios from "axios";

export default {
  data() {
    return {
      id: "",
      nombre: "",
      fecha: "",
    };
  },
  methods: {
    guardar() {
      axios
        .post("http://localhost:8080/api/ordenes", {
          cliente: this.nombre,
          fecha: this.fecha,
          descripcion: "",   // si no usas aún, puedes dejar vacío
          estado: "Pendiente"
        })
        .then(() => {
          alert("La orden de trabajo se registró con éxito");
          this.id = "";
          this.nombre = "";
          this.fecha = "";
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al registrar OT", error);
          alert("El registro falló");
        });
    },

    consultar() {
      axios
        .get("http://localhost:8080/api/ordenes/" + this.id)
        .then((response) => {
          const ot = response.data;
          this.nombre = ot.cliente;
          this.fecha = ot.fecha;
        })
        .catch((error) => {
          console.error("Error al consultar la OT", error);
          alert("Error al consultar la OT");
        });
    },

    actualizar() {
      axios
        .put("http://localhost:8080/api/ordenes/actualizar/" + this.id, {
          cliente: this.nombre,
          fecha: this.fecha,
          descripcion: "",
          estado: "Pendiente"
        })
        .then(() => {
          alert("OT actualizada con éxito");
          this.id = "";
          this.nombre = "";
          this.fecha = "";
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Fallo al actualizar la OT", error);
          alert("Fallo al actualizar la OT");
        });
    },

    eliminar() {
      axios
        .delete("http://localhost:8080/api/ordenes/" + this.id)
        .then(() => {
          alert("OT eliminada con éxito");
          this.id = "";
          this.nombre = "";
          this.fecha = "";
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Fallo al eliminar la OT", error);
          alert("Fallo al eliminar la OT");
        });
    },
  },
};
</script>
    