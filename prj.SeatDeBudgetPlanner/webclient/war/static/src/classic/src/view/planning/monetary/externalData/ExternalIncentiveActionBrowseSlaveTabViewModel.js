/**
 * External Incentive Action Browse Slave Tab ViewModel
 *
 * @author priyanka.khatawate
 * @since 07-05-2020
 */
Ext.define('SDBP.view.planning.monetary.externalData.ExternalIncentiveActionBrowseSlaveTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpExternalIncentiveActionBrowseSlaveTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],
	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionBrowseViewOTOModel',
		'SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionItemOTOModel'
	],

	stores: {

		externalIncentiveActionBrowseStore: {
			type: 'bcGridStore',
			url: 'promoteAction/readExternalIncentiveActionBrowseView.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionItemOTOModel',
			proxy: {
				extraParams: {
					promoteActionId: '{promoteActionId}'
				},
				reader: {
					rootProperty: SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionBrowseViewOTOModel.metadata.data.name,
					summaryRootProperty: SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionBrowseViewOTOModel.metadata.summaryItem.name,
					totalProperty: SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionBrowseViewOTOModel.metadata.totalCount.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		}
	},

	formulas: {
		ExternalIncentiveActionDataUpdateBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.extsys.ExternalIncentiveActionBrowseViewOTOModel.metadata.externalActionDataUpdatingPermissionLevel.name
		)
	},

	data: {
		promoteActionId: undefined,
		externalActionDataUpdatingPermissionLevel: null,
		externalIncentiveActionExportListPermissionLevel: null
	}
});