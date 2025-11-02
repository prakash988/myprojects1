/**
 * Competition SaleRegistrationList Widget ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 30-01-2019
 */
Ext.define('SDSC.community.widgets.competition.CompetitionSaleRegistrationListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscCompetitionSaleRegistrationListWidgetViewModel',

	requires: [
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'SDSC.modelGen.competition.sales.CompetitionSaleRegistrationItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		saleRegistrationListStore: {
			type: 'InfiniteStore',
			model: 'SDSC.modelGen.competition.sales.CompetitionSaleRegistrationItemOTOModel',
			url: 'competition/readSaleRegistrationBrowseView.json',
			listeners: {
				responsedata: 'onResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				},
				extraParams: {
					competitionId: '{competitionId}'
				}
			}
		}
	},

	data: {
		competitionSaleRegistrationListExportPermissionLevel: null,
		competitionId: null,
		competitionName: null,
		isActionColumnHidden: null,
		uerAccountGroupExistenceNotificationViewingPermissionLevel: null
	}
});