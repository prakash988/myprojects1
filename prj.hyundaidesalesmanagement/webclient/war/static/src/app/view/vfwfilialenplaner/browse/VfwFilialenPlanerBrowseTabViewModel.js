/**
 * vww planer browse tab view model
 *
 * @author vladislav.kostka
 * @since 11.03.2019
 */
Ext.define('HDSM.view.vfwfilialenplaner.browse.VfwFilialenPlanerBrowseTabViewModel', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTabViewModel',
	alias: 'viewmodel.hdsmVfwFilialenPlanerBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'HDSM.EnumMetadata',
		'HDSM.i18n',
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	uses: [
		'HDSM.modelGen.planer.vfwfillialenplaner.browse.VfwFillialenPlanerBrowseViewItemOTOModel'
	],

	constructor: function (cfg) {
		const me = this;
		me.callParent([cfg]);
	},

	stores: {
		gridStore: {
			type: 'bcGridStore',
			tContext: '{tContext}',
			url: '{planerName}/readPlanerBrowse.json',
			model: HDSM.modelGen.planer.vfwfillialenplaner.browse.VfwFillialenPlanerBrowseViewItemOTOModel,
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: {
					gridConfigCode: HDSM.EnumMetadata.grid.VfwFillialenPlanerGridViewType.constants.DEFAULT.name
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
		gridConfigCode: HDSM.EnumMetadata.grid.VfwFillialenPlanerGridViewType.constants.DEFAULT,
		planerName: null,
		reportButtonLabel: HDSM.i18n.text.VFW_FILIALEN_REPORT,
		reportJahresButtonLabel: HDSM.i18n.text.JAHRESREPORT,
		reportConfirmMessageLabel: HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_VFW_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_VFW_REPORT_GENERIEREN_UND_SPEICHERN_,
		reportJahresConfirmMessageLabel: HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_LW__UND_VFW_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_JAHRESREPORT_GENERIEREN_UND_SPEICHERN_
	}
});
