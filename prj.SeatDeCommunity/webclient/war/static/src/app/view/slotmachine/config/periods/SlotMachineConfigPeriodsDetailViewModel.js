/**
 *  Slot Machine Config Periods Detail ViewModel
 *
 * @author Divya Sharma
 * @since 21-09-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.SlotMachineConfigPeriodsDetailViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachineConfigPeriodsDetailViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodExtraSecurityActionOTOModel'
	],

	stores: {},

	formulas: {
		deleteButtonBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.slotMachinePeriodDeletionPermissionLevel.name,
				'periodDetailData'
			),

		periodPublicationBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.slotMachinePeriodPublicationPermissionLevel.name,
				'periodDetailData'
			),

		periodWithdrawalBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.slotMachinePeriodWithdrawalPermissionLevel.name,
				'periodDetailData'
			),

		periodValidationBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodDetailOTOModel.metadata.slotMachinePeriodValidationPermissionLevel.name,
				'periodDetailData'
			),
		extraSecurityActionVisible: {
			bind: '{extraSecurityAction}',
			get: function (extraSecurityAction) {
				return extraSecurityAction ? true : false;
			}
		},
		drawOverviewReportBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodExtraSecurityActionOTOModel.metadata.slotMachineDrawReportGenerationPermissionLevel.name,
				'extraSecurityAction'
			),
		prizeOverviewReportBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodExtraSecurityActionOTOModel.metadata.slotMachinePrizeOverviewReportGenerationPermissionLevel.name,
				'extraSecurityAction'
			),
		dailyOverviewReportBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodExtraSecurityActionOTOModel.metadata.slotMachineDailyOverviewReportGenerationPermissionLevel.name,
				'extraSecurityAction'
			),
		salesmanReportBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodExtraSecurityActionOTOModel.metadata.slotMachineSalesmanReportGenerationPermissionLevel.name,
			'extraSecurityAction'
		),
		allPrizesRedistributionBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodExtraSecurityActionOTOModel.metadata.allSlotMachinePrizesRedistributionPermissionLevel.name,
				'extraSecurityAction'
			),
		newPrizesDistributionBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachinePeriodExtraSecurityActionOTOModel.metadata.newSlotMachinePrizesDistributionPermissionLevel.name,
				'extraSecurityAction'
			),

		periodRequestParam: function (get) {
			return {
				slotMachinePeriodId: get('periodDetailData.slotMachinePeriodId'),
				changeTimestamp: get('periodDetailData.changeTimestamp')
			};
		}
	},

	/**
	 * @returns {boolean}
	 */
	isCreateModePeriodDetail: function () {
		return (this.get('periodDetailMode') === BC.utils.BehaviorUtils.modes.create);
	},

	data: {
		periodDetailData: null,
		periodDetailMode: null,
		slotMachinePeriodId: null,
		disabledDetailHeader: false,
		extraSecurityAction: undefined
	}
});