<template>
    <div class="container">
        <h1>Tabla Usuarios</h1>

        <table>
            <thead>
                <tr>
                    <th>Id</th>
                    <th>Nombre</th>
                    <th>Nit</th>
                    <th>Teléfono</th>
                    <th>Correo</th>
                    <th>Contraseña</th>
                </tr>
            </thead>
            <tbody>
                <tr v-for="usuario in usuarios" :key="usuario.id">
                    <td>{{usuario.id }}</td>
                    <td>{{usuario.nombre}}</td>
                    <td>{{usuario.nit}}</td>
                    <td>{{usuario.telefono}}</td>
                    <td>{{usuario.correo}}</td>
                    <td>{{usuario.contrasena}}</td>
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
      usuarios: [],
    };
  },
  methods: {
    obtenerUsuarios() {
      axios
        .get("http://localhost:8080/api/usuarios/listar")
        .then((response) => {
            console.log("Usuarios recibidos:", response.data);
            this.usuarios = response.data;
        })
        .catch((error) => {
            console.error("Error al obtener lista de usuarios", error);
            alert("Error al obtener lista de usuarios");
        });
    },
  },
  mounted() {
    this.obtenerUsuarios();
  },
};
</script>
