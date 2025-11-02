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
		}
	},

	data: {
		stopModeBehavior: null,
		isCustomerPersonReferenced: false,
		customerInterestList: [],
		customerPersonResponsiblePersonList: []
	}
});