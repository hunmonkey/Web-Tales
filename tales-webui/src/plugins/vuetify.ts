import '@mdi/font/css/materialdesignicons.css'
import 'typeface-roboto/index.css'
import Vue from 'vue'
import Vuetify from 'vuetify/lib'
import colors from 'vuetify/lib/util/colors'
import vuetifyEn from 'vuetify/lib/locale/en'
import vuetifyKo from 'vuetify/lib/locale/ko'

import {Touch} from 'vuetify/lib/directives'
import i18n from '@/i18n'
import IconFormatLineSpacingDown from '@/components/icons/IconFormatLineSpacingDown.vue'

// The locale files carry only a handful of `$vuetify` keys, and vue-i18n answers
// a missing key with the key itself, so a screen reader was read
// "$vuetify.input.appendAction" on the password field and
// "$vuetify.pagination.ariaLabel.next" on every pager. Vuetify's own text stands
// in for whatever the locale files do not say.
const vuetifyTexts: Record<string, any> = {en: vuetifyEn, ko: vuetifyKo}

function vuetifyText(key: string, params: any[]): string {
  const text = key.replace('$vuetify.', '').split('.')
    .reduce((node, part) => node?.[part], vuetifyTexts[i18n.locale] ?? vuetifyEn)
  return typeof text === 'string'
    ? text.replace(/\{(\d+)\}/g, (_, index) => String(params[Number(index)] ?? ''))
    : key
}

Vue.use(Vuetify, {
  directives: {
    Touch,
  },
})

export default new Vuetify({
  icons: {
    iconfont: 'mdi',
    values: {
      formatLineSpacingDown: {
        component: IconFormatLineSpacingDown,
      },
    },
  },

  lang: {
    t: (key, ...params) => i18n.te(key) || i18n.te(key, 'en')
      ? i18n.t(key, params).toString()
      : vuetifyText(key, params),
  },

  theme: {
    options: {
      customProperties: true,
    },
    themes: {
      light: {
        base: '#f3f6f8',
        surface: '#ffffff',
        'surface-variant': '#e8eef3',
        primary: '#22577a',
        secondary: '#b76e4e',
        accent: '#b76e4e',
        muted: '#617084',
        border: '#d9e1e8',
        'contrast-1': '#edf2f5',
        'contrast-light-2': '#536273',
        'diff': colors.green.lighten4,
      },
      dark: {
        base: '#0b111a',
        surface: '#151e2b',
        'surface-variant': '#202c3d',
        primary: '#83c5e8',
        secondary: '#d99a76',
        accent: '#d99a76',
        muted: '#99a7b7',
        border: '#2d3a4b',
        'contrast-1': '#182331',
        'contrast-light-2': '#aab7c5',
        'diff': colors.green.darken4,
      },
    },
  },
})
