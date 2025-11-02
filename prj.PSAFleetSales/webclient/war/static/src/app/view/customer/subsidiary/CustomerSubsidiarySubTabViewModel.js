/**
 * CustomerProfile SubTab ViewModel
 *
 * @author Adam.Dressler
 * @since 06.02.2018
 */
Ext.define('PSAFS.view.customer.subsidiary.CustomerSubsidiarySubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerSubsidiarySubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel'
	],

	stores: {
		subsidiaryStore: {
			type: 'bcStore',
			proxy: undefined
		},
		customerStore: {
			type: 'bcStore',
			url: 'customer/readStandaloneCustomerList.json',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					mandantContext: '{mandantContext}',
					query: null
				}
			}
		}
	},

	formulas: {
		subsidiaryModificationModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel.metadata.customerSubsidiaryDataModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		deleteButtonBehavior: {
			bind: {
				mode: '{subsidiarySubTabMode}',
				record: '{subsidiaryGridSelection}'
			},
			get: function (data) {
				return {
					hidden: data.mode === BC.utils.BehaviorUtils.modes.view,
					disabled: Ext.isEmpty(data.record)
				}
			}
		}
	},

	data: {
		subsidiarySubTabMode: BC.utils.BehaviorUtils.modes.view,
		subsidiaryGridSelection: null,
		subsidiaryDetailRecord: null
	}

});