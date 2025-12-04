<template>
  <div class="container">
    <h1>Tabla de Facturas</h1>
    <table>
      <thead>
        <tr>
          <th>Id</th>
          <th>Número</th>
          <th>Fecha</th>
          <th>Cliente</th>
          <th>Total</th>
          <th>Método de pago</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="f in facturas" :key="f.id">
          <td>{{ f.id }}</td>
          <td>{{ f.numero }}</td>
          <td>{{ f.fecha }}</td>
          <td>{{ f.cliente }}</td>
          <td>{{ f.total }}</td>
          <td>{{ f.metodoPago }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import axios from "axios";

export default {
  data() {
    return {
      facturas: [],
    };
  },
  methods: {
    obtenerFacturas() {
      axios
        .get("http://localhost:8080/api/facturas")
        .then((response) => {
          this.facturas = response.data;
        })
        .catch((error) => {
          console.error("Error al obtener facturas", error);
          alert("Error al obtener facturas");
        });
    },
  },
  mounted() {
    this.obtenerFacturas();
  },
};
</script>
