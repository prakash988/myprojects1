/**
 * External Bank Action Browse SlaveTab ViewModel
 *
 * @author priyanka.khatawate
 * @since 23-04-2020
 */
Ext.define('SDBP.view.planning.monetary.externalData.ExternalBankActionBrowseSlaveTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdbpExternalBankActionBrowseSlaveTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.GridStore',
		'BC.utils.BehaviorUtils',
		'SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionBrowseViewOTOModel',
		'SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionItemOTOModel'
	],

	stores: {

		externalBankActionBrowseStore: {
			type: 'bcGridStore',
			url: 'promoteAction/readExternalBankActionBrowseView.json',
			tContext: '{tContext}',
			model: 'SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionItemOTOModel',
			proxy: {
				extraParams: {
					promoteActionId: '{promoteActionId}'
				},
				reader: {
					rootProperty: SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionBrowseViewOTOModel.metadata.data.name,
					summaryRootProperty: SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionBrowseViewOTOModel.metadata.summaryItem.name,
					totalProperty: SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionBrowseViewOTOModel.metadata.totalCount.name
				}
			},
			listeners: {
				responsedata: 'onGridStoreResponseData'
			}
		}
	},

	formulas: {
		ExternalBankActionDataUpdateBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDBP.modelGen.planning.monetary.action.extsys.ExternalBankActionBrowseViewOTOModel.metadata.externalActionDataUpdatingPermissionLevel.name
		)
	},

	data: {
		promoteActionId: undefined,
		externalActionDataUpdatingPermissionLevel: null,
		externalBankActionExportListPermissionLevel: null
	}
});