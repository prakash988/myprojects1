/**
 * CustomerPersonDetailDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 29-01-2018
 */
Ext.define('PSAFS.view.common.partner.DealerContactPersonDetailFormViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsDealerContactPersonDetailFormViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel'
	],

	stores: {
		salutationStore: {
			type: 'bcKeyValueStore',
			url: 'system/readSalutationList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		emailSupportTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		},

		secretaryCustomerPersonStore: {
			type: 'bcKeyValueStore',
			url: 'customer/readAvailableCustomerPersonSecretaryList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					customerId: '{customerId}',
					excludedId: '{dialogRecord.customerPersonId}'
				}
			}
		}
	},

	formulas: {
		isActiveCheckBoxBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.isActiveModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		isMainCheckBoxBehavior: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.isMainModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		),

		adoptBtnModeBehavior: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.create ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll : BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
			}
		},

		newSecretaryComboModeBehavior: {
			bind: {
				dialogRecord: '{dialogRecord}',
				newSecretaryMode: '{newSecretaryMode}'
			},
			get: function (data) {
				if (data.dialogRecord == null || data.newSecretaryMode == null || !data.dialogRecord.hasOwnProperty('secretaryCustomerPersonModificationPermissionLevel')) {
					return BC.utils.BehaviorUtils.modeBehaviors.disabledForAll;
				}
				let permission = data.dialogRecord.secretaryCustomerPersonModificationPermissionLevel;
				if (data.newSecretaryMode || permission === BC.utils.BehaviorUtils.behaviors.HIDDEN.name) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
				} else {
					return BC.utils.BehaviorUtils.createModeBehavior(BC.utils.BehaviorUtils.behaviors.READ_ONLY, permission, permission);
				}
			}
		},

		newSecretaryBtnBehavior: {
			bind: {
				dialogRecord: '{dialogRecord}',
				newSecretaryMode: '{newSecretaryMode}'
			},
			get: function (data) {
				if (data.dialogRecord == null || data.newSecretaryMode == null || !data.dialogRecord.hasOwnProperty('secretaryCustomerPersonModificationPermissionLevel')) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll;
				}
				if (!data.newSecretaryMode && BC.utils.BehaviorUtils.isEnabled(data.dialogRecord.secretaryCustomerPersonModificationPermissionLevel)
					&& BC.utils.BehaviorUtils.isEnabled(data.dialogRecord.customerPersonCreationPermissionLevel)) {
					return BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly;
				}
			}
		},
	},

	data: {
		isCustomerPersonReferenced: false,
		customerInterestList: [],
		customerPersonResponsiblePersonList: []
	}
});