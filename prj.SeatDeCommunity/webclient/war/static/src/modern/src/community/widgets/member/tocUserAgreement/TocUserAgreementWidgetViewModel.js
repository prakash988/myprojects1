/**
 *
 * @author adam.dressler
 * @since 18.01.2019
 */
Ext.define('SDSC.community.widgets.member.tocUserAgreement.TocUserAgreementWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscTocUserAgreementWidgetViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'Ext.data.proxy.Memory',
		'SDSC.modelGen.participation.TocUserAgreementOTOModel'
	],

	data: {
		userAgreement: null,
		emailEditing: false
	},

	stores: {
		salesmanTypeStore: {
			type: 'bcKeyValueStore',
			proxy: {
				type: 'memory'
			}
		}
	},

	formulas: {
		salesmanRegistrationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula( // TESTED
			'userAgreement.' + SDSC.modelGen.participation.TocUserAgreementOTOModel.metadata.salesmanRegistrationPermissionLevel.name
		),
		salesmanTypeModificationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'userAgreement.' + SDSC.modelGen.participation.TocUserAgreementOTOModel.metadata.salesmanTypeModificationPermissionLevel.name
		),
		salesmanNumberBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula( // tested
			'userAgreement.' + SDSC.modelGen.participation.TocUserAgreementOTOModel.metadata.seatSalesmanNumberFieldViewingPermissionLevel.name
		),
		tocAcceptancePermissionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula( // tested
			'userAgreement.' + SDSC.modelGen.participation.TocUserAgreementOTOModel.metadata.tocAcceptancePermissionLevel.name
		),
		tocRejectionBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula( // tested
			'userAgreement.' + SDSC.modelGen.participation.TocUserAgreementOTOModel.metadata.tocRejectionPermissionLevel.name
		)
	}
});