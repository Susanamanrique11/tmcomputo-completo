<script>
import FormularioFacturas from '@/components/FormularioFacturas.vue';
import TablaFacturas from '@/components/TablaFacturas.vue';

export default {
  name: 'FacturasView',
  components: { FormularioFacturas, TablaFacturas },
  methods: {
    actualizarTabla() {
      this.$refs.tablaFacturas.obtenerFacturas();
    }
  }
}
</script>

<template>
  <div class="facturas">
    <div class="components">
      <FormularioFacturas @actualizar-tabla="actualizarTabla" />
      <TablaFacturas ref="tablaFacturas" />
    </div>
  </div>
</template>
