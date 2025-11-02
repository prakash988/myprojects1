/**
 * lw planer browse tab view model
 *
 * @author vladislav.kostka
 * @since 11.03.2019
 */
Ext.define('HDSM.view.lwplaner.browse.LwPlanerBrowseTabViewModel', {
	extend: 'HDSM.view.planer.browse.PlanerBrowseTabViewModel',
	alias: 'viewmodel.hdsmLwPlanerBrowseTabViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'BC.utils.BehaviorUtils',
		'HDSM.EnumMetadata',
		'HDSM.i18n',
		'HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewItemOTOModel'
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
			model: HDSM.modelGen.planer.lwplaner.browse.LwPlanerBrowseViewItemOTOModel,
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				extraParams: {
					gridConfigCode: HDSM.EnumMetadata.grid.LwPlanerGridViewType.constants.DEFAULT.name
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
		),

		reportButtonLabel: {
			bind: '{planerName}',
			get: function (planerName) {
				return planerName === HDSM.utils.SchedulerHelper.getPlanerUrlPrefix('asf')
					? HDSM.i18n.text.LWPLANER_BROWSE_LWPLANERBROWSETABVIEWMODEL_TITLE_ASF_REPORT
					: HDSM.i18n.text.LW_REPORT;
			}
		},
		reportConfirmMessageLabel: {
			bind: '{planerName}',
			get: function (planerName) {
				return planerName === HDSM.utils.SchedulerHelper.getPlanerUrlPrefix('asf')
					? HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_ASF_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_ASF_REPORT_GENERIEREN_UND_SPEICHERN_
					: HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_LW_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_LW_REPORT_GENERIEREN_UND_SPEICHERN_;
			}
		},
		reportJahresConfirmMessageLabel: {
			bind: '{planerName}',
			get: function (planerName) {
				return planerName === HDSM.utils.SchedulerHelper.getPlanerUrlPrefix('asf')
					? HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_ASF__UND_VFW_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_JAHRESREPORT_GENERIEREN_UND_SPEICHERN_
					: HDSM.i18n.text.MOCHTEN_SIE_WIRKLICH_DIE_LW__UND_VFW_DATEN_KOMPLETT_NEUBERECHNEN_UND_EINEN_JAHRESREPORT_GENERIEREN_UND_SPEICHERN_;
			}
		}
	},

	data: {
		gridConfigCode: HDSM.EnumMetadata.grid.LwPlanerGridViewType.constants.DEFAULT,
		planerName: null,
		reportButtonLabel: null,
		reportJahresButtonLabel: HDSM.i18n.text.JAHRESREPORT,
		reportConfirmMessageLabel: null,
		reportJahresConfirmMessageLabel: null
	}
});
