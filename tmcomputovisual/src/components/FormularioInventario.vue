<template>
  <div class="container">
    <h1>Formulario de Inventario</h1>
    <form id="formulario-inventario" @submit.prevent="guardar">
      <div class="form-group">
        <label for="id">Id</label>
        <input type="text" id="id" v-model="id" />

        <label for="nombre">Nombre</label>
        <input type="text" id="nombre" v-model="nombre" required />

        <label for="descripcion">Descripción</label>
        <input type="text" id="descripcion" v-model="descripcion" required />

        <label for="cantidad">Cantidad</label>
        <input type="number" id="cantidad" v-model="cantidad" required />

        <label for="precio">Precio unitario</label>
        <input type="number" id="precio" v-model="precioUnitario" required />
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
  emits: ["actualizar-tabla"],
  data() {
    return {
      id: "",
      nombre: "",
      descripcion: "",
      cantidad: "",
      precioUnitario: "",
    };
  },
  methods: {
    limpiar() {
      this.id = "";
      this.nombre = "";
      this.descripcion = "";
      this.cantidad = "";
      this.precioUnitario = "";
    },

    guardar() {
      axios
        .post("http://localhost:8080/api/inventario", {
          nombre: this.nombre,
          descripcion: this.descripcion,
          cantidad: parseInt(this.cantidad),
          precioUnitario: parseFloat(this.precioUnitario),
        })
        .then(() => {
          alert("Producto registrado con éxito");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al registrar producto", error);
          alert("El registro falló");
        });
    },

    consultar() {
      if (!this.id) {
        alert("Debes ingresar el id para consultar");
        return;
      }
      axios
        .get("http://localhost:8080/api/inventario/" + this.id)
        .then((response) => {
          const p = response.data;
          this.nombre = p.nombre;
          this.descripcion = p.descripcion;
          this.cantidad = p.cantidad;
          this.precioUnitario = p.precioUnitario;
        })
        .catch((error) => {
          console.error("Error al consultar producto", error);
          alert("Error al consultar producto");
        });
    },

    actualizar() {
      if (!this.id) {
        alert("Debes ingresar el id para actualizar");
        return;
      }
      axios
        .put("http://localhost:8080/api/inventario/actualizar/" + this.id, {
          nombre: this.nombre,
          descripcion: this.descripcion,
          cantidad: parseInt(this.cantidad),
          precioUnitario: parseFloat(this.precioUnitario),
        })
        .then(() => {
          alert("Producto actualizado con éxito");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al actualizar producto", error);
          alert("Fallo al actualizar producto");
        });
    },

    eliminar() {
      if (!this.id) {
        alert("Debes ingresar el id para eliminar");
        return;
      }
      axios
        .delete("http://localhost:8080/api/inventario/" + this.id)
        .then(() => {
          alert("Producto eliminado con éxito");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al eliminar producto", error);
          alert("Fallo al eliminar producto");
        });
    },
  },
};
</script>
