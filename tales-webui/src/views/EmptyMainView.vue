<template>
  <!-- SV-1201 stands: nothing opens by itself, and the main area waits for a
       choice. It used to wait as a blank screen, which on a phone (drawer
       closed) looked like a page that had failed to load, so it now says what
       it is waiting for and offers the same libraries the side menu lists. -->
  <div class="app-shell__empty pa-6">
    <empty-state
      :title="$t('home_empty.title')"
      :sub-title="libraries.length === 0 ? $t('home_empty.subtitle_no_library') : ''"
      icon="mdi-bookshelf"
      icon-color="secondary"
      class="mx-auto mt-12"
    >
      <div class="d-flex flex-wrap justify-center mt-4" style="gap: 8px">
        <v-btn
          v-for="l in libraries"
          :key="l.id"
          outlined
          :to="{name: 'libraries', params: {libraryId: l.id}}"
        >{{ l.name }}</v-btn>
      </div>
    </empty-state>
  </div>
</template>

<script lang="ts">
import Vue from 'vue'
import EmptyState from '@/components/EmptyState.vue'
import {LibraryDto} from '@/types/tales-libraries'

export default Vue.extend({
  name: 'EmptyMainView',
  components: {EmptyState},
  computed: {
    libraries(): LibraryDto[] {
      return this.$store.getters.getLibraries
    },
  },
})
</script>
