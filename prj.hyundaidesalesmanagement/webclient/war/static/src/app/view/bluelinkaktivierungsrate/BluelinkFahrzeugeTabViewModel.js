/**
 * Bluelink FahrzeugeTab Tab ViewModel
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.bluelinkaktivierungsrate.BluelinkFahrzeugeTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmBluelinkFahrzeugeTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.utils.RequestUtils',
		'HDSM.EnumMetadata',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewItemOTOModel',
		'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTOModel'
	],

	stores: {
		bluelinkFahrzeugeGridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'bluelinkaktivierungsrate/readBluelinkAktivierungsrateFahrzeugeBrowse.json',
			model: 'HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewItemOTOModel',
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: '{filterObj}',
				reader: {
					totalProperty: 'data.' + HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewOTOModel.metadata.data.name
				}
			}
		}
	},

	formulas: {
		filterObj: {
			bind: {
				gridConfigCode: '{gridConfigCode}',
				filterObj: '{cellData}'
			},
			/**
			 *
			 * @param {HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeFilterITOModel} data
			 * @return {HDSM.modelGen.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeFilterITOModel}
			 */
			get: function (data) {
				return BC.utils.RequestUtils.encodeRequestParams(data);
			}
		}
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.BluelinkAktivierungsrateFahrzeugeGridViewType.constants.DEFAULT.name,

		/** @type {HDSM.bluelinkaktivierungsrate.BluelinkAktivierungsrateFahrzeugeBrowseViewItemOTO} */
		cellData: undefined
	}
});