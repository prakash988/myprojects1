/**
 * Customer Contract Employee Certificate Detail Dialog ViewModel
 *
 * @author adam.dressler
 * @since 08.03.2018
 */
Ext.define('PSAFS.view.customerUser.certificate.CustomerContractEmployeeCertificateDetailDialogViewModel', {
	extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCustomerContractEmployeeCertificateDetailDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.i18n',
		'BC.store.PrimitiveValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel'
	],

	data: {
		employeeCertificateDialogMode: BC.utils.BehaviorUtils.modes.view,
		customerContractEmployeeCertificateId: null,
		employeeCertificate: null,
		modeLabel: 'detail'
	},

	stores: {
		employeeCertificationAccountStore: {
			type: 'bcPrimitiveValueStore',
			proxy: 'memory'
		}
	},

	formulas: {
		certificateDeletePermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.customerContractEmployeeCertificateDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		certificateEditPermission: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			PSAFS.modelGen.customer.contract.CustomerContractEmployeeCertificateDetailOTOModel.metadata.customerContractEmployeeCertificateModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),
		modeLabel: {
			bind: '{employeeCertificateDialogMode}',
			get: function (mode) {
				var label = BC.i18n.text.common.common.view.TITLE;

				if (mode === BC.utils.BehaviorUtils.modes.edit){
					label = BC.i18n.text.common.common.edit.TITLE
				}

				if (mode === BC.utils.BehaviorUtils.modes.create){
					label =  BC.i18n.text.common.common.create.TITLE
				}

				return label
			}
		}
	}

});