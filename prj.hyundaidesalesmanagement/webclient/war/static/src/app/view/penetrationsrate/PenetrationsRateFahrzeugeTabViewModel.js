/**
 * PenetrationsRate FahrzeugeTab Tab ViewModel
 *
 * @author mariia.myhulia
 * @since 14.07.2023
 */
Ext.define('HDSM.view.penetrationsrate.PenetrationsRateFahrzeugeTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.hdsmPenetrationsRateFahrzeugeTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.utils.RequestUtils',
		'HDSM.EnumMetadata'
	],

	uses: [
		'HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewItemOTOModel',
		'HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTOModel'
	],

	stores: {
		penetrationsRateFahrzeugeGridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: 'penetrationsrate/readPenetrationsRateFahrzeugeBrowse.json',
			model: 'HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewItemOTOModel',
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: '{filterObj}',
				reader: {
					totalProperty: 'data.' + HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewOTOModel.metadata.data.name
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
			 * @param {HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeFilterITOModel} data
			 * @return {HDSM.modelGen.penetrationsRate.PenetrationsRateFahrzeugeFilterITOModel}
			 */
			get: function (data) {
				return BC.utils.RequestUtils.encodeRequestParams(data);
			}
		}
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.PenetrationsRateFahrzeugeGridViewType.constants.DEFAULT.name,

		/** @type {HDSM.penetrationsRate.PenetrationsRateFahrzeugeBrowseViewItemOTO} */
		cellData: undefined
	}
});