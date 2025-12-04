<script>
import FormularioInventario from '@/components/FormularioInventario.vue';
import TablaInventario from '@/components/TablaInventario.vue';

export default {
  name: 'InventarioView',
  components: { FormularioInventario, TablaInventario },
  methods: {
    actualizarTabla() {
      this.$refs.tablaInventario.obtenerProductos();
    }
  }
}
</script>

<template>
  <div class="inventario">
    <div class="components">
      <FormularioInventario @actualizar-tabla="actualizarTabla" />
      <TablaInventario ref="tablaInventario" />
    </div>
  </div>
</template>
