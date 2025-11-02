/**
 * Current Customer Contract Detail ViewModel
 *
 * @author adam.dressler
 * @since 07.03.2018
 */
Ext.define('PSAFS.view.customerUser.contract.CurrentCustomerContractDetailTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsCurrentCustomerContractDetailTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.data.Store',
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.contract.CurrentCustomerContractDetailOTOModel',
		'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusInfoOTOModel'
	],

	stores: {
		CarModelBonusListStore: {
			type: 'bcStore',
			model: 'PSAFS.modelGen.customer.contract.CustomerContractCarModelBonusInfoOTOModel',
			remoteSort: false,
			remoteFilter: false
		}
	},

	data: {
		currentCustomerContractDetail: null,
		validitySinceUntil: null,
		contractState: PSAFS.EnumMetadata.customer.CustomerContractState.constants.EXPIRED.name
	},

	formulas: {
		contractStateExpired: {
			bind: '{contractState}',
			get: function (contractState) {
				return contractState === PSAFS.EnumMetadata.customer.CustomerContractState.constants.EXPIRED.name
			}
		},

		reportGenerationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.contract.CurrentCustomerContractDetailOTOModel.metadata.currentCustomerContractAppendixAReportGenerationPermissionLevel.name
		),

		certificateCreationPermission: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			PSAFS.modelGen.customer.contract.CurrentCustomerContractDetailOTOModel.metadata.customerContractEmployeeCertificateCreationPermissionLevel.name
		)
	}
});