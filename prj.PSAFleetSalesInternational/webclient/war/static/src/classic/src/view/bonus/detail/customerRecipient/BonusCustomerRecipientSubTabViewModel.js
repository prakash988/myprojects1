/**
 * Bonus Customer Recipient Sub Tab ViewModel
 *
 * @author solan
 * @since 05-Aug-21
 */
Ext.define('PSAFS.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsBonusCustomerRecipientSubTabViewModel',

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.bonus.customer.BonusCustomerItemOTOModel',
		'PSAFS.modelGen.bonus.customer.BonusProtocolItemOTOModel',
	],

	stores: {
		customerStore: {
			type: 'bcStore',
			model: 'PSAFS.modelGen.bonus.customer.BonusCustomerItemOTOModel',
			proxy: {
				type: 'memory'
			}

		},

		recipientStore: {
			type: 'bcStore',
			model: 'PSAFS.modelGen.bonus.customer.BonusProtocolItemOTOModel',
			proxy: {
				type: 'memory'
			}

		},

		clientComboStore: {
			type: 'bcStore',
			url: 'bonus/readCustomerForNewBonus.json',
			proxy: {
				extraParams: '{clientComboStoreParams}'
			}
		},

		protocolComboStore: {
			type: 'bcStore',
			url: 'bonus/readProtocolForNewBonus.json',
			proxy: {
				extraParams: '{protocolComboStoreParams}'
			}
		}
	},


	formulas: {
		clientComboStoreParams: {
			bind: {
				bonusId: '{bonusId}',
				excludedCustomerIdList: '{excludedCustomerIdList}',
			},
			get: function (params) {
				return BC.utils.RequestUtils.encodeRequestParams(params);
			}
		},
		protocolComboStoreParams: {
			bind: {
				bonusId: '{bonusId}',
				excludedProtocolIdList: '{excludedProtocolIdList}',
				customerIdList: '{customerIdList}'
			},
			get: function (params) {
				return BC.utils.RequestUtils.encodeRequestParams(params);
			}
		},
		deleteCustomerButtonBehavior: {
			bind: {
				mode: '{subTabMode}',
				bonusCustomerRemovalPermissionLevel: '{selectedCustomer.bonusCustomerRemovalPermissionLevel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (BC.utils.BehaviorUtils.isEnabled(data.bonusCustomerRemovalPermissionLevel)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},
		deleteRecipientButtonBehavior: {
			bind: {
				mode: '{subTabMode}',
				bonusProtocolRemovalPermissionLevel: '{selectedRecipient.bonusProtocolRemovalPermissionLevel}'
			},
			get: function (data) {
				if (data.mode === BC.utils.BehaviorUtils.modes.view) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (BC.utils.BehaviorUtils.isEnabled(data.bonusProtocolRemovalPermissionLevel)) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		},
		triPartiteBusinessComboBehaviour: {
			bind: {
				mode: '{subTabMode}',
				triPartiteBusinessCheckboxValue: '{triPartiteBusinessCheckboxValue}'
			},
			get: function (data) {
				if (data.mode !== BC.utils.BehaviorUtils.modes.view && data.triPartiteBusinessCheckboxValue) {
					return BC.utils.BehaviorUtils.behaviors.ENABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.DISABLED;
			}
		}
	},

	data: {
		subTabMode: BC.utils.BehaviorUtils.modes.view,
		customerRecipientData: null,
		selectedCustomer: null,
		selectedRecipient: null,
		selectedProtocol: null,
		selectedClient: null,
		triPartiteBusinessCheckboxValue: false,
		excludedProtocolIdList: [],
		excludedCustomerIdList: [],
		customerIdList: []
	}
});