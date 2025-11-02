/**
 * CustomerContract SubTab ViewModel
 *
 * @author petr.darbujan
 * @since 20.03.2018
 */
Ext.define('PSAFS.view.customer.contract.CustomerContractSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCustomerContractSubTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils'
	],

	uses: [
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.CustomerContractDataOTOModel'
	],

	stores: {
		contractListStore: {
			type: 'bcKeyValueStore',
			proxy: { type: 'memory' }
		}
	},

	formulas: {
		mbContractCreation: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractData.' + PSAFS.modelGen.customer.CustomerContractDataOTOModel.metadata.customerContractCreationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),

		mbContractCreationWizard: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractData.' + PSAFS.modelGen.customer.CustomerContractDataOTOModel.metadata.customerContractCreationIncludingCustomerModificationPermissionLevel.name,
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),
		mbContractDelete: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractData.customerContractDetail.customerContractDeletionPermissionLevel',
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		),
		mbContractModification: BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
			'contractData.customerContractDetail.customerContractModificationPermissionLevel',
			BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
		)
	},

	data: {
		subTabMode: BC.utils.BehaviorUtils.modes.view,

		/* customerContractId is located in the parent vm */

		// private ----------------------------------------------------------------------
		/** @type {PSAFS.customer.CustomerContractDataOTO/null} */
		contractData: null,

		/** @type {PSAFS.customer.contract.CustomerContractDetailOTO/null} */
		customerContractDetail: null,

		selectedContract: null

	}
});