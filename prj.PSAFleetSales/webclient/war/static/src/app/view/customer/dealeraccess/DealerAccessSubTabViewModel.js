/**
 * Dealer access SubTab view model
 *
 * @author Adam.Dressler
 * @since 08.02.2018
 */
Ext.define('PSAFS.view.customer.dealeraccess.DealerAccessSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDealerAccessSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel'
	],

	data: {
		dealerAccessSubTabMode: BC.utils.BehaviorUtils.modes.view,
		dealerAccessSubTabRecord: null,
		dealerAccessGridSelection: null
	},

	formulas: {
		customerDealerAccessModificationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel.metadata.customerSubsidiaryDataModificationPermissionLevel.name
		),

		dealerGridHidden: {
			bind:'{dealerAccessSubTabRecord.customerDealerAccessType}',
			get: function (data) {
				data = data || {};
				return data.id !== PSAFS.EnumMetadata.customer.CustomerDealerAccessType.constants.ACCESSIBLE_FOR_PARTICULAR_DEALERS.name;
			}
		},

		deleteButtonBehavior: {
			bind: {
				mode: '{dealerAccessSubTabMode}',
				record: '{dealerAccessGridSelection}'
			},
			get: function (data) {
				return {
					hidden: data.mode === BC.utils.BehaviorUtils.modes.view,
					disabled: Ext.isEmpty(data.record)
				}
			}
		}
	},

	stores: {
		dealerAccessStore: {
			type: 'bcStore',
			proxy: undefined
		},
		dealerAccessComboStore: {
			type: 'bcStore',
			url: 'customer/readCustomerDealers.json',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					mandantContext: '{mandantContext}',
					query: null
				}
			}
		}
	}
});