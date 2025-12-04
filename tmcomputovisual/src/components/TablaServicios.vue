<template>
  <div class="container">
    <h1>Tabla de Servicios</h1>
    <table>
      <thead>
        <tr>
          <th>Id</th>
          <th>Nombre</th>
          <th>Valor</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="s in servicios" :key="s.id">
          <td>{{ s.id }}</td>
          <td>{{ s.nombre }}</td>
          <td>{{ s.precio }}</td>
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
      servicios: [],
    };
  },
  methods: {
    obtenerServicios() {
      axios
        .get("http://localhost:8080/api/servicios")
        .then((response) => {
          console.log("Servicios recibidos:", response.data);
          this.servicios = response.data;
        })
        .catch((error) => {
          console.error("Error al obtener lista de servicios", error);
          alert("Error al obtener lista de servicios");
        });
    },
  },
  mounted() {
    this.obtenerServicios();
  },
};
</script>
