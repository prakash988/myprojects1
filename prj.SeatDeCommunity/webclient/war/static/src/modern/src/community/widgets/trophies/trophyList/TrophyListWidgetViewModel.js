/**
 *
 * @author adam.dressler
 * @since 13.06.2019
 */
Ext.define('SDSC.community.widgets.trophies.trophyList.TrophyListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscTrophyListWidgetViewModel',

	requires: [
		'BC.data.GridStore',
		'SDSC.i18n',
		'SDSC.modelGen.competition.trophy.TrophyItemOTOModel'
	],

	stores: {
		trophyStore: {
			type: 'bcGridStore',
			model: 'SDSC.modelGen.competition.trophy.TrophyItemOTOModel',
			url: 'trophies/readTrophyBrowseView.json',
			proxy: {
				extraParams: '{trophyStoreParams}',
				reader:
					{
						rootProperty: 'data.data',
						totalProperty: 'data.totalCount'
					}
			},
			listeners: {
				load: 'onTrophyStoreLoad',
				responsedata: 'onTrophyStoreResponseData'
			}
		}
	},

	formulas: {
		widgetTitle: function (get) {
			switch (get('widgetType')) {
				case SDSC.EnumMetadata.view.WidgetType.constants.ACTIVE_TROPHY_LIST.name:
					return SDSC.i18n.text.TROPHAEN_AKTUELLER_WETTBEWERBE;
				case SDSC.EnumMetadata.view.WidgetType.constants.INACTIVE_TROPHY_LIST.name:
					return SDSC.i18n.text.TROPHAEN_VERGANGENER_WETTBEWERBE;
				default:
					throw 'Unsupported widget type'
			}
		}
	},

	data: {
		widgetType: null,
		trophyIdFromParamas: null
	}
});