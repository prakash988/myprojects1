/**
 * Customer sales area dialog view model
 *
 * @author simon.kohout
 * @since 07.12.2020
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerSalesAreaDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSalesAreaDialogViewModel',

	requires: [
		'BC.EnumMetadata',
		'BC.data.Store',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerSalesAreaAssigmentOTOModel',
		'PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel'
	],

	mixins: ['BC.data.mixin.TContextModelMixin'],

	stores: {
		mandantStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableCustomerSalesAreaMandantList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					excludedCarModelIdList: '{excludedMarketMandantIList}'
				}
			}
		},
		salesAreaAssigmentStore: {
			type: 'bcStore',
			url: 'customer/readAvailableSalesAreaAssigmentList.json',
			model: 'PSAFS.modelGen.customer.CustomerSalesAreaAssigmentOTOModel',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					marketMandantId: '{salesAreaData.' + PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.marketMandantId.name + '}'
				}
			}
		}
	},

	formulas: {
		preferredSalesAreaDisabled: {
			bind: '{salesAreaAssigmentType}',
			get: function (assigmentType) {
				return !assigmentType || PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.MANUALLY.name !== assigmentType.id;
			}
		},
		preferredSalesAreaHidden: {
			bind: '{salesAreaData.' + PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.preferredSalesAreaSelectionPermissionLevel.name + '}',
			get: function (permission) {
				return permission === BC.EnumMetadata.permissionLevel.constants.HIDDEN.name;
			}
		},
		mandantComboMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			'salesAreaData.' + PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.mandantFieldPermissionLevel.name,
			null,
			null,
			BC.utils.BehaviorUtils.behaviors.ENABLED
		),
		preferredSalesAreaSelectionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'salesAreaData.' + PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.preferredSalesAreaSelectionPermissionLevel.name
		),
		salesAreaSelectionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'salesAreaData.' + PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.salesAreaSelectionPermissionLevel.name
		),
		salesAreaDataHidden: {
			bind: '{mandantSelection}',
			get: function (mandantSelection) {
				return mandantSelection == null;
			}
		}
	},

	data: {
		salesAreaData: null,
		salesAreaAssigmentType: null,
		mandantSelection: null,
		excludedMarketMandantIList: null,
		salesAreaDlgMode: BC.utils.BehaviorUtils.modes.edit
	}
});