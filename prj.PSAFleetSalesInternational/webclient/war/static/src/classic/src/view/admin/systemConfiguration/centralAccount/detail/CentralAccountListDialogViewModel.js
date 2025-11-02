/**
 * Central Account List Dialog ViewModel
 *
 * @author ilja.meleskevic
 * @since 11/07/2024
 */
Ext.define('PSAFS.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCentralAccountListDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.admin.centralaccount.CentralAccountRrdiNumberKeyValueOTOModel',
	],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'centralAccount/readAvailableMarketList.json',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
		},

		mandantStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'centralAccount/readAvailableMandantList.json',
			proxy: {
				extraParams: {
					marketId: '{centralAccountListDetail.market.id}'
				}
			}
		},

		findRrdiNumbersStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'centralAccount/findRrdiNumbers.json',
			model: 'PSAFS.modelGen.admin.centralaccount.CentralAccountRrdiNumberKeyValueOTOModel',
			proxy: {
				extraParams: {
					marketId: '{centralAccountListDetail.market.id}',
					mandantId: '{mandantId}'
				}
			}
		},
		availableProtocolSalesTypeListStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		}
	},
	formulas: {
		mandantBehavior: {
			bind: {
				market: '{centralAccountListDetail.market}',
				mandantFieldPermissionLevel: '{centralAccountListDetail}',
				dialogMode: '{dialogMode}'
			},
			get: function (val) {
				const mandantFieldPermission = val.mandantFieldPermissionLevel,
					dialogMode = val.dialogMode;

				if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				if (mandantFieldPermission === BC.utils.BehaviorUtils.behaviors.DISABLED.name || Ext.isEmpty(val.market) || dialogMode !== BC.utils.BehaviorUtils.modes.create) {
					return BC.utils.BehaviorUtils.behaviors.DISABLED;
				}
				return BC.utils.BehaviorUtils.behaviors.ENABLED;
			}

		},

		rrdiSearchBehavior: {
			bind: {
				mandant: '{centralAccountListDetail.mandant}',
				dialogMode: '{dialogMode}'
			},
			get: function (val) {
				const dialogMode = val.dialogMode;

				let rrdiSearchBehavior;

				if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
					rrdiSearchBehavior = Ext.isEmpty(val.mandant)
						? BC.utils.BehaviorUtils.behaviors.DISABLED
						: BC.utils.BehaviorUtils.behaviors.ENABLED;
				} else {
					rrdiSearchBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
				}
				return rrdiSearchBehavior;
			}
		}
	},

	data: {
		dialogMode: null,
		centralAccountId: null,
		centralAccountListDetail: null,
		selectedRrdiMember: null,
		marketId: null,
		mandantId: null
	}
});