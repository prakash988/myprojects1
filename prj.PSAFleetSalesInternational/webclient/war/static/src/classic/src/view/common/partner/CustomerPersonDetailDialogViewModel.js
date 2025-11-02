/**
 * CustomerPersonDetailDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 29-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerPersonDetailDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel',
		'BC.utils.BehaviorUtils'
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
		editBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
		),

		deleteBtnModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll,
			BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
		),
		// newSecretaryBtnBehaviour: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
		// 	PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonCreationPermissionLevel.name,
		// 	BC.utils.BehaviorUtils.behaviors.HIDDEN
		// ),
		secretaryComboboxBehaviour: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.secretaryCustomerPersonModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.behaviors.READ_ONLY
		),
		adoptBtnModeBehavior: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.create ? BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll : BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly;
			}
		}
	},

	data: {
		isCreate: false,
		parentMode: null,
		dialogRecord: null,
		customerPersonId: null,
		isCustomerPersonReferenced: false,
		//deactivateOnly: null,
		newSecretaryMode: false,
		parentDialogId: null,
		secretaryComboSelection: null,
		customerInterestList: [],
		customerPersonResponsiblePersonList: [],
		dialogMode: null,
		//PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonDetailOTO.customerPersonCreationPermissionLevel.name
		customerPersonCreationPermissionLevel: null,
		//PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.customerPersonDetailOTO.secretaryCustomerPersonModificationPermissionLevel.name
		secretaryCustomerPersonModificationPermissionLevel: null
	}
});