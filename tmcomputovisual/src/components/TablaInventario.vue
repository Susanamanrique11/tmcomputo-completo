<template>
  <div class="container">
    <h1>Tabla de Inventario</h1>
    <table>
      <thead>
        <tr>
          <th>Id</th>
          <th>Nombre</th>
          <th>Descripción</th>
          <th>Cantidad</th>
          <th>Precio unitario</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="p in productos" :key="p.id">
          <td>{{ p.id }}</td>
          <td>{{ p.nombre }}</td>
          <td>{{ p.descripcion }}</td>
          <td>{{ p.cantidad }}</td>
          <td>{{ p.precioUnitario }}</td>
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
      productos: [],
    };
  },
  methods: {
    obtenerProductos() {
      axios
        .get("http://localhost:8080/api/inventario")
        .then((response) => {
          this.productos = response.data;
        })
        .catch((error) => {
          console.error("Error al obtener inventario", error);
          alert("Error al obtener inventario");
        });
    },
  },
  mounted() {
    this.obtenerProductos();
  },
};
</script>
