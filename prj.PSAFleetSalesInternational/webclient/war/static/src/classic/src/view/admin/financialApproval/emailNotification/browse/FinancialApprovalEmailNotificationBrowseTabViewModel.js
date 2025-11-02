/**
 * Financial Approval Email Notification - BrowseTab - ViewModel
 *
 * @author petr.darbujan
 * @since 17.08.2022
 */
Ext.define('PSAFS.view.admin.financialApproval.emailNotification.browse.FinancialApprovalEmailNotificationBrowseTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsFinancialApprovalEmailNotificationBrowseTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.data.GridStore',
		'BC.modelGen.datalist.BaseDataListOTOModel',
		'PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationItemOTOModel'
	],

	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'admin/financialApproval/emailNotification/readEmailNotificationBrowseView.json',
			tContext: '{tContext}',
			model: 'PSAFS.modelGen.admin.finance.notification.FinancialApprovalEmailNotificationItemOTOModel',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				reader: {
					totalProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.totalCount.name,
					rootProperty: 'data.' + BC.modelGen.datalist.BaseDataListOTOModel.metadata.data.name
				}
			}
		}
	},

	data: {
		selectedRecord: null,
		financialApprovalEmailNotificationListExportPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN,
		financialApprovalEmailNotificationCreationPermissionLevel: BC.EnumMetadata.permissionLevel.constants.HIDDEN
	}
});