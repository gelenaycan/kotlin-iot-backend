<script>
import WellsList from "./components/WellsList.vue";

export default {
  name: "App",
  components: {
    WellsList,
  },
};
</script>

<template>
  <div style="max-width: 600px; margin: auto; padding-top: 40px;">
    <h1>IoT Wells Dashboard</h1>
    <WellsList />
  </div>
</template>

<style>
h1 {
  text-align: center;
  margin-bottom: 30px;
  font-size: 28px;
}
</style>
