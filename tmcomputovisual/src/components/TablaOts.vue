<template>
  <div class="container">
    <h1>Tabla de Órdenes de Trabajo</h1>
    <table>
      <thead>
        <tr>
          <th>Id</th>
          <th>Nombre</th>
          <th>Fecha</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="ot in ots" :key="ot.id">
          <td>{{ ot.id }}</td>
          <td>{{ ot.cliente }}</td>
          <td>{{ ot.fecha }}</td>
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
      ots: [],
    };
  },
  methods: {
    obtenerOts() {
      axios
        .get("http://localhost:8080/api/ordenes")
        .then((response) => {
          this.ots = response.data;
        })
        .catch((error) => {
          console.error("Error al obtener órdenes de trabajo", error);
          alert("Error al obtener órdenes de trabajo");
        });
    },
  },
  mounted() {
    this.obtenerOts();
  },
};
</script>
