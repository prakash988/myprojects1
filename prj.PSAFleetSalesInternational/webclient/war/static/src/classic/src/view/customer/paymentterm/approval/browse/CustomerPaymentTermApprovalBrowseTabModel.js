/**
 * Customer Payment Term Approval Browse Tab Model
 *
 * @author bretislav.kindl
 * @since 25.04.2023
 */
Ext.define('PSAFS.view.customer.paymentterm.approval.browse.CustomerPaymentTermApprovalBrowseTabModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPaymentTermApprovalBrowseTabModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalBrowseViewOTOModel'
	],


	stores: {
		gridStore: {
			type: 'bcGridStore',
			url: 'customer/paymentTerm/readCustomerPaymentTermApprovalBrowse.json',
			model: 'PSAFS.modelGen.customer.paymentterm.CustomerPaymentTermApprovalBrowseViewOTOModel',
			tContext: '{tContext}',
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					customerPaymentTermApprovalId: '{customerPaymentTermApprovalId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},
		paymentTermLeadTimeTypeNameStore: {
			type: 'bcKeyValueStore',
			//TODO SKO 2023-12-07 getAvailableFilterPaymentTermLeadTimeTypeNameList method doesn't exist on BCiCustomerPaymentTermFacade - now is used from BCiCustomerFacade
			url: 'customer/readAvailableFilterPaymentTermLeadTimeTypeNameList.json',
			tContext: '{tContext}',
			addEmptyValue: true
		}
		// availableFilterMarketListStore: {
		// 	type: 'bcKeyValueStore',
		// 	url: 'paymentTermLeadTime/readAvailableFilterMarketList.json',
		// 	tContext: '{tContext}'
		// }
	},

	formulas: {
		title: {
			bind: {
				customerPaymentTermApprovalId: '{customerPaymentTermApprovalId}',
				masterCustomerLegalName: '{masterCustomerLegalName}',
				customerPaymentTermApprovalCode: '{customerPaymentTermApprovalCode}'
			},
			get: function (data) {
				if (data.customerPaymentTermApprovalId) {
					return data.customerPaymentTermApprovalCode + ', ' + data.masterCustomerLegalName + ' ' + PSAFS.i18n.text.admin.paymentTermApproval.PaymentTermApprovalBrowseTab.TITLE2;
				}

				return PSAFS.i18n.text.admin.paymentTermApproval.PaymentTermApprovalBrowseTab.TITLE;
			}
		},

		detailButtonBehaviour: {
			bind: {
				customerPaymentTermApprovalId: '{customerPaymentTermApprovalId}',
				selectedRecord: '{selectedRecord}'
			},
			get: function (data) {
				let r = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				if (Ext.isEmpty(data.customerPaymentTermApprovalId)) {
					if (data.selectedRecord) {
						return BC.utils.BehaviorUtils.behaviors.ENABLED;
					}
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return r;
			}
		},
	},

	data: {
		customerPaymentTermApprovalId: null,
		selectedRecord: null,
		gridConfig: {
			gridConfigCode: PSAFS.EnumMetadata.grid.CustomerPaymentTermApprovalGridViewType.constants.DEFAULT.name
		},
		masterCustomerLegalName: null,
		customerPaymentTermApprovalCode: null
	}
});