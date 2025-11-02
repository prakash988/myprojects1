/**
 * ForCustomerCreationDialogViewModel
 *
 * @author ilja.meleskevic
 * @since 18/09/2024
 */
Ext.define('PSAFS.view.protocol.massCreation.ForCustomerCreationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsForCustomerCreationDialogViewMode',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils'
	],

	formulas: {
		selectProtocolTypeBehavior: {
			bind: '{protocolMassCreationForCustomerCreationData.validUntil}',
			get: (validUntil) => {
				return Ext.isEmpty(validUntil)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
		},
		validTillBehavior: {
			bind: '{protocolMassCreationForCustomerCreationData.validSince}',
			get: (validSince) => {
				return Ext.isEmpty(validSince)
					? BC.utils.BehaviorUtils.behaviors.DISABLED
					: BC.utils.BehaviorUtils.behaviors.ENABLED;
			}
		},
	},

	data: {
		dialogMode: BC.utils.BehaviorUtils.modes.create,
		customerId: null,
		protocolMassOperationId: null,
		/** @type{PSAFS.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTO} */
		protocolMassCreationForCustomerCreationData: null,
		maximalValidSince: null,
		minimalValidSince: null,
		saveButtonBehavior: BC.utils.BehaviorUtils.behaviors.DISABLED

	}
});