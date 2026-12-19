import {createLocalVue, shallowMount} from '@vue/test-utils'
import Vuelidate from 'vuelidate'
import LibraryEditDialog from '@/components/dialogs/LibraryEditDialog.vue'
import {ScanIntervalDto, SeriesCoverDto} from '@/types/enum-libraries'

const localVue = createLocalVue()
localVue.use(Vuelidate)

// The dialog no longer shows the metadata import settings, and a new library
// starts with name and folder only. What is sent must not change with what is
// shown: these are the values a new library was created with before.
const NEW_LIBRARY_DEFAULTS = {
  importComicInfoBook: true,
  importComicInfoSeries: true,
  importComicInfoCollection: true,
  importComicInfoReadList: true,
  importComicInfoSeriesAppendVolume: true,
  importEpubBook: true,
  importEpubSeries: true,
  importMylarSeries: true,
  importLocalArtwork: true,
  importBarcodeIsbn: false,
  scanForceModifiedTime: false,
  scanInterval: ScanIntervalDto.EVERY_6H,
  scanOnStartup: false,
  scanCbx: true,
  scanPdf: true,
  scanEpub: true,
  scanTxt: true,
  scanImageDirectory: true,
  scanDirectoryExclusions: ['#recycle', '@eaDir', '@Recycle'],
  repairExtensions: false,
  convertToCbz: false,
  emptyTrashAfterScan: false,
  seriesCover: SeriesCoverDto.FIRST,
  hashFiles: true,
  hashPages: false,
  analyzeDimensions: true,
  oneshotsDirectory: '',
}

// every hidden metadata setting is the opposite of its default
const EXISTING_METADATA = {
  importComicInfoBook: false,
  importComicInfoSeries: false,
  importComicInfoCollection: false,
  importComicInfoReadList: false,
  importComicInfoSeriesAppendVolume: false,
  importEpubBook: false,
  importEpubSeries: false,
  importMylarSeries: false,
  importLocalArtwork: false,
  importBarcodeIsbn: true,
}

describe('LibraryEditDialog', () => {
  it('adds a library from name and folder alone, with the defaults unchanged', async () => {
    const dispatch = jest.fn().mockResolvedValue(undefined)
    const wrapper = mountDialog(dispatch)
    const vm = wrapper.vm as any

    vm.dialogReset()
    vm.form.name = 'Books'
    vm.form.path = '/books'
    await vm.$nextTick()

    expect(vm.advanced).toBe(false)
    expect(wrapper.html()).toContain('dialog.edit_library.tab_general')
    expect(wrapper.html()).not.toContain('dialog.edit_library.label_scanner')
    expect(wrapper.html()).not.toContain('dialog.edit_library.tab_options')

    await vm.addLibrary()

    expect(dispatch).toHaveBeenCalledWith('postLibrary', {name: 'Books', root: '/books', ...NEW_LIBRARY_DEFAULTS})
  })

  it('shows the scanner and option tabs behind the advanced toggle, and no metadata tab', async () => {
    const wrapper = mountDialog(jest.fn())
    const vm = wrapper.vm as any

    vm.dialogReset()
    vm.advanced = true
    await vm.$nextTick()

    expect(wrapper.html()).toContain('dialog.edit_library.label_scanner')
    expect(wrapper.html()).toContain('dialog.edit_library.tab_options')
    expect(wrapper.html()).not.toContain('dialog.edit_library.tab_metadata')
    expect(wrapper.html()).not.toContain('dialog.edit_library.label_import_comicinfo')
  })

  it('sends back the metadata settings an existing library had', async () => {
    const dispatch = jest.fn().mockResolvedValue(undefined)
    const library = {id: 'L1', name: 'Comics', root: '/comics', ...NEW_LIBRARY_DEFAULTS, ...EXISTING_METADATA}
    const wrapper = mountDialog(dispatch, library)
    const vm = wrapper.vm as any

    vm.dialogReset(library)
    await vm.$nextTick()

    expect(vm.advanced).toBe(true)

    await vm.addLibrary()

    expect(dispatch).toHaveBeenCalledWith('updateLibrary', {
      libraryId: 'L1',
      library: {name: 'Comics', root: '/comics', ...NEW_LIBRARY_DEFAULTS, ...EXISTING_METADATA},
    })
  })
})

function mountDialog(dispatch: jest.Mock, library?: object) {
  return shallowMount(LibraryEditDialog, {
    localVue,
    propsData: {library},
    mocks: {
      $eventHub: {
        $emit: jest.fn(),
      },
      $store: {
        dispatch,
      },
      $t: (key: string) => key,
      $vuetify: {
        breakpoint: {
          xsOnly: false,
          xs: false,
          smAndUp: true,
          height: 800,
        },
      },
    },
    stubs: [
      'v-btn',
      'v-card',
      'v-card-actions',
      'v-card-text',
      'v-card-title',
      'v-checkbox',
      'v-chip',
      'v-chip-group',
      'v-col',
      'v-combobox',
      'v-container',
      'v-dialog',
      'v-icon',
      'v-row',
      'v-select',
      'v-spacer',
      'v-switch',
      'v-tab',
      'v-tab-item',
      'v-tabs',
      'v-text-field',
      'v-toolbar',
      'v-toolbar-items',
      'v-toolbar-title',
      'v-tooltip',
    ],
  })
}
