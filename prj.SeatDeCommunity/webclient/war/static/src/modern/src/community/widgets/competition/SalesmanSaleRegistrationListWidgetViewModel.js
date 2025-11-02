/**
 * CompetitionSaleRegistrationList Widget ViewModel
 *
 * @author Sreeraj Rajappan
 * @since 23-01-2019
 */
Ext.define('SDSC.community.widgets.competition.SalesmanSaleRegistrationListWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSalesmanSaleRegistrationListWidgetViewModel',

	requires: [
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'SDSC.modelGen.sales.SaleRegistrationItemOTOModel',
		'SDSC.store.InfiniteStore'
	],

	stores: {
		saleRegistrationListStore: {
			type: 'InfiniteStore',
			url: 'salesRegistration/readSaleRegistrationBrowseView.json',
			model: 'SDSC.modelGen.sales.SaleRegistrationItemOTOModel',
			proxy: {
				extraParams: {
					year: '{year}',
					saleRegistrationFilterType: '{saleRegistrationFilterType}',
					saleRegistrationId: '{saleRegistrationId}'
				},
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			},
			listeners: {
				responsedata: 'onResponseData'
			}
		}
	},

	formulas: {
		requestConfig: {
			bind: {
				year: '{year}',
				saleRegistrationFilterType: '{saleRegistrationFilterType}'
			},
			get: function (data) {
				return {
					year: data.year,
					saleRegistrationFilterType: data.saleRegistrationFilterType
				}
			}
		}
	},

	data: {
		saleRegistrationListExportPermissionLevel: null,
		selectedRecord: null,
		isActionColumnHidden: true,
		year: null,
		saleRegistrationId: null,
		saleRegistrationFilterType: SDSC.EnumMetadata.sale.SaleRegistrationFilterType.constants.ALL_SALES.name,
		saleRegistrationSearchingPermissionLevel: BC.permissionLevel,
		uerAccountGroupExistenceNotificationViewingPermissionLevel: null

	}
});