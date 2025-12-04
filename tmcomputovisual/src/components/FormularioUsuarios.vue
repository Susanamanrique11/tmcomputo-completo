<template>
  <div class="container">
    <h1>Formulario de Usuarios</h1>

    <form id="formulario-usuarios" @submit.prevent="guardar">
      <div class="form-group">
        <label for="id">Id</label>
        <input type="text" id="id" name="id" v-model="id" />

        <label for="nombre">Nombre</label>
        <input type="text" id="nombre" name="nombre" required v-model="nombre" />

        <label for="nit">Nit</label>
        <input type="text" id="nit" name="nit" required v-model="nit" />

        <label for="telefono">Teléfono</label>
        <input type="text" id="telefono" name="telefono" required v-model="telefono" />

        <label for="correo">Correo</label>
        <input type="text" id="correo" name="correo" required v-model="correo" />

        <label for="contraseña">Contraseña</label>
        <input type="text" id="contraseña" name="contraseña" required v-model="contraseña" />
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
      nit: "",
      telefono: "",
      correo: "",
      contraseña: "",
    };
  },
  methods: {
    limpiar() {
      this.id = "";
      this.nombre = "";
      this.nit = "";
      this.telefono = "";
      this.correo = "";
      this.contraseña = "";
    },

    guardar() {
      axios
        .post("http://localhost:8080/api/usuarios", {
          nombre: this.nombre,
          nit: this.nit,
          telefono: this.telefono,
          correo: this.correo,
          contrasena: this.contraseña,
        })
        .then(() => {
          alert("Registro exitoso");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al registrar usuario", error);
          alert("El registro falló");
        });
    },

    eliminar() {
      if (!this.id) {
        alert("Debe ingresar el id para eliminar");
        return;
      }
      axios
        .delete(`http://localhost:8080/api/usuarios/${this.id}`)
        .then(() => {
          alert("Usuario eliminado");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al eliminar usuario", error);
          alert("No se pudo eliminar");
        });
    },

    actualizar() {
      if (!this.id) {
        alert("Debe ingresar el id para actualizar");
        return;
      }
      axios
        .put(`http://localhost:8080/api/usuarios/actualizar/${this.id}`, {
          nombre: this.nombre,
          nit: this.nit,
          telefono: this.telefono,
          correo: this.correo,
          contrasena: this.contraseña,
        })
        .then(() => {
          alert("Usuario actualizado");
          this.limpiar();
          this.$emit("actualizar-tabla");
        })
        .catch((error) => {
          console.error("Error al actualizar usuario", error);
          alert("No se pudo actualizar");
        });
    },

    consultar() {
      if (!this.id) {
        alert("Debe ingresar el id para consultar");
        return;
      }
      axios
        .get(`http://localhost:8080/api/usuarios/${this.id}`)
        .then((response) => {
          const u = response.data;
          this.nombre = u.nombre;
          this.nit = u.nit;
          this.telefono = u.telefono;
          this.correo = u.correo;
          this.contraseña = u.contrasena;
        })
        .catch((error) => {
          console.error("Error al consultar usuario", error);
          alert("No se encontró el usuario");
        });
    },
  },
};
</script>
