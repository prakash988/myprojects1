/**
 * Meine Fzg browse tab view model
 *
 * @author Ladislav Solana
 * @since 05-Dec-19
 */
Ext.define('HDSM.view.meinefzg.browse.MeineFzgBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmMeineFzgBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.store.LocalizedEnumStore',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.meinefzg.MeineFzgBrowseOTOModel',
		'HDSM.modelGen.meinefzg.MeineFzgBrowseItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		meineFzgGridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowse.json',
			model: 'HDSM.modelGen.meinefzg.MeineFzgBrowseItemOTOModel',
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: {
					gridConfigCode: '{gridConfigCode}',
					filteringEntity: '{filteringEntity}',
					filterValue: '{filterValue}'
				},
				actionMethods: {
					create : 'POST',
					read   : 'POST',
					update : 'POST',
					destroy: 'POST'
				},
				reader: {
					totalProperty: 'data.' + HDSM.modelGen.meinefzg.MeineFzgBrowseOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + HDSM.modelGen.meinefzg.MeineFzgBrowseOTOModel.metadata.data.name
				}
			}
		},

		// ComboBox
		regionStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseRegion.json'
		},
		districtStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseDistrict.json'
		},
		modellgruppeStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseModellgruppe.json'
		},
		modellStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseModell.json'
		},
		auftragsartStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseAuftragsart.json'
		},
		statusBestellungStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseStatusBestellung.json'
		},
		verkaufsTypCodeStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseVerkaufsTypCode.json'
		},
		verkaufsTypStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseVerkaufsTyp.json'
		},
		endKundenVerkaufsTypCodeStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseEndKundenVerkaufsTypCode.json'
		},
		endKundenVerkaufsTypStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseEndKundenVerkaufsTyp.json'
		},
		kundenVertragsartStore: {
			type: 'bcLocalizedEnumStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseKundenVertragsart.json'
		},

		//Dropdown
		phaseBestellungStore: {
			type: 'bcKeyValueStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowsePhaseBestellung.json'
		},
		standtageKlasseStore: {
			type: 'bcKeyValueStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseStandtageKlasse.json'
		},
		altersklasseStore: {
			type: 'bcKeyValueStore',
			addEmptyValue: true,
			tContext: '{tContext}',
			url: 'meineFzg/readMeineFzgBrowseAltersklasse.json'
		}
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.MeineFzgGridViewType.constants.DEFAULT.name,
		filterValue: null,
		filteringEntity: null
	}
});