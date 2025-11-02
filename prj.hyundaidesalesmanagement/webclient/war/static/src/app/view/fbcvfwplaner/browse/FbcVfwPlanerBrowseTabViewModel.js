/**
 * Fbc-Vfw planer browse tab view model
 *
 * @author jakub.moravec
 * @since 19.10.2021
 */
Ext.define('HDSM.view.fbcvfwplaner.browse.FbcVfwPlanerBrowseTabViewModel', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTabViewModel',
	alias: 'viewmodel.hdsmFbcVfwPlanerBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'HDSM.EnumMetadata',
		'HDSM.i18n',
		'HDSM.modelGen.planer.vfwplaner.browse.VfwPlanerBrowseViewItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	constructor: function (cfg) {
		const me = this;
		me.callParent([cfg]);
	},

	stores: {
		gridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: '{planerName}/readPlanerBrowse.json',
			model: HDSM.modelGen.planer.vfwplaner.browse.VfwPlanerBrowseViewItemOTOModel,
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: {
					gridConfigCode: HDSM.EnumMetadata.grid.VfwPlanerGridViewType.constants.DEFAULT.name
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		}
	},

	formulas: {
		reportButtonBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'planerManualReportPermission'
		)
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.VfwPlanerGridViewType.constants.DEFAULT,
		planerName: null,
		reportButtonLabel: HDSM.i18n.text.FBC_VFW_REPORT,
		reportJahresButtonLabel: HDSM.i18n.text.JAHRESREPORT,
		reportConfirmMessageLabel: HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_FBC_VFW_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_FBC_VFW_REPORT_GENERIEREN_UND_SPEICHERN_,
		reportJahresConfirmMessageLabel: HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_LW__UND_VFW_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_JAHRESREPORT_GENERIEREN_UND_SPEICHERN_
	}
});
