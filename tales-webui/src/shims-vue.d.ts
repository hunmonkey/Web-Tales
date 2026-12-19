declare module '*.vue' {
  import Vue from 'vue'
  export default Vue
}

// Vuetify ships its locale texts untyped.
declare module 'vuetify/lib/locale/*' {
  const texts: Record<string, any>
  export default texts
}
