/**
 *
 * @author adam.dressler
 * @since 18.01.2019
 */
Ext.define('SDSC.community.widgets.member.tocSummary.TocUserSummaryWidgetViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscTocUserSummaryWidgetViewModel',

	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.participation.TocUserSummaryOTOModel'
	],

	data: {
		userSummary: null,
		emailEditing: false
	},

	formulas: {
		emailModificationBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'userSummary.' + SDSC.modelGen.participation.TocUserSummaryOTOModel.metadata.saleCompetitionEmailModificationPermissionLevel.name
		),
		salesmanTypeBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'userSummary.' + SDSC.modelGen.participation.TocUserSummaryOTOModel.metadata.salesmanTypeFieldViewingPermissionLevel.name
		),
		salesmanNumberBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			'userSummary.' + SDSC.modelGen.participation.TocUserSummaryOTOModel.metadata.seatSalesmanNumberFieldViewingPermissionLevel.name
		)
	}
});