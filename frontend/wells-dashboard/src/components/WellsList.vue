<script>
export default {
  name: "WellsList",
  data() {
    return {
      wells: [],
    };
  },
  async mounted() {
    const res = await fetch("http://localhost:8080/wells");
    this.wells = await res.json();
  },
};
</script>

<template>
  <div>
    <h2>Wells</h2>
    <ul>
      <li v-for="well in wells" :key="well.id">
        {{ well.name }} – {{ well.location }}
      </li>
    </ul>
  </div>
</template>

<style>
h2 {
  font-size: 20px;
  margin-bottom: 10px;
}
ul {
  padding-left: 0;
  list-style: none;
}
li {
  background: #ff1100;
  padding: 10px;
  margin-bottom: 6px;
  border-radius: 6px;
}
</style>
