<template>
  <div class="container">
    <h1>Formulario de Facturas</h1>
    <form id="formulario-facturas" @submit.prevent="guardar">
      <div class="form-group">
        <label for="id">Id</label>
        <input type="text" id="id" v-model="id" />

        <label for="numero">Número</label>
        <input type="text" id="numero" v-model="numero" required />

        <label for="fecha">Fecha</label>
        <input type="date" id="fecha" v-model="fecha" required />

        <label for="cliente">Cliente</label>
        <input type="text" id="cliente" v-model="cliente" required />

        <label for="total">Total</label>
        <input type="number" id="total" v-model="total" required />

        <label for="metodoPago">Método de pago</label>
        <input type="text" id="metodoPago" v-model="metodoPago" required />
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
      numero: "",
      fecha: "",
      cliente: "",
      total: "",
      metodoPago: "",
    };
  },
  methods: {
    limpiar() {
      this.id = "";
      this.numero = "";
      this.fecha = "";
      this.cliente = "";
      this.total = "";
      this.metodoPago = "";
    },

    guardar() {
      axios
        .post("http://localhost:8080/api/facturas", {
          numero: this.numero,
          fecha: this.fecha,
          cliente: this.cliente,
          total: parseFloat(this.total),
          metodoPago: this.metodoPago,
        })
        .then(() => {
          alert("Factura registrada con éxito");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al registrar factura", error);
          alert("El registro falló");
        });
    },

    consultar() {
      if (!this.id) {
        alert("Debes ingresar el id para consultar");
        return;
      }
      axios
        .get("http://localhost:8080/api/facturas/" + this.id)
        .then((response) => {
          const f = response.data;
          this.numero = f.numero;
          this.fecha = f.fecha;
          this.cliente = f.cliente;
          this.total = f.total;
          this.metodoPago = f.metodoPago;
        })
        .catch((error) => {
          console.error("Error al consultar factura", error);
          alert("Error al consultar la factura");
        });
    },

    actualizar() {
      if (!this.id) {
        alert("Debes ingresar el id para actualizar");
        return;
      }
      axios
        .put("http://localhost:8080/api/facturas/actualizar/" + this.id, {
          numero: this.numero,
          fecha: this.fecha,
          cliente: this.cliente,
          total: parseFloat(this.total),
          metodoPago: this.metodoPago,
        })
        .then(() => {
          alert("Factura actualizada con éxito");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al actualizar factura", error);
          alert("Fallo al actualizar la factura");
        });
    },

    eliminar() {
      if (!this.id) {
        alert("Debes ingresar el id para eliminar");
        return;
      }
      axios
        .delete("http://localhost:8080/api/facturas/" + this.id)
        .then(() => {
          alert("Factura eliminada con éxito");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al eliminar factura", error);
          alert("Fallo al eliminar la factura");
        });
    },
  },
};
</script>
